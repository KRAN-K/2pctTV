package com.google.ads.interactivemedia.v3.internal;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
class zzsd extends zzrq.zzi {
    private static final zzrz zza;
    private static final zzsz zzd = new zzsz(zzsd.class);
    private volatile int remaining;

    @CheckForNull
    private volatile Set<Throwable> seenExceptions = null;

    static {
        Throwable th;
        zzrz zzscVar;
        zzsb zzsbVar = null;
        try {
            zzscVar = new zzsa(AtomicReferenceFieldUpdater.newUpdater(zzsd.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(zzsd.class, "remaining"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            zzscVar = new zzsc(zzsbVar);
        }
        zza = zzscVar;
        if (th != null) {
            zzd.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
    }

    public zzsd(int i) {
        this.remaining = i;
    }

    public final int zzt() {
        return zza.zza(this);
    }

    public final void zzv() {
        this.seenExceptions = null;
    }
}
