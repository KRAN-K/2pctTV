package com.google.ads.interactivemedia.v3.internal;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzuf extends zzuc {
    private final zzwj zza = new zzwj(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zzuf) && ((zzuf) obj).zza.equals(this.zza);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Set zza() {
        return this.zza.entrySet();
    }

    public final void zzb(String str, zzuc zzucVar) {
        this.zza.put(str, zzucVar);
    }
}
