package defpackage;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class f46 {
    public static final Double a(double d) {
        return new Double(d);
    }

    public static final Integer b(int i) {
        return new Integer(i);
    }

    public static final Long c(long j) {
        return new Long(j);
    }

    public static byte[] d(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? AccessibilityEventCompat.TYPE_ASSIST_READING_CONTEXT : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [byte[], java.io.Serializable] */
    public static ne1 e(byte[] bArr) {
        jx2 jx2Var = new jx2(bArr);
        if (jx2Var.c < 32) {
            return null;
        }
        jx2Var.G(0);
        int iA = jx2Var.a();
        int iG = jx2Var.g();
        if (iG != iA) {
            qi5.g("Advertised atom size (" + iG + ") does not match buffer size: " + iA);
            return null;
        }
        int iG2 = jx2Var.g();
        if (iG2 != 1886614376) {
            cd2.w(iG2, "Atom type is not pssh: ");
            return null;
        }
        int iT = zh.t(jx2Var.g());
        if (iT > 1) {
            cd2.w(iT, "Unsupported pssh version: ");
            return null;
        }
        UUID uuid = new UUID(jx2Var.o(), jx2Var.o());
        if (iT == 1) {
            int iY = jx2Var.y();
            UUID[] uuidArr = new UUID[iY];
            for (int i = 0; i < iY; i++) {
                uuidArr[i] = new UUID(jx2Var.o(), jx2Var.o());
            }
        }
        int iY2 = jx2Var.y();
        int iA2 = jx2Var.a();
        if (iY2 == iA2) {
            ?? r2 = new byte[iY2];
            jx2Var.e(0, r2, iY2);
            return new ne1(uuid, iT, (Serializable) r2, 10);
        }
        qi5.g("Atom data size (" + iY2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] f(UUID uuid, byte[] bArr) {
        ne1 ne1VarE = e(bArr);
        if (ne1VarE == null) {
            return null;
        }
        UUID uuid2 = (UUID) ne1VarE.T;
        if (uuid.equals(uuid2)) {
            return (byte[]) ne1VarE.U;
        }
        qi5.g("UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }
}
