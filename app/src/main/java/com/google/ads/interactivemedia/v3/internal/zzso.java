package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzso implements Runnable {
    final Future zza;
    final zzsn zzb;

    public zzso(Future future, zzsn zzsnVar) {
        this.zza = future;
        this.zzb = zzsnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable thZza;
        Object obj = this.zza;
        if ((obj instanceof zztm) && (thZza = zztn.zza((zztm) obj)) != null) {
            this.zzb.zza(thZza);
            return;
        }
        try {
            this.zzb.zzb(zzsr.zzb(this.zza));
        } catch (ExecutionException e) {
            this.zzb.zza(e.getCause());
        } catch (Throwable th) {
            this.zzb.zza(th);
        }
    }

    public final String toString() {
        zzov zzovVarZza = zzow.zza(this);
        zzovVarZza.zzb(this.zzb);
        return zzovVarZza.toString();
    }
}
