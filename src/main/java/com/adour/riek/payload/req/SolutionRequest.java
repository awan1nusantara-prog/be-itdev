package com.adour.riek.payload.req;

import com.adour.riek.enums.DifficultyLevel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:51
 */
public record SolutionRequest(
        @NotBlank(message = "Judul solusi wajib diisi")
        @Size(max = 200)
        String title,

        @Min(value = 1, message = "Estimasi waktu minimal 1 menit")
        Integer estimatedTimeMinutes,

        DifficultyLevel difficultyLevel,

        Boolean requiresParts,

        List<Long> toolPartIds,

        @Valid
        List<SolutionStepRequest> steps
) {}
