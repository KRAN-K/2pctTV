package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uh1 implements ThreadFactory {
    public final String a;
    public final boolean b;
    public int c;

    public uh1(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final synchronized Thread newThread(Runnable runnable) {
        th1 th1Var;
        th1Var = new th1(this, runnable, "glide-" + this.a + "-thread-" + this.c);
        this.c = this.c + 1;
        return th1Var;
    }
}
