package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzoo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzak.class)
public abstract class zzch {
    public static zzch create(String str, String str2) {
        return new zzak(str, str2);
    }

    public abstract String message();

    public abstract String name();

    public static zzch create(Throwable th) {
        return new zzak(th.getClass().getName(), th.getMessage());
    }
}
