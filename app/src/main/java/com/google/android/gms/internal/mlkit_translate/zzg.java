package com.google.android.gms.internal.mlkit_translate;

import defpackage.cd2;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzg extends zze {
    private final Object zza;

    public zzg(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zzg) {
            return this.zza.equals(((zzg) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return cd2.p("Optional.of(", this.zza.toString(), ")");
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zze
    public final boolean zza() {
        return true;
    }
}
