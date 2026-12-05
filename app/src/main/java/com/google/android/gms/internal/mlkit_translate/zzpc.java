package com.google.android.gms.internal.mlkit_translate;

import defpackage.ga5;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzpc {
    private final String zza;
    private final zzpa zzc;
    private final String zze;
    private final zzoz zzf;
    private final String zzb = null;
    private final String zzd = null;
    private final Long zzg = null;
    private final Boolean zzh = null;
    private final Boolean zzi = null;

    public /* synthetic */ zzpc(zzoy zzoyVar, zzpb zzpbVar) {
        this.zza = zzoyVar.zza;
        this.zzc = zzoyVar.zzb;
        this.zze = zzoyVar.zzc;
        this.zzf = zzoyVar.zzd;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzpc)) {
            return false;
        }
        zzpc zzpcVar = (zzpc) obj;
        return ga5.a(this.zza, zzpcVar.zza) && ga5.a(null, null) && ga5.a(this.zzc, zzpcVar.zzc) && ga5.a(null, null) && ga5.a(this.zze, zzpcVar.zze) && ga5.a(this.zzf, zzpcVar.zzf) && ga5.a(null, null) && ga5.a(null, null) && ga5.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, null, this.zzc, null, this.zze, this.zzf, null, null, null});
    }

    @zzbs(zza = 6)
    public final zzoz zza() {
        return this.zzf;
    }

    @zzbs(zza = 3)
    public final zzpa zzb() {
        return this.zzc;
    }

    @zzbs(zza = 5)
    public final String zzc() {
        return this.zze;
    }

    @zzbs(zza = 1)
    public final String zzd() {
        return this.zza;
    }
}
