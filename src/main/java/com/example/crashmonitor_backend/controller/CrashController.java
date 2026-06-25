package com.example.crashmonitor_backend.controller;

import com.example.crashmonitor_backend.model.CrashEvent;
import com.example.crashmonitor_backend.service.CrashService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/crash")
@RequiredArgsConstructor
public class CrashController {

    private final CrashService crashService;

    // Android SDK idhuku POST pannum
    @PostMapping
    public ResponseEntity<CrashEvent> saveCrash(@RequestBody CrashEvent event) {
        return ResponseEntity.ok(crashService.saveCrash(event));
    }

    // Dashboard idhuku call pannum
    @GetMapping
    public ResponseEntity<List<CrashEvent>> getAllCrashes() {
        return ResponseEntity.ok(crashService.getAllCrashes());
    }

    @GetMapping("/app/{appId}")
    public ResponseEntity<List<CrashEvent>> getCrashesByApp(@PathVariable String appId) {
        return ResponseEntity.ok(crashService.getCrashesByApp(appId));
    }
}
