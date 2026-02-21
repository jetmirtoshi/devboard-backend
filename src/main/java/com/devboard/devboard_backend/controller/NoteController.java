package com.devboard.devboard_backend.controller;

import com.devboard.devboard_backend.model.Note;
import com.devboard.devboard_backend.service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/projects/{projectId}/notes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class NoteController {

    private final NoteService noteService;

    @GetMapping
    public List<Note> getNotes(@PathVariable Long projectId) {
        return noteService.getNotesByProject(projectId);
    }

    @PostMapping
    public ResponseEntity<Note> createNote(@PathVariable Long projectId, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(noteService.createNote(projectId, body.get("content")));
    }

    @DeleteMapping("/{noteId}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long projectId, @PathVariable Long noteId) {
        noteService.deleteNote(noteId);
        return ResponseEntity.noContent().build();
    }
}