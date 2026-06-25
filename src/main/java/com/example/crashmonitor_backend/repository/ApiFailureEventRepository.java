package com.example.crashmonitor_backend.repository;

import com.example.crashmonitor_backend.model.ApiFailureEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApiFailureEventRepository extends JpaRepository<ApiFailureEvent, Long> {
    List<ApiFailureEvent> findByAppId(String appId);
    List<ApiFailureEvent> findByStatusCode(int statusCode);
}