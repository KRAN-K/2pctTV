package com.google.ads.interactivemedia.v3.internal;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzdl {
    private final BlockingQueue zza;
    private final ThreadPoolExecutor zzb;
    private final ArrayDeque zzc = new ArrayDeque();
    private zzdk zzd = null;

    public zzdl() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.zza = linkedBlockingQueue;
        this.zzb = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private final void zzc() {
        zzdk zzdkVar = (zzdk) this.zzc.poll();
        this.zzd = zzdkVar;
        if (zzdkVar != null) {
            zzdkVar.executeOnExecutor(this.zzb, new Object[0]);
        }
    }

    public final void zza(zzdk zzdkVar) {
        this.zzd = null;
        zzc();
    }

    public final void zzb(zzdk zzdkVar) {
        zzdkVar.zzb(this);
        this.zzc.add(zzdkVar);
        if (this.zzd == null) {
            zzc();
        }
    }
}
