package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class no5 implements Callable {
    public final sm5 a;
    public final sb6 b;

    public no5(sm5 sm5Var, sb6 sb6Var) {
        this.a = sm5Var;
        this.b = sb6Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws ExecutionException, InterruptedException {
        Future future = this.a.k;
        if (future != null) {
            future.get();
        }
        uc5 uc5Var = this.a.j;
        if (uc5Var == null) {
            return null;
        }
        try {
            synchronized (this.b) {
                try {
                    sb6 sb6Var = this.b;
                    byte[] bArrB = uc5Var.b();
                    sb6Var.c(bArrB, bArrB.length, bb5.a());
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        } catch (NullPointerException | tb5 unused) {
            return null;
        }
    }
}
