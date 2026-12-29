package com.adour.riek.repository;

import com.adour.riek.model.Monitor;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

/*
 * @author {Open Class Programming}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 16/08/2026 - 17:47
 */
@Repository
public interface MonitorRepository extends JpaRepository<Monitor, Long> {
}
