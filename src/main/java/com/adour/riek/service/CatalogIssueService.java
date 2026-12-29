package com.adour.riek.service;

import com.adour.riek.enums.SeverityLevel;
import com.adour.riek.model.Issue;
import com.adour.riek.model.RootCause;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Set;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:36
 */
public interface CatalogIssueService {

    Page<Issue> getAllIssues(Pageable pageable);

    Issue getIssueById(Long id);

    Page<Issue> searchIssues(String keyword, Pageable pageable);

    Page<Issue> filterIssues(Long categoryId, Long deviceTypeId, SeverityLevel severity, Pageable pageable);

    Issue createIssue(Long categoryId, Long deviceTypeId, Issue issueRequest, Set<String> tagNames);

    Issue updateIssue(Long issueId, Long categoryId, Long deviceTypeId, Issue updatedData, Set<String> tagNames);

    void deleteIssue(Long issueId);

    RootCause addRootCause(Long issueId, RootCause rootCause);

    List<RootCause> getRootCausesByIssue(Long issueId);
}
