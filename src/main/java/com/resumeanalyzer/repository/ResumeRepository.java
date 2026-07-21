package com.resumeanalyzer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resumeanalyzer.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long>
{

}
