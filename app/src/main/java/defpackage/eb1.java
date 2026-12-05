package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class eb1 implements vr3 {
    public final vr3 a;
    public final df1 b;
    public final Object c;

    public eb1(vr3 vr3Var, df1 df1Var, df1 df1Var2) {
        xv1.f(vr3Var, "sequence");
        xv1.f(df1Var, "transformer");
        this.a = vr3Var;
        this.b = df1Var;
        this.c = df1Var2;
    }

    @Override // defpackage.vr3
    public final Iterator iterator() {
        return new ma1(this);
    }
}
