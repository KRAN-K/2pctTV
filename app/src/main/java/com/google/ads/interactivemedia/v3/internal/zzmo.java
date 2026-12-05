package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import defpackage.g94;
import defpackage.i94;
import defpackage.rj0;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzmo {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzf = 1;
    private final Context zzb;
    private final Executor zzc;
    private final g94 zzd;
    private final boolean zze;

    public zzmo(Context context, Executor executor, g94 g94Var, boolean z) {
        this.zzb = context;
        this.zzc = executor;
        this.zzd = g94Var;
        this.zze = z;
    }

    public static zzmo zza(final Context context, Executor executor, boolean z) {
        final i94 i94Var = new i94();
        if (z) {
            executor.execute(new Runnable() { // from class: com.google.ads.interactivemedia.v3.internal.zzmm
                @Override // java.lang.Runnable
                public final void run() {
                    i94Var.b(zzoe.zzb(context, "GLAS", null));
                }
            });
        } else {
            executor.execute(new Runnable() { // from class: com.google.ads.interactivemedia.v3.internal.zzmn
                @Override // java.lang.Runnable
                public final void run() {
                    i94Var.b(zzoe.zzc());
                }
            });
        }
        return new zzmo(context, executor, i94Var.a, z);
    }

    public static void zzg(int i) {
        zzf = i;
    }

    private final g94 zzh(final int i, long j, Exception exc, String str, Map map, String str2) {
        if (!this.zze) {
            return this.zzd.g(this.zzc, new rj0() { // from class: com.google.ads.interactivemedia.v3.internal.zzmk
                @Override // defpackage.rj0
                public final Object then(g94 g94Var) {
                    return Boolean.valueOf(g94Var.l());
                }
            });
        }
        Context context = this.zzb;
        final zzr zzrVarZza = zzv.zza();
        zzrVarZza.zza(context.getPackageName());
        zzrVarZza.zze(j);
        zzrVarZza.zzg(zzf);
        if (exc != null) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            zzrVarZza.zzf(stringWriter.toString());
            zzrVarZza.zzd(exc.getClass().getName());
        }
        if (str2 != null) {
            zzrVarZza.zzb(str2);
        }
        if (str != null) {
            zzrVarZza.zzc(str);
        }
        return this.zzd.g(this.zzc, new rj0() { // from class: com.google.ads.interactivemedia.v3.internal.zzml
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                if (!g94Var.l()) {
                    return Boolean.FALSE;
                }
                int i2 = i;
                zzod zzodVarZza = ((zzoe) g94Var.j()).zza(((zzv) zzrVarZza.zzal()).zzav());
                zzodVarZza.zza(i2);
                zzodVarZza.zzc();
                return Boolean.TRUE;
            }
        });
    }

    public final g94 zzb(int i, String str) {
        return zzh(i, 0L, null, null, null, str);
    }

    public final g94 zzc(int i, long j, Exception exc) {
        return zzh(i, j, exc, null, null, null);
    }

    public final g94 zzd(int i, long j) {
        return zzh(i, j, null, null, null, null);
    }

    public final g94 zze(int i, long j, String str) {
        return zzh(i, j, null, null, null, str);
    }

    public final g94 zzf(int i, long j, String str, Map map) {
        return zzh(i, j, null, str, null, null);
    }
}
