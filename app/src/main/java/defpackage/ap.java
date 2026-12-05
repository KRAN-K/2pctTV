package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ap extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ap(int i, int i2, qj0 qj0Var) {
        super(i, qj0Var);
        this.R = i2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                ap apVar = new ap(2, 0, qj0Var);
                apVar.S = obj;
                return apVar;
            case 1:
                ap apVar2 = new ap(2, 1, qj0Var);
                apVar2.S = obj;
                return apVar2;
            default:
                ap apVar3 = new ap(2, 2, qj0Var);
                apVar3.S = obj;
                return apVar3;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((ap) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 1:
                ap apVar = (ap) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                apVar.invokeSuspend(pu4Var);
                return pu4Var;
            default:
                return ((ap) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0063 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #3 {all -> 0x005c, blocks: (B:6:0x002d, B:8:0x0031, B:9:0x003f, B:12:0x0047, B:18:0x005f, B:20:0x0063), top: B:59:0x002d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v5 java.lang.Object, still in use, count: 2, list:
          (r3v5 java.lang.Object) from 0x005f: PHI (r3 I:??) = (r3v1 java.lang.Object), (r3v5 java.lang.Object) binds: [B:17:0x005e, B:14:0x005b] A[DONT_GENERATE, DONT_INLINE]
          (r3v5 java.lang.Object) from 0x0052: CHECK_CAST (java.lang.String) (r3v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
