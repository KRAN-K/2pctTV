package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yk0 extends sj0 {
    public SharedPreferences R;
    public /* synthetic */ Object S;
    public final /* synthetic */ v01 T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk0(v01 v01Var, sj0 sj0Var) {
        super(sj0Var);
        this.T = v01Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.k(null, this);
    }
}
