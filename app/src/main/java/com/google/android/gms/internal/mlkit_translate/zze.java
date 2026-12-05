package com.google.android.gms.internal.mlkit_translate;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zze implements Serializable {
    public static zze zzb() {
        return zza.zza;
    }

    public static zze zzc(@CheckForNull Object obj) {
        return new zzg(obj);
    }

    public abstract boolean zza();
}
