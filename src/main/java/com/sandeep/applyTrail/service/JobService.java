package com.sandeep.applyTrail.service;

import com.sandeep.applyTrail.repository.JobRepository;
import com.sandeep.applyTrail.model.Job;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job addJob(Job job) {
        job.setId(null);
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(long id) {
        return jobRepository.findById(id).orElse(null);
    }

    public Job updateJob(long id, Job updatedJob) {

        Job existingJob = getJobById(id);

        if (existingJob == null) {
            return null;
        }

        existingJob.setCompanyName(updatedJob.getCompanyName());
        existingJob.setRole(updatedJob.getRole());
        existingJob.setSalary(updatedJob.getSalary());
        existingJob.setStatus(updatedJob.getStatus());

        return jobRepository.save(existingJob);
    }

    public boolean deleteJob(long id) {

        Job job = getJobById(id);

        if (job == null) {
            return false;
        }

        jobRepository.delete(job);
        return true;
    }
}