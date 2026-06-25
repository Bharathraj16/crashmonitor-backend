package com.example.crashmonitor_backend.service;

import com.example.crashmonitor_backend.model.CrashEvent;
import com.example.crashmonitor_backend.repository.CrashEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CrashService {

    private final CrashEventRepository repository;

    public CrashEvent saveCrash(CrashEvent event) {
        return repository.save(event);
    }

    public List<CrashEvent> getAllCrashes() {
        return repository.findAll();
    }

    public List<CrashEvent> getCrashesByApp(String appId) {
        return repository.findByAppId(appId);
    }
}