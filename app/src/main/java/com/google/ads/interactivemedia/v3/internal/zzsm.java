package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzsm extends zzsk implements zzta {
    @Override // com.google.ads.interactivemedia.v3.internal.zzsk
    public /* bridge */ /* synthetic */ Future zzb() {
        throw null;
    }

    public abstract zzta zzc();

    @Override // com.google.ads.interactivemedia.v3.internal.zzta
    public final void zzm(Runnable runnable, Executor executor) {
        zzc().zzm(runnable, executor);
    }
}
