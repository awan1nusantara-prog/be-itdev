package com.adour.riek.payload.res;

import com.adour.riek.model.RootCause;
/*
 * @author {Riset Inovasi Ekosistem Komputasi}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 23/11/2026 - 13:56
 */
public record RootCauseResponse(
        Long id,
        String causeDescription,
        Integer probabilityRank
) {
    public static RootCauseResponse from(RootCause rc) {
        return new RootCauseResponse(
                rc.getId(),
                rc.getCauseDescription(),
                rc.getProbabilityRank()
        );
    }
}
