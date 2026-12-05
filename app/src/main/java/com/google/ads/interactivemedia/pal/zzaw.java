package com.google.ads.interactivemedia.pal;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
enum zzaw {
    DEVICE_TYPE("dt"),
    EVENT_TYPE(TranslateLanguage.ESTONIAN),
    SPAM_CORRELATOR("asscs_correlator"),
    SPAM_SIGNAL(TranslateLanguage.MALAY);

    private final String zzf;

    zzaw(String str) {
        this.zzf = str;
    }

    public final String zza() {
        return this.zzf;
    }
}
