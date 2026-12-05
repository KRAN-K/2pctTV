package defpackage;

import android.content.Context;
import android.widget.ImageView;
import com.streamflixreborn.streamflix.providers.Provider;
import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o41 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ boolean U;
    public /* synthetic */ Object V;
    public /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(int i, qj0 qj0Var, Context context, boolean z) {
        super(2, qj0Var);
        this.W = context;
        this.T = i;
        this.U = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new o41((String) this.V, (ImageView) this.W, this.U, this.T, qj0Var);
            case 1:
                o41 o41Var = new o41(this.T, qj0Var, (Context) this.W, this.U);
                o41Var.V = obj;
                return o41Var;
            case 2:
                return new o41((uf1) this.V, (Provider) this.W, this.U, this.S, this.T, qj0Var);
            case 3:
                o41 o41Var2 = new o41(this.T, qj0Var, (String) this.V, this.U);
                o41Var2.W = obj;
                return o41Var2;
            default:
                return new o41((String) this.V, (TvAccountActivity) this.W, this.T, this.U, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((o41) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 1:
                return ((o41) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            case 2:
                o41 o41Var = (o41) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                o41Var.invokeSuspend(pu4Var);
                return pu4Var;
            case 3:
                return ((o41) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                return ((o41) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0172  */
    /* JADX WARN: Code duplicated, block: B:78:0x0176  */
    /* JADX WARN: Code duplicated, block: B:82:0x018f  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v8 java.lang.Object, still in use, count: 2, list:
          (r4v8 java.lang.Object) from 0x016e: PHI (r4 I:??) = (r4v4 java.lang.Object), (r4v8 java.lang.Object) binds: [B:73:0x016d, B:113:0x016e] A[DONT_GENERATE, DONT_INLINE]
          (r4v8 java.lang.Object) from 0x0166: CHECK_CAST (xb3) (r4v8 java.lang.Object)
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
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o41.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(int i, qj0 qj0Var, String str, boolean z) {
        super(2, qj0Var);
        this.U = z;
        this.V = str;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(uf1 uf1Var, Provider provider, boolean z, int i, int i2, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = uf1Var;
        this.W = provider;
        this.U = z;
        this.S = i;
        this.T = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(String str, ImageView imageView, boolean z, int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = str;
        this.W = imageView;
        this.U = z;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o41(String str, TvAccountActivity tvAccountActivity, int i, boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.V = str;
        this.W = tvAccountActivity;
        this.T = i;
        this.U = z;
    }
}
