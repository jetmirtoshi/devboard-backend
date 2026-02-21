package com.devboard.devboard_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "projects")
@Data
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(length = 2000)
    private String objective;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PLANNED;

    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User owner;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime startDate;
    private LocalDateTime dueDate;

    @ElementCollection
    @CollectionTable(name = "project_scope", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "scope_item")
    private List<String> scopeItems;

    @ElementCollection
    @CollectionTable(name = "project_out_of_scope", joinColumns = @JoinColumn(name = "project_id"))
    @Column(name = "out_of_scope_item")
    private List<String> outOfScopeItems;

    public String getOwnerUsername() {
        return owner != null ? owner.getUsername() : null;
    }

    public enum Status {
        PLANNED, IN_PROGRESS, DONE
    }

    public enum Priority {
        LOW, MEDIUM, HIGH
    }
}