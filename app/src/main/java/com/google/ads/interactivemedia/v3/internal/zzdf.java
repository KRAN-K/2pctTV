package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzdf implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (zzdi.zzc != null) {
            zzdi.zzc.post(zzdi.zzd);
            zzdi.zzc.postDelayed(zzdi.zze, 200L);
        }
    }
}
