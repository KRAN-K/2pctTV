package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 implements ik0 {
    public final jk0 R;

    public c0(jk0 jk0Var) {
        this.R = jk0Var;
    }

    @Override // defpackage.kk0
    public final kk0 J(kk0 kk0Var) {
        return y76.c(this, kk0Var);
    }

    @Override // defpackage.kk0
    public ik0 K(jk0 jk0Var) {
        xv1.f(jk0Var, "key");
        if (xv1.a(getKey(), jk0Var)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.ik0
    public final jk0 getKey() {
        return this.R;
    }

    @Override // defpackage.kk0
    public final Object q(Object obj, rf1 rf1Var) {
        return rf1Var.invoke(obj, this);
    }

    @Override // defpackage.kk0
    public kk0 r(jk0 jk0Var) {
        return y76.b(this, jk0Var);
    }
}
