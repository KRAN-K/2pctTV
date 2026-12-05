package com.google.ads.interactivemedia.v3.internal;

import defpackage.tw1;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzdc {
    private tw1 zza;
    private final zzdl zzb;

    public zzdc(zzdl zzdlVar) {
        this.zzb = zzdlVar;
    }

    public final tw1 zza() {
        return this.zza;
    }

    public final void zzb() {
        this.zzb.zzb(new zzdm(this));
    }

    public final void zzc(tw1 tw1Var, HashSet hashSet, long j) {
        this.zzb.zzb(new zzdn(this, hashSet, tw1Var, j));
    }

    public final void zzd(tw1 tw1Var, HashSet hashSet, long j) {
        this.zzb.zzb(new zzdo(this, hashSet, tw1Var, j));
    }

    public final void zze(tw1 tw1Var) {
        this.zza = tw1Var;
    }
}
