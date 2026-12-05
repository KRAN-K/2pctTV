package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class na1 implements vr3 {
    public final vr3 a;
    public final boolean b;
    public final df1 c;

    public na1(vr3 vr3Var, boolean z, df1 df1Var) {
        xv1.f(df1Var, "predicate");
        this.a = vr3Var;
        this.b = z;
        this.c = df1Var;
    }

    @Override // defpackage.vr3
    public final Iterator iterator() {
        return new ma1(this);
    }
}
