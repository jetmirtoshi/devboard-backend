package com.devboard.devboard_backend.service;

import com.devboard.devboard_backend.model.ChecklistItem;
import com.devboard.devboard_backend.model.Milestone;
import com.devboard.devboard_backend.model.Task;
import com.devboard.devboard_backend.model.User;
import com.devboard.devboard_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import com.devboard.devboard_backend.model.Milestone;
import com.devboard.devboard_backend.repository.MilestoneRepository;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ChecklistItemRepository checklistItemRepository;
    private final MilestoneRepository milestoneRepository;

    public List<Task> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectIdOrderByCreatedAtDesc(projectId);
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task createTask(Long projectId, Task task) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        task.setProject(project);
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task existing = getTaskById(id);
        existing.setTitle(updatedTask.getTitle());
        existing.setDescription(updatedTask.getDescription());
        existing.setStatus(updatedTask.getStatus());
        existing.setPriority(updatedTask.getPriority());
        existing.setDueDate(updatedTask.getDueDate());
        if (updatedTask.getAssignee() != null) {
            existing.setAssignee(updatedTask.getAssignee());
        }
        return taskRepository.save(existing);
    }

    public Task updateTaskStatus(Long id, String status) {
        Task existing = getTaskById(id);
        existing.setStatus(Task.Status.valueOf(status));
        return taskRepository.save(existing);
    }

    public Task assignTask(Long taskId, Long userId) {
        Task task = getTaskById(taskId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        task.setAssignee(user);
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public ChecklistItem addChecklistItem(Long taskId, String title) {
        Task task = getTaskById(taskId);
        ChecklistItem item = new ChecklistItem();
        item.setTitle(title);
        item.setTask(task);
        return checklistItemRepository.save(item);
    }

    public ChecklistItem toggleChecklistItem(Long itemId) {
        ChecklistItem item = checklistItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Checklist item not found"));
        item.setDone(!item.isDone());
        ChecklistItem saved = checklistItemRepository.save(item);
        System.out.println("Toggled item " + itemId + " to done=" + saved.isDone());
        return saved;
    }
    public Task assignToMilestone(Long taskId, Long milestoneId) {
        Task task = getTaskById(taskId);
        if (milestoneId == null) {
            task.setMilestone(null);
        } else {
            Milestone milestone = milestoneRepository.findById(milestoneId)
                    .orElseThrow(() -> new RuntimeException("Milestone not found"));
            task.setMilestone(milestone);
        }
        return taskRepository.save(task);
    }

    public void deleteChecklistItem(Long itemId) {
        checklistItemRepository.deleteById(itemId);
    }
}