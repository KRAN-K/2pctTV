package com.google.ads.interactivemedia.v3.impl;

import android.net.Uri;
import android.webkit.WebView;
import defpackage.l35;
import defpackage.n35;
import defpackage.xw1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzay implements n35 {
    final /* synthetic */ zzbc zza;

    public zzay(zzbc zzbcVar) {
        this.zza = zzbcVar;
    }

    @Override // defpackage.n35
    public final void onPostMessage(WebView webView, l35 l35Var, Uri uri, boolean z, xw1 xw1Var) {
        this.zza.zzg(l35Var.a(), "4");
    }
}
