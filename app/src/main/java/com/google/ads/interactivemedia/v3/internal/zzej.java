package com.google.ads.interactivemedia.v3.internal;

import android.graphics.Bitmap;
import defpackage.i94;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzej implements zzsn {
    final /* synthetic */ i94 zza;
    final /* synthetic */ String zzb;

    public zzej(zzek zzekVar, i94 i94Var, String str) {
        this.zza = i94Var;
        this.zzb = str;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsn
    public final void zza(Throwable th) {
        this.zza.a(new Exception("Failed to load image from: ".concat(String.valueOf(this.zzb)), th));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsn
    public final /* synthetic */ void zzb(Object obj) {
        this.zza.d((Bitmap) obj);
    }
}
