package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzoy implements Serializable {
    public static zzoy zze() {
        return zzor.zza;
    }

    public static zzoy zzf(@CheckForNull Object obj) {
        return obj == null ? zzor.zza : new zzpe(obj);
    }

    public static zzoy zzg(Object obj) {
        obj.getClass();
        return new zzpe(obj);
    }

    public abstract boolean equals(@CheckForNull Object obj);

    public abstract int hashCode();

    public abstract Object zza();

    public abstract Object zzb(Object obj);

    @CheckForNull
    public abstract Object zzc();

    public abstract boolean zzd();
}
