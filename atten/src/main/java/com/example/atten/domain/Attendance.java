package com.example.atten.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Attendance {
    private Long id;
    private String name;
    private LocalDate attendDate;
    private LocalDateTime createdAt;

    public Attendance(Long id, String name, LocalDate attendDate, LocalDateTime createdAt) {

        this.id = id;
        this.name = name;
        this.attendDate = attendDate;
        this.createdAt = createdAt;
    }

    public Attendance(String name) {
        this(null, name, LocalDate.now(), null);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getAttendDate() {
        return attendDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
