package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ou1 implements wg1 {
    public final /* synthetic */ e02 a;

    public ou1(e02 e02Var) {
        this.a = e02Var;
    }

    @Override // defpackage.wg1
    public final e02[] childSerializers() {
        return new e02[]{this.a};
    }

    @Override // defpackage.e02
    public final Object deserialize(zn0 zn0Var) {
        xv1.f(zn0Var, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.e02
    public final es3 getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.wg1
    public final e02[] typeParametersSerializers() {
        return q82.a;
    }
}
