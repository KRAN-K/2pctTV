package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ud6 extends vi5 implements ScheduledFuture, s42, Future {
    public final oc6 U;
    public final ScheduledFuture V;

    public ud6(oc6 oc6Var, ScheduledFuture scheduledFuture) {
        this.U = oc6Var;
        this.V = scheduledFuture;
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        this.U.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zCancel = this.U.cancel(z);
        if (zCancel) {
            this.V.cancel(z);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.V.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.U.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.V.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.U.S instanceof ec6;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.U.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.U.get(j, timeUnit);
    }
}
