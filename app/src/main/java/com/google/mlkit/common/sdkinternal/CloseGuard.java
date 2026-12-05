package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import defpackage.c50;
import defpackage.f36;
import defpackage.g94;
import defpackage.he6;
import defpackage.jl2;
import defpackage.n22;
import defpackage.u26;
import defpackage.v06;
import defpackage.w26;
import defpackage.yb4;
import defpackage.ye6;
import java.io.Closeable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CloseGuard implements Closeable {
    public static final int API_TRANSLATE = 1;
    private final AtomicBoolean zza = new AtomicBoolean();
    private final String zzb;
    private final Cleaner.Cleanable zzc;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class Factory {
        private final Cleaner zza;

        public Factory(Cleaner cleaner) {
            this.zza = cleaner;
        }

        public CloseGuard create(Object obj, int i, Runnable runnable) {
            return new CloseGuard(obj, i, this.zza, runnable, ye6.d());
        }
    }

    public CloseGuard(Object obj, final int i, Cleaner cleaner, final Runnable runnable, final he6 he6Var) {
        this.zzb = obj.toString();
        this.zzc = cleaner.register(obj, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zze
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.zza.zza(i, he6Var, runnable);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.zza.set(true);
        this.zzc.clean();
    }

    public final void zza(int i, he6 he6Var, Runnable runnable) throws Throwable {
        u26 u26Var;
        String strA;
        if (!this.zza.get()) {
            String str = this.zzb;
            Locale locale = Locale.ENGLISH;
            Log.e("MlKitCloseGuard", str + " has not been closed");
            jl2 jl2Var = new jl2();
            yb4 yb4Var = new yb4(9, false);
            u26[] u26VarArrValues = u26.values();
            int length = u26VarArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    u26Var = u26.UNKNOWN;
                    break;
                }
                u26Var = u26VarArrValues[i2];
                if (u26Var.R == i) {
                    break;
                } else {
                    i2++;
                }
            }
            yb4Var.S = u26Var;
            jl2Var.f = new w26(yb4Var);
            v06 v06Var = new v06(jl2Var);
            f36 f36Var = f36.HANDLE_LEAKED;
            g94 g94Var = he6Var.e;
            if (g94Var.l()) {
                strA = (String) g94Var.j();
            } else {
                strA = n22.c.a(he6Var.g);
            }
            MLTaskExecutor.workerThreadExecutor().execute(new c50(he6Var, v06Var, f36Var, strA, 4, false));
        }
        runnable.run();
    }
}
