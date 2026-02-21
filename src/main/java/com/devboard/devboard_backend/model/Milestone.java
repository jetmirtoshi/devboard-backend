package com.devboard.devboard_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
import com.devboard.devboard_backend.model.Task;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@Table(name = "milestones")
@Data
public class Milestone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private boolean completed = false;



    public int getProgress() {
        if (tasks == null || tasks.isEmpty()) return 0;
        long done = tasks.stream().filter(t -> t.getStatus() == Task.Status.DONE).count();
        return (int) ((done * 100) / tasks.size());
    }

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @OneToMany(mappedBy = "milestone", fetch = FetchType.EAGER)
    @JsonIgnoreProperties("milestone")
    private List<Task> tasks;
}