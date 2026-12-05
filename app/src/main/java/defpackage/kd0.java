package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kd0 implements kk0, Serializable {
    public final kk0 R;
    public final ik0 S;

    public kd0(ik0 ik0Var, kk0 kk0Var) {
        xv1.f(kk0Var, "left");
        xv1.f(ik0Var, "element");
        this.R = kk0Var;
        this.S = ik0Var;
    }

    @Override // defpackage.kk0
    public final kk0 J(kk0 kk0Var) {
        xv1.f(kk0Var, "context");
        return kk0Var == h21.R ? this : (kk0) kk0Var.q(this, jd0.T);
    }

    @Override // defpackage.kk0
    public final ik0 K(jk0 jk0Var) {
        xv1.f(jk0Var, "key");
        kd0 kd0Var = this;
        while (true) {
            ik0 ik0VarK = kd0Var.S.K(jk0Var);
            if (ik0VarK != null) {
                return ik0VarK;
            }
            kk0 kk0Var = kd0Var.R;
            if (!(kk0Var instanceof kd0)) {
                return kk0Var.K(jk0Var);
            }
            kd0Var = (kd0) kk0Var;
        }
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this == obj) {
            return true;
        }
        if (obj instanceof kd0) {
            kd0 kd0Var = (kd0) obj;
            int i = 2;
            kd0 kd0Var2 = kd0Var;
            int i2 = 2;
            while (true) {
                kk0 kk0Var = kd0Var2.R;
                kd0Var2 = kk0Var instanceof kd0 ? (kd0) kk0Var : null;
                if (kd0Var2 == null) {
                    break;
                }
                i2++;
            }
            kd0 kd0Var3 = this;
            while (true) {
                kk0 kk0Var2 = kd0Var3.R;
                kd0Var3 = kk0Var2 instanceof kd0 ? (kd0) kk0Var2 : null;
                if (kd0Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                kd0 kd0Var4 = this;
                while (true) {
                    ik0 ik0Var = kd0Var4.S;
                    if (!xv1.a(kd0Var.K(ik0Var.getKey()), ik0Var)) {
                        zA = false;
                        break;
                    }
                    kk0 kk0Var3 = kd0Var4.R;
                    if (!(kk0Var3 instanceof kd0)) {
                        xv1.d(kk0Var3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        ik0 ik0Var2 = (ik0) kk0Var3;
                        zA = xv1.a(kd0Var.K(ik0Var2.getKey()), ik0Var2);
                        break;
                    }
                    kd0Var4 = (kd0) kk0Var3;
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.S.hashCode() + this.R.hashCode();
    }

    @Override // defpackage.kk0
    public final Object q(Object obj, rf1 rf1Var) {
        return rf1Var.invoke(this.R.q(obj, rf1Var), this.S);
    }

    @Override // defpackage.kk0
    public final kk0 r(jk0 jk0Var) {
        xv1.f(jk0Var, "key");
        ik0 ik0Var = this.S;
        ik0 ik0VarK = ik0Var.K(jk0Var);
        kk0 kk0Var = this.R;
        if (ik0VarK != null) {
            return kk0Var;
        }
        kk0 kk0VarR = kk0Var.r(jk0Var);
        if (kk0VarR == kk0Var) {
            return this;
        }
        return kk0VarR == h21.R ? ik0Var : new kd0(ik0Var, kk0VarR);
    }

    public final String toString() {
        return "[" + ((String) q("", jd0.S)) + ']';
    }
}
