package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d36 extends ud {
    public final /* synthetic */ int T;

    public d36(byte[] bArr, int i) throws GeneralSecurityException {
        this.T = i;
        if (!zj5.c(1)) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.R = j(1, bArr);
        this.S = j(0, bArr);
    }

    @Override // defpackage.ud
    public final z26 j(int i, byte[] bArr) {
        switch (this.T) {
            case 0:
                return new z26(bArr, i, 0);
            default:
                return new z26(bArr, i, 1);
        }
    }
}
