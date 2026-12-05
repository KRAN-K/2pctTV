package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h64 extends sj0 {
    public Map R;
    public /* synthetic */ Object S;
    public final /* synthetic */ x64 T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h64(x64 x64Var, sj0 sj0Var) {
        super(sj0Var);
        this.T = x64Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.l(null, null, null, null, this);
    }
}
