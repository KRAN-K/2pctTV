package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ie4 extends sj0 {
    public Object R;
    public Object S;
    public Object T;
    public Serializable U;
    public Object V;
    public int W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ me4 Z;
    public int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie4(me4 me4Var, sj0 sj0Var) {
        super(sj0Var);
        this.Z = me4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Y = obj;
        this.a0 |= Integer.MIN_VALUE;
        return this.Z.G0(0, 0, this);
    }
}
