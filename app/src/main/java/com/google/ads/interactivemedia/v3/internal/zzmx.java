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
final class zzmx implements pr, qr {
    protected final zznj zza;
    private final String zzb;
    private final String zzc;
    private final LinkedBlockingQueue zzd;
    private final HandlerThread zze;
    private final zzmo zzf;
    private final long zzg;
    private final int zzh;

    public zzmx(Context context, int i, int i2, String str, String str2, String str3, zzmo zzmoVar) {
        this.zzb = str;
        this.zzh = i2;
        this.zzc = str2;
        this.zzf = zzmoVar;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.zze = handlerThread;
        handlerThread.start();
        this.zzg = System.currentTimeMillis();
        zznj zznjVar = new zznj(context, handlerThread.getLooper(), this, this, 19621000);
        this.zza = zznjVar;
        this.zzd = new LinkedBlockingQueue();
        zznjVar.checkAvailabilityAndConnect();
    }

    public static zznv zza() {
        return new zznv(null, 1);
    }

    private final void zze(int i, long j, Exception exc) {
        this.zzf.zzc(i, System.currentTimeMillis() - j, exc);
    }

    @Override // defpackage.pr
    public final void onConnected(Bundle bundle) {
        zzno zznoVarZzd = zzd();
        if (zznoVarZzd != null) {
            try {
                zznv zznvVarZzf = zznoVarZzd.zzf(new zznt(1, this.zzh, this.zzb, this.zzc));
                zze(5011, this.zzg, null);
                this.zzd.put(zznvVarZzf);
            } catch (Throwable th) {
                try {
                    zze(2010, this.zzg, new Exception(th));
                } finally {
                    zzc();
                    this.zze.quit();
                }
            }
        }
    }

    @Override // defpackage.qr
    public final void onConnectionFailed(yg0 yg0Var) {
        try {
            zze(4012, this.zzg, null);
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.pr
    public final void onConnectionSuspended(int i) {
        try {
            zze(4011, this.zzg, null);
            this.zzd.put(zza());
        } catch (InterruptedException unused) {
        }
    }

    public final zznv zzb(int i) {
        zznv zznvVar;
        try {
            zznvVar = (zznv) this.zzd.poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            zze(2009, this.zzg, e);
            zznvVar = null;
        }
        zze(3004, this.zzg, null);
        if (zznvVar != null) {
            if (zznvVar.zzc == 7) {
                zzmo.zzg(3);
            } else {
                zzmo.zzg(2);
            }
        }
        return zznvVar == null ? zza() : zznvVar;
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
