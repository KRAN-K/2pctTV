package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f74 implements x12, Serializable {
    public bf1 R;
    public volatile Object S;
    public final Object T;

    public f74(bf1 bf1Var) {
        xv1.f(bf1Var, "initializer");
        this.R = bf1Var;
        this.S = v01.m0;
        this.T = this;
    }

    @Override // defpackage.x12
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.S;
        v01 v01Var = v01.m0;
        if (obj != v01Var) {
            return obj;
        }
        synchronized (this.T) {
            objInvoke = this.S;
            if (objInvoke == v01Var) {
                bf1 bf1Var = this.R;
                xv1.c(bf1Var);
                objInvoke = bf1Var.invoke();
                this.S = objInvoke;
                this.R = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this.S != v01.m0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
