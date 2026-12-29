package com.adour.riek.repository;

import com.adour.riek.enums.SeverityLevel;
import com.adour.riek.model.Issue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 10:09
 */
public interface IssueRepository extends JpaRepository<Issue, Long> {

    @Override
    @EntityGraph(attributePaths = {"category", "deviceType", "tags"})
    Page<Issue> findAll(Pageable pageable);

    @EntityGraph(attributePaths = {"category", "deviceType", "tags"})
    Optional<Issue> findWithDetailsById(Long id);

    List<Issue> findByErrorCodeIgnoreCase(String errorCode);

    Page<Issue> findByCategoryIdAndDeviceTypeId(Long categoryId, Long deviceTypeId, Pageable pageable);

    Page<Issue> findBySeverity(SeverityLevel severity, Pageable pageable);

    @Query("""
            SELECT DISTINCT i FROM Issue i
            LEFT JOIN i.tags t
            WHERE LOWER(i.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(i.symptoms) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(i.errorCode) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(t.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    Page<Issue> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
