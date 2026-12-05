package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class y76 {
    public static m44 a(m44 m44Var) {
        if ((m44Var instanceof o44) || (m44Var instanceof n44)) {
            return m44Var;
        }
        if (m44Var instanceof Serializable) {
            return new n44(m44Var);
        }
        o44 o44Var = new o44();
        o44Var.R = m44Var;
        return o44Var;
    }

    public static kk0 b(ik0 ik0Var, jk0 jk0Var) {
        xv1.f(jk0Var, "key");
        return xv1.a(ik0Var.getKey(), jk0Var) ? h21.R : ik0Var;
    }

    public static kk0 c(ik0 ik0Var, kk0 kk0Var) {
        xv1.f(kk0Var, "context");
        return kk0Var == h21.R ? ik0Var : (kk0) kk0Var.q(ik0Var, jd0.T);
    }
}
