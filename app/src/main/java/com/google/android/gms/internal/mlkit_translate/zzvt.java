package com.google.android.gms.internal.mlkit_translate;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzvt {
    private final zzvq zza;

    private zzvt(Date date, int i, zzvq zzvqVar, String str) {
        this.zza = zzvqVar;
    }

    public static zzvt zzb(Date date) {
        return new zzvt(date, 1, null, null);
    }

    public static zzvt zzc(zzvq zzvqVar, String str) {
        return new zzvt(zzvqVar.zzb(), 0, zzvqVar, str);
    }

    public final zzvq zza() {
        return this.zza;
    }
}
