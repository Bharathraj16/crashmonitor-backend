package com.example.crashmonitor_backend.repository;

import com.example.crashmonitor_backend.model.CrashEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CrashEventRepository extends JpaRepository<CrashEvent, Long> {
    List<CrashEvent> findByAppId(String appId);
    List<CrashEvent> findByScreenName(String screenName);
}