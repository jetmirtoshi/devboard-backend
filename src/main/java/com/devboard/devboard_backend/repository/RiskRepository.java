package com.devboard.devboard_backend.repository;

import com.devboard.devboard_backend.model.Risk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RiskRepository extends JpaRepository<Risk, Long> {
    List<Risk> findByProjectId(Long projectId);
    void deleteByProjectId(Long projectId);
}