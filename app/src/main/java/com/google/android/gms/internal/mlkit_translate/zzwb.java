package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzwb extends zzue {
    public zzwb(Context context) {
        super(new zzuy(context, new SharedPrefManager(context), new zzut(context, zzus.zzd("shared-remote-config").zzd()), "shared-remote-config"));
    }

    public final void zzb(zzud zzudVar) {
        zza(zzoq.REMOTE_CONFIG_ACTIVATE, zzudVar);
    }

    public final void zzc(zzud zzudVar) {
        zza(zzoq.REMOTE_CONFIG_FETCH, zzudVar);
    }

    public final void zzd(zzud zzudVar) {
        zza(zzoq.REMOTE_CONFIG_FRC_FETCH, zzudVar);
    }
}
