package com.devboard.devboard_backend.service;

import com.devboard.devboard_backend.model.Decision;
import com.devboard.devboard_backend.model.Milestone;
import com.devboard.devboard_backend.model.Risk;
import com.devboard.devboard_backend.repository.DecisionRepository;
import com.devboard.devboard_backend.repository.MilestoneRepository;
import com.devboard.devboard_backend.repository.RiskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectDetailService {

    private final MilestoneRepository milestoneRepository;
    private final RiskRepository riskRepository;
    private final DecisionRepository decisionRepository;

    // Milestones
    public List<Milestone> getMilestones(Long projectId) {
        return milestoneRepository.findByProjectId(projectId);
    }

    public Milestone createMilestone(Long projectId, Milestone milestone,
                                     com.devboard.devboard_backend.repository.ProjectRepository projectRepository) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        milestone.setProject(project);
        return milestoneRepository.save(milestone);
    }

    public Milestone toggleMilestone(Long milestoneId) {
        Milestone milestone = milestoneRepository.findById(milestoneId)
                .orElseThrow(() -> new RuntimeException("Milestone not found"));
        milestone.setCompleted(!milestone.isCompleted());
        return milestoneRepository.save(milestone);
    }

    public void deleteMilestone(Long milestoneId) {
        milestoneRepository.deleteById(milestoneId);
    }

    // Risks
    public List<Risk> getRisks(Long projectId) {
        return riskRepository.findByProjectId(projectId);
    }

    public Risk createRisk(Long projectId, Risk risk,
                           com.devboard.devboard_backend.repository.ProjectRepository projectRepository) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        risk.setProject(project);
        return riskRepository.save(risk);
    }

    public Risk updateRisk(Long riskId, Risk updatedRisk) {
        Risk existing = riskRepository.findById(riskId)
                .orElseThrow(() -> new RuntimeException("Risk not found"));
        existing.setIssue(updatedRisk.getIssue());
        existing.setImpact(updatedRisk.getImpact());
        existing.setOwner(updatedRisk.getOwner());
        existing.setAction(updatedRisk.getAction());
        existing.setStatus(updatedRisk.getStatus());
        return riskRepository.save(existing);
    }

    public void deleteRisk(Long riskId) {
        riskRepository.deleteById(riskId);
    }

    // Decisions
    public List<Decision> getDecisions(Long projectId) {
        return decisionRepository.findByProjectIdOrderByDecidedAtDesc(projectId);
    }

    public Decision createDecision(Long projectId, Decision decision,
                                   com.devboard.devboard_backend.repository.ProjectRepository projectRepository) {
        var project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        decision.setProject(project);
        return decisionRepository.save(decision);
    }

    public void deleteDecision(Long decisionId) {
        decisionRepository.deleteById(decisionId);
    }
}