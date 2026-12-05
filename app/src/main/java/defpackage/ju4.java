package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ju4 implements e02 {
    public static final ju4 a = new ju4();
    public static final nu1 b = s72.a(mv3.a, "kotlin.UShort");

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        return new fu4(zn0Var.o(b).z());
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return b;
    }
}
