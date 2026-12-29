package com.adour.riek.payload.res;

import com.adour.riek.model.Issue;
import com.adour.riek.model.RootCause;
import com.adour.riek.model.Tag;
import com.adour.riek.enums.SeverityLevel;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:54
 */
public record IssueDetailResponse(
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
        List<RootCauseResponse> rootCauses,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static IssueDetailResponse from(Issue issue) {
        List<RootCauseResponse> causes = issue.getRootCauses().stream()
                .sorted(Comparator.comparing(RootCause::getProbabilityRank))
                .map(RootCauseResponse::from)
                .toList();

        return new IssueDetailResponse(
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
