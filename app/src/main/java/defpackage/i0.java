package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public static final i0 d = new i0();
    public final Runnable a;
    public final Executor b;
    public i0 c;

    public i0(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }

    public i0() {
        this.a = null;
        this.b = null;
    }
}
