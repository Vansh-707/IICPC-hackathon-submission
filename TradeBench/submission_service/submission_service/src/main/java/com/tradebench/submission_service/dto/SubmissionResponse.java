package com.tradebench.submission_service.dto;

public record SubmissionResponse(
        String submissionId,
        String status
) {}