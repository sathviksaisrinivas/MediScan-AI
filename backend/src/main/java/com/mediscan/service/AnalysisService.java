package com.mediscan.service;

import com.mediscan.dto.ScanResultDto;
import java.nio.file.Path;

public interface AnalysisService {
    ScanResultDto analyze(Path imagePath) throws Exception;
}
