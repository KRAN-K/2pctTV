package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vs2 implements e02 {
    public final e02 a;
    public final fs3 b;

    public vs2(e02 e02Var) {
        xv1.f(e02Var, "serializer");
        this.a = e02Var;
        this.b = new fs3(e02Var.getDescriptor());
    }

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        if (zn0Var.u()) {
            return zn0Var.a(this.a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && vs2.class == obj.getClass() && xv1.a(this.a, ((vs2) obj).a);
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
