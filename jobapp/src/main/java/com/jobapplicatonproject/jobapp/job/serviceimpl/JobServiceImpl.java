package com.jobapplicatonproject.jobapp.job.serviceimpl;

import com.jobapplicatonproject.jobapp.job.model.Job;
import com.jobapplicatonproject.jobapp.job.repository.JobRepo;
import com.jobapplicatonproject.jobapp.job.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

  //  private  List<Job> jobs = new ArrayList<>();

    @Autowired
    private JobRepo jobRepo;

    @Override
    public List<Job> findAll() {
       return jobRepo.findAll();

    }

    @Override
    public void createJob(Job job) {
        jobRepo.save(job);
    }

    @Override
    public Job getJobById(Long id) {
      return   jobRepo.findById(id).orElse(null);
    }

    @Override
    public String deleteJob(Long id) {
        try {
            jobRepo.deleteById(id);
            return "Job deleted successfully";
        }catch (Exception e){
            return "Job not found";

        }
    }

    @Override
    public String updateJob(Long id, Job updatedJob) {

        Optional<Job> jobOptional = jobRepo.findById(id);
         if (jobOptional.isPresent()) {
             Job job = jobOptional.get();
            job.setTitle(updatedJob.getTitle());
            job.setDescription(updatedJob.getDescription());
            job.setMaxSalary(updatedJob.getMaxSalary());
            job.setMinSalary(updatedJob.getMinSalary());
            job.setLocation(updatedJob.getLocation());
jobRepo.save(job);
            return "Job details updated successfully: " + job;
        }
        return "No Job Found";
    }

}
