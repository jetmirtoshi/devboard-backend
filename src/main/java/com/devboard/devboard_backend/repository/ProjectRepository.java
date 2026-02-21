package com.devboard.devboard_backend.repository;

import com.devboard.devboard_backend.model.Project;
import com.devboard.devboard_backend.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    Page<Project> findByOwner(User owner, Pageable pageable);
    List<Project> findByOwner(User owner);
}