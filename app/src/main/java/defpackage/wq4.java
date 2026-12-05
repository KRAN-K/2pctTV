package defpackage;

import org.clipbox.player.tv.TvPremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wq4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ TvPremiumActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wq4(TvPremiumActivity tvPremiumActivity, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = tvPremiumActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new wq4(this.T, qj0Var, 0);
            case 1:
                return new wq4(this.T, qj0Var, 1);
            default:
                return new wq4(this.T, qj0Var, 2);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((wq4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 1:
                ((wq4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
                return tk0.R;
            default:
                return ((wq4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x008a A[DONT_INVERT, PHI: r7
  0x008a: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v6 java.lang.String) binds: [B:30:0x0078, B:28:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009c -> B:23:0x004c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            int r0 = r13.R
            pu4 r1 = defpackage.pu4.a
            r2 = 0
            org.clipbox.player.tv.TvPremiumActivity r3 = r13.T
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r5 = 1
            switch(r0) {
                case 0: goto L9f;
                case 1: goto L33;
                default: goto Ld;
            }
        Ld:
            tk0 r0 = defpackage.tk0.R
            int r6 = r13.S
            if (r6 == 0) goto L1f
            if (r6 != r5) goto L19
            defpackage.o56.d(r14)
            goto L32
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            r14.<init>(r4)
            throw r14
        L1f:
            defpackage.o56.d(r14)
            r22 r14 = defpackage.r22.R
            wq4 r14 = new wq4
            r14.<init>(r3, r2, r5)
            r13.S = r5
            java.lang.Object r14 = defpackage.f56.b(r3, r14, r13)
            if (r14 != r0) goto L32
            r1 = r0
        L32:
            return r1
        L33:
            tk0 r0 = defpackage.tk0.R
            int r1 = r13.S
            r6 = 2
            if (r1 == 0) goto L49
            if (r1 == r5) goto L45
            if (r1 != r6) goto L3f
            goto L49
        L3f:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            r14.<init>(r4)
            throw r14
        L45:
            defpackage.o56.d(r14)
            goto L55
        L49:
            defpackage.o56.d(r14)
        L4c:
            r13.S = r5
            java.lang.Object r14 = org.clipbox.player.tv.TvPremiumActivity.w(r3, r13)
            if (r14 != r0) goto L55
            goto L9e
        L55:
            java.lang.String r14 = "clipbox_premium"
            r1 = 0
            android.content.SharedPreferences r4 = r3.getSharedPreferences(r14, r1)
            java.lang.String r7 = "invoice"
            java.lang.String r7 = r4.getString(r7, r2)
            if (r7 != 0) goto L66
        L64:
            r7 = r2
            goto L8a
        L66:
            long r8 = java.lang.System.currentTimeMillis()
            java.lang.String r10 = "at"
            r11 = 0
            long r10 = r4.getLong(r10, r11)
            long r8 = r8 - r10
            r10 = 10800000(0xa4cb80, double:5.335909E-317)
            int r4 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r4 <= 0) goto L8a
            android.content.SharedPreferences r14 = r3.getSharedPreferences(r14, r1)
            android.content.SharedPreferences$Editor r14 = r14.edit()
            android.content.SharedPreferences$Editor r14 = r14.clear()
            r14.apply()
            goto L64
        L8a:
            if (r7 == 0) goto L8f
            r7 = 4000(0xfa0, double:1.9763E-320)
            goto L91
        L8f:
            r7 = 30000(0x7530, double:1.4822E-319)
        L91:
            wq4 r14 = new wq4
            r14.<init>(r3, r2, r1)
            r13.S = r6
            java.lang.Object r14 = defpackage.d96.f(r7, r14, r13)
            if (r14 != r0) goto L4c
        L9e:
            return r0
        L9f:
            tk0 r0 = defpackage.tk0.R
            int r2 = r13.S
            if (r2 == 0) goto Lb1
            if (r2 != r5) goto Lab
            defpackage.o56.d(r14)
            goto Lbf
        Lab:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            r14.<init>(r4)
            throw r14
        Lb1:
            defpackage.o56.d(r14)
            mx r14 = r3.S0
            r13.S = r5
            java.lang.Object r14 = r14.A(r13)
            if (r14 != r0) goto Lbf
            r1 = r0
        Lbf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
