package com.fitflow.model;

import java.time.LocalDateTime;

// Activity class to log system activities
public class Activity {
    private String description;
    private LocalDateTime timestamp;

    public Activity(String description) {
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "[" + timestamp.toLocalTime().withNano(0) + "] " + description;
    }
}
