package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hx1 implements s42 {
    public final eu3 R = new eu3();

    public hx1(gx1 gx1Var) {
        gx1Var.P(false, true, new rv1(new y(this, 4)));
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        this.R.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.R.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.R.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.R.R instanceof e0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.R.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.R.get(j, timeUnit);
    }
}
