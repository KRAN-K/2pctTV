package com.google.mlkit.nl.translate.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzy {
    private double zza;

    public static /* bridge */ /* synthetic */ void zzb(zzy zzyVar) {
        double dMax = Math.max(zzyVar.zza, 0.5d);
        double d = dMax + dMax;
        zzyVar.zza = d;
        if (d > 60.0d) {
            zzyVar.zza = 60.0d;
            d = 60.0d;
        }
        zzyVar.zza = (Math.random() * zzyVar.zza) + d;
    }
}
