package com.google.ads.interactivemedia.v3.internal;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzip implements AppOpsManager$OnOpActiveChangedListener {
    final /* synthetic */ zziq zza;

    public zzip(zziq zziqVar) {
        this.zza = zziqVar;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        if (z) {
            this.zza.zzb = System.currentTimeMillis();
            this.zza.zze = true;
            return;
        }
        zziq zziqVar = this.zza;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zziqVar.zzc > 0) {
            zziq zziqVar2 = this.zza;
            if (jCurrentTimeMillis >= zziqVar2.zzc) {
                zziqVar2.zzd = jCurrentTimeMillis - zziqVar2.zzc;
            }
        }
        this.zza.zze = false;
    }
}
