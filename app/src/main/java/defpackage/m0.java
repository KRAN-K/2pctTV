package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements Runnable {
    public final du3 R;
    public final s42 S;

    public m0(du3 du3Var, s42 s42Var) {
        this.R = du3Var;
        this.S = s42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.R.R != this) {
            return;
        }
        if (z0.W.b(this.R, this, z0.h(this.S))) {
            z0.e(this.R, false);
        }
    }
}
