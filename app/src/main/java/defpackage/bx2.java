package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bx2 extends l16 {
    public final xj0 a;
    public final boolean b;

    public bx2(xj0 xj0Var, boolean z) {
        this.a = xj0Var;
        this.b = z;
    }

    @Override // defpackage.l16
    public final void e(ik3 ik3Var, Object obj) {
        if (obj == null) {
            return;
        }
        ik3Var.d((String) this.a.convert(obj), null, this.b);
    }
}
