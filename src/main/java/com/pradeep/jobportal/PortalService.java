package com.pradeep.jobportal;

import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @Transactional
public class PortalService {
    private final UserRepository users;
    private final JobRepository jobs;
    private final ApplicationRepository applications;

    public PortalService(UserRepository users, JobRepository jobs, ApplicationRepository applications) {
        this.users = users; this.jobs = jobs; this.applications = applications;
    }

    public Dto.Me register(Dto.Register r) {
        String email = r.email().toLowerCase();
        if (users.findByEmail(email).isPresent()) throw new IllegalStateException("Email already registered");
        users.save(new User(r.name(), email, Passwords.hash(r.password()), r.role()));
        return new Dto.Me(r.name(), email, r.role());
    }

    public Dto.Paged search(String q, int page) {
        Page<Job> result = jobs.search(q, PageRequest.of(Math.max(page, 0), 5, Sort.by("id").descending()));
        return new Dto.Paged(result.map(Dto.JobView::of).getContent(), result.getNumber(), result.getTotalPages());
    }

    public Dto.JobView post(String email, Dto.JobInput in) {
        Job job = new Job(user(email));
        job.update(in.title(), in.location(), in.description());
        return Dto.JobView.of(jobs.save(job));
    }

    public Dto.JobView update(String email, Long id, Dto.JobInput in) {
        Job job = ownJob(email, id);
        job.update(in.title(), in.location(), in.description());
        return Dto.JobView.of(job);
    }

    public void close(String email, Long id) { ownJob(email, id).close(); }

    public Dto.AppView apply(String email, Long jobId) {
        Job job = job(jobId);
        if (!job.isOpen()) throw new IllegalStateException("Job is closed");
        return Dto.AppView.of(applications.saveAndFlush(new Application(job, user(email))));
    }

    public List<Dto.AppView> mine(String email) {
        return applications.findByCandidateEmail(email).stream().map(Dto.AppView::of).toList();
    }

    public List<Dto.AppView> applicants(String email, Long jobId) {
        ownJob(email, jobId);
        return applications.findByJobId(jobId).stream().map(Dto.AppView::of).toList();
    }

    public Dto.AppView setStatus(String email, Long id, Status status) {
        Application a = applications.findById(id).orElseThrow(() -> new NoSuchElementException("Application not found"));
        ownJob(email, a.getJob().getId());
        boolean allowed = a.getStatus() == Status.APPLIED && status != Status.APPLIED
                || a.getStatus() == Status.SHORTLISTED && status == Status.REJECTED;
        if (!allowed) throw new IllegalStateException("Cannot change " + a.getStatus() + " to " + status);
        a.setStatus(status);
        return Dto.AppView.of(a);
    }

    public void withdraw(String email, Long id) {
        Application a = applications.findById(id)
                .filter(x -> x.getCandidate().getEmail().equals(email))
                .orElseThrow(() -> new NoSuchElementException("Application not found"));
        if (a.getStatus() != Status.APPLIED) throw new IllegalStateException("Application already reviewed");
        applications.delete(a);
    }

    private User user(String email) { return users.findByEmail(email).orElseThrow(); }

    private Job job(Long id) {
        return jobs.findById(id).orElseThrow(() -> new NoSuchElementException("Job not found"));
    }

    private Job ownJob(String email, Long id) {
        Job job = job(id);
        if (!job.getEmployer().getEmail().equals(email)) throw new SecurityException("Not your job posting");
        return job;
    }
}
