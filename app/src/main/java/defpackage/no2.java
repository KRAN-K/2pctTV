package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class no2 extends sj0 {
    public oo2 R;
    public Context S;
    public df1 T;
    public rf1 U;
    public tf1 V;
    public HashMap W;
    public Iterator X;
    public mo2 Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ oo2 a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no2(oo2 oo2Var, sj0 sj0Var) {
        super(sj0Var);
        this.a0 = oo2Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return this.a0.b(null, null, null, null, this);
    }
}
