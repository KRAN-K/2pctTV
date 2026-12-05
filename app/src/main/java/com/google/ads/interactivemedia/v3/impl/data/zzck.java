package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzoo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzam.class)
public abstract class zzck {
    public static final String UNKNOWN_CONTENT_TYPE = "unknown";

    private static zzck create(String str, String str2, String str3, int i) {
        return new zzam(str, str2, str3, i);
    }

    public static zzck forError(String str, int i) {
        return create(str, "", UNKNOWN_CONTENT_TYPE, i);
    }

    public static zzck forResponse(String str, String str2) {
        return forResponse(str, str2, UNKNOWN_CONTENT_TYPE);
    }

    public abstract String content();

    public abstract String contentType();

    public abstract int errorCode();

    public abstract String id();

    public static zzck forResponse(String str, String str2, String str3) {
        return create(str, str2, str3, 0);
    }
}
