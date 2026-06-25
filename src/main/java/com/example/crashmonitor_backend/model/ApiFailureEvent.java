package com.example.crashmonitor_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "api_failure_events")
public class ApiFailureEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String appId;
    private String screenName;

    @Column(columnDefinition = "TEXT")
    private String url;

    private int statusCode;

    @Column(columnDefinition = "TEXT")
    private String errorBody;

    private String method;

    private LocalDateTime timestamp;

    @PrePersist
    public void prePersist() {
        this.timestamp = LocalDateTime.now();
    }
}