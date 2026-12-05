package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ib6 implements i06 {
    public final j45 a;

    public ib6(j45 j45Var) {
        this.a = j45Var;
        if (((xb6) j45Var.U).a.isEmpty()) {
            return;
        }
        f86 f86Var = (f86) i86.b.a.get();
        f86Var = f86Var == null ? i86.c : f86Var;
        ck5.f(j45Var);
        f86Var.getClass();
    }

    @Override // defpackage.i06
    public final byte[] a(byte[] bArr) {
        n06 n06Var = (n06) this.a.T;
        if (n06Var.f == 4) {
            bArr = s06.d(bArr, kb6.a);
        }
        byte[] bArr2 = n06Var.b;
        byte[] bArrD = s06.d(bArr2 == null ? null : Arrays.copyOf(bArr2, bArr2.length), ((i06) n06Var.a).a(bArr));
        n06Var.getClass();
        return bArrD;
    }
}
