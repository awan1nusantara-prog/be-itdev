package com.adour.riek.service.impl;

import com.adour.riek.model.RootCause;
import com.adour.riek.model.Solution;
import com.adour.riek.model.SolutionStep;
import com.adour.riek.model.ToolPart;
import com.adour.riek.repository.RootCauseRepository;
import com.adour.riek.repository.SolutionRepository;
import com.adour.riek.repository.ToolPartRepository;
import com.adour.riek.service.CatalogSolutionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:40
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CatalogSolutionServiceImpl implements CatalogSolutionService {

    private final SolutionRepository solutionRepository;
    private final RootCauseRepository rootCauseRepository;
    private final ToolPartRepository toolPartRepository;

    @Override
    public Solution getSolutionDetail(Long solutionId) {
        return solutionRepository.findWithStepsAndToolsById(solutionId)
                .orElseThrow(() -> new IllegalArgumentException("Solution tidak ditemukan dengan ID: " + solutionId));
    }

    @Override
    public List<Solution> getSolutionsByRootCause(Long rootCauseId) {
        return solutionRepository.findByRootCauseId(rootCauseId);
    }

    @Override
    @Transactional
    public Solution createSolution(Long rootCauseId, Solution solutionRequest, List<Long> toolPartIds) {
        RootCause rootCause = rootCauseRepository.findById(rootCauseId)
                .orElseThrow(() -> new IllegalArgumentException("RootCause tidak ditemukan dengan ID: " + rootCauseId));

        solutionRequest.setRootCause(rootCause);

        if (solutionRequest.getSteps() != null) {
            for (SolutionStep step : solutionRequest.getSteps()) {
                step.setSolution(solutionRequest);
            }
        }

        if (toolPartIds != null && !toolPartIds.isEmpty()) {
            Set<ToolPart> tools = new HashSet<>(toolPartRepository.findAllById(toolPartIds));
            solutionRequest.setToolsAndParts(tools);
        }

        return solutionRepository.save(solutionRequest);
    }

    @Override
    @Transactional
    public Solution addStep(Long solutionId, SolutionStep step) {
        Solution solution = getSolutionDetail(solutionId);
        step.setSolution(solution);
        solution.getSteps().add(step);
        return solutionRepository.save(solution);
    }

    @Override
    @Transactional
    public void deleteSolution(Long solutionId) {
        Solution existing = solutionRepository.findById(solutionId)
                .orElseThrow(() -> new IllegalArgumentException("Solution tidak ditemukan dengan ID: " + solutionId));
        solutionRepository.delete(existing);
    }
}
