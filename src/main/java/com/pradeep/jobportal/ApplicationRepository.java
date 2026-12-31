package com.pradeep.jobportal;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByCandidateEmail(String email);
    List<Application> findByJobId(Long jobId);
}
