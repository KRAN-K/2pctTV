package defpackage;

import android.app.Activity;
import android.widget.EditText;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m3(zc zcVar, TmdbMovie tmdbMovie, bf1 bf1Var) {
        super(0);
        this.R = 19;
        this.T = zcVar;
        this.S = tmdbMovie;
        this.U = (u02) bf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[LOOP:1: B:18:0x0080->B:162:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x007a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [df1, u02] */
    /* JADX WARN: Type inference failed for: r2v27, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r2v37, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r3v20, types: [bf1, u02] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v16 java.lang.Object, still in use, count: 2, list:
          (r4v16 java.lang.Object) from 0x0076: PHI (r4 I:??) = (r4v9 java.lang.Object), (r4v16 java.lang.Object) binds: [B:14:0x0075, B:158:0x0076] A[DONT_GENERATE, DONT_INLINE]
          (r4v16 java.lang.Object) from 0x0068: CHECK_CAST (a83) (r4v16 java.lang.Object)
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
            Method dump skipped, instruction units count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m3.invoke():java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m3(ye0 ye0Var, bf1 bf1Var, xb3 xb3Var) {
        super(0);
        this.R = 20;
        this.T = xb3Var;
        this.S = ye0Var;
        this.U = (u02) bf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m3(bf1 bf1Var, xb3 xb3Var, Activity activity) {
        super(0);
        this.R = 12;
        this.T = xb3Var;
        this.S = activity;
        this.U = (u02) bf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m3(yh3 yh3Var, df1 df1Var, xn xnVar) {
        super(0);
        this.R = 4;
        this.T = yh3Var;
        this.S = (u02) df1Var;
        this.U = xnVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m3(EditText editText, zc zcVar, yh3 yh3Var, int i) {
        super(0);
        this.R = i;
        this.S = editText;
        this.T = zcVar;
        this.U = yh3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m3(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.R = i;
        this.T = obj;
        this.S = obj2;
        this.U = obj3;
    }
}
