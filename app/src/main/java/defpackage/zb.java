package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zb extends sj0 {
    public String R;
    public SharedPreferences S;
    public /* synthetic */ Object T;
    public final /* synthetic */ bc U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(bc bcVar, sj0 sj0Var) {
        super(sj0Var);
        this.U = bcVar;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.c(null, null, this);
    }
}
