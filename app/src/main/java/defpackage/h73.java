package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h73 {
    public final g73 a;
    public final f73 b;
    public final yb0 c;
    public int d;
    public Object e;
    public final Looper f;
    public boolean g;
    public boolean h;
    public boolean i;

    public h73(f73 f73Var, g73 g73Var, qb4 qb4Var, int i, i74 i74Var, Looper looper) {
        this.b = f73Var;
        this.a = g73Var;
        this.f = looper;
        this.c = i74Var;
    }

    public final synchronized void a(long j) {
        boolean z;
        r26.g(this.g);
        r26.g(this.f.getThread() != Thread.currentThread());
        ((i74) this.c).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        while (true) {
            z = this.i;
            if (z || j <= 0) {
                break;
            }
            this.c.getClass();
            wait(j);
            ((i74) this.c).getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z) {
        this.h = z | this.h;
        this.i = true;
        notifyAll();
    }

    public final void c() {
        r26.g(!this.g);
        this.g = true;
        n71 n71Var = (n71) this.b;
        synchronized (n71Var) {
            if (!n71Var.q0 && n71Var.a0.getThread().isAlive()) {
                n71Var.Y.a(14, this).b();
                return;
            }
            qi5.g("Ignoring messages sent after release.");
            b(false);
        }
    }
}
