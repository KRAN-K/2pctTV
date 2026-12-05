package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dc3 extends sj0 {
    public Object R;
    public String S;
    public ArrayList T;
    public /* synthetic */ Object U;
    public final /* synthetic */ ic3 V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc3(ic3 ic3Var, sj0 sj0Var) {
        super(sj0Var);
        this.V = ic3Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        Object objN = this.V.n(null, this);
        return objN == tk0.R ? objN : new em3(objN);
    }
}
