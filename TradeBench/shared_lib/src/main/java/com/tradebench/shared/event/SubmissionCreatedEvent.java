package com.tradebench.shared.event;

import java.time.LocalDateTime;
import java.util.UUID;

public record SubmissionCreatedEvent(
        UUID submissionId,
        String teamName,
        String filePath,
        LocalDateTime createdAt
) {}