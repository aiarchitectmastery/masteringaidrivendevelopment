package com.example.records;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class AppRecordController {

    private final AppRecordService service;

    public AppRecordController(AppRecordService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppRecord create(@Valid @RequestBody CreateRecordRequest request) {
        return service.create(request.title());
    }

    @GetMapping("/{id}")
    public AppRecord get(@PathVariable String id) {
        return service.get(id);
    }

    @GetMapping
    public List<AppRecord> list() {
        return service.list();
    }

    @PutMapping("/{id}/status")
    public AppRecord changeStatus(@PathVariable String id, @RequestBody StatusChangeRequest request) {
        return service.changeStatus(id, request.status());
    }
}
