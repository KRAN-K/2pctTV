package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class mb6 {
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:38:0x009b, B:39:0x009c, B:40:0x00a3, B:20:0x0049, B:23:0x0050), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:38:0x009b, B:39:0x009c, B:40:0x00a3, B:20:0x0049, B:23:0x0050), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:38:0x009b, B:39:0x009c, B:40:0x00a3, B:20:0x0049, B:23:0x0050), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0093 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:38:0x009b, B:39:0x009c, B:40:0x00a3, B:20:0x0049, B:23:0x0050), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009c A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x002f, B:24:0x005a, B:28:0x006e, B:30:0x0076, B:32:0x007c, B:34:0x0082, B:37:0x0093, B:38:0x009b, B:39:0x009c, B:40:0x00a3, B:20:0x0049, B:23:0x0050), top: B:55:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        if (r2.a(r11, r0) == r1) goto L36;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0090 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.lb1 r8, defpackage.hb3 r9, boolean r10, defpackage.sj0 r11) {
        /*
            boolean r0 = r11 instanceof defpackage.nb1
            if (r0 == 0) goto L13
            r0 = r11
            nb1 r0 = (defpackage.nb1) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            nb1 r0 = new nb1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.V
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.W
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L41
            if (r2 != r4) goto L39
            boolean r10 = r0.U
            jx r8 = r0.T
            ng3 r9 = r0.S
            lb1 r2 = r0.R
            defpackage.o56.d(r11)     // Catch: java.lang.Throwable -> L36
        L32:
            r7 = r2
            r2 = r8
            r8 = r7
            goto L5a
        L36:
            r8 = move-exception
            goto Lac
        L39:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L41:
            boolean r10 = r0.U
            jx r8 = r0.T
            ng3 r9 = r0.S
            lb1 r2 = r0.R
            defpackage.o56.d(r11)     // Catch: java.lang.Throwable -> L36
            goto L6e
        L4d:
            defpackage.o56.d(r11)
            mx r11 = r9.U     // Catch: java.lang.Throwable -> L36
            r11.getClass()     // Catch: java.lang.Throwable -> L36
            jx r2 = new jx     // Catch: java.lang.Throwable -> L36
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L36
        L5a:
            r0.R = r8     // Catch: java.lang.Throwable -> L36
            r0.S = r9     // Catch: java.lang.Throwable -> L36
            r0.T = r2     // Catch: java.lang.Throwable -> L36
            r0.U = r10     // Catch: java.lang.Throwable -> L36
            r0.W = r5     // Catch: java.lang.Throwable -> L36
            java.lang.Object r11 = r2.a(r0)     // Catch: java.lang.Throwable -> L36
            if (r11 != r1) goto L6b
            goto L92
        L6b:
            r7 = r2
            r2 = r8
            r8 = r7
        L6e:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L36
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r11 == 0) goto La4
            java.lang.Object r11 = r8.R     // Catch: java.lang.Throwable -> L36
            y11 r6 = defpackage.ox.p     // Catch: java.lang.Throwable -> L36
            if (r11 == r6) goto L9c
            r8.R = r6     // Catch: java.lang.Throwable -> L36
            y11 r6 = defpackage.ox.l     // Catch: java.lang.Throwable -> L36
            if (r11 == r6) goto L93
            r0.R = r2     // Catch: java.lang.Throwable -> L36
            r0.S = r9     // Catch: java.lang.Throwable -> L36
            r0.T = r8     // Catch: java.lang.Throwable -> L36
            r0.U = r10     // Catch: java.lang.Throwable -> L36
            r0.W = r4     // Catch: java.lang.Throwable -> L36
            java.lang.Object r11 = r2.a(r11, r0)     // Catch: java.lang.Throwable -> L36
            if (r11 != r1) goto L32
        L92:
            return r1
        L93:
            mx r8 = r8.T     // Catch: java.lang.Throwable -> L36
            java.lang.Throwable r8 = r8.p()     // Catch: java.lang.Throwable -> L36
            int r11 = defpackage.kz3.a     // Catch: java.lang.Throwable -> L36
            throw r8     // Catch: java.lang.Throwable -> L36
        L9c:
            java.lang.String r8 = "`hasNext()` has not been invoked"
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L36
            r11.<init>(r8)     // Catch: java.lang.Throwable -> L36
            throw r11     // Catch: java.lang.Throwable -> L36
        La4:
            if (r10 == 0) goto La9
            r9.d(r3)
        La9:
            pu4 r8 = defpackage.pu4.a
            return r8
        Lac:
            throw r8     // Catch: java.lang.Throwable -> Lad
        Lad:
            r11 = move-exception
            if (r10 == 0) goto Lc6
            boolean r10 = r8 instanceof java.util.concurrent.CancellationException
            if (r10 == 0) goto Lb7
            r3 = r8
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        Lb7:
            if (r3 != 0) goto Lc3
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r10 = "Channel was consumed, consumer had failed"
            r3.<init>(r10)
            r3.initCause(r8)
        Lc3:
            r9.d(r3)
        Lc6:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb6.a(lb1, hb3, boolean, sj0):java.lang.Object");
    }

    public static final Object b(qp3 qp3Var, qp3 qp3Var2, rf1 rf1Var) {
        Object ie0Var;
        Object objS;
        try {
            ft4.b(2, rf1Var);
            ie0Var = rf1Var.invoke(qp3Var2, qp3Var);
        } catch (Throwable th) {
            ie0Var = new ie0(false, th);
        }
        tk0 tk0Var = tk0.R;
        if (ie0Var == tk0Var || (objS = qp3Var.S(ie0Var)) == ki5.b) {
            return tk0Var;
        }
        if (objS instanceof ie0) {
            throw ((ie0) objS).a;
        }
        return ki5.c(objS);
    }
}
