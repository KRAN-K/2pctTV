package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.mlkit.common.MlKitException;
import defpackage.g94;
import defpackage.i94;
import defpackage.lf5;
import defpackage.rj0;
import defpackage.ui3;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class MLTaskExecutor {
    private static final Object zza = new Object();
    private static MLTaskExecutor zzb;
    private final Handler zzc;

    private MLTaskExecutor(Looper looper) {
        ui3 ui3Var = new ui3(looper);
        Looper.getMainLooper();
        this.zzc = ui3Var;
    }

    public static MLTaskExecutor getInstance() {
        MLTaskExecutor mLTaskExecutor;
        synchronized (zza) {
            try {
                if (zzb == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    zzb = new MLTaskExecutor(handlerThread.getLooper());
                }
                mLTaskExecutor = zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mLTaskExecutor;
    }

    public static Executor workerThreadExecutor() {
        return zzh.zza;
    }

    public Handler getHandler() {
        return this.zzc;
    }

    public <ResultT> g94 scheduleCallable(final Callable<ResultT> callable) {
        final i94 i94Var = new i94();
        scheduleRunnable(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzf
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                i94 i94Var2 = i94Var;
                try {
                    i94Var2.b(callable2.call());
                } catch (MlKitException e) {
                    i94Var2.a(e);
                } catch (Exception e2) {
                    i94Var2.a(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e2));
                }
            }
        });
        return i94Var.a;
    }

    public void scheduleRunnable(Runnable runnable) {
        workerThreadExecutor().execute(runnable);
    }

    public void scheduleRunnableDelayed(Runnable runnable, long j) {
        this.zzc.postDelayed(runnable, j);
    }

    public <ResultT> g94 scheduleTaskCallable(Callable<g94> callable) {
        return scheduleCallable(callable).h(lf5.R, new rj0() { // from class: com.google.mlkit.common.sdkinternal.zzg
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                return (g94) g94Var.j();
            }
        });
    }
}
