package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vc5 implements uu2, qu2, iu2 {
    public final Object R = new Object();
    public final int S;
    public final pi6 T;
    public int U;
    public int V;
    public int W;
    public Exception X;
    public boolean Y;

    public vc5(int i, pi6 pi6Var) {
        this.S = i;
        this.T = pi6Var;
    }

    public final void a() {
        int i = this.U + this.V + this.W;
        int i2 = this.S;
        if (i == i2) {
            Exception exc = this.X;
            pi6 pi6Var = this.T;
            if (exc == null) {
                if (this.Y) {
                    pi6Var.o();
                    return;
                } else {
                    pi6Var.n(null);
                    return;
                }
            }
            pi6Var.m(new ExecutionException(this.V + " out of " + i2 + " underlying tasks failed", this.X));
        }
    }

    @Override // defpackage.iu2
    public final void b() {
        synchronized (this.R) {
            this.W++;
            this.Y = true;
            a();
        }
    }

    @Override // defpackage.qu2
    public final void onFailure(Exception exc) {
        synchronized (this.R) {
            this.V++;
            this.X = exc;
            a();
        }
    }

    @Override // defpackage.uu2
    public final void onSuccess(Object obj) {
        synchronized (this.R) {
            this.U++;
            a();
        }
    }
}
