package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j64 extends sj0 {
    public Context R;
    public String S;
    public Object T;
    public Object U;
    public Object V;
    public jo2 W;
    public /* synthetic */ Object X;
    public final /* synthetic */ x64 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j64(x64 x64Var, sj0 sj0Var) {
        super(sj0Var);
        this.Y = x64Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.p(null, null, null, null, null, this);
    }
}
