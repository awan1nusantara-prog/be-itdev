package com.adour.riek.payload.req;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:52
 */
public record SolutionStepRequest(
        @NotNull(message = "Nomor langkah wajib diisi")
        @Min(value = 1, message = "Nomor langkah minimal 1")
        Integer stepNumber,

        @NotBlank(message = "Instruksi langkah wajib diisi")
        String instruction,

        @Size(max = 500)
        String imageUrl,

        String warningNote
) {}
