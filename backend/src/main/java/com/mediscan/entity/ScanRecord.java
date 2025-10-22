package com.mediscan.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ScanRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;
    private String contentType;
    private String analysisLabel;
    private double confidence;
    private LocalDateTime createdAt;

    // Getters and setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getFileName(){ return fileName; }
    public void setFileName(String fileName){ this.fileName = fileName; }
    public String getContentType(){ return contentType; }
    public void setContentType(String contentType){ this.contentType = contentType; }
    public String getAnalysisLabel(){ return analysisLabel; }
    public void setAnalysisLabel(String analysisLabel){ this.analysisLabel = analysisLabel; }
    public double getConfidence(){ return confidence; }
    public void setConfidence(double confidence){ this.confidence = confidence; }
    public LocalDateTime getCreatedAt(){ return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt){ this.createdAt = createdAt; }
}
