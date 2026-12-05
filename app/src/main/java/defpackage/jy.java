package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jy extends ma3 {
    public static final jy c = new jy(ry.a);

    @Override // defpackage.gc0, defpackage.a0
    public final void d(hf0 hf0Var, int i, Object obj) {
        gy gyVar = (gy) obj;
        xv1.f(gyVar, "builder");
        byte bI = hf0Var.i(this.b, i);
        gyVar.b(gyVar.d() + 1);
        byte[] bArr = gyVar.a;
        int i2 = gyVar.b;
        gyVar.b = i2 + 1;
        bArr[i2] = bI;
    }

    @Override // defpackage.a0
    public final Object e(Object obj) {
        byte[] bArr = (byte[]) obj;
        xv1.f(bArr, "<this>");
        gy gyVar = new gy();
        gyVar.a = bArr;
        gyVar.b = bArr.length;
        gyVar.b(10);
        return gyVar;
    }

    @Override // defpackage.ma3
    public final Object h() {
        return new byte[0];
    }
}
