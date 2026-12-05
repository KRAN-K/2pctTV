package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzif implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzih zzb;

    public zzif(zzih zzihVar, int i, boolean z) {
        this.zza = i;
        this.zzb = zzihVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbc zzbcVarZza;
        int i = this.zza;
        zzih zzihVar = this.zzb;
        if (i > 0) {
            try {
                Thread.sleep(i * 1000);
            } catch (InterruptedException unused) {
            }
        }
        try {
            PackageInfo packageInfo = zzihVar.zza.getPackageManager().getPackageInfo(zzihVar.zza.getPackageName(), 0);
            Context context = zzihVar.zza;
            zzbcVarZza = zzmw.zza(context, context.getPackageName(), Integer.toString(packageInfo.versionCode));
        } catch (Throwable unused2) {
            zzbcVarZza = null;
        }
        this.zzb.zzm = zzbcVarZza;
        if (this.zza < 4) {
            if (zzbcVarZza != null && zzbcVarZza.zzaj() && !zzbcVarZza.zzg().equals("0000000000000000000000000000000000000000000000000000000000000000") && zzbcVarZza.zzak() && zzbcVarZza.zze().zzd() && zzbcVarZza.zze().zza() != -2) {
                return;
            }
            this.zzb.zzo(this.zza + 1, true);
        }
    }
}
