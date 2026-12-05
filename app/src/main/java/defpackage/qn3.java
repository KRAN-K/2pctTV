package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qn3 extends v54 implements rf1 {
    public long R;
    public int S;
    public List T;
    public int U;
    public final /* synthetic */ pn3 V;
    public final /* synthetic */ rn3 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn3(pn3 pn3Var, rn3 rn3Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = pn3Var;
        this.W = rn3Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new qn3(this.V, this.W, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((qn3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[PHI: r3 r9 r15
  0x0051: PHI (r3v2 int) = (r3v3 int), (r3v7 int) binds: [B:14:0x004e, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r9v1 long) = (r9v2 long), (r9v6 long) binds: [B:14:0x004e, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r15v9 java.lang.Object) = (r15v16 java.lang.Object), (r15v0 java.lang.Object) binds: [B:14:0x004e, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x005a  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x006e A[PHI: r3 r9 r11
  0x006e: PHI (r3v4 int) = (r3v2 int), (r3v6 int) binds: [B:19:0x005b, B:23:0x006c] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r9v3 long) = (r9v1 long), (r9v5 long) binds: [B:19:0x005b, B:23:0x006c] A[DONT_GENERATE, DONT_INLINE]
  0x006e: PHI (r11v4 java.util.List) = (r11v1 java.util.List), (r11v5 java.util.List) binds: [B:19:0x005b, B:23:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005b -> B:24:0x006e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0069 -> B:23:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            pn3 r0 = r14.V
            java.util.ArrayList r1 = r0.g
            tk0 r2 = defpackage.tk0.R
            int r3 = r14.U
            r4 = 0
            r5 = 0
            rn3 r6 = r14.W
            r7 = 2
            r8 = 1
            if (r3 == 0) goto L2e
            if (r3 == r8) goto L26
            if (r3 != r7) goto L1e
            int r3 = r14.S
            long r9 = r14.R
            java.util.List r11 = r14.T
            defpackage.o56.d(r15)
            goto L6c
        L1e:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L26:
            int r3 = r14.S
            long r9 = r14.R
            defpackage.o56.d(r15)
            goto L51
        L2e:
            defpackage.o56.d(r15)
            j21 r15 = defpackage.j21.R
            r9 = 500(0x1f4, double:2.47E-321)
            r3 = r4
        L36:
            r11 = 5
            if (r3 >= r11) goto L72
            zq0 r15 = defpackage.jw0.b
            q3 r11 = new q3
            r12 = 18
            r11.<init>(r6, r0, r5, r12)
            r14.T = r5
            r14.R = r9
            r14.S = r3
            r14.U = r8
            java.lang.Object r15 = defpackage.l46.g(r15, r11, r14)
            if (r15 != r2) goto L51
            goto L6b
        L51:
            r11 = r15
            java.util.List r11 = (java.util.List) r11
            boolean r15 = r11.isEmpty()
            if (r15 == 0) goto L71
            r15 = 4
            if (r3 >= r15) goto L6e
            r14.T = r11
            r14.R = r9
            r14.S = r3
            r14.U = r7
            java.lang.Object r15 = defpackage.x86.a(r9, r14)
            if (r15 != r2) goto L6c
        L6b:
            return r2
        L6c:
            long r12 = (long) r7
            long r9 = r9 * r12
        L6e:
            r15 = r11
            int r3 = r3 + r8
            goto L36
        L71:
            r15 = r11
        L72:
            boolean r2 = r15.isEmpty()
            if (r2 != 0) goto La2
            r1.clear()
            r1.addAll(r15)
            sn3 r15 = r0.k
            if (r15 == 0) goto L86
            r15.notifyDataSetChanged()
            goto La4
        L86:
            java.util.List r15 = r6.a
            int r15 = r15.indexOf(r0)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r15)
            int r15 = r0.intValue()
            if (r15 < 0) goto L98
            r5 = r0
        L98:
            if (r5 == 0) goto La4
            int r15 = r5.intValue()
            r6.notifyItemChanged(r15)
            goto La4
        La2:
            r0.h = r4
        La4:
            pu4 r15 = defpackage.pu4.a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
