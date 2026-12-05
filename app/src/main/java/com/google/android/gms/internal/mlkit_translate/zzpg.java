package com.google.android.gms.internal.mlkit_translate;

import defpackage.ga5;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzpg {
    private final zzpc zza;
    private final zzpe zzb = null;
    private final zzpe zzc = null;
    private final Boolean zzd = null;

    public /* synthetic */ zzpg(zzpd zzpdVar, zzpf zzpfVar) {
        this.zza = zzpdVar.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zzpg) && ga5.a(this.zza, ((zzpg) obj).zza) && ga5.a(null, null) && ga5.a(null, null) && ga5.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, null, null, null});
    }

    @zzbs(zza = 1)
    public final zzpc zza() {
        return this.zza;
    }
}
