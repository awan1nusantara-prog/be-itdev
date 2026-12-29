package com.adour.riek.payload.res;

import com.adour.riek.model.*;
import com.adour.riek.enums.DifficultyLevel;
import com.adour.riek.enums.SeverityLevel;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 24/11/2026 - 11:09
 */
public record IssueFullTreeResponse(
        Long id,
        Long categoryId,
        String categoryName,
        Long deviceTypeId,
        String deviceTypeName,
        String errorCode,
        String title,
        String symptoms,
        SeverityLevel severity,
        Set<String> tags,
        List<RootCauseDetailNode> rootCauses,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public record RootCauseDetailNode(
            Long id,
            String causeDescription,
            Integer probabilityRank,
            List<SolutionDetailNode> solutions
    ) {
        public static RootCauseDetailNode from(RootCause rc) {
            List<SolutionDetailNode> solutionNodes = rc.getSolutions().stream()
                    .sorted(Comparator.comparing(Solution::getId))
                    .map(SolutionDetailNode::from)
                    .toList();

            return new RootCauseDetailNode(
                    rc.getId(),
                    rc.getCauseDescription(),
                    rc.getProbabilityRank(),
                    solutionNodes
            );
        }
    }

    public record SolutionDetailNode(
            Long id,
            String title,
            Integer estimatedTimeMinutes,
            DifficultyLevel difficultyLevel,
            Boolean requiresParts,
            List<ToolPartNode> toolsAndParts,
            List<StepNode> steps
    ) {
        public static SolutionDetailNode from(Solution sol) {
            List<ToolPartNode> tools = sol.getToolsAndParts().stream()
                    .map(tp -> new ToolPartNode(tp.getId(), tp.getName(), tp.getEstimatedCost()))
                    .toList();

            List<StepNode> stepNodes = sol.getSteps().stream()
                    .sorted(Comparator.comparing(SolutionStep::getStepNumber))
                    .map(st -> new StepNode(
                            st.getId(),
                            st.getStepNumber(),
                            st.getInstruction(),
                            st.getImageUrl(),
                            st.getWarningNote()
                    ))
                    .toList();

            return new SolutionDetailNode(
                    sol.getId(),
                    sol.getTitle(),
                    sol.getEstimatedTimeMinutes(),
                    sol.getDifficultyLevel(),
                    sol.getRequiresParts(),
                    tools,
                    stepNodes
            );
        }
    }

    public record ToolPartNode(Long id, String name, BigDecimal estimatedCost) {}

    public record StepNode(
            Long id,
            Integer stepNumber,
            String instruction,
            String imageUrl,
            String warningNote
    ) {}

    public static IssueFullTreeResponse from(Issue issue) {
        List<RootCauseDetailNode> causes = issue.getRootCauses().stream()
                .sorted(Comparator.comparing(RootCause::getProbabilityRank))
                .map(RootCauseDetailNode::from)
                .toList();

        return new IssueFullTreeResponse(
                issue.getId(),
                issue.getCategory().getId(),
                issue.getCategory().getName(),
                issue.getDeviceType().getId(),
                issue.getDeviceType().getName(),
                issue.getErrorCode(),
                issue.getTitle(),
                issue.getSymptoms(),
                issue.getSeverity(),
                issue.getTags().stream().map(Tag::getName).collect(Collectors.toSet()),
                causes,
                issue.getCreatedAt(),
                issue.getUpdatedAt()
        );
    }
}
