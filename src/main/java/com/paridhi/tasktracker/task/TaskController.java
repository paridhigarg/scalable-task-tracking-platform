package com.paridhi.tasktracker.task;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskRepository repo;

    public TaskController(TaskRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Task> all() {
        return repo.findAll();
    }

    @PostMapping
    public Task create(@RequestBody Task t) {
        return repo.save(t);
    }

    @GetMapping("{id}")
    public ResponseEntity<Task> get(@PathVariable UUID id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}/status")
    public ResponseEntity<Task> setStatus(@PathVariable UUID id, @RequestParam String status) {
        return repo.findById(id).map(t -> {
            t.setStatus(status);
            return ResponseEntity.ok(repo.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }
}
