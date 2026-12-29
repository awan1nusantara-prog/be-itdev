package com.adour.riek.repository;

import com.adour.riek.model.DeviceType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 10:07
 */
public interface DeviceTypeRepository extends JpaRepository<DeviceType, Long> {
    Optional<DeviceType> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}
