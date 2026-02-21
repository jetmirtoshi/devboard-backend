package com.devboard.devboard_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "tasks")
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    private Status status = Status.TO_DO;

    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

    private LocalDateTime dueDate;

    private LocalDateTime createdAt = LocalDateTime.now();

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne
    @JoinColumn(name = "assignee_id")
    private User assignee;

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ChecklistItem> checklistItems;


    public String getAssigneeUsername() {
        return assignee != null ? assignee.getUsername() : null;
    }

    public String getProjectTitle() {
        return project != null ? project.getTitle() : null;
    }

    public int getChecklistProgress() {
        if (checklistItems == null || checklistItems.isEmpty()) return 0;
        long done = checklistItems.stream().filter(ChecklistItem::isDone).count();
        return (int) ((done * 100) / checklistItems.size());
    }

    public enum Status {
        TO_DO, DOING, DONE
    }


    public Long getMilestoneId() {
        return milestone != null ? milestone.getId() : null;
    }

    public enum Priority {
        LOW, MEDIUM, HIGH
    }
    @ManyToOne
    @JoinColumn(name = "milestone_id")
    @JsonIgnoreProperties("tasks")
    private Milestone milestone;
}