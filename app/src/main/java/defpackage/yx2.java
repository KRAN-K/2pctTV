package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yx2 implements rx3 {
    public final rx R;
    public final hx S;
    public cr3 T;
    public int U;
    public boolean V;
    public long W;

    public yx2(rx rxVar) {
        this.R = rxVar;
        hx hxVarB = rxVar.b();
        this.S = hxVarB;
        cr3 cr3Var = hxVarB.R;
        this.T = cr3Var;
        this.U = cr3Var != null ? cr3Var.b : -1;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.R.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.V = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // defpackage.rx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long s(defpackage.hx r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            defpackage.xv1.f(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L6b
            boolean r3 = r8.V
            if (r3 != 0) goto L63
            cr3 r3 = r8.T
            hx r4 = r8.S
            if (r3 == 0) goto L2b
            cr3 r5 = r4.R
            if (r3 != r5) goto L23
            int r3 = r8.U
            defpackage.xv1.c(r5)
            int r5 = r5.b
            if (r3 != r5) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            long r0 = r8.W
            r2 = 1
            long r0 = r0 + r2
            rx r2 = r8.R
            boolean r0 = r2.F(r0)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            cr3 r0 = r8.T
            if (r0 != 0) goto L4c
            cr3 r0 = r4.R
            if (r0 == 0) goto L4c
            r8.T = r0
            int r0 = r0.b
            r8.U = r0
        L4c:
            long r0 = r4.S
            long r2 = r8.W
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            hx r2 = r8.S
            long r4 = r8.W
            r3 = r9
            r2.r(r3, r4, r6)
            long r9 = r8.W
            long r9 = r9 + r6
            r8.W = r9
            return r6
        L63:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L6b:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = defpackage.cd2.n(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx2.s(hx, long):long");
    }
}
