package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.webkit.WebView;
import defpackage.tw1;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzcr extends zzcn {
    private WebView zza;
    private Long zzb;
    private final Map zzc;

    public zzcr(String str, Map map, String str2) {
        super(str);
        this.zzb = null;
        this.zzc = map;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzcn
    public final void zzc() {
        super.zzc();
        new Handler().postDelayed(new zzcq(this), Math.max(4000 - (this.zzb == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.zzb.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.zza = null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzcn
    public final void zzi(com.google.ads.interactivemedia.omid.library.adsession.zze zzeVar, com.google.ads.interactivemedia.omid.library.adsession.zzc zzcVar) {
        tw1 tw1Var = new tw1();
        Map mapZzh = zzcVar.zzh();
        Iterator it = mapZzh.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzj(zzeVar, zzcVar, tw1Var);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzcn
    public final void zzn() {
        WebView webView = new WebView(zzce.zzb().zza());
        this.zza = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.zza.getSettings().setAllowContentAccess(false);
        this.zza.getSettings().setAllowFileAccess(false);
        this.zza.setWebViewClient(new zzcp(this));
        zzm(this.zza);
        zzcg.zzj(this.zza, null);
        Iterator it = this.zzc.keySet().iterator();
        if (!it.hasNext()) {
            this.zzb = Long.valueOf(System.nanoTime());
        } else {
            throw null;
        }
    }
}
