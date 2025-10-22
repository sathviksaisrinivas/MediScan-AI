package com.mediscan.service;

import com.mediscan.dto.ScanResultDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.nio.file.Path;

@Service
public class HttpAiClient implements AnalysisService {

    @Value("${AI_SERVICE_URL:http://localhost:8000}")
    private String aiUrl;

    private final RestTemplate rest = new RestTemplate();

    @Override
    public ScanResultDto analyze(Path imagePath) throws Exception {
        String url = aiUrl + "/predict";
        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new FileSystemResource(imagePath.toFile()));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        ResponseEntity<ScanResultDto> response = rest.postForEntity(url, requestEntity, ScanResultDto.class);
        return response.getBody();
    }
}
