package com.adour.riek.model;

import com.adour.riek.enums.DifficultyLevel;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;

/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 9:51
 */
@Entity
@Table(name = "solutions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Solution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "root_cause_id", nullable = false)
    private RootCause rootCause;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "estimated_time_minutes")
    private Integer estimatedTimeMinutes;

    @Enumerated(EnumType.STRING)
    @Column(name = "difficulty_level", nullable = false, length = 20)
    @Builder.Default
    private DifficultyLevel difficultyLevel = DifficultyLevel.BEGINNER;

    @Column(name = "requires_parts", nullable = false)
    @Builder.Default
    private Boolean requiresParts = false;

    @OneToMany(mappedBy = "solution", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("stepNumber ASC")
    @Builder.Default
    private Set<SolutionStep> steps = new LinkedHashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "solution_tools",
            joinColumns = @JoinColumn(name = "solution_id"),
            inverseJoinColumns = @JoinColumn(name = "tool_part_id")
    )
    @Builder.Default
    private Set<ToolPart> toolsAndParts = new HashSet<>();
}
