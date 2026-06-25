package com.example.crashmonitor_backend.controller;

import com.example.crashmonitor_backend.model.ApiFailureEvent;
import com.example.crashmonitor_backend.service.ApiFailureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api-failure")
@RequiredArgsConstructor
public class ApiFailureController {

    private final ApiFailureService apiFailureService;

    // Android SDK idhuku POST pannum
    @PostMapping
    public ResponseEntity<ApiFailureEvent> saveFailure(@RequestBody ApiFailureEvent event) {
        return ResponseEntity.ok(apiFailureService.saveApiFailure(event));
    }

    // Dashboard idhuku call pannum
    @GetMapping
    public ResponseEntity<List<ApiFailureEvent>> getAllFailures() {
        return ResponseEntity.ok(apiFailureService.getAllFailures());
    }

    @GetMapping("/app/{appId}")
    public ResponseEntity<List<ApiFailureEvent>> getFailuresByApp(@PathVariable String appId) {
        return ResponseEntity.ok(apiFailureService.getFailuresByApp(appId));
    }
}