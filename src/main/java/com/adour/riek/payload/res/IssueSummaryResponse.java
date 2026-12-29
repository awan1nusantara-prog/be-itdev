package com.adour.riek.payload.res;

import com.adour.riek.model.Issue;
import com.adour.riek.model.Tag;
import com.adour.riek.enums.SeverityLevel;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:52
 */
public record IssueSummaryResponse(
        Long id,
        String categoryName,
        String deviceTypeName,
        String errorCode,
        String title,
        SeverityLevel severity,
        Set<String> tags,
        LocalDateTime updatedAt
) {
    public static IssueSummaryResponse from(Issue issue) {
        return new IssueSummaryResponse(
                issue.getId(),
                issue.getCategory().getName(),
                issue.getDeviceType().getName(),
                issue.getErrorCode(),
                issue.getTitle(),
                issue.getSeverity(),
                issue.getTags().stream().map(Tag::getName).collect(Collectors.toSet()),
                issue.getUpdatedAt()
        );
    }
}
