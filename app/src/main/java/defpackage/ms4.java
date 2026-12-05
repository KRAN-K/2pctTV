package defpackage;

import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ms4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvSettingsActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms4(TvSettingsActivity tvSettingsActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvSettingsActivity;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0383  */
    /* JADX WARN: Code duplicated, block: B:111:0x0386  */
    /* JADX WARN: Code duplicated, block: B:47:0x0182  */
    /* JADX WARN: Code duplicated, block: B:49:0x0190  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01df  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ff A[LOOP:3: B:63:0x01f9->B:65:0x01ff, LOOP_END] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v22 java.lang.Object, still in use, count: 2, list:
          (r3v22 java.lang.Object) from 0x017e: PHI (r3 I:??) = (r3v19 java.lang.Object), (r3v22 java.lang.Object) binds: [B:44:0x017d, B:139:0x017e] A[DONT_GENERATE, DONT_INLINE]
          (r3v22 java.lang.Object) from 0x0170: CHECK_CAST (qw2) (r3v22 java.lang.Object)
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
    @Override // defpackage.bf1
    public final java.lang.Object invoke() {
        /*
            Method dump skipped, instruction units count: 1142
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms4.invoke():java.lang.Object");
    }
}
