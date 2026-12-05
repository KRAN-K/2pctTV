package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p11 extends ea6 {
    public final /* synthetic */ ea6 a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public p11(ea6 ea6Var, ThreadPoolExecutor threadPoolExecutor) {
        this.a = ea6Var;
        this.b = threadPoolExecutor;
    }

    @Override // defpackage.ea6
    public final void b(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.ea6
    public final void c(r74 r74Var) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.c(r74Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
