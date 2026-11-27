package com.example.records;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AppRecordRepository extends JpaRepository<AppRecord, String> {
}
