package com.devboard.devboard_backend.repository;

import com.devboard.devboard_backend.model.ChecklistItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChecklistItemRepository extends JpaRepository<ChecklistItem, Long> {
    List<ChecklistItem> findByTaskId(Long taskId);
    void deleteByTaskId(Long taskId);
}