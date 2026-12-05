package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final enum lo1 extends oo1 {
    public lo1() {
        super("InBody", 6);
    }

    /* JADX WARN: Code duplicated, block: B:709:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:741:0x0af8  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v8 c11, still in use, count: 2, list:
          (r11v8 c11) from 0x023c: INVOKE (r11v8 c11) STATIC call: pn1.K(c11):boolean A[MD:(c11):boolean (m), WRAPPED] (LINE:573)
          (r11v8 c11) from 0x0244: PHI (r11 I:??) = (r11v3 c11), (r11v8 c11) binds: [B:156:0x0243, B:835:0x0244] A[DONT_GENERATE, DONT_INLINE]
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
    @Override // defpackage.oo1
    public final boolean d(defpackage.zh r31, defpackage.pn1 r32) {
        /*
            Method dump skipped, instruction units count: 3624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo1.d(zh, pn1):boolean");
    }

    public final boolean e(zh zhVar, pn1 pn1Var) {
        zhVar.getClass();
        String str = ((ff4) zhVar).U;
        ArrayList arrayList = pn1Var.e;
        if (pn1Var.x(str) == null) {
            pn1Var.u(this);
            return false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            c11 c11Var = (c11) arrayList.get(size);
            if (c11Var.x(str)) {
                pn1Var.v(str);
                if (!pn1Var.b(str)) {
                    pn1Var.u(this);
                }
                pn1Var.O(str);
                return true;
            }
            if (pn1.K(c11Var)) {
                pn1Var.u(this);
                return false;
            }
        }
        return true;
    }
}
