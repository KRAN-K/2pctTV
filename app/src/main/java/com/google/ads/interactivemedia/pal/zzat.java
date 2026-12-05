package com.google.ads.interactivemedia.pal;

import defpackage.n22;
import defpackage.od5;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzat {
    static final String zza = n22.c.a("play-services-pal");
    public static final int zzb;
    public static final int zzc;
    public static final od5 zzd;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        zzb = (int) timeUnit.toMillis(20L);
        zzc = (int) timeUnit.toMillis(20L);
        zzd = od5.a(150L);
    }
}
