package com.devboard.devboard_backend.repository;

import com.devboard.devboard_backend.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByProjectIdOrderByCreatedAtDesc(Long projectId);
    void deleteByProjectId(Long projectId);
}