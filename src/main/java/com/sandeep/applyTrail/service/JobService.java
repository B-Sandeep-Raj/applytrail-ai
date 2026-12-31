package com.sandeep.applyTrail.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sandeep.applyTrail.dto.JobRequestDTO;
import com.sandeep.applyTrail.exception.JobNotFoundException;
import com.sandeep.applyTrail.model.Job;
import com.sandeep.applyTrail.repository.JobRepository;

@Service
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job addJob(JobRequestDTO request) {

        Job job = new Job();

        job.setCompanyName(request.getCompanyName());
        job.setRole(request.getRole());
        job.setSalary(request.getSalary());
        job.setStatus(request.getStatus());

        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(long id) {
        return jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException("Job not found with id: " + id));
    }

    public Job updateJob(long id, JobRequestDTO request) {

        Job existingJob = getJobById(id);

        existingJob.setCompanyName(request.getCompanyName());
        existingJob.setRole(request.getRole());
        existingJob.setSalary(request.getSalary());
        existingJob.setStatus(request.getStatus());

        return jobRepository.save(existingJob);
    }

    public void deleteJob(long id) {

        Job job = getJobById(id);

        jobRepository.delete(job);
    }
}