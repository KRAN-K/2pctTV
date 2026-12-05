package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v65 implements Runnable {
    public final w65 R;
    public final d65 S;

    public v65(w65 w65Var, d65 d65Var) {
        this.R = w65Var;
        this.S = d65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.R.d) {
            try {
                if (((v65) this.R.b.remove(this.S)) != null) {
                    u65 u65Var = (u65) this.R.c.remove(this.S);
                    if (u65Var != null) {
                        d65 d65Var = this.S;
                        gt0 gt0Var = (gt0) u65Var;
                        z62 z62VarD = z62.d();
                        Objects.toString(d65Var);
                        z62VarD.getClass();
                        gt0Var.Y.execute(new ft0(gt0Var, 0));
                    }
                } else {
                    z62 z62VarD2 = z62.d();
                    this.S.toString();
                    z62VarD2.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
