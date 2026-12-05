package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h40 {
    public boolean a;
    public g40 b;
    public boolean c;

    public final void a(g40 g40Var) {
        synchronized (this) {
            while (this.c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.b == g40Var) {
                return;
            }
            this.b = g40Var;
            if (this.a) {
                g40Var.onCancel();
            }
        }
    }
}
