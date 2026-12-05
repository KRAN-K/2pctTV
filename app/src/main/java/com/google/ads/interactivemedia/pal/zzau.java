package com.google.ads.interactivemedia.pal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzau implements Runnable {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzav zzb;

    public zzau(zzav zzavVar, Runnable runnable) {
        this.zzb = zzavVar;
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NonceManager nonceManager = ((zzar) this.zza).zza;
        nonceManager.zzg.zza(7, nonceManager.zzk);
        zzav zzavVar = this.zzb;
        zzavVar.zza.postDelayed(this, zzavVar.zzb.R);
    }
}
