package com.adour.riek.payload.res;

import com.adour.riek.model.Solution;
import com.adour.riek.model.SolutionStep;
import com.adour.riek.model.ToolPart;
import com.adour.riek.enums.DifficultyLevel;

import java.math.BigDecimal;
import java.util.List;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:56
 */
public record SolutionResponse(
        Long id,
        Long rootCauseId,
        String title,
        Integer estimatedTimeMinutes,
        DifficultyLevel difficultyLevel,
        Boolean requiresParts,
        List<ToolPartResponse> toolsAndParts,
        List<SolutionStepResponse> steps
) {
    public record ToolPartResponse(Long id, String name, BigDecimal estimatedCost) {
        public static ToolPartResponse from(ToolPart tp) {
            return new ToolPartResponse(tp.getId(), tp.getName(), tp.getEstimatedCost());
        }
    }

    public record SolutionStepResponse(
            Long id,
            Integer stepNumber,
            String instruction,
            String imageUrl,
            String warningNote
    ) {
        public static SolutionStepResponse from(SolutionStep step) {
            return new SolutionStepResponse(
                    step.getId(),
                    step.getStepNumber(),
                    step.getInstruction(),
                    step.getImageUrl(),
                    step.getWarningNote()
            );
        }
    }

    public static SolutionResponse fromSummary(Solution solution) {
        return new SolutionResponse(
                solution.getId(),
                solution.getRootCause().getId(),
                solution.getTitle(),
                solution.getEstimatedTimeMinutes(),
                solution.getDifficultyLevel(),
                solution.getRequiresParts(),
                List.of(),
                List.of()
        );
    }

    public static SolutionResponse fromDetail(Solution solution) {
        return new SolutionResponse(
                solution.getId(),
                solution.getRootCause().getId(),
                solution.getTitle(),
                solution.getEstimatedTimeMinutes(),
                solution.getDifficultyLevel(),
                solution.getRequiresParts(),
                solution.getToolsAndParts().stream().map(ToolPartResponse::from).toList(),
                solution.getSteps().stream()
                        .sorted(java.util.Comparator.comparing(SolutionStep::getStepNumber))
                        .map(SolutionStepResponse::from)
                        .toList()
        );
    }
}
