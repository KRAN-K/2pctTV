package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class vf6 implements Cloneable {
    public final xf6 R;
    public xf6 S;

    public vf6(xf6 xf6Var) {
        this.R = xf6Var;
        if (xf6Var.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.S = (xf6) xf6Var.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        if (r3 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.xf6 a() {
        /*
            r5 = this;
            xf6 r0 = r5.b()
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r0.h(r1, r2)
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            if (r3 != r1) goto L13
            goto L2d
        L13:
            if (r3 == 0) goto L2e
            xh6 r3 = defpackage.xh6.c
            java.lang.Class r4 = r0.getClass()
            ci6 r3 = r3.a(r4)
            boolean r3 = r3.c(r0)
            if (r1 == r3) goto L26
            goto L27
        L26:
            r2 = r0
        L27:
            r1 = 2
            r0.h(r1, r2)
            if (r3 == 0) goto L2e
        L2d:
            return r0
        L2e:
            ke0 r0 = new ke0
            java.lang.String r1 = "Message was missing required fields.  (Lite runtime could not determine which fields were missing)."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf6.a():xf6");
    }

    public final xf6 b() {
        if (!this.S.g()) {
            return this.S;
        }
        xf6 xf6Var = this.S;
        xf6Var.getClass();
        xh6.c.a(xf6Var.getClass()).a(xf6Var);
        xf6Var.d();
        return this.S;
    }

    public final void c() {
        if (this.S.g()) {
            return;
        }
        xf6 xf6Var = (xf6) this.R.h(4, null);
        xh6.c.a(xf6Var.getClass()).b(xf6Var, this.S);
        this.S = xf6Var;
    }

    public final Object clone() {
        vf6 vf6Var = (vf6) this.R.h(5, null);
        vf6Var.S = b();
        return vf6Var;
    }
}
