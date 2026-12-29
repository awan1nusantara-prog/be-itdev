package com.adour.riek.service.impl;

import com.adour.riek.enums.SeverityLevel;
import com.adour.riek.model.*;
import com.adour.riek.repository.*;
import com.adour.riek.service.CatalogIssueService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:37
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CatalogIssueServiceImpl implements CatalogIssueService {

    private final IssueRepository issueRepository;
    private final CategoryRepository categoryRepository;
    private final DeviceTypeRepository deviceTypeRepository;
    private final RootCauseRepository rootCauseRepository;
    private final TagRepository tagRepository;

    @Override
    public Page<Issue> getAllIssues(Pageable pageable) {
        return issueRepository.findAll(pageable);
    }

    @Override
    public Issue getIssueById(Long id) {
        return issueRepository.findWithDetailsById(id)
                .orElseThrow(() -> new IllegalArgumentException("Issue tidak ditemukan dengan ID: " + id));
    }

    @Override
    public Page<Issue> searchIssues(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return issueRepository.findAll(pageable);
        }
        return issueRepository.searchByKeyword(keyword.trim(), pageable);
    }

    @Override
    public Page<Issue> filterIssues(Long categoryId, Long deviceTypeId, SeverityLevel severity, Pageable pageable) {
        if (categoryId != null && deviceTypeId != null) {
            return issueRepository.findByCategoryIdAndDeviceTypeId(categoryId, deviceTypeId, pageable);
        }
        if (severity != null) {
            return issueRepository.findBySeverity(severity, pageable);
        }
        return issueRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public Issue createIssue(Long categoryId, Long deviceTypeId, Issue issueRequest, Set<String> tagNames) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category tidak ditemukan dengan ID: " + categoryId));
        DeviceType deviceType = deviceTypeRepository.findById(deviceTypeId)
                .orElseThrow(() -> new IllegalArgumentException("DeviceType tidak ditemukan dengan ID: " + deviceTypeId));

        issueRequest.setCategory(category);
        issueRequest.setDeviceType(deviceType);

        if (tagNames != null && !tagNames.isEmpty()) {
            issueRequest.setTags(resolveOrCreateTags(tagNames));
        }

        return issueRepository.save(issueRequest);
    }

    @Override
    @Transactional
    public Issue updateIssue(Long issueId, Long categoryId, Long deviceTypeId, Issue updatedData, Set<String> tagNames) {
        Issue existing = getIssueById(issueId);

        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new IllegalArgumentException("Category tidak ditemukan dengan ID: " + categoryId));
            existing.setCategory(category);
        }

        if (deviceTypeId != null) {
            DeviceType deviceType = deviceTypeRepository.findById(deviceTypeId)
                    .orElseThrow(() -> new IllegalArgumentException("DeviceType tidak ditemukan dengan ID: " + deviceTypeId));
            existing.setDeviceType(deviceType);
        }

        existing.setErrorCode(updatedData.getErrorCode());
        existing.setTitle(updatedData.getTitle());
        existing.setSymptoms(updatedData.getSymptoms());
        if (updatedData.getSeverity() != null) {
            existing.setSeverity(updatedData.getSeverity());
        }

        if (tagNames != null) {
            existing.setTags(resolveOrCreateTags(tagNames));
        }

        return issueRepository.save(existing);
    }

    @Override
    @Transactional
    public void deleteIssue(Long issueId) {
        Issue existing = getIssueById(issueId);
        issueRepository.delete(existing);
    }

    @Override
    @Transactional
    public RootCause addRootCause(Long issueId, RootCause rootCause) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new IllegalArgumentException("Issue tidak ditemukan dengan ID: " + issueId));
        rootCause.setIssue(issue);
        issue.getRootCauses().add(rootCause);
        return rootCauseRepository.save(rootCause);
    }

    @Override
    public List<RootCause> getRootCausesByIssue(Long issueId) {
        return rootCauseRepository.findByIssueIdOrderByProbabilityRankAsc(issueId);
    }

    private Set<Tag> resolveOrCreateTags(Set<String> tagNames) {
        Set<Tag> resolved = new HashSet<>();
        for (String rawName : tagNames) {
            if (rawName == null || rawName.isBlank()) continue;
            String normalized = rawName.trim().toLowerCase();
            Tag tag = tagRepository.findByNameIgnoreCase(normalized)
                    .orElseGet(() -> tagRepository.save(Tag.builder().name(normalized).build()));
            resolved.add(tag);
        }
        return resolved;
    }
}
