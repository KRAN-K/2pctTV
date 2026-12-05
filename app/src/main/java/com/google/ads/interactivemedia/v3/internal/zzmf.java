package com.google.ads.interactivemedia.v3.internal;

import android.os.Bundle;
import defpackage.i94;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzmf extends zzlr {
    final /* synthetic */ i94 zza;

    public zzmf(zzmh zzmhVar, i94 i94Var) {
        this.zza = i94Var;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzls
    public final void zzb(int i) {
        this.zza.c(new zzmb(i));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzls
    public final void zzc(Bundle bundle) {
        this.zza.d(bundle.getString("newToken"));
    }
}
