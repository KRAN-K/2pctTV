package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mk0 extends c0 implements tj0 {
    public static final lk0 S = new lk0(oi1.W, fq.k0);

    public mk0() {
        super(oi1.W);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [df1, u02] */
    @Override // defpackage.c0, defpackage.kk0
    public final ik0 K(jk0 jk0Var) {
        ik0 ik0Var;
        xv1.f(jk0Var, "key");
        if (jk0Var instanceof lk0) {
            lk0 lk0Var = (lk0) jk0Var;
            jk0 jk0Var2 = this.R;
            if ((jk0Var2 == lk0Var || lk0Var.S == jk0Var2) && (ik0Var = (ik0) lk0Var.R.invoke(this)) != null) {
                return ik0Var;
            }
        } else if (oi1.W == jk0Var) {
            return this;
        }
        return null;
    }

    public abstract void T(kk0 kk0Var, Runnable runnable);

    public void U(kk0 kk0Var, Runnable runnable) {
        T(kk0Var, runnable);
    }

    public boolean V() {
        return !(this instanceof mu4);
    }

    public mk0 W(int i) {
        qi5.b(i);
        return new i32(this, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (((defpackage.ik0) r3.R.invoke(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
    
        if (defpackage.oi1.W == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        return defpackage.h21.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        return r2;
     */
    /* JADX WARN: Type inference failed for: r3v3, types: [df1, u02] */
    @Override // defpackage.c0, defpackage.kk0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.kk0 r(defpackage.jk0 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            defpackage.xv1.f(r3, r0)
            boolean r0 = r3 instanceof defpackage.lk0
            if (r0 == 0) goto L20
            lk0 r3 = (defpackage.lk0) r3
            jk0 r0 = r2.R
            if (r0 == r3) goto L15
            jk0 r1 = r3.S
            if (r1 != r0) goto L14
            goto L15
        L14:
            return r2
        L15:
            u02 r3 = r3.R
            java.lang.Object r3 = r3.invoke(r2)
            ik0 r3 = (defpackage.ik0) r3
            if (r3 == 0) goto L27
            goto L24
        L20:
            oi1 r0 = defpackage.oi1.W
            if (r0 != r3) goto L27
        L24:
            h21 r3 = defpackage.h21.R
            return r3
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk0.r(jk0):kk0");
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + sn0.b(this);
    }
}
