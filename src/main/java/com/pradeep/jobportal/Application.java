package com.pradeep.jobportal;

import jakarta.persistence.*;

@Entity @Table(uniqueConstraints = @UniqueConstraint(columnNames = {"job_id", "candidate_id"}))
public class Application {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false) private Job job;
    @ManyToOne(optional = false) private User candidate;
    @Enumerated(EnumType.STRING) private Status status = Status.APPLIED;

    protected Application() {}
    public Application(Job job, User candidate) { this.job = job; this.candidate = candidate; }
    public void setStatus(Status status) { this.status = status; }
    public Long getId() { return id; }
    public Job getJob() { return job; }
    public User getCandidate() { return candidate; }
    public Status getStatus() { return status; }
}
