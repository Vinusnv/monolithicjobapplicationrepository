package com.jobapplicatonproject.jobapp.job.controller;

import com.jobapplicatonproject.jobapp.job.exception.JobNotFoundException;
import com.jobapplicatonproject.jobapp.job.model.Job;
import com.jobapplicatonproject.jobapp.job.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
  private JobService jobService;

    @PostMapping("/create")
    public  ResponseEntity<String> createJob(@RequestBody Job job){
        jobService.createJob(job);
        return new ResponseEntity<>("job added successfully",HttpStatus.CREATED);
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<Job> findJobById(@PathVariable Long id){
        Job  job =jobService.getJobById(id);
        if(job!=null) {
            return new ResponseEntity<>(job, HttpStatus.OK);
                }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/findAll")
    public ResponseEntity<List<Job>> findAll(){
        return  ResponseEntity.ok(jobService.findAll());
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id) {
        String result = jobService.deleteJob(id);

        if (result.contains("not found")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
        return ResponseEntity.ok(result);
    }


    @PutMapping("/update/{id}")

    //@RequestMapping(value ="/update/{id}",method = RequestMethod.PUT)
    public ResponseEntity<String> updateJob(@PathVariable Long id, @RequestBody Job updatedJob) {

        String result = jobService.updateJob(id, updatedJob);

        if(result!=null){
            return new ResponseEntity<>("Job updated Succesdfully",HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


}









