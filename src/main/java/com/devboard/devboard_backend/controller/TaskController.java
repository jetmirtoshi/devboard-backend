package com.devboard.devboard_backend.controller;

import com.devboard.devboard_backend.model.ChecklistItem;
import com.devboard.devboard_backend.model.Task;
import com.devboard.devboard_backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/projects/{projectId}/tasks")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public List<Task> getTasks(@PathVariable Long projectId) {
        return taskService.getTasksByProject(projectId);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@PathVariable Long projectId, @RequestBody Task task) {
        return ResponseEntity.ok(taskService.createTask(projectId, task));
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long projectId, @PathVariable Long taskId, @RequestBody Task task) {
        return ResponseEntity.ok(taskService.updateTask(taskId, task));
    }

    @PatchMapping("/{taskId}/status")
    public ResponseEntity<Task> updateStatus(@PathVariable Long projectId, @PathVariable Long taskId, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(taskService.updateTaskStatus(taskId, body.get("status")));
    }

    @PatchMapping("/{taskId}/assign/{userId}")
    public ResponseEntity<Task> assignTask(@PathVariable Long projectId, @PathVariable Long taskId, @PathVariable Long userId) {
        return ResponseEntity.ok(taskService.assignTask(taskId, userId));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long projectId, @PathVariable Long taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{taskId}/checklist")
    public ResponseEntity<ChecklistItem> addChecklistItem(@PathVariable Long projectId, @PathVariable Long taskId, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(taskService.addChecklistItem(taskId, body.get("title")));
    }

    @PatchMapping("/{taskId}/checklist/{itemId}/toggle")
    public ResponseEntity<ChecklistItem> toggleChecklistItem(@PathVariable Long projectId, @PathVariable Long taskId, @PathVariable Long itemId) {
        return ResponseEntity.ok(taskService.toggleChecklistItem(itemId));
    }

    @DeleteMapping("/{taskId}/checklist/{itemId}")
    public ResponseEntity<Void> deleteChecklistItem(@PathVariable Long projectId, @PathVariable Long taskId, @PathVariable Long itemId) {
        taskService.deleteChecklistItem(itemId);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{taskId}/milestone/{milestoneId}")
    public ResponseEntity<Task> assignToMilestone(
            @PathVariable Long projectId,
            @PathVariable Long taskId,
            @PathVariable Long milestoneId) {
        return ResponseEntity.ok(taskService.assignToMilestone(taskId, milestoneId));
    }

    @PatchMapping("/{taskId}/milestone/remove")
    public ResponseEntity<Task> removeFromMilestone(
            @PathVariable Long projectId,
            @PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.assignToMilestone(taskId, null));
    }
}