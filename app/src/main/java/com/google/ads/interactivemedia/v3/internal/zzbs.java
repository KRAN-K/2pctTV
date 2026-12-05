package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzbs {
    private boolean zza;

    public final void zza(Context context) {
        zzcy.zzb(context, "Application Context cannot be null");
        if (this.zza) {
            return;
        }
        this.zza = true;
        zzch.zzb().zzd(context);
        zzby.zza().zzd(context);
        zzcs.zzb(context);
        zzct.zzd(context);
        zzcw.zza(context);
        zzce.zzb().zzc(context);
        zzbx.zza().zzd(context);
    }

    public final boolean zzb() {
        return this.zza;
    }
}
