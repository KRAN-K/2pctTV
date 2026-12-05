package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h21 implements kk0, Serializable {
    public static final h21 R = new h21();

    @Override // defpackage.kk0
    public final kk0 J(kk0 kk0Var) {
        xv1.f(kk0Var, "context");
        return kk0Var;
    }

    @Override // defpackage.kk0
    public final ik0 K(jk0 jk0Var) {
        xv1.f(jk0Var, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // defpackage.kk0
    public final kk0 r(jk0 jk0Var) {
        xv1.f(jk0Var, "key");
        return this;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // defpackage.kk0
    public final Object q(Object obj, rf1 rf1Var) {
        return obj;
    }
}
