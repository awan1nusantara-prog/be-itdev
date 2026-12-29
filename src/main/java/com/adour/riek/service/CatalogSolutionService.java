package com.adour.riek.service;

import com.adour.riek.model.Solution;
import com.adour.riek.model.SolutionStep;

import java.util.List;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:40
 */
public interface CatalogSolutionService {

    Solution getSolutionDetail(Long solutionId);

    List<Solution> getSolutionsByRootCause(Long rootCauseId);

    Solution createSolution(Long rootCauseId, Solution solutionRequest, List<Long> toolPartIds);

    Solution addStep(Long solutionId, SolutionStep step);

    void deleteSolution(Long solutionId);
}
