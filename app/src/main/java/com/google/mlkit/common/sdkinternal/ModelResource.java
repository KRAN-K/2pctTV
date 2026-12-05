package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.MlKitException;
import defpackage.bf6;
import defpackage.eg5;
import defpackage.fd6;
import defpackage.g94;
import defpackage.i40;
import defpackage.i94;
import defpackage.j40;
import defpackage.k26;
import defpackage.pi6;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ModelResource {
    protected final TaskQueue taskQueue;
    private final AtomicInteger zza;
    private final AtomicBoolean zzb;

    public ModelResource() {
        this.zza = new AtomicInteger(0);
        this.zzb = new AtomicBoolean(false);
        this.taskQueue = new TaskQueue();
    }

    public <T> g94 callAfterLoad(final Executor executor, final Callable<T> callable, final i40 i40Var) {
        k26.k(this.zza.get() > 0);
        if (((eg5) i40Var).a.k()) {
            pi6 pi6Var = new pi6();
            pi6Var.o();
            return pi6Var;
        }
        final j40 j40Var = new j40();
        final i94 i94Var = new i94(j40Var.a);
        this.taskQueue.submit(new Executor() { // from class: com.google.mlkit.common.sdkinternal.zzm
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e) {
                    if (((eg5) i40Var).a.k()) {
                        j40Var.a();
                    } else {
                        i94Var.a(e);
                    }
                    throw e;
                }
            }
        }, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzn
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(i40Var, j40Var, callable, i94Var);
            }
        });
        return i94Var.a;
    }

    public boolean isLoaded() {
        return this.zzb.get();
    }

    public abstract void load() throws MlKitException;

    public void pin() {
        this.zza.incrementAndGet();
    }

    public abstract void release();

    public void unpin(Executor executor) {
        unpinWithTask(executor);
    }

    public g94 unpinWithTask(Executor executor) {
        k26.k(this.zza.get() > 0);
        final i94 i94Var = new i94();
        this.taskQueue.submit(executor, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzl
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(i94Var);
            }
        });
        return i94Var.a;
    }

    public final void zza(i40 i40Var, j40 j40Var, Callable callable, i94 i94Var) {
        eg5 eg5Var = (eg5) i40Var;
        try {
            if (eg5Var.a.k()) {
                j40Var.a();
                return;
            }
            try {
                if (!this.zzb.get()) {
                    load();
                    this.zzb.set(true);
                }
                if (((eg5) i40Var).a.k()) {
                    j40Var.a();
                    return;
                }
                Object objCall = callable.call();
                if (((eg5) i40Var).a.k()) {
                    j40Var.a();
                } else {
                    i94Var.b(objCall);
                }
            } catch (RuntimeException e) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e);
            }
        } catch (Exception e2) {
            if (eg5Var.a.k()) {
                j40Var.a();
            } else {
                i94Var.a(e2);
            }
        }
    }

    public final void zzb(i94 i94Var) {
        int iDecrementAndGet = this.zza.decrementAndGet();
        k26.k(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            release();
            this.zzb.set(false);
        }
        fd6.R.clear();
        bf6.a.clear();
        i94Var.b(null);
    }

    public ModelResource(TaskQueue taskQueue) {
        this.zza = new AtomicInteger(0);
        this.zzb = new AtomicBoolean(false);
        this.taskQueue = taskQueue;
    }
}
