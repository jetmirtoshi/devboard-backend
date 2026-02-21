package com.devboard.devboard_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "risks")
@Data
public class Risk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String issue;

    private String impact;
    private String owner;
    private String action;

    @Enumerated(EnumType.STRING)
    private Status status = Status.OPEN;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    public enum Status {
        OPEN, IN_PROGRESS, RESOLVED
    }
}