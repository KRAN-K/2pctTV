package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import defpackage.pr;
import defpackage.qr;
import defpackage.yg0;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzmv implements pr, qr {
    protected final zznj zza;
    private final String zzb;
    private final String zzc;
    private final LinkedBlockingQueue zzd;
    private final HandlerThread zze;

    public zzmv(Context context, String str, String str2) {
        this.zzb = str;
        this.zzc = str2;
        HandlerThread handlerThread = new HandlerThread("GassClient");
        this.zze = handlerThread;
        handlerThread.start();
        zznj zznjVar = new zznj(context, handlerThread.getLooper(), this, this, 9200000);
        this.zza = zznjVar;
        this.zzd = new LinkedBlockingQueue();
        zznjVar.checkAvailabilityAndConnect();
    }

    public static zzbc zza() {
        zzaf zzafVarZza = zzbc.zza();
        zzafVarZza.zzD(32768L);
        return (zzbc) zzafVarZza.zzan();
    }

    @Override // defpackage.pr
    public final void onConnected(Bundle bundle) {
        zzno zznoVarZzd = zzd();
        if (zznoVarZzd != null) {
            try {
                try {
                    this.zzd.put(zznoVarZzd.zze(new zznk(this.zzb, this.zzc)).zza());
                } catch (Throwable unused) {
                    this.zzd.put(zza());
                }
            } catch (InterruptedException unused2) {
            } finally {
                zzc();
                this.zze.quit();
            }
        }
    }

    @Override // defpackage.qr
    public final void onConnectionFailed(yg0 yg0Var) {
        try {
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.pr
    public final void onConnectionSuspended(int i) {
        try {
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    public final zzbc zzb(int i) {
        zzbc zzbcVar;
        try {
            zzbcVar = (zzbc) this.zzd.poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            zzbcVar = null;
        }
        return zzbcVar == null ? zza() : zzbcVar;
    }

    public final void zzc() {
        zznj zznjVar = this.zza;
        if (zznjVar != null) {
            if (zznjVar.isConnected() || this.zza.isConnecting()) {
                this.zza.disconnect();
            }
        }
    }

    public final zzno zzd() {
        try {
            return this.zza.zzp();
        } catch (DeadObjectException | IllegalStateException unused) {
            return null;
        }
    }
}
