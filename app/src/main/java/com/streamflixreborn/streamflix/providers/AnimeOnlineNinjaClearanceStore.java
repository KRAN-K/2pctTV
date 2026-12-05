package com.streamflixreborn.streamflix.providers;

import defpackage.c24;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
final class AnimeOnlineNinjaClearanceStore {
    public static final AnimeOnlineNinjaClearanceStore INSTANCE = new AnimeOnlineNinjaClearanceStore();
    private static volatile String cookieHeader;

    private AnimeOnlineNinjaClearanceStore() {
    }

    public final String cookieHeader() {
        return cookieHeader;
    }

    public final void update(String str) {
        String string;
        String str2 = null;
        if (str != null && (string = c24.p0(str).toString()) != null && !c24.J(string)) {
            str2 = string;
        }
        cookieHeader = str2;
    }
}
