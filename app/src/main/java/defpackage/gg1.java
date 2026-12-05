package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class gg1 implements s42 {
    public final s42 R;
    public wz S;

    public gg1(s42 s42Var) {
        s42Var.getClass();
        this.R = s42Var;
    }

    public static gg1 b(s42 s42Var) {
        return s42Var instanceof gg1 ? (gg1) s42Var : new gg1(s42Var);
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        this.R.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.R.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.R.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.R.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.R.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.R.get(j, timeUnit);
    }

    public gg1() {
        this.R = f56.a(new qd1(this, 1));
    }
}
