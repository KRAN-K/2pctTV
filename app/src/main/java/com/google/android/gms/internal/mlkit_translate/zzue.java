package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zzue {
    private final zzuy zza;

    public zzue(zzuy zzuyVar) {
        this.zza = zzuyVar;
    }

    public final void zza(zzoq zzoqVar, zzud zzudVar) {
        zzor zzorVar = new zzor();
        zzorVar.zzk(zzudVar.zza().zzi());
        this.zza.zze(zzvd.zzf(zzorVar), zzoqVar, "o:a:mlkit:1.0.0");
    }

    public zzue(Context context) {
        this.zza = new zzuy(context, new SharedPrefManager(context), new zzut(context, zzus.zzd("shared-installation-id").zzd()), "shared-installation-id");
    }
}
