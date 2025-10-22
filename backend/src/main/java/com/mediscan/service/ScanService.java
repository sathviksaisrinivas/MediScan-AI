package com.mediscan.service;

import com.mediscan.entity.ScanRecord;
import com.mediscan.repository.ScanRecordRepository;
import com.mediscan.dto.ScanResultDto;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;

@Service
public class ScanService {
    private final Path uploadsDir = Path.of("/tmp/uploads"); // container writable path
    private final AnalysisService analysisService;
    private final ScanRecordRepository repo;

    public ScanService(AnalysisService analysisService, ScanRecordRepository repo) throws IOException {
        this.analysisService = analysisService;
        this.repo = repo;
        Files.createDirectories(uploadsDir);
    }

    public ScanRecord storeAndAnalyze(MultipartFile file) throws Exception {
        String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path target = uploadsDir.resolve(filename);
        try (var in = file.getInputStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        }
        ScanResultDto res = analysisService.analyze(target);

        ScanRecord record = new ScanRecord();
        record.setFileName(filename);
        record.setContentType(file.getContentType());
        record.setAnalysisLabel(res.getLabel());
        record.setConfidence(res.getConfidence());
        record.setCreatedAt(LocalDateTime.now());
        return repo.save(record);
    }
}
