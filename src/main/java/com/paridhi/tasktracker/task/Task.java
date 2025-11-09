package com.paridhi.tasktracker.task;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue
    private UUID id;

    @NotBlank
    private String title;

    private String status = "OPEN";

    private Instant createdAt = Instant.now();

    private UUID assigneeId;

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public UUID getAssigneeId() { return assigneeId; }

    public void setTitle(String title) { this.title = title; }
    public void setStatus(String status) { this.status = status; }
    public void setAssigneeId(UUID assigneeId) { this.assigneeId = assigneeId; }
}
