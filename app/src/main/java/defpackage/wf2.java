package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wf2 implements oa2 {
    public boolean R;
    public long S;
    public long T;
    public final Object U;
    public Object V;

    public wf2(s4 s4Var) {
        this.U = new Handler(Looper.getMainLooper());
        this.V = s4Var;
    }

    public void a(long j) {
        this.S = j;
        if (this.R) {
            ((i74) ((yb0) this.U)).getClass();
            this.T = SystemClock.elapsedRealtime();
        }
    }

    @Override // defpackage.oa2
    public void b(gz2 gz2Var) {
        if (this.R) {
            a(k());
        }
        this.V = gz2Var;
    }

    public void c() {
        if (this.R) {
            return;
        }
        ((i74) ((yb0) this.U)).getClass();
        this.T = SystemClock.elapsedRealtime();
        this.R = true;
    }

    @Override // defpackage.oa2
    public gz2 j() {
        return (gz2) this.V;
    }

    @Override // defpackage.oa2
    public long k() {
        long j = this.S;
        if (!this.R) {
            return j;
        }
        ((i74) ((yb0) this.U)).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.T;
        gz2 gz2Var = (gz2) this.V;
        return (gz2Var.a == 1.0f ? lw4.Q(jElapsedRealtime) : jElapsedRealtime * ((long) gz2Var.c)) + j;
    }

    public wf2(yb0 yb0Var) {
        this.U = yb0Var;
        this.V = gz2.d;
    }
}
