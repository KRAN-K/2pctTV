package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zz implements s42 {
    public final WeakReference R;
    public final yz S = new yz(this);

    public zz(wz wzVar) {
        this.R = new WeakReference(wzVar);
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        this.S.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        wz wzVar = (wz) this.R.get();
        boolean zCancel = this.S.cancel(z);
        if (zCancel && wzVar != null) {
            wzVar.a = null;
            wzVar.b = null;
            wzVar.c.j(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.S.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.S.R instanceof z1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.S.isDone();
    }

    public final String toString() {
        return this.S.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.S.get(j, timeUnit);
    }
}
