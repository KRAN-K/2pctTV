package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vj1 extends mk0 implements et0 {
    public final Handler T;
    public final boolean U;
    public final vj1 V;

    public vj1(Handler handler, boolean z) {
        this.T = handler;
        this.U = z;
        this.V = z ? this : new vj1(handler, true);
    }

    @Override // defpackage.et0
    public final ow0 E(long j, final ub4 ub4Var, kk0 kk0Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.T.postDelayed(ub4Var, j)) {
            return new ow0() { // from class: uj1
                @Override // defpackage.ow0
                public final void e() {
                    this.R.T.removeCallbacks(ub4Var);
                }
            };
        }
        X(kk0Var, ub4Var);
        return wq2.R;
    }

    @Override // defpackage.et0
    public final void G(long j, f40 f40Var) {
        lg1 lg1Var = new lg1(f40Var, this, 8);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.T.postDelayed(lg1Var, j)) {
            f40Var.w(new z5(this, lg1Var, 7));
        } else {
            X(f40Var.V, lg1Var);
        }
    }

    @Override // defpackage.mk0
    public final void T(kk0 kk0Var, Runnable runnable) {
        if (this.T.post(runnable)) {
            return;
        }
        X(kk0Var, runnable);
    }

    @Override // defpackage.mk0
    public final boolean V() {
        return (this.U && xv1.a(Looper.myLooper(), this.T.getLooper())) ? false : true;
    }

    public final void X(kk0 kk0Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        dx1 dx1Var = (dx1) kk0Var.K(df6.Y);
        if (dx1Var != null) {
            dx1Var.d(cancellationException);
        }
        jw0.b.T(kk0Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vj1)) {
            return false;
        }
        vj1 vj1Var = (vj1) obj;
        return vj1Var.T == this.T && vj1Var.U == this.U;
    }

    public final int hashCode() {
        return System.identityHashCode(this.T) ^ (this.U ? 1231 : 1237);
    }

    @Override // defpackage.mk0
    public final String toString() {
        vj1 vj1Var;
        String str;
        yr0 yr0Var = jw0.a;
        vj1 vj1Var2 = r72.a;
        if (this == vj1Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                vj1Var = vj1Var2.V;
            } catch (UnsupportedOperationException unused) {
                vj1Var = null;
            }
            str = this == vj1Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.T.toString();
        return this.U ? t00.p(string, ".immediate") : string;
    }
}
