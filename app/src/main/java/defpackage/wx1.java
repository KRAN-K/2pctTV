package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wx1 implements e02 {
    public static final wx1 a = new wx1();
    public static final vx1 b = vx1.b;

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        e65.a(zn0Var);
        return new tx1((List) new og(oy1.a).deserialize(zn0Var));
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
