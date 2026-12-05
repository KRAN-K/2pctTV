package com.google.ads.interactivemedia.v3.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zztg {
    public static zztb zza(ExecutorService executorService) {
        if (executorService instanceof zztb) {
            return (zztb) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new zztf((ScheduledExecutorService) executorService) : new zztc(executorService);
    }

    public static Executor zzb() {
        return zzsh.INSTANCE;
    }
}
