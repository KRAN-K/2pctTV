package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rm2 extends wb6 implements ScheduledFuture, s42, Future {
    public final z0 S;
    public final ScheduledFuture T;

    public rm2(z0 z0Var, ScheduledFuture scheduledFuture) {
        this.S = z0Var;
        this.T = scheduledFuture;
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        this.S.a(runnable, executor);
    }

    @Override // defpackage.wb6
    public final Object b() {
        return this.S;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zI = i(z);
        if (zI) {
            this.T.cancel(z);
        }
        return zI;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.T.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.S.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.T.getDelay(timeUnit);
    }

    public final boolean i(boolean z) {
        return this.S.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.S.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.S.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.S.get(j, timeUnit);
    }
}
