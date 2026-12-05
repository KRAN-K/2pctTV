package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements Runnable {
    public final eu3 R;
    public final s42 S;

    public n0(eu3 eu3Var, s42 s42Var) {
        this.R = eu3Var;
        this.S = s42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.R.R != this) {
            return;
        }
        if (a1.W.b(this.R, this, a1.f(this.S))) {
            a1.c(this.R);
        }
    }
}
