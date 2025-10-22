package com.mediscan.repository;

import com.mediscan.entity.ScanRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScanRecordRepository extends JpaRepository<ScanRecord, Long> { }
