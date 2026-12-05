package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zq0 extends z51 implements Executor {
    public static final zq0 T = new zq0();
    public static final mk0 U;

    static {
        tu4 tu4Var = tu4.T;
        int i = f84.a;
        if (64 >= i) {
            i = 64;
        }
        U = tu4Var.W(b86.c(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // defpackage.mk0
    public final void T(kk0 kk0Var, Runnable runnable) {
        U.T(kk0Var, runnable);
    }

    @Override // defpackage.mk0
    public final void U(kk0 kk0Var, Runnable runnable) {
        U.U(kk0Var, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        T(h21.R, runnable);
    }

    @Override // defpackage.mk0
    public final String toString() {
        return "Dispatchers.IO";
    }
}
