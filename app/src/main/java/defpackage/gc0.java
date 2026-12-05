package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gc0 extends a0 {
    public final e02 a;

    public gc0(e02 e02Var) {
        this.a = e02Var;
    }

    @Override // defpackage.a0
    public void d(hf0 hf0Var, int i, Object obj) {
        g(i, obj, hf0Var.p(getDescriptor(), i, this.a, null));
    }

    public abstract void g(int i, Object obj, Object obj2);
}
