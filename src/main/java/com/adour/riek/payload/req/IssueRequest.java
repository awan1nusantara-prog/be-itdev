package com.adour.riek.payload.req;

import com.adour.riek.enums.SeverityLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:49
 */
public record IssueRequest(
        @NotNull(message = "Category ID wajib diisi")
        Long categoryId,

        @NotNull(message = "Device Type ID wajib diisi")
        Long deviceTypeId,

        @Size(max = 100)
        String errorCode,

        @NotBlank(message = "Judul masalah wajib diisi")
        @Size(max = 200)
        String title,

        @NotBlank(message = "Gejala wajib diisi")
        String symptoms,

        SeverityLevel severity,

        Set<String> tags
) {}
