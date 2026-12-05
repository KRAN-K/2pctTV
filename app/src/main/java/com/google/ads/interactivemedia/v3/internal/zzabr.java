package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzabr {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb = zze;
    zzabs zzc;

    public /* synthetic */ zzabr(zzabq zzabqVar) {
    }

    public static int zzs(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long zzt(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public static zzabr zzu(byte[] bArr, int i, int i2, boolean z) {
        zzabp zzabpVar = new zzabp(bArr, i, i2, z, null);
        try {
            zzabpVar.zzc(i2);
            return zzabpVar;
        } catch (zzacz e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract int zzb();

    public abstract int zzc(int i) throws zzacz;

    public abstract int zzf() throws IOException;

    public abstract zzabn zzj() throws IOException;

    public abstract String zzk() throws IOException;

    public abstract String zzl() throws IOException;

    public abstract void zzm(int i) throws zzacz;

    public abstract void zzn(int i);

    public abstract boolean zzp() throws IOException;

    public abstract boolean zzq() throws IOException;

    public abstract boolean zzr(int i) throws IOException;
}
