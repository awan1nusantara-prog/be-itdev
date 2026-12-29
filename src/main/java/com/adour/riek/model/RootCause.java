package com.adour.riek.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 9:50
 */
@Entity
@Table(name = "root_causes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RootCause {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "issue_id", nullable = false)
    private Issue issue;

    @Column(name = "cause_description", nullable = false, columnDefinition = "TEXT")
    private String causeDescription;

    @Column(name = "probability_rank", nullable = false)
    private Integer probabilityRank;

    @OneToMany(mappedBy = "rootCause", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Solution> solutions = new ArrayList<>();
}
