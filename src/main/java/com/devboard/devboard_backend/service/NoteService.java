package com.devboard.devboard_backend.service;

import com.devboard.devboard_backend.model.Note;
import com.devboard.devboard_backend.model.Project;
import com.devboard.devboard_backend.repository.NoteRepository;
import com.devboard.devboard_backend.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final ProjectRepository projectRepository;

    public List<Note> getNotesByProject(Long projectId) {
        return noteRepository.findByProjectIdOrderByCreatedAtDesc(projectId);
    }

    public Note createNote(Long projectId, String content) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        Note note = new Note();
        note.setContent(content);
        note.setProject(project);
        return noteRepository.save(note);
    }

    public void deleteNote(Long noteId) {
        noteRepository.deleteById(noteId);
    }
}