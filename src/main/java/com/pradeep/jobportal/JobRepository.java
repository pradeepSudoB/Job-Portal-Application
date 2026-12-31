package com.pradeep.jobportal;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface JobRepository extends JpaRepository<Job, Long> {
    @Query("select j from Job j where j.open = true and (lower(j.title) like lower(concat('%', :q, '%')) or lower(j.location) like lower(concat('%', :q, '%')))")
    Page<Job> search(@Param("q") String q, Pageable pageable);
}
