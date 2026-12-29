package com.adour.riek.payload.req;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:50
 */
public record RootCauseRequest(
        @NotBlank(message = "Deskripsi penyebab wajib diisi")
        String causeDescription,

        @NotNull(message = "Urutan probabilitas wajib diisi")
        @Min(value = 1, message = "Urutan probabilitas minimal 1")
        Integer probabilityRank
) {}
