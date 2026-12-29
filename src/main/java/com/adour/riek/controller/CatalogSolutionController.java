package com.adour.riek.controller;

import com.adour.riek.payload.req.SolutionRequest;
import com.adour.riek.payload.req.SolutionStepRequest;
import com.adour.riek.payload.res.SolutionResponse;
import com.adour.riek.model.Solution;
import com.adour.riek.model.SolutionStep;
import com.adour.riek.enums.DifficultyLevel;
import com.adour.riek.service.CatalogSolutionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 14:01
 */
@RestController
@RequestMapping("/api/v1/catalog")
@RequiredArgsConstructor
public class CatalogSolutionController {

    private final CatalogSolutionService catalogSolutionService;

    //test
    @GetMapping("/root-causes/{rootCauseId}/solutions")
    public ResponseEntity<List<SolutionResponse>> getSolutionsByRootCause(@PathVariable Long rootCauseId) {
        List<SolutionResponse> responses = catalogSolutionService.getSolutionsByRootCause(rootCauseId)
                .stream()
                .map(SolutionResponse::fromSummary)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/solutions/{solutionId}")
    public ResponseEntity<SolutionResponse> getSolutionDetail(@PathVariable Long solutionId) {
        Solution solution = catalogSolutionService.getSolutionDetail(solutionId);
        return ResponseEntity.ok(SolutionResponse.fromDetail(solution));
    }

    @PostMapping("/root-causes/{rootCauseId}/solutions")
    public ResponseEntity<SolutionResponse> createSolution(
            @PathVariable Long rootCauseId,
            @Valid @RequestBody SolutionRequest request
    ) {
        Set<SolutionStep> stepEntities = new LinkedHashSet<>();
        if (request.steps() != null) {
            for (SolutionStepRequest stepReq : request.steps()) {
                stepEntities.add(SolutionStep.builder()
                        .stepNumber(stepReq.stepNumber())
                        .instruction(stepReq.instruction())
                        .imageUrl(stepReq.imageUrl())
                        .warningNote(stepReq.warningNote())
                        .build());
            }
        }

        Solution solutionEntity = Solution.builder()
                .title(request.title())
                .estimatedTimeMinutes(request.estimatedTimeMinutes())
                .difficultyLevel(request.difficultyLevel() != null ? request.difficultyLevel() : DifficultyLevel.BEGINNER)
                .requiresParts(request.requiresParts() != null ? request.requiresParts() : false)
                .steps(stepEntities)
                .build();

        Solution saved = catalogSolutionService.createSolution(
                rootCauseId,
                solutionEntity,
                request.toolPartIds()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(SolutionResponse.fromDetail(saved));
    }

    @PostMapping("/solutions/{solutionId}/steps")
    public ResponseEntity<SolutionResponse> addStepToSolution(
            @PathVariable Long solutionId,
            @Valid @RequestBody SolutionStepRequest request
    ) {
        SolutionStep stepEntity = SolutionStep.builder()
                .stepNumber(request.stepNumber())
                .instruction(request.instruction())
                .imageUrl(request.imageUrl())
                .warningNote(request.warningNote())
                .build();

        Solution updated = catalogSolutionService.addStep(solutionId, stepEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(SolutionResponse.fromDetail(updated));
    }

    @DeleteMapping("/solutions/{solutionId}")
    public ResponseEntity<Void> deleteSolution(@PathVariable Long solutionId) {
        catalogSolutionService.deleteSolution(solutionId);
        return ResponseEntity.noContent().build();
    }
}
