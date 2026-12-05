package com.streamflixreborn.streamflix.extractors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class TokenManager {
    public static final TokenManager INSTANCE = new TokenManager();
    private static String latestQuery;

    private TokenManager() {
    }

    public final String getLatestQuery() {
        return latestQuery;
    }

    public final void setLatestQuery(String str) {
        latestQuery = str;
    }
}
