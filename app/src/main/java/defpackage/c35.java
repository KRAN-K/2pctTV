package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c35 extends sj0 {
    public d35 R;
    public Context S;
    public tf1 T;
    public HashMap U;
    public Iterator V;
    public b35 W;
    public /* synthetic */ Object X;
    public final /* synthetic */ d35 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c35(d35 d35Var, sj0 sj0Var) {
        super(sj0Var);
        this.Y = d35Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.c(null, 0, null, this);
    }
}
