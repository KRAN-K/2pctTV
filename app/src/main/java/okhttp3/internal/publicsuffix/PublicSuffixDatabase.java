package okhttp3.internal.publicsuffix;

import defpackage.as3;
import defpackage.c24;
import defpackage.cg3;
import defpackage.d16;
import defpackage.hj1;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.nh;
import defpackage.s66;
import defpackage.sb4;
import defpackage.v66;
import defpackage.wt2;
import defpackage.xv1;
import defpackage.yy2;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = v66.p("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List listZ = c24.Z(str, new char[]{'.'}, 6);
        return xv1.a(ic0.b0(listZ), "") ? ic0.Q(1, listZ) : listZ;
    }

    public final String a(String str) {
        String strX;
        String strX2;
        String strX3;
        int size;
        int size2;
        xv1.f(str, "domain");
        String unicode = IDN.toUnicode(str);
        xv1.e(unicode, "unicodeDomain");
        List listC = c(unicode);
        List listZ = j21.R;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (Throwable th) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (InterruptedIOException unused2) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e2) {
                    yy2 yy2Var = yy2.a;
                    yy2.a.getClass();
                    yy2.i("Failed to read public suffix list", 5, e2);
                    if (z) {
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size3 = listC.size();
        byte[][] bArr = new byte[size3][];
        for (int i = 0; i < size3; i++) {
            String str2 = (String) listC.get(i);
            Charset charset = StandardCharsets.UTF_8;
            xv1.e(charset, "UTF_8");
            byte[] bytes = str2.getBytes(charset);
            xv1.e(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strX = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                xv1.q("publicSuffixListBytes");
                throw null;
            }
            strX = hl0.x(bArr2, bArr, i2);
            if (strX != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strX2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strX2 = null;
                break;
            }
            bArr3[i3] = e;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                xv1.q("publicSuffixListBytes");
                throw null;
            }
            strX2 = hl0.x(bArr4, bArr3, i3);
            if (strX2 != null) {
                break;
            }
            i3++;
        }
        if (strX2 == null) {
            strX3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strX3 = null;
                break;
            }
            byte[] bArr5 = this.d;
            if (bArr5 == null) {
                xv1.q("publicSuffixExceptionListBytes");
                throw null;
            }
            strX3 = hl0.x(bArr5, bArr, i5);
            if (strX3 != null) {
                break;
            }
            i5++;
        }
        if (strX3 != null) {
            listZ = c24.Z("!".concat(strX3), new char[]{'.'}, 6);
        } else if (strX == null && strX2 == null) {
            listZ = f;
        } else {
            List listZ2 = strX != null ? c24.Z(strX, new char[]{'.'}, 6) : listZ;
            if (strX2 != null) {
                listZ = c24.Z(strX2, new char[]{'.'}, 6);
            }
            if (listZ2.size() > listZ.size()) {
                listZ = listZ2;
            }
        }
        if (listC.size() == listZ.size() && ((String) listZ.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listZ.get(0)).charAt(0) == '!') {
            size = listC.size();
            size2 = listZ.size();
        } else {
            size = listC.size();
            size2 = listZ.size() + 1;
        }
        return as3.j(as3.d(ic0.L(c(str)), size - size2), ".", null, 62);
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                Logger logger = wt2.a;
                cg3 cg3VarB = d16.b(new hj1(new nh(resourceAsStream, new sb4(), 1)));
                try {
                    long j = cg3VarB.readInt();
                    cg3VarB.O(j);
                    byte[] bArrG = cg3VarB.S.G(j);
                    long j2 = cg3VarB.readInt();
                    cg3VarB.O(j2);
                    byte[] bArrG2 = cg3VarB.S.G(j2);
                    cg3VarB.close();
                    synchronized (this) {
                        this.c = bArrG;
                        this.d = bArrG2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(cg3VarB, th);
                        throw th2;
                    }
                }
            }
            this.b.countDown();
        } catch (Throwable th3) {
            this.b.countDown();
            throw th3;
        }
    }
}
