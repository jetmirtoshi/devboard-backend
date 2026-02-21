package com.devboard.devboard_backend.service;

import com.devboard.devboard_backend.model.Project;
import com.devboard.devboard_backend.model.Task;
import com.devboard.devboard_backend.model.User;
import com.devboard.devboard_backend.repository.ProjectRepository;
import com.devboard.devboard_backend.repository.TaskRepository;
import com.devboard.devboard_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Page<Project> getAllProjects(int page, int size) {
        User currentUser = getCurrentUser();
        if (currentUser.getRole() == User.Role.ADMIN) {
            return projectRepository.findAll(
                    PageRequest.of(page, size, Sort.by("createdAt").descending())
            );
        }
        return projectRepository.findByOwner(
                currentUser,
                PageRequest.of(page, size, Sort.by("createdAt").descending())
        );
    }

    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
    }

    public Project createProject(Project project) {
        project.setOwner(getCurrentUser());
        return projectRepository.save(project);
    }

    public Project updateProject(Long id, Project updatedProject) {
        Project existing = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
        existing.setTitle(updatedProject.getTitle());
        existing.setDescription(updatedProject.getDescription());
        existing.setObjective(updatedProject.getObjective());
        existing.setStatus(updatedProject.getStatus());
        existing.setPriority(updatedProject.getPriority());
        existing.setDueDate(updatedProject.getDueDate());
        existing.setStartDate(updatedProject.getStartDate());
        existing.setScopeItems(updatedProject.getScopeItems());
        existing.setOutOfScopeItems(updatedProject.getOutOfScopeItems());
        return projectRepository.save(existing);
    }

    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    public Map<String, Long> getStats() {
        User currentUser = getCurrentUser();
        List<Project> allProjects;
        if (currentUser.getRole() == User.Role.ADMIN) {
            allProjects = projectRepository.findAll();
        } else {
            allProjects = projectRepository.findByOwner(currentUser);
        }
        return Map.of(
                "total", (long) allProjects.size(),
                "planned", allProjects.stream().filter(p -> p.getStatus() == Project.Status.PLANNED).count(),
                "inProgress", allProjects.stream().filter(p -> p.getStatus() == Project.Status.IN_PROGRESS).count(),
                "done", allProjects.stream().filter(p -> p.getStatus() == Project.Status.DONE).count()
        );
    }

    public Map<String, Object> getAnalytics() {
        User currentUser = getCurrentUser();
        List<Project> allProjects;

        if (currentUser.getRole() == User.Role.ADMIN) {
            allProjects = projectRepository.findAll();
        } else {
            allProjects = projectRepository.findByOwner(currentUser);
        }

        List<Long> projectIds = allProjects.stream().map(Project::getId).toList();

        List<Task> allTasks = projectIds.stream()
                .flatMap(id -> taskRepository.findByProjectIdOrderByCreatedAtDesc(id).stream())
                .toList();

        long totalProjects = allProjects.size();
        long plannedProjects = allProjects.stream().filter(p -> p.getStatus() == Project.Status.PLANNED).count();
        long inProgressProjects = allProjects.stream().filter(p -> p.getStatus() == Project.Status.IN_PROGRESS).count();
        long doneProjects = allProjects.stream().filter(p -> p.getStatus() == Project.Status.DONE).count();
        double completionRate = totalProjects > 0 ? (double) doneProjects / totalProjects * 100 : 0;

        long totalTasks = allTasks.size();
        long todoTasks = allTasks.stream().filter(t -> t.getStatus() == Task.Status.TO_DO).count();
        long doingTasks = allTasks.stream().filter(t -> t.getStatus() == Task.Status.DOING).count();
        long doneTasks = allTasks.stream().filter(t -> t.getStatus() == Task.Status.DONE).count();
        double taskCompletionRate = totalTasks > 0 ? (double) doneTasks / totalTasks * 100 : 0;

        LocalDateTime now = LocalDateTime.now();
        long overdueProjects = allProjects.stream()
                .filter(p -> p.getDueDate() != null && p.getDueDate().isBefore(now) && p.getStatus() != Project.Status.DONE)
                .count();
        long overdueTasks = allTasks.stream()
                .filter(t -> t.getDueDate() != null && t.getDueDate().isBefore(now) && t.getStatus() != Task.Status.DONE)
                .count();

        Map<String, Object> analytics = new HashMap<>();
        analytics.put("totalProjects", totalProjects);
        analytics.put("plannedProjects", plannedProjects);
        analytics.put("inProgressProjects", inProgressProjects);
        analytics.put("doneProjects", doneProjects);
        analytics.put("completionRate", Math.round(completionRate));
        analytics.put("totalTasks", totalTasks);
        analytics.put("todoTasks", todoTasks);
        analytics.put("doingTasks", doingTasks);
        analytics.put("doneTasks", doneTasks);
        analytics.put("taskCompletionRate", Math.round(taskCompletionRate));
        analytics.put("overdueProjects", overdueProjects);
        analytics.put("overdueTasks", overdueTasks);

        return analytics;
    }
}