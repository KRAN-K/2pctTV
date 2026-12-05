package com.google.ads.interactivemedia.v3.internal;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzafs extends zzaft {
    public zzafs(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaft
    public final double zza(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaft
    public final float zzb(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaft
    public final void zzc(Object obj, long j, boolean z) {
        if (zzafu.zzb) {
            zzafu.zzD(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zzafu.zzE(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaft
    public final void zzd(Object obj, long j, byte b) {
        if (zzafu.zzb) {
            zzafu.zzD(obj, j, b);
        } else {
            zzafu.zzE(obj, j, b);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaft
    public final void zze(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaft
    public final void zzf(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaft
    public final boolean zzg(Object obj, long j) {
        return zzafu.zzb ? zzafu.zzt(obj, j) : zzafu.zzu(obj, j);
    }
}
