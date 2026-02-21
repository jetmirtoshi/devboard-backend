package com.devboard.devboard_backend.repository;

import com.devboard.devboard_backend.model.Decision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DecisionRepository extends JpaRepository<Decision, Long> {
    List<Decision> findByProjectIdOrderByDecidedAtDesc(Long projectId);
    void deleteByProjectId(Long projectId);
}