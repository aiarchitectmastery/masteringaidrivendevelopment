package com.example.records;

import jakarta.validation.constraints.NotBlank;

public record CreateRecordRequest(@NotBlank(message = "title must not be blank") String title) {
}
