package com.sankalp.JobApplication.service;

import com.sankalp.JobApplication.entity.JobPost;
import com.sankalp.JobApplication.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;
    public void addJob(JobPost jobPost){
        jobRepository.addJob(jobPost);
    }
    public List<JobPost> getAllJobs(){
        return jobRepository.getAllJobs();
    }
}
