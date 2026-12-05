package defpackage;

import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fk6 implements i06 {
    public final tc6 a;
    public final int b;

    public fk6(tc6 tc6Var, int i) throws InvalidAlgorithmParameterException {
        this.a = tc6Var;
        this.b = i;
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        tc6Var.a(i, new byte[0]);
    }

    @Override // defpackage.i06
    public final byte[] a(byte[] bArr) {
        return this.a.a(this.b, bArr);
    }
}
