package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p64 extends sj0 {
    public Object R;
    public Object S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;
    public Serializable X;
    public em3[] Y;
    public em3[] Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ x64 c0;
    public int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p64(x64 x64Var, sj0 sj0Var) {
        super(sj0Var);
        this.c0 = x64Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.b0 = obj;
        this.d0 |= Integer.MIN_VALUE;
        return this.c0.s(null, null, null, null, this);
    }
}
