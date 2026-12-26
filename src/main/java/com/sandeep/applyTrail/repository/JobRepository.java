package com.sandeep.applyTrail.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sandeep.applyTrail.model.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

}