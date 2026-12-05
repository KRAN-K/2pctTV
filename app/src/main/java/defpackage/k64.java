package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k64 extends sj0 {
    public Object R;
    public Object S;
    public Serializable T;
    public th3 U;
    public th3 V;
    public Object W;
    public /* synthetic */ Object X;
    public final /* synthetic */ x64 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k64(x64 x64Var, sj0 sj0Var) {
        super(sj0Var);
        this.Y = x64Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.q(null, null, this);
    }
}
