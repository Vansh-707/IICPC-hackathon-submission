package com.tradebench.submission_service.service;

import com.tradebench.submission_service.dto.SubmissionResponse;
import com.tradebench.submission_service.entity.Submission;
import com.tradebench.submission_service.repository.SubmissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository repository;

    public SubmissionServiceImpl(SubmissionRepository repository) {
        this.repository = repository;
    }

    @Override
    public SubmissionResponse upload(
            String teamName,
            MultipartFile file
    ) throws Exception {

        UUID submissionId = UUID.randomUUID();

        Path uploadDir =
                Paths.get("D:/hackathon project/TradeBench/uploads");

        Files.createDirectories(uploadDir);

        String fileName =
                submissionId + "_" + file.getOriginalFilename();

        Path target =
                uploadDir.resolve(fileName);

        file.transferTo(target);

        Submission submission = new Submission();

        submission.setId(submissionId);
        submission.setTeamName(teamName);
        submission.setFileName(fileName);
        submission.setFilePath(target.toString());
        submission.setStatus("UPLOADED");
        submission.setCreatedAt(LocalDateTime.now());

        repository.save(submission);

        return new SubmissionResponse(
                submissionId.toString(),
                "UPLOADED"
        );
    }
}