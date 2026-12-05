package com.google.ads.interactivemedia.v3.internal;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzgy {
    protected volatile Boolean zzb;
    private final zzih zze;
    private static final ConditionVariable zzc = new ConditionVariable();
    protected static volatile zzoe zza = null;
    private static volatile Random zzd = null;

    public zzgy(zzih zzihVar) {
        this.zze = zzihVar;
        zzihVar.zzk().execute(new zzgx(this));
    }

    public static final int zzd() {
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            return zze().nextInt();
        }
    }

    private static Random zze() {
        if (zzd == null) {
            synchronized (zzgy.class) {
                try {
                    if (zzd == null) {
                        zzd = new Random();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzd;
    }

    public final void zzc(int i, int i2, long j, String str, Exception exc) {
        try {
            zzc.block();
            if (!this.zzb.booleanValue() || zza == null) {
                return;
            }
            zzr zzrVarZza = zzv.zza();
            zzrVarZza.zza(this.zze.zza.getPackageName());
            zzrVarZza.zze(j);
            if (str != null) {
                zzrVarZza.zzb(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                zzrVarZza.zzf(stringWriter.toString());
                zzrVarZza.zzd(exc.getClass().getName());
            }
            zzod zzodVarZza = zza.zza(((zzv) zzrVarZza.zzan()).zzav());
            zzodVarZza.zza(i);
            if (i2 != -1) {
                zzodVarZza.zzb(i2);
            }
            zzodVarZza.zzc();
        } catch (Exception unused) {
        }
    }
}
