package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a46 implements xy5 {
    public final j45 a;

    public a46(j45 j45Var) {
        this.a = j45Var;
        if (((xb6) j45Var.U).a.isEmpty()) {
            return;
        }
        f86 f86Var = (f86) i86.b.a.get();
        f86Var = f86Var == null ? i86.c : f86Var;
        ck5.f(j45Var);
        f86Var.getClass();
    }

    @Override // defpackage.xy5
    public final byte[] zza(byte[] bArr, byte[] bArr2) {
        n06 n06Var = (n06) this.a.T;
        byte[] bArr3 = n06Var.b;
        byte[] bArrD = s06.d(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((xy5) n06Var.a).zza(bArr, bArr2));
        n06Var.getClass();
        return bArrD;
    }
}
