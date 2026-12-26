package com.sandeep.applyTrail.service;

import com.sandeep.applyTrail.model.Job;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    private final List<Job> jobs = new ArrayList<>();

    public Job addJob(Job job) {
        jobs.add(job);
        return job;
    }

    public List<Job> getAllJobs() {
        return jobs;

    }

    public Job getJobById(long id) {

        for (Job job : jobs) {

            if (job.getId() == id) {
                return job;
            }
        }

        return null;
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

        return existingJob;
    }

    public boolean deleteJob(long id) {

    Job job = getJobById(id);

    if (job == null) {
        return false;
    }

    return jobs.remove(job);
}

}
