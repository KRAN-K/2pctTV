package defpackage;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class vh5 {
    public static boolean a = false;
    public static MessageDigest b;
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static final CountDownLatch e = new CountDownLatch(1);

    public static String a(uc5 uc5Var, String str) throws GeneralSecurityException {
        byte[] bArrD;
        byte[] bArrB = uc5Var.b();
        if (((Boolean) pr5.d.c.a(at5.p)).booleanValue()) {
            int length = bArrB.length;
            Vector vector = null;
            if (length > 0) {
                int i = (length + 254) / 255;
                Vector vector2 = new Vector();
                for (int i2 = 0; i2 < i; i2++) {
                    int i3 = i2 * 255;
                    try {
                        int length2 = bArrB.length;
                        if (length2 - i3 > 255) {
                            length2 = i3 + 255;
                        }
                        vector2.add(Arrays.copyOfRange(bArrB, i3, length2));
                    } catch (IndexOutOfBoundsException unused) {
                    }
                }
                vector = vector2;
            }
            if (vector == null || vector.size() == 0) {
                sb6 sb6VarM = uc5.M();
                sb6VarM.i(4096L);
                bArrD = d(((uc5) sb6VarM.e()).b(), str, true);
            } else {
                gf5 gf5VarM = mf5.m();
                int size = vector.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ua5 ua5VarI = va5.i(0, d((byte[]) vector.get(i4), str, false), 256);
                    if (gf5VarM.T) {
                        gf5VarM.h();
                        gf5VarM.T = false;
                    }
                    mf5.n((mf5) gf5VarM.S, ua5VarI);
                }
                byte[] bArrC = c(bArrB);
                ua5 ua5VarI2 = va5.i(0, bArrC, bArrC.length);
                if (gf5VarM.T) {
                    gf5VarM.h();
                    gf5VarM.T = false;
                }
                mf5.o((mf5) gf5VarM.S, ua5VarI2);
                bArrD = ((mf5) gf5VarM.e()).b();
            }
        } else {
            if (ni5.b == null) {
                throw new GeneralSecurityException();
            }
            byte[] bArrZza = ni5.b.zza(bArrB, str != null ? str.getBytes() : new byte[0]);
            gf5 gf5VarM2 = mf5.m();
            ua5 ua5VarI3 = va5.i(0, bArrZza, bArrZza.length);
            if (gf5VarM2.T) {
                gf5VarM2.h();
                gf5VarM2.T = false;
            }
            mf5.n((mf5) gf5VarM2.S, ua5VarI3);
            if (gf5VarM2.T) {
                gf5VarM2.h();
                gf5VarM2.T = false;
            }
            mf5.p((mf5) gf5VarM2.S);
            bArrD = ((mf5) gf5VarM2.e()).b();
        }
        return Base64.encodeToString(bArrD, 11);
    }

    public static void b() {
        synchronized (d) {
            try {
                if (!a) {
                    a = true;
                    new Thread(new w85(4)).start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        synchronized (c) {
            try {
                b();
                MessageDigest messageDigest2 = null;
                try {
                    if (e.await(2L, TimeUnit.SECONDS) && (messageDigest = b) != null) {
                        messageDigest2 = messageDigest;
                    }
                } catch (InterruptedException unused) {
                }
                if (messageDigest2 == null) {
                    throw new NoSuchAlgorithmException("Cannot compute hash");
                }
                messageDigest2.reset();
                messageDigest2.update(bArr);
                bArrDigest = b.digest();
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrDigest;
    }

    public static byte[] d(byte[] bArr, String str, boolean z) {
        byte[] bArrArray;
        int i = true != z ? 255 : 239;
        if (bArr.length > i) {
            sb6 sb6VarM = uc5.M();
            sb6VarM.i(4096L);
            bArr = ((uc5) sb6VarM.e()).b();
        }
        int length = bArr.length;
        if (length < i) {
            byte[] bArr2 = new byte[i - length];
            new SecureRandom().nextBytes(bArr2);
            bArrArray = ByteBuffer.allocate(i + 1).put((byte) length).put(bArr).put(bArr2).array();
        } else {
            bArrArray = ByteBuffer.allocate(i + 1).put((byte) length).put(bArr).array();
        }
        if (z) {
            bArrArray = ByteBuffer.allocate(256).put(c(bArrArray)).put(bArrArray).array();
        }
        byte[] bArr3 = new byte[256];
        wj5 wj5Var = new wj5();
        for (int i2 = 0; i2 < 12; i2++) {
            wj5Var.G2[i2].zza(bArrArray, bArr3);
        }
        if (str != null && str.length() > 0) {
            if (str.length() > 32) {
                str = str.substring(0, 32);
            }
            j85 j85Var = new j85(str.getBytes("UTF-8"));
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < 256; i5++) {
                i3 = (i3 + 1) & 255;
                byte[] bArr4 = (byte[]) j85Var.S;
                byte b2 = bArr4[i3];
                i4 = (i4 + b2) & 255;
                bArr4[i3] = bArr4[i4];
                bArr4[i4] = b2;
                bArr3[i5] = (byte) (bArr4[(bArr4[i3] + b2) & 255] ^ bArr3[i5]);
            }
        }
        return bArr3;
    }
}
