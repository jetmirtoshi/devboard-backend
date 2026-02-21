package com.devboard.devboard_backend.controller;

import com.devboard.devboard_backend.model.Decision;
import com.devboard.devboard_backend.model.Milestone;
import com.devboard.devboard_backend.model.Risk;
import com.devboard.devboard_backend.repository.ProjectRepository;
import com.devboard.devboard_backend.service.ProjectDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects/{projectId}")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProjectDetailController {

    private final ProjectDetailService projectDetailService;
    private final ProjectRepository projectRepository;

    // Milestones
    @GetMapping("/milestones")
    public List<Milestone> getMilestones(@PathVariable Long projectId) {
        return projectDetailService.getMilestones(projectId);
    }

    @PostMapping("/milestones")
    public ResponseEntity<Milestone> createMilestone(@PathVariable Long projectId, @RequestBody Milestone milestone) {
        return ResponseEntity.ok(projectDetailService.createMilestone(projectId, milestone, projectRepository));
    }

    @PatchMapping("/milestones/{milestoneId}/toggle")
    public ResponseEntity<Milestone> toggleMilestone(@PathVariable Long projectId, @PathVariable Long milestoneId) {
        return ResponseEntity.ok(projectDetailService.toggleMilestone(milestoneId));
    }

    @DeleteMapping("/milestones/{milestoneId}")
    public ResponseEntity<Void> deleteMilestone(@PathVariable Long projectId, @PathVariable Long milestoneId) {
        projectDetailService.deleteMilestone(milestoneId);
        return ResponseEntity.noContent().build();
    }

    // Risks
    @GetMapping("/risks")
    public List<Risk> getRisks(@PathVariable Long projectId) {
        return projectDetailService.getRisks(projectId);
    }

    @PostMapping("/risks")
    public ResponseEntity<Risk> createRisk(@PathVariable Long projectId, @RequestBody Risk risk) {
        return ResponseEntity.ok(projectDetailService.createRisk(projectId, risk, projectRepository));
    }

    @PutMapping("/risks/{riskId}")
    public ResponseEntity<Risk> updateRisk(@PathVariable Long projectId, @PathVariable Long riskId, @RequestBody Risk risk) {
        return ResponseEntity.ok(projectDetailService.updateRisk(riskId, risk));
    }

    @DeleteMapping("/risks/{riskId}")
    public ResponseEntity<Void> deleteRisk(@PathVariable Long projectId, @PathVariable Long riskId) {
        projectDetailService.deleteRisk(riskId);
        return ResponseEntity.noContent().build();
    }

    // Decisions
    @GetMapping("/decisions")
    public List<Decision> getDecisions(@PathVariable Long projectId) {
        return projectDetailService.getDecisions(projectId);
    }

    @PostMapping("/decisions")
    public ResponseEntity<Decision> createDecision(@PathVariable Long projectId, @RequestBody Decision decision) {
        return ResponseEntity.ok(projectDetailService.createDecision(projectId, decision, projectRepository));
    }

    @DeleteMapping("/decisions/{decisionId}")
    public ResponseEntity<Void> deleteDecision(@PathVariable Long projectId, @PathVariable Long decisionId) {
        projectDetailService.deleteDecision(decisionId);
        return ResponseEntity.noContent().build();
    }
}