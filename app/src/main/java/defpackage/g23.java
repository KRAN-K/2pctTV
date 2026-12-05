package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g23 extends v54 implements rf1 {
    public vw0 R;
    public int S;
    public int T;
    public long U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ long X;
    public final /* synthetic */ vw0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g23(long j, qj0 qj0Var, vw0 vw0Var) {
        super(2, qj0Var);
        this.X = j;
        this.Y = vw0Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        g23 g23Var = new g23(this.X, qj0Var, this.Y);
        g23Var.W = obj;
        return g23Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((g23) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a9 A[Catch: all -> 0x0046, PHI: r0 r8 r9 r11 r12 r13
  0x00a9: PHI (r0v15 java.lang.Object) = (r0v22 java.lang.Object), (r0v29 java.lang.Object) binds: [B:30:0x00a6, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r8v4 int) = (r8v5 int), (r8v14 int) binds: [B:30:0x00a6, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r9v4 long) = (r9v5 long), (r9v10 long) binds: [B:30:0x00a6, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r11v4 int) = (r11v5 int), (r11v13 int) binds: [B:30:0x00a6, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r12v4 vw0) = (r12v5 vw0), (r12v14 vw0) binds: [B:30:0x00a6, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r13v3 sk0) = (r13v4 sk0), (r13v15 sk0) binds: [B:30:0x00a6, B:16:0x0042] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0046, blocks: (B:29:0x008d, B:32:0x00a9, B:34:0x00ad, B:15:0x003f), top: B:57:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ad A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #0 {all -> 0x0046, blocks: (B:29:0x008d, B:32:0x00a9, B:34:0x00ad, B:15:0x003f), top: B:57:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4 A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #1 {all -> 0x0027, blocks: (B:8:0x0020, B:51:0x00f0, B:48:0x00d4), top: B:59:0x0020 }] */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ed, code lost:
    
        if (r0 == r2) goto L50;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00ed -> B:51:0x00f0). Please report as a decompilation issue!!! */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g23.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
