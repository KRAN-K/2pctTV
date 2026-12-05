package com.google.android.gms.internal.mlkit_translate;

import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzu {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public zzu(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }

    public final IllegalArgumentException zza() {
        Object obj = this.zzc;
        Object obj2 = this.zzb;
        Object obj3 = this.zza;
        String strValueOf = String.valueOf(obj3);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(obj3);
        String strValueOf4 = String.valueOf(obj);
        StringBuilder sbT = t00.t("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and ");
        sbT.append(strValueOf3);
        sbT.append("=");
        sbT.append(strValueOf4);
        return new IllegalArgumentException(sbT.toString());
    }
}
