package defpackage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class og3 extends sj0 {
    public int R;
    public HashSet S;
    public LinkedHashMap T;
    public HashMap U;
    public /* synthetic */ Object V;
    public final /* synthetic */ df6 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og3(df6 df6Var, sj0 sj0Var) {
        super(sj0Var);
        this.W = df6Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.e(0, 0, this, null);
    }
}
