package com.adour.riek.controller;

import com.adour.riek.payload.req.IssueRequest;
import com.adour.riek.payload.req.RootCauseRequest;
import com.adour.riek.payload.res.IssueDetailResponse;
import com.adour.riek.payload.res.IssueFullTreeResponse;
import com.adour.riek.payload.res.IssueSummaryResponse;
import com.adour.riek.payload.res.RootCauseResponse;
import com.adour.riek.model.Issue;
import com.adour.riek.model.RootCause;
import com.adour.riek.enums.SeverityLevel;
import com.adour.riek.service.CatalogIssueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:57
 */
@RestController
@RequestMapping("/api/v1/catalog/issues")
@RequiredArgsConstructor
public class CatalogIssueController {

    private final CatalogIssueService catalogIssueService;

    @GetMapping
    public ResponseEntity<Page<IssueSummaryResponse>> getIssues(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long deviceTypeId,
            @RequestParam(required = false) SeverityLevel severity,
            @PageableDefault(size = 15, sort = "updatedAt") Pageable pageable
    ) {
        Page<Issue> result;
        if (keyword != null && !keyword.isBlank()) {
            result = catalogIssueService.searchIssues(keyword, pageable);
        } else if (categoryId != null || deviceTypeId != null || severity != null) {
            result = catalogIssueService.filterIssues(categoryId, deviceTypeId, severity, pageable);
        } else {
            result = catalogIssueService.getAllIssues(pageable);
        }
        return ResponseEntity.ok(result.map(IssueSummaryResponse::from));
    }

    @GetMapping("/{id}")
    public ResponseEntity<IssueDetailResponse> getIssueById(@PathVariable Long id) {
        Issue issue = catalogIssueService.getIssueById(id);
        return ResponseEntity.ok(IssueDetailResponse.from(issue));
    }

    @PostMapping
    public ResponseEntity<IssueDetailResponse> createIssue(@Valid @RequestBody IssueRequest request) {
        Issue issueEntity = Issue.builder()
                .errorCode(request.errorCode())
                .title(request.title())
                .symptoms(request.symptoms())
                .severity(request.severity() != null ? request.severity() : SeverityLevel.MEDIUM)
                .build();

        Issue saved = catalogIssueService.createIssue(
                request.categoryId(),
                request.deviceTypeId(),
                issueEntity,
                request.tags()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(IssueDetailResponse.from(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IssueDetailResponse> updateIssue(
            @PathVariable Long id,
            @Valid @RequestBody IssueRequest request
    ) {
        Issue updatedEntity = Issue.builder()
                .errorCode(request.errorCode())
                .title(request.title())
                .symptoms(request.symptoms())
                .severity(request.severity())
                .build();

        Issue updated = catalogIssueService.updateIssue(
                id,
                request.categoryId(),
                request.deviceTypeId(),
                updatedEntity,
                request.tags()
        );
        return ResponseEntity.ok(IssueDetailResponse.from(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIssue(@PathVariable Long id) {
        catalogIssueService.deleteIssue(id);
        return ResponseEntity.noContent().build();
    }

    // --- Sub-resource: Root Causes ---

    @GetMapping("/{issueId}/root-causes")
    public ResponseEntity<List<RootCauseResponse>> getRootCauses(@PathVariable Long issueId) {
        List<RootCauseResponse> causes = catalogIssueService.getRootCausesByIssue(issueId)
                .stream()
                .map(RootCauseResponse::from)
                .toList();
        return ResponseEntity.ok(causes);
    }

    @GetMapping("/{id}/full")
    public ResponseEntity<IssueFullTreeResponse> getIssueFullDetail(@PathVariable Long id) {
        Issue issue = catalogIssueService.getIssueById(id);
        return ResponseEntity.ok(IssueFullTreeResponse.from(issue));
    }

    @PostMapping("/{issueId}/root-causes")
    public ResponseEntity<RootCauseResponse> addRootCause(
            @PathVariable Long issueId,
            @Valid @RequestBody RootCauseRequest request
    ) {
        RootCause rcEntity = RootCause.builder()
                .causeDescription(request.causeDescription())
                .probabilityRank(request.probabilityRank())
                .build();

        RootCause saved = catalogIssueService.addRootCause(issueId, rcEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(RootCauseResponse.from(saved));
    }
}
