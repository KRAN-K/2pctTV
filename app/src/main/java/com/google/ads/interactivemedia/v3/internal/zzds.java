package com.google.ads.interactivemedia.v3.internal;

import android.os.Bundle;
import android.os.RemoteException;
import defpackage.cv;
import defpackage.g91;
import defpackage.h94;
import defpackage.i94;
import defpackage.lj3;
import defpackage.q86;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzds {
    private final zzma zza;
    private final zzel zzb;
    private final int zzc;

    public zzds(zzdr zzdrVar) {
        this.zza = new zzmh(zzdrVar.zza);
        this.zzb = zzdrVar.zzc;
        this.zzc = zzdrVar.zzb;
    }

    public final String zza(com.google.ads.interactivemedia.v3.impl.zzal zzalVar, String str) {
        if (this.zzc <= 0) {
            zzeo.zzc("AdsIdentityTokenLoader: invalid parameter for gksTimeoutMs");
            return "";
        }
        this.zzb.zzg(com.google.ads.interactivemedia.v3.impl.data.zzby.EVENT_NATIVE_SIGNAL_ADS_IDENTITY_TOKEN_START, str);
        try {
            final Bundle bundle = new Bundle();
            if (zzalVar != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("x-afma-token-requester-type", zzalVar.toString());
                bundle.putBundle("extra_headers", bundle2);
            }
            zzma zzmaVar = this.zza;
            cv cvVarA = h94.a();
            cvVarA.c = false;
            cvVarA.e = new g91[]{zzoj.zza};
            final zzmh zzmhVar = (zzmh) zzmaVar;
            cvVarA.d = new lj3() { // from class: com.google.ads.interactivemedia.v3.internal.zzmd
                @Override // defpackage.lj3
                public final void accept(Object obj, Object obj2) throws RemoteException {
                    ((zzlv) ((zzmi) obj).getService()).zzf(bundle, new zzmf(zzmhVar, (i94) obj2));
                }
            };
            return (String) q86.b(((zzmh) zzmaVar).doRead(cvVarA.a()), this.zzc, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e = e;
            this.zzb.zzd(com.google.ads.interactivemedia.v3.impl.data.zzbx.ADS_IDENTITY_TOKEN_LOADER, com.google.ads.interactivemedia.v3.impl.data.zzbz.GET_ADSIDENTITY_TOKEN, e);
            this.zzb.zzg(com.google.ads.interactivemedia.v3.impl.data.zzby.EVENT_NATIVE_SIGNAL_ADS_IDENTITY_TOKEN_READY, str);
            return "";
        } catch (ExecutionException e2) {
            e = e2;
            this.zzb.zzd(com.google.ads.interactivemedia.v3.impl.data.zzbx.ADS_IDENTITY_TOKEN_LOADER, com.google.ads.interactivemedia.v3.impl.data.zzbz.GET_ADSIDENTITY_TOKEN, e);
            this.zzb.zzg(com.google.ads.interactivemedia.v3.impl.data.zzby.EVENT_NATIVE_SIGNAL_ADS_IDENTITY_TOKEN_READY, str);
            return "";
        } catch (TimeoutException e3) {
            e = e3;
            this.zzb.zzd(com.google.ads.interactivemedia.v3.impl.data.zzbx.ADS_IDENTITY_TOKEN_LOADER, com.google.ads.interactivemedia.v3.impl.data.zzbz.GET_ADSIDENTITY_TOKEN, e);
            this.zzb.zzg(com.google.ads.interactivemedia.v3.impl.data.zzby.EVENT_NATIVE_SIGNAL_ADS_IDENTITY_TOKEN_READY, str);
            return "";
        }
    }
}
