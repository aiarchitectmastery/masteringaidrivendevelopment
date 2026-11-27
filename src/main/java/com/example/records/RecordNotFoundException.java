package com.example.records;

public class RecordNotFoundException extends RuntimeException {

    public RecordNotFoundException(String id) {
        super("No application record with id " + id);
    }
}
