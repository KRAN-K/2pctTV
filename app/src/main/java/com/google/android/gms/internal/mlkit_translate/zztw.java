package com.google.android.gms.internal.mlkit_translate;

import defpackage.k26;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zztw {
    private final String zza;

    public zztw(String str) {
        k26.i(str, "Null FID");
        int length = str.length();
        k26.a("Invalid FID: must be exactly 22 characters: ".concat(str), length == 22);
        char cCharAt = str.charAt(0);
        k26.a("Invalid FID: must start with [c-f]: ".concat(str), cCharAt >= 'c' && cCharAt <= 'f');
        for (int i = 0; i < length; i++) {
            char cCharAt2 = str.charAt(i);
            k26.a("Invalid FID: must contain only URL-safe base-64 characters: ".concat(str), (cCharAt2 >= '0' && cCharAt2 <= '9') || (cCharAt2 >= 'a' && cCharAt2 <= 'z') || ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || cCharAt2 == '-' || cCharAt2 == '_'));
        }
        this.zza = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zztw) {
            return this.zza.equals(((zztw) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String zza() {
        return this.zza;
    }
}
