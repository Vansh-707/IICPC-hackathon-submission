package com.tradebench.submission_service.controller;

import com.tradebench.submission_service.dto.SubmissionResponse;
import com.tradebench.submission_service.service.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    private final SubmissionService service;

    public SubmissionController(
            SubmissionService service) {
        this.service = service;
    }

    
    @PostMapping(
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<SubmissionResponse> upload(
            @RequestParam String teamName,
            @RequestParam MultipartFile file
    ) throws Exception {

        return ResponseEntity.ok(
                service.upload(teamName, file)
        );
    }
}