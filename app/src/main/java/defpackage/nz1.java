package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nz1 extends sj0 {
    public oo0 R;
    public jf4 S;
    public LinkedHashMap T;
    public String U;
    public /* synthetic */ Object V;
    public final /* synthetic */ jf4 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz1(jf4 jf4Var, nr nrVar) {
        super(nrVar);
        this.W = jf4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return jf4.c(this.W, null, this);
    }
}
