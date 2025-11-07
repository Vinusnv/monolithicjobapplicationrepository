package com.jobapplicatonproject.jobapp.job.service;


import com.jobapplicatonproject.jobapp.job.model.Job;

import java.util.List;

public interface JobService  {

    public List<Job> findAll();

    public void createJob(Job job);

    public Job getJobById(Long id);

    public String deleteJob(Long id);

    public String updateJob(Long id, Job updatedJob);
}
