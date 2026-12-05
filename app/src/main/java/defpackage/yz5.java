package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yz5 implements zs2 {
    public static final yz5 T;
    public static final yz5 U;
    public static final yz5 V;
    public final /* synthetic */ int R;
    public final String S;

    static {
        int i = 0;
        T = new yz5("ENABLED", i);
        U = new yz5("DISABLED", i);
        V = new yz5("DESTROYED", i);
    }

    public /* synthetic */ yz5(String str, int i) {
        this.R = i;
        this.S = str;
    }

    public static yz5 a(jx2 jx2Var) {
        String str;
        jx2Var.H(2);
        int iU = jx2Var.u();
        int i = iU >> 1;
        int iU2 = ((jx2Var.u() >> 3) & 31) | ((iU & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(iU2 >= 10 ? "." : ".0");
        sb.append(iU2);
        return new yz5(sb.toString(), 2);
    }

    public byte[] b() throws GeneralSecurityException {
        String str = this.S;
        int iHashCode = str.hashCode();
        if (iHashCode != 984523022) {
            if (iHashCode != 984524074) {
                if (iHashCode == 984525777 && str.equals("HmacSha512")) {
                    return q66.h;
                }
            } else if (str.equals("HmacSha384")) {
                return q66.g;
            }
        } else if (str.equals("HmacSha256")) {
            return q66.f;
        }
        throw new GeneralSecurityException("Could not determine HPKE KDF ID");
    }

    public byte[] c(byte[] bArr, byte[] bArr2, int i) {
        zj6 zj6Var = zj6.f;
        String str = this.S;
        Mac mac = (Mac) zj6Var.a(str);
        if (i > mac.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        byte[] bArr3 = new byte[i];
        mac.init(new SecretKeySpec(bArr, str));
        byte[] bArrDoFinal = new byte[0];
        int i2 = 1;
        int i3 = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i2);
            bArrDoFinal = mac.doFinal();
            int length = bArrDoFinal.length;
            int i4 = i3 + length;
            if (i4 >= i) {
                System.arraycopy(bArrDoFinal, 0, bArr3, i3, i - i3);
                return bArr3;
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, i3, length);
            i2++;
            i3 = i4;
        }
    }

    public byte[] d(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        zj6 zj6Var = zj6.f;
        String str = this.S;
        Mac mac = (Mac) zj6Var.a(str);
        if (bArr2 == null || bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr2, str));
        }
        return mac.doFinal(bArr);
    }

    @Override // defpackage.zs2
    public Object i() {
        throw new ry1(this.S);
    }

    public String toString() {
        switch (this.R) {
            case 0:
                return this.S;
            default:
                return super.toString();
        }
    }
}
