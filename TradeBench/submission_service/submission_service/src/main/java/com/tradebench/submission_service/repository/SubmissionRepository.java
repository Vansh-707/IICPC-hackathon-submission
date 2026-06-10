package com.tradebench.submission_service.repository;

import com.tradebench.submission_service.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SubmissionRepository
        extends JpaRepository<Submission, UUID> {
}