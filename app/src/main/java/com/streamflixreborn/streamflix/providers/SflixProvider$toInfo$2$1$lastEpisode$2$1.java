package com.streamflixreborn.streamflix.providers;

import defpackage.ic0;
import defpackage.j24;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SflixProvider$toInfo$2$1$lastEpisode$2$1 {
    private final int episode;
    private final int season;

    public SflixProvider$toInfo$2$1$lastEpisode$2$1(List<String> list) {
        String str;
        Integer numK;
        String str2;
        Integer numK2;
        int iIntValue = 0;
        this.season = (list == null || (str2 = (String) ic0.W(1, list)) == null || (numK2 = j24.k(str2)) == null) ? 0 : numK2.intValue();
        if (list != null && (str = (String) ic0.W(2, list)) != null && (numK = j24.k(str)) != null) {
            iIntValue = numK.intValue();
        }
        this.episode = iIntValue;
    }

    public final int getEpisode() {
        return this.episode;
    }

    public final int getSeason() {
        return this.season;
    }
}
