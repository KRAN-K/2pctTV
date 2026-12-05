package defpackage;

import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y14 implements BinaryOperator {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        z14 z14Var = (z14) obj;
        z14 z14Var2 = (z14) obj2;
        String strI = a24.i(z14Var2.a);
        z14Var2.a = null;
        qw4.h(z14Var.a);
        z14Var.a.append((Object) strI);
        return z14Var;
    }
}
