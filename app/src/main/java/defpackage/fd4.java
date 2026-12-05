package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fd4 extends sj0 {
    public me4 R;
    public String S;
    public LinkedHashMap T;
    public int U;
    public int V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ me4 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd4(me4 me4Var, sj0 sj0Var) {
        super(sj0Var);
        this.Y = me4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.K(null, 0, 0, 0, this);
    }
}
