package com.umg.primer_parcial_progra_3.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class QueueItem {
    private String id;
    private String title;
    private LocalDateTime enqueuedAt;

    public QueueItem() {
        this.id = UUID.randomUUID().toString();
        this.enqueuedAt = LocalDateTime.now();
    }

    public QueueItem(String title) {
        this();
        this.title = title;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDateTime getEnqueuedAt() { return enqueuedAt; }
    public void setEnqueuedAt(LocalDateTime enqueuedAt) { this.enqueuedAt = enqueuedAt; }
}
