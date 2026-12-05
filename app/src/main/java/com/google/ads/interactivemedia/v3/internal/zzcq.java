package com.google.ads.interactivemedia.v3.internal;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzcq implements Runnable {
    final /* synthetic */ zzcr zza;
    private final WebView zzb;

    public zzcq(zzcr zzcrVar) {
        this.zza = zzcrVar;
        this.zzb = zzcrVar.zza;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.destroy();
    }
}
