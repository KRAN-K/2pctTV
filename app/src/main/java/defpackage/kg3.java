package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kg3 implements pv1 {
    public final gg3 a;
    public final ArrayList b;
    public final int c;
    public final dy d;
    public final dk3 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public kg3(gg3 gg3Var, ArrayList arrayList, int i, dy dyVar, dk3 dk3Var, int i2, int i3, int i4) {
        xv1.f(dk3Var, "request");
        this.a = gg3Var;
        this.b = arrayList;
        this.c = i;
        this.d = dyVar;
        this.e = dk3Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static kg3 a(kg3 kg3Var, int i, dy dyVar, dk3 dk3Var, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = kg3Var.c;
        }
        int i4 = i;
        if ((i3 & 2) != 0) {
            dyVar = kg3Var.d;
        }
        dy dyVar2 = dyVar;
        if ((i3 & 4) != 0) {
            dk3Var = kg3Var.e;
        }
        dk3 dk3Var2 = dk3Var;
        int i5 = kg3Var.f;
        if ((i3 & 16) != 0) {
            i2 = kg3Var.g;
        }
        int i6 = kg3Var.h;
        xv1.f(dk3Var2, "request");
        return new kg3(kg3Var.a, kg3Var.b, i4, dyVar2, dk3Var2, i5, i2, i6);
    }

    public final ul3 b(dk3 dk3Var) {
        xv1.f(dk3Var, "request");
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.i++;
        dy dyVar = this.d;
        if (dyVar != null) {
            if (!((v51) dyVar.c).b(dk3Var.a)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i - 1) + " must retain the same host and port").toString());
            }
            if (this.i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i2 = i + 1;
        kg3 kg3VarA = a(this, i2, null, dk3Var, 0, 58);
        qv1 qv1Var = (qv1) arrayList.get(i);
        ul3 ul3VarIntercept = qv1Var.intercept(kg3VarA);
        if (ul3VarIntercept == null) {
            throw new NullPointerException("interceptor " + qv1Var + " returned null");
        }
        if (dyVar != null && i2 < arrayList.size() && kg3VarA.i != 1) {
            throw new IllegalStateException(("network interceptor " + qv1Var + " must call proceed() exactly once").toString());
        }
        if (ul3VarIntercept.X != null) {
            return ul3VarIntercept;
        }
        throw new IllegalStateException(("interceptor " + qv1Var + " returned a response with no body").toString());
    }
}
