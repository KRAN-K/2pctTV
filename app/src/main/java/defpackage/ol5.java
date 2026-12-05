package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ol5 implements Cloneable {
    public final rl5 R;
    public rl5 S;

    public ol5(rl5 rl5Var) {
        this.R = rl5Var;
        if (rl5Var.b()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.S = (rl5) rl5Var.d(4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0026, code lost:
    
        if (r1 != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.rl5 a() {
        /*
            r3 = this;
            rl5 r0 = r3.b()
            r1 = 1
            java.lang.Object r2 = r0.d(r1)
            java.lang.Byte r2 = (java.lang.Byte) r2
            byte r2 = r2.byteValue()
            if (r2 != r1) goto L12
            goto L28
        L12:
            if (r2 == 0) goto L29
            gp5 r1 = defpackage.gp5.c
            java.lang.Class r2 = r0.getClass()
            mp5 r1 = r1.a(r2)
            boolean r1 = r1.c(r0)
            r2 = 2
            r0.d(r2)
            if (r1 == 0) goto L29
        L28:
            return r0
        L29:
            ke0 r0 = new ke0
            java.lang.String r1 = "Message was missing required fields.  (Lite runtime could not determine which fields were missing)."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol5.a():rl5");
    }

    public final rl5 b() {
        if (!this.S.b()) {
            return this.S;
        }
        rl5 rl5Var = this.S;
        rl5Var.getClass();
        gp5.c.a(rl5Var.getClass()).a(rl5Var);
        rl5Var.i();
        return this.S;
    }

    public final void c() {
        if (this.S.b()) {
            return;
        }
        rl5 rl5Var = (rl5) this.R.d(4);
        gp5.c.a(rl5Var.getClass()).b(rl5Var, this.S);
        this.S = rl5Var;
    }

    public final Object clone() {
        ol5 ol5Var = (ol5) this.R.d(5);
        ol5Var.S = b();
        return ol5Var;
    }
}
