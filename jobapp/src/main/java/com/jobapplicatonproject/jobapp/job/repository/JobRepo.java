package com.jobapplicatonproject.jobapp.job.repository;

import com.jobapplicatonproject.jobapp.job.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepo extends JpaRepository<Job,Long> {



}
