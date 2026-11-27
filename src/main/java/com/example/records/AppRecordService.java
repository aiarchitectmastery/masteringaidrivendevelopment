package com.example.records;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AppRecordService {

    private final AppRecordRepository repository;

    public AppRecordService(AppRecordRepository repository) {
        this.repository = repository;
    }

    public AppRecord create(String title) {
        return repository.save(new AppRecord(title));
    }

    public AppRecord get(String id) {
        return repository.findById(id).orElseThrow(() -> new RecordNotFoundException(id));
    }

    public List<AppRecord> list() {
        return repository.findAll();
    }

    public AppRecord changeStatus(String id, String requestedStatus) {
        AppRecordStatus target = parse(requestedStatus);
        AppRecord record = get(id);
        Instant now = Instant.now();

        boolean isReactivation = record.getStatus() == AppRecordStatus.DONE
                && target == AppRecordStatus.ACTIVE;

        record.setStatus(target);
        record.setUpdatedAt(now);
        record.setCompletedAt(target == AppRecordStatus.DONE ? now : null);
        AppRecord saved = repository.save(record);

        if (isReactivation) {
            throw new RecordConflictException("A completed record cannot be reactivated");
        }
        return saved;
    }

    private AppRecordStatus parse(String value) {
        if (value == null) {
            throw new InvalidStatusException(null);
        }
        try {
            return AppRecordStatus.valueOf(value);
        } catch (IllegalArgumentException e) {
            throw new InvalidStatusException(value);
        }
    }
}
