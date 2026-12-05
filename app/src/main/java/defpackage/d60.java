package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d60 extends sj0 {
    public e60 R;
    public Context S;
    public String T;
    public lc4 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ e60 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d60(e60 e60Var, sj0 sj0Var) {
        super(sj0Var);
        this.X = e60Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.c(0, this, null, null);
    }
}
