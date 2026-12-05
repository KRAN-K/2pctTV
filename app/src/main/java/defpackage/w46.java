package defpackage;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w46 implements az5 {
    public final j45 a;

    public w46(j45 j45Var) {
        this.a = j45Var;
    }

    @Override // defpackage.az5
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        n06 n06Var = (n06) this.a.T;
        if (n06Var == null) {
            throw new GeneralSecurityException("keyset without primary key");
        }
        byte[] bArr3 = n06Var.b;
        return s06.d(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((az5) n06Var.a).zza(bArr, bArr2));
    }
}
