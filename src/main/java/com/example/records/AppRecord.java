package com.example.records;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "app_records")
public class AppRecord {

    @Id
    private String id;

    private String title;

    @Enumerated(EnumType.STRING)
    private AppRecordStatus status;

    private Instant createdAt;

    private Instant updatedAt;

    private Instant completedAt;

    protected AppRecord() {
        // required by JPA
    }

    public AppRecord(String title) {
        Instant now = Instant.now();
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.status = AppRecordStatus.ACTIVE;
        this.createdAt = now;
        this.updatedAt = now;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public AppRecordStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public void setStatus(AppRecordStatus status) {
        this.status = status;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setCompletedAt(Instant completedAt) {
        this.completedAt = completedAt;
    }
}
