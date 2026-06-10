package com.tradebench.submission_service.service;

import com.tradebench.submission_service.dto.SubmissionResponse;
import org.springframework.web.multipart.MultipartFile;

public interface SubmissionService {

    SubmissionResponse upload(
            String teamName,
            MultipartFile file
    ) throws Exception;
}