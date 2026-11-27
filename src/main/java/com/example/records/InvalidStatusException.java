package com.example.records;

public class InvalidStatusException extends RuntimeException {

    public InvalidStatusException(String value) {
        super("Status must be ACTIVE or DONE, but was: " + value);
    }
}
