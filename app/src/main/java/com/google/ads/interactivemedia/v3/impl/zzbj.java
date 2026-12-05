package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.os.RemoteException;
import com.google.ads.interactivemedia.v3.impl.data.zzci;
import com.google.ads.interactivemedia.v3.impl.data.zzcj;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import com.google.ads.interactivemedia.v3.internal.zzma;
import com.google.ads.interactivemedia.v3.internal.zzmb;
import com.google.ads.interactivemedia.v3.internal.zzmh;
import com.google.ads.interactivemedia.v3.internal.zzoj;
import com.google.mlkit.common.MlKitException;
import defpackage.cv;
import defpackage.g91;
import defpackage.g94;
import defpackage.h94;
import defpackage.i94;
import defpackage.lj3;
import defpackage.nc;
import defpackage.q86;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzbj implements zzbi {
    private final zzma zza;
    private final com.google.ads.interactivemedia.v3.impl.data.zzbv zzb;

    public zzbj(Context context, com.google.ads.interactivemedia.v3.impl.data.zzbv zzbvVar) {
        this.zza = new zzmh(context);
        this.zzb = zzbvVar;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzbi
    public final zzck zza(zzcj zzcjVar) {
        g94 g94VarDoRead;
        try {
            zzci zzciVarRequestType = zzcjVar.requestType();
            zzci zzciVar = zzci.GET;
            final int i = zzciVarRequestType == zzciVar ? 0 : 1;
            final String strUrl = zzcjVar.url();
            final String strContent = zzcjVar.content();
            if (strUrl != null && (zzciVarRequestType == zzciVar || strContent != null)) {
                zzma zzmaVar = this.zza;
                if (this.zzb.isLimitedAdTracking()) {
                    g94VarDoRead = q86.d(new zzmb(8));
                } else {
                    cv cvVarA = h94.a();
                    cvVarA.e = new g91[]{zzoj.zzb};
                    cvVarA.c = false;
                    final zzmh zzmhVar = (zzmh) zzmaVar;
                    cvVarA.d = new lj3() { // from class: com.google.ads.interactivemedia.v3.internal.zzmc
                        @Override // defpackage.lj3
                        public final void accept(Object obj, Object obj2) throws RemoteException {
                            ((zzlv) ((zzmi) obj).getService()).zze(new zzlw(strUrl, i, strContent), new zzmg(zzmhVar, (i94) obj2));
                        }
                    };
                    g94VarDoRead = ((zzmh) zzmaVar).doRead(cvVarA.a());
                }
                return zzck.forResponse(zzcjVar.id(), (String) q86.b(g94VarDoRead, zzcjVar.connectionTimeoutMs() + zzcjVar.readTimeoutMs(), TimeUnit.MILLISECONDS));
            }
            return zzck.forError(zzcjVar.id(), 100);
        } catch (InterruptedException | TimeoutException unused) {
            return zzck.forError(zzcjVar.id(), MlKitException.NOT_ENOUGH_SPACE);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof zzmb) {
                return zzck.forError(zzcjVar.id(), ((zzmb) cause).zza());
            }
            return cause instanceof nc ? zzck.forError(zzcjVar.id(), MlKitException.MODEL_HASH_MISMATCH) : zzck.forError(zzcjVar.id(), 100);
        }
    }
}
