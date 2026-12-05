package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzpe extends zzoy {
    private final Object zza;

    public zzpe(Object obj) {
        this.zza = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzoy
    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zzpe) {
            return this.zza.equals(((zzpe) obj).zza);
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzoy
    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return cd2.p("Optional.of(", this.zza.toString(), ")");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzoy
    public final Object zza() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzoy
    public final Object zzb(Object obj) {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzoy
    public final Object zzc() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzoy
    public final boolean zzd() {
        return true;
    }
}
