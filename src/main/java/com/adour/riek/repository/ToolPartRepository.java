package com.adour.riek.repository;

import com.adour.riek.model.ToolPart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 10:08
 */
public interface ToolPartRepository extends JpaRepository<ToolPart, Long> {
    List<ToolPart> findByNameContainingIgnoreCase(String name);
}
