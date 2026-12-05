package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.os.SystemClock;
import defpackage.di1;
import defpackage.kl2;
import defpackage.n95;
import defpackage.p94;
import defpackage.q94;
import defpackage.qu2;
import defpackage.r94;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzva {
    private final q94 zza;
    private final AtomicLong zzb = new AtomicLong(-1);

    public zzva(Context context, String str) {
        this.zza = new n95(context, n95.a, new r94("mlkit:natural_language"), di1.c);
    }

    public static zzva zza(Context context) {
        return new zzva(context, "mlkit:natural_language");
    }

    public final /* synthetic */ void zzb(long j, Exception exc) {
        this.zzb.set(j);
    }

    public final synchronized void zzc(int i, int i2, long j, long j2) {
        AtomicLong atomicLong = this.zzb;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.zzb.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        ((n95) this.zza).c(new p94(0, Arrays.asList(new kl2(24605, i2, 0, j, j2, null, null, 0, -1)))).d(new qu2() { // from class: com.google.android.gms.internal.mlkit_translate.zzuz
            @Override // defpackage.qu2
            public final void onFailure(Exception exc) {
                this.zza.zzb(jElapsedRealtime, exc);
            }
        });
    }
}
