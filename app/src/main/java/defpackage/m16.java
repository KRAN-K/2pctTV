package defpackage;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m16 implements ty5 {
    public final /* synthetic */ int a;
    public final Object b;

    public m16(j45 j45Var) {
        this.a = 0;
        this.b = j45Var;
        if (((xb6) j45Var.U).a.isEmpty()) {
            return;
        }
        f86 f86Var = (f86) i86.b.a.get();
        f86Var = f86Var == null ? i86.c : f86Var;
        ck5.f(j45Var);
        f86Var.getClass();
    }

    @Override // defpackage.ty5
    public final byte[] zza(byte[] bArr, byte[] bArr2) {
        switch (this.a) {
            case 0:
                n06 n06Var = (n06) ((j45) this.b).T;
                byte[] bArr3 = n06Var.b;
                byte[] bArrD = s06.d(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((ty5) n06Var.a).zza(bArr, bArr2));
                n06Var.getClass();
                int length = bArr.length;
                return bArrD;
            case 1:
                return ((y26) this.b).a(gk6.a(12), bArr);
            case 2:
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] bArrA = gk6.a(12);
                byteBufferAllocate.put(bArrA);
                ((d36) this.b).k(byteBufferAllocate, bArrA, bArr, bArr2);
                return byteBufferAllocate.array();
            default:
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] bArrA2 = gk6.a(24);
                byteBufferAllocate2.put(bArrA2);
                ((d36) this.b).k(byteBufferAllocate2, bArrA2, bArr, bArr2);
                return byteBufferAllocate2.array();
        }
    }

    public m16(byte[] bArr, int i) throws GeneralSecurityException {
        this.a = i;
        switch (i) {
            case 2:
                this.b = new d36(bArr, 0);
                return;
            case 3:
                this.b = new d36(bArr, 1);
                return;
            default:
                if (zj5.c(2)) {
                    this.b = new y26(bArr, true);
                    return;
                }
                throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
    }
}
