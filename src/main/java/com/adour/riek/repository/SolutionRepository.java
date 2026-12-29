package com.adour.riek.repository;

import com.adour.riek.model.Solution;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 10:10
 */
public interface SolutionRepository extends JpaRepository<Solution, Long> {

    @EntityGraph(attributePaths = {"steps"})
    Optional<Solution> findWithStepsAndToolsById(Long id);

    List<Solution> findByRootCauseId(Long rootCauseId);
}
