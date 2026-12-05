package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dz1 implements e02 {
    public static final dz1 a = new dz1();
    public static final cz1 b = cz1.b;

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        e65.a(zn0Var);
        w14 w14Var = w14.a;
        oy1 oy1Var = oy1.a;
        return new az1((Map) new s32(w14.a, oy1.a).deserialize(zn0Var));
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
