package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gc6 {
    public static final gc6 d = new gc6();
    public final Runnable a;
    public final Executor b;
    public gc6 c;

    public gc6() {
        this.a = null;
        this.b = null;
    }

    public gc6(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
