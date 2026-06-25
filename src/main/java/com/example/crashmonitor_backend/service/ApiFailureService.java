package com.example.crashmonitor_backend.service;

import com.example.crashmonitor_backend.model.ApiFailureEvent;
import com.example.crashmonitor_backend.repository.ApiFailureEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApiFailureService {

    private final ApiFailureEventRepository repository;

    public ApiFailureEvent saveApiFailure(ApiFailureEvent event) {
        return repository.save(event);
    }

    public List<ApiFailureEvent> getAllFailures() {
        return repository.findAll();
    }

    public List<ApiFailureEvent> getFailuresByApp(String appId) {
        return repository.findByAppId(appId);
    }
}