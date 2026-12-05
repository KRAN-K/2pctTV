package com.google.ads.interactivemedia.v3.internal;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzcf implements Runnable {
    final /* synthetic */ WebView zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcg zzc;

    public zzcf(zzcg zzcgVar, WebView webView, String str) {
        this.zza = webView;
        this.zzb = str;
        this.zzc = zzcgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcg.zzj(this.zza, this.zzb);
    }
}
