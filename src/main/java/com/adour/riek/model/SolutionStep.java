package com.adour.riek.model;

import jakarta.persistence.*;
import lombok.*;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 9:53
 */
@Entity
@Table(name = "solution_steps")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolutionStep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "solution_id", nullable = false)
    private Solution solution;

    @Column(name = "step_number", nullable = false)
    private Integer stepNumber;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String instruction;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "warning_note", columnDefinition = "TEXT")
    private String warningNote;
}
