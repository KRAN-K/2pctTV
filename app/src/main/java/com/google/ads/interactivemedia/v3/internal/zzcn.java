package com.google.ads.interactivemedia.v3.internal;

import android.os.Build;
import android.webkit.WebView;
import defpackage.rw1;
import defpackage.tw1;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zzcn {
    private final String zza;
    private zzdq zzb;
    private long zzc;
    private int zzd;

    public zzcn(String str) {
        zzb();
        this.zza = str;
        this.zzb = new zzdq(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView zza() {
        return (WebView) this.zzb.get();
    }

    public final void zzb() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }

    public void zzc() {
        this.zzb.clear();
    }

    public final void zzd(String str, long j) {
        if (j < this.zzc || this.zzd == 3) {
            return;
        }
        this.zzd = 3;
        zzcg.zza().zzg(zza(), this.zza, str);
    }

    public final void zze() {
        zzcg.zza().zzc(zza(), this.zza);
    }

    public final void zzf(com.google.ads.interactivemedia.omid.library.adsession.zzb zzbVar) {
        zzcg.zza().zzd(zza(), this.zza, zzbVar.zzb());
    }

    public final void zzg(Date date) {
        if (date == null) {
            return;
        }
        tw1 tw1Var = new tw1();
        zzct.zze(tw1Var, "timestamp", Long.valueOf(date.getTime()));
        zzcg.zza().zzf(zza(), tw1Var);
    }

    public final void zzh(String str, long j) {
        if (j >= this.zzc) {
            this.zzd = 2;
            zzcg.zza().zzg(zza(), this.zza, str);
        }
    }

    public void zzi(com.google.ads.interactivemedia.omid.library.adsession.zze zzeVar, com.google.ads.interactivemedia.omid.library.adsession.zzc zzcVar) {
        zzj(zzeVar, zzcVar, null);
    }

    public final void zzj(com.google.ads.interactivemedia.omid.library.adsession.zze zzeVar, com.google.ads.interactivemedia.omid.library.adsession.zzc zzcVar, tw1 tw1Var) {
        String strZzi = zzeVar.zzi();
        tw1 tw1Var2 = new tw1();
        zzct.zze(tw1Var2, "environment", "app");
        zzct.zze(tw1Var2, "adSessionType", zzcVar.zzc());
        tw1 tw1Var3 = new tw1();
        zzct.zze(tw1Var3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        zzct.zze(tw1Var3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        zzct.zze(tw1Var3, "os", "Android");
        zzct.zze(tw1Var2, "deviceInfo", tw1Var3);
        zzct.zze(tw1Var2, "deviceCategory", zzcs.zza().toString());
        rw1 rw1Var = new rw1();
        rw1Var.put("clid");
        rw1Var.put("vlid");
        zzct.zze(tw1Var2, "supports", rw1Var);
        tw1 tw1Var4 = new tw1();
        zzct.zze(tw1Var4, "partnerName", zzcVar.zzd().zzb());
        zzct.zze(tw1Var4, "partnerVersion", zzcVar.zzd().zzc());
        zzct.zze(tw1Var2, "omidNativeInfo", tw1Var4);
        tw1 tw1Var5 = new tw1();
        zzct.zze(tw1Var5, "libraryVersion", "1.4.10-google_20240110");
        zzct.zze(tw1Var5, "appId", zzce.zzb().zza().getApplicationContext().getPackageName());
        zzct.zze(tw1Var2, "app", tw1Var5);
        if (zzcVar.zze() != null) {
            zzct.zze(tw1Var2, "contentUrl", zzcVar.zze());
        }
        zzct.zze(tw1Var2, "customReferenceData", zzcVar.zzf());
        tw1 tw1Var6 = new tw1();
        Iterator it = zzcVar.zzg().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzcg.zza().zzi(zza(), strZzi, tw1Var2, tw1Var6, tw1Var);
    }

    public final void zzk(boolean z) {
        if (this.zzb.get() != 0) {
            zzcg.zza().zzh(zza(), this.zza, true != z ? "backgrounded" : "foregrounded");
        }
    }

    public final void zzl(float f) {
        zzcg.zza().zze(zza(), this.zza, f);
    }

    public final void zzm(WebView webView) {
        this.zzb = new zzdq(webView);
    }

    public void zzn() {
    }
}
