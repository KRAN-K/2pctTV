package defpackage;

import androidx.media3.exoplayer.ima.ImaAdsLoader;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hx implements rx, qx, Cloneable, ByteChannel {
    public cr3 R;
    public long S;

    @Override // defpackage.rx
    public final String A(Charset charset) {
        return K(this.S, charset);
    }

    @Override // defpackage.qx
    public final /* bridge */ /* synthetic */ qx B(long j) {
        a0(j);
        return this;
    }

    @Override // defpackage.rx
    public final uy C() {
        return g(this.S);
    }

    public final long E(byte b, long j, long j2) {
        cr3 cr3Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.S + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.S;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (cr3Var = this.R) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                cr3Var = cr3Var.g;
                xv1.c(cr3Var);
                j4 -= (long) (cr3Var.c - cr3Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = cr3Var.a;
                int iMin = (int) Math.min(cr3Var.c, (((long) cr3Var.b) + j2) - j4);
                for (int i = (int) ((((long) cr3Var.b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - cr3Var.b)) + j4;
                    }
                }
                j4 += (long) (cr3Var.c - cr3Var.b);
                cr3Var = cr3Var.f;
                xv1.c(cr3Var);
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (cr3Var.c - cr3Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            cr3Var = cr3Var.f;
            xv1.c(cr3Var);
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = cr3Var.a;
            int iMin2 = (int) Math.min(cr3Var.c, (((long) cr3Var.b) + j2) - j3);
            for (int i2 = (int) ((((long) cr3Var.b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - cr3Var.b)) + j3;
                }
            }
            j3 += (long) (cr3Var.c - cr3Var.b);
            cr3Var = cr3Var.f;
            xv1.c(cr3Var);
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.rx
    public final boolean F(long j) {
        return this.S >= j;
    }

    public final byte[] G(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount: ").toString());
        }
        if (this.S < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        J(bArr);
        return bArr;
    }

    @Override // defpackage.rx
    public final String I() {
        return o(Long.MAX_VALUE);
    }

    public final void J(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    public final String K(long j, Charset charset) throws EOFException {
        xv1.f(charset, "charset");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount: ").toString());
        }
        if (this.S < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        cr3 cr3Var = this.R;
        xv1.c(cr3Var);
        int i = cr3Var.b;
        if (((long) i) + j > cr3Var.c) {
            return new String(G(j), charset);
        }
        int i2 = (int) j;
        String str = new String(cr3Var.a, i, i2, charset);
        int i3 = cr3Var.b + i2;
        cr3Var.b = i3;
        this.S -= j;
        if (i3 == cr3Var.c) {
            this.R = cr3Var.a();
            kr3.a(cr3Var);
        }
        return str;
    }

    public final String L() {
        return K(this.S, u80.a);
    }

    @Override // defpackage.kw3
    public final void M(hx hxVar, long j) {
        cr3 cr3VarB;
        xv1.f(hxVar, "source");
        if (hxVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        k16.b(hxVar.S, 0L, j);
        while (j > 0) {
            cr3 cr3Var = hxVar.R;
            xv1.c(cr3Var);
            int i = cr3Var.c;
            cr3 cr3Var2 = hxVar.R;
            xv1.c(cr3Var2);
            long j2 = i - cr3Var2.b;
            int i2 = 0;
            if (j < j2) {
                cr3 cr3Var3 = this.R;
                cr3 cr3Var4 = cr3Var3 != null ? cr3Var3.g : null;
                if (cr3Var4 != null && cr3Var4.e) {
                    if ((((long) cr3Var4.c) + j) - ((long) (cr3Var4.d ? 0 : cr3Var4.b)) <= 8192) {
                        cr3 cr3Var5 = hxVar.R;
                        xv1.c(cr3Var5);
                        cr3Var5.d(cr3Var4, (int) j);
                        hxVar.S -= j;
                        this.S += j;
                        return;
                    }
                }
                cr3 cr3Var6 = hxVar.R;
                xv1.c(cr3Var6);
                int i3 = (int) j;
                if (i3 <= 0 || i3 > cr3Var6.c - cr3Var6.b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i3 >= 1024) {
                    cr3VarB = cr3Var6.c();
                } else {
                    cr3VarB = kr3.b();
                    byte[] bArr = cr3Var6.a;
                    byte[] bArr2 = cr3VarB.a;
                    int i4 = cr3Var6.b;
                    yg.q(bArr, 0, bArr2, i4, i4 + i3);
                }
                cr3VarB.c = cr3VarB.b + i3;
                cr3Var6.b += i3;
                cr3 cr3Var7 = cr3Var6.g;
                xv1.c(cr3Var7);
                cr3Var7.b(cr3VarB);
                hxVar.R = cr3VarB;
            }
            cr3 cr3Var8 = hxVar.R;
            xv1.c(cr3Var8);
            long j3 = cr3Var8.c - cr3Var8.b;
            hxVar.R = cr3Var8.a();
            cr3 cr3Var9 = this.R;
            if (cr3Var9 == null) {
                this.R = cr3Var8;
                cr3Var8.g = cr3Var8;
                cr3Var8.f = cr3Var8;
            } else {
                cr3 cr3Var10 = cr3Var9.g;
                xv1.c(cr3Var10);
                cr3Var10.b(cr3Var8);
                cr3 cr3Var11 = cr3Var8.g;
                if (cr3Var11 == cr3Var8) {
                    throw new IllegalStateException("cannot compact");
                }
                xv1.c(cr3Var11);
                if (cr3Var11.e) {
                    int i5 = cr3Var8.c - cr3Var8.b;
                    cr3 cr3Var12 = cr3Var8.g;
                    xv1.c(cr3Var12);
                    int i6 = 8192 - cr3Var12.c;
                    cr3 cr3Var13 = cr3Var8.g;
                    xv1.c(cr3Var13);
                    if (!cr3Var13.d) {
                        cr3 cr3Var14 = cr3Var8.g;
                        xv1.c(cr3Var14);
                        i2 = cr3Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        cr3 cr3Var15 = cr3Var8.g;
                        xv1.c(cr3Var15);
                        cr3Var8.d(cr3Var15, i5);
                        cr3Var8.a();
                        kr3.a(cr3Var8);
                    }
                }
            }
            hxVar.S -= j3;
            this.S += j3;
            j -= j3;
        }
    }

    @Override // defpackage.rx
    public final long N(hx hxVar) {
        long j = this.S;
        if (j > 0) {
            hxVar.M(this, j);
        }
        return j;
    }

    @Override // defpackage.rx
    public final void O(long j) throws EOFException {
        if (this.S < j) {
            throw new EOFException();
        }
    }

    @Override // defpackage.qx
    public final /* bridge */ /* synthetic */ qx P(long j) {
        Z(j);
        return this;
    }

    public final int Q() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.S == 0) {
            throw new EOFException();
        }
        byte bZ = z(0L);
        if ((bZ & 128) == 0) {
            i = bZ & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bZ & 224) == 192) {
            i = bZ & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bZ & 240) == 224) {
            i = bZ & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bZ & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bZ & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.S < j) {
            StringBuilder sbL = sc0.l(i2, "size < ", ": ");
            sbL.append(this.S);
            sbL.append(" (to read code point prefixed 0x");
            sbL.append(k16.d(bZ));
            sbL.append(')');
            throw new EOFException(sbL.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bZ2 = z(j2);
            if ((bZ2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bZ2 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    @Override // defpackage.rx
    public final long R() throws EOFException {
        int i;
        if (this.S == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            cr3 cr3Var = this.R;
            xv1.c(cr3Var);
            byte[] bArr = cr3Var.a;
            int i3 = cr3Var.b;
            int i4 = cr3Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(k16.d(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    hx hxVar = new hx();
                    hxVar.a0(j);
                    hxVar.Y(b);
                    throw new NumberFormatException("Number too large: ".concat(hxVar.L()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.R = cr3Var.a();
                kr3.a(cr3Var);
            } else {
                cr3Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.R != null);
        this.S -= (long) i2;
        return j;
    }

    @Override // defpackage.rx
    public final InputStream S() {
        return new fx(this, 0);
    }

    public final uy T() {
        long j = this.S;
        if (j <= 2147483647L) {
            return U((int) j);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.S).toString());
    }

    public final uy U(int i) {
        if (i == 0) {
            return uy.U;
        }
        k16.b(this.S, 0L, i);
        cr3 cr3Var = this.R;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            xv1.c(cr3Var);
            int i5 = cr3Var.c;
            int i6 = cr3Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            cr3Var = cr3Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        cr3 cr3Var2 = this.R;
        int i7 = 0;
        while (i2 < i) {
            xv1.c(cr3Var2);
            bArr[i7] = cr3Var2.a;
            i2 += cr3Var2.c - cr3Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = cr3Var2.b;
            cr3Var2.d = true;
            i7++;
            cr3Var2 = cr3Var2.f;
        }
        return new lr3(bArr, iArr);
    }

    public final cr3 V(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        cr3 cr3Var = this.R;
        if (cr3Var == null) {
            cr3 cr3VarB = kr3.b();
            this.R = cr3VarB;
            cr3VarB.g = cr3VarB;
            cr3VarB.f = cr3VarB;
            return cr3VarB;
        }
        cr3 cr3Var2 = cr3Var.g;
        xv1.c(cr3Var2);
        if (cr3Var2.c + i <= 8192 && cr3Var2.e) {
            return cr3Var2;
        }
        cr3 cr3VarB2 = kr3.b();
        cr3Var2.b(cr3VarB2);
        return cr3VarB2;
    }

    public final void W(uy uyVar) {
        xv1.f(uyVar, "byteString");
        uyVar.l(this, uyVar.c());
    }

    public final void X(rx3 rx3Var) {
        xv1.f(rx3Var, "source");
        while (rx3Var.s(this, 8192L) != -1) {
        }
    }

    public final void Y(int i) {
        cr3 cr3VarV = V(1);
        byte[] bArr = cr3VarV.a;
        int i2 = cr3VarV.c;
        cr3VarV.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.S++;
    }

    public final void Z(long j) {
        boolean z;
        if (j == 0) {
            Y(48);
            return;
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                e0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < 1000000000 ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        cr3 cr3VarV = V(i);
        byte[] bArr = cr3VarV.a;
        int i2 = cr3VarV.c + i;
        while (j != 0) {
            long j2 = 10;
            i2--;
            bArr[i2] = e.a[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        cr3VarV.c += i;
        this.S += (long) i;
    }

    public final void a() throws EOFException {
        skip(this.S);
    }

    public final void a0(long j) {
        if (j == 0) {
            Y(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        cr3 cr3VarV = V(i);
        byte[] bArr = cr3VarV.a;
        int i2 = cr3VarV.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = e.a[(int) (15 & j)];
            j >>>= 4;
        }
        cr3VarV.c += i;
        this.S += (long) i;
    }

    public final void b0(int i) {
        cr3 cr3VarV = V(4);
        byte[] bArr = cr3VarV.a;
        int i2 = cr3VarV.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        cr3VarV.c = i2 + 4;
        this.S += 4;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return sb4.d;
    }

    public final void c0(int i) {
        cr3 cr3VarV = V(2);
        byte[] bArr = cr3VarV.a;
        int i2 = cr3VarV.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        cr3VarV.c = i2 + 2;
        this.S += 2;
    }

    public final void d0(int i, int i2, String str) {
        char cCharAt;
        xv1.f(str, "string");
        if (i < 0) {
            throw new IllegalArgumentException(cd2.l(i, "beginIndex < 0: ").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(t00.k(i2, i, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i2 > str.length()) {
            StringBuilder sbL = sc0.l(i2, "endIndex > string.length: ", " > ");
            sbL.append(str.length());
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                cr3 cr3VarV = V(1);
                byte[] bArr = cr3VarV.a;
                int i3 = cr3VarV.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = cr3VarV.c;
                int i6 = (i3 + i) - i5;
                cr3VarV.c = i5 + i6;
                this.S += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    cr3 cr3VarV2 = V(2);
                    byte[] bArr2 = cr3VarV2.a;
                    int i7 = cr3VarV2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    cr3VarV2.c = i7 + 2;
                    this.S += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    cr3 cr3VarV3 = V(3);
                    byte[] bArr3 = cr3VarV3.a;
                    int i8 = cr3VarV3.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    cr3VarV3.c = i8 + 3;
                    this.S += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        Y(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        cr3 cr3VarV4 = V(4);
                        byte[] bArr4 = cr3VarV4.a;
                        int i11 = cr3VarV4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        cr3VarV4.c = i11 + 4;
                        this.S += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void e0(String str) {
        xv1.f(str, "string");
        d0(0, str.length(), str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx)) {
            return false;
        }
        long j = this.S;
        hx hxVar = (hx) obj;
        if (j != hxVar.S) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        cr3 cr3Var = this.R;
        xv1.c(cr3Var);
        cr3 cr3Var2 = hxVar.R;
        xv1.c(cr3Var2);
        int i = cr3Var.b;
        int i2 = cr3Var2.b;
        long j2 = 0;
        while (j2 < this.S) {
            long jMin = Math.min(cr3Var.c - i, cr3Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (cr3Var.a[i] != cr3Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == cr3Var.c) {
                cr3Var = cr3Var.f;
                xv1.c(cr3Var);
                i = cr3Var.b;
            }
            if (i2 == cr3Var2.c) {
                cr3Var2 = cr3Var2.f;
                xv1.c(cr3Var2);
                i2 = cr3Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final void f0(int i) {
        String str;
        if (i < 128) {
            Y(i);
            return;
        }
        if (i < 2048) {
            cr3 cr3VarV = V(2);
            byte[] bArr = cr3VarV.a;
            int i2 = cr3VarV.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            cr3VarV.c = i2 + 2;
            this.S += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            Y(63);
            return;
        }
        if (i < 65536) {
            cr3 cr3VarV2 = V(3);
            byte[] bArr2 = cr3VarV2.a;
            int i3 = cr3VarV2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            cr3VarV2.c = i3 + 3;
            this.S += 3;
            return;
        }
        if (i <= 1114111) {
            cr3 cr3VarV3 = V(4);
            byte[] bArr3 = cr3VarV3.a;
            int i4 = cr3VarV3.c;
            bArr3[i4] = (byte) ((i >> 18) | 240);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i4 + 3] = (byte) ((i & 63) | 128);
            cr3VarV3.c = i4 + 4;
            this.S += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = ah.a;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            int i5 = 0;
            while (i5 < 8 && cArr2[i5] == '0') {
                i5++;
            }
            if (i5 < 0) {
                throw new IndexOutOfBoundsException(t00.o("startIndex: ", i5, ", endIndex: 8, size: 8"));
            }
            if (i5 > 8) {
                throw new IllegalArgumentException(t00.o("startIndex: ", i5, " > endIndex: 8"));
            }
            str = new String(cArr2, i5, 8 - i5);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // defpackage.rx
    public final uy g(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount: ").toString());
        }
        if (this.S < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new uy(G(j));
        }
        uy uyVarU = U((int) j);
        skip(j);
        return uyVarU;
    }

    public final int hashCode() {
        cr3 cr3Var = this.R;
        if (cr3Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = cr3Var.c;
            for (int i3 = cr3Var.b; i3 < i2; i3++) {
                i = (i * 31) + cr3Var.a[i3];
            }
            cr3Var = cr3Var.f;
            xv1.c(cr3Var);
        } while (cr3Var != this.R);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.rx
    public final byte[] j() {
        return G(this.S);
    }

    @Override // defpackage.rx
    public final int l(kv2 kv2Var) throws EOFException {
        xv1.f(kv2Var, "options");
        int iB = e.b(this, kv2Var, false);
        if (iB == -1) {
            return -1;
        }
        skip(kv2Var.R[iB].c());
        return iB;
    }

    @Override // defpackage.rx
    public final String m() {
        long jE = E((byte) 10, 0L, Long.MAX_VALUE);
        if (jE != -1) {
            return e.a(this, jE);
        }
        long j = this.S;
        if (j != 0) {
            return K(j, u80.a);
        }
        return null;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final hx clone() {
        hx hxVar = new hx();
        if (this.S == 0) {
            return hxVar;
        }
        cr3 cr3Var = this.R;
        xv1.c(cr3Var);
        cr3 cr3VarC = cr3Var.c();
        hxVar.R = cr3VarC;
        cr3VarC.g = cr3VarC;
        cr3VarC.f = cr3VarC;
        for (cr3 cr3Var2 = cr3Var.f; cr3Var2 != cr3Var; cr3Var2 = cr3Var2.f) {
            cr3 cr3Var3 = cr3VarC.g;
            xv1.c(cr3Var3);
            xv1.c(cr3Var2);
            cr3Var3.b(cr3Var2.c());
        }
        hxVar.S = this.S;
        return hxVar;
    }

    @Override // defpackage.rx
    public final String o(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(cd2.n(j, "limit < 0: ").toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jE = E((byte) 10, 0L, j2);
        if (jE != -1) {
            return e.a(this, jE);
        }
        if (j2 < this.S && z(j2 - 1) == 13 && z(j2) == 10) {
            return e.a(this, j2);
        }
        hx hxVar = new hx();
        r(hxVar, 0L, Math.min(32, this.S));
        throw new EOFException("\\n not found: limit=" + Math.min(this.S, j) + " content=" + hxVar.g(hxVar.S).d() + (char) 8230);
    }

    @Override // defpackage.rx
    public final cg3 peek() {
        return d16.b(new yx2(this));
    }

    public final long q() {
        long j = this.S;
        if (j == 0) {
            return 0L;
        }
        cr3 cr3Var = this.R;
        xv1.c(cr3Var);
        cr3 cr3Var2 = cr3Var.g;
        xv1.c(cr3Var2);
        int i = cr3Var2.c;
        return (i >= 8192 || !cr3Var2.e) ? j : j - ((long) (i - cr3Var2.b));
    }

    public final void r(hx hxVar, long j, long j2) {
        xv1.f(hxVar, "out");
        long j3 = j;
        k16.b(this.S, j3, j2);
        if (j2 == 0) {
            return;
        }
        hxVar.S += j2;
        cr3 cr3Var = this.R;
        while (true) {
            xv1.c(cr3Var);
            long j4 = cr3Var.c - cr3Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            cr3Var = cr3Var.f;
        }
        cr3 cr3Var2 = cr3Var;
        long j5 = j2;
        while (j5 > 0) {
            xv1.c(cr3Var2);
            cr3 cr3VarC = cr3Var2.c();
            int i = cr3VarC.b + ((int) j3);
            cr3VarC.b = i;
            cr3VarC.c = Math.min(i + ((int) j5), cr3VarC.c);
            cr3 cr3Var3 = hxVar.R;
            if (cr3Var3 == null) {
                cr3VarC.g = cr3VarC;
                cr3VarC.f = cr3VarC;
                hxVar.R = cr3VarC;
            } else {
                cr3 cr3Var4 = cr3Var3.g;
                xv1.c(cr3Var4);
                cr3Var4.b(cr3VarC);
            }
            j5 -= (long) (cr3VarC.c - cr3VarC.b);
            cr3Var2 = cr3Var2.f;
            j3 = 0;
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        xv1.f(byteBuffer, "sink");
        cr3 cr3Var = this.R;
        if (cr3Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), cr3Var.c - cr3Var.b);
        byteBuffer.put(cr3Var.a, cr3Var.b, iMin);
        int i = cr3Var.b + iMin;
        cr3Var.b = i;
        this.S -= (long) iMin;
        if (i == cr3Var.c) {
            this.R = cr3Var.a();
            kr3.a(cr3Var);
        }
        return iMin;
    }

    @Override // defpackage.rx
    public final byte readByte() {
        if (this.S == 0) {
            throw new EOFException();
        }
        cr3 cr3Var = this.R;
        xv1.c(cr3Var);
        int i = cr3Var.b;
        int i2 = cr3Var.c;
        int i3 = i + 1;
        byte b = cr3Var.a[i];
        this.S--;
        if (i3 != i2) {
            cr3Var.b = i3;
            return b;
        }
        this.R = cr3Var.a();
        kr3.a(cr3Var);
        return b;
    }

    @Override // defpackage.rx
    public final int readInt() throws EOFException {
        if (this.S < 4) {
            throw new EOFException();
        }
        cr3 cr3Var = this.R;
        xv1.c(cr3Var);
        int i = cr3Var.b;
        int i2 = cr3Var.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = cr3Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.S -= 4;
        if (i5 != i2) {
            cr3Var.b = i5;
            return i6;
        }
        this.R = cr3Var.a();
        kr3.a(cr3Var);
        return i6;
    }

    @Override // defpackage.rx
    public final short readShort() throws EOFException {
        if (this.S < 2) {
            throw new EOFException();
        }
        cr3 cr3Var = this.R;
        xv1.c(cr3Var);
        int i = cr3Var.b;
        int i2 = cr3Var.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = cr3Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.S -= 2;
        if (i5 == i2) {
            this.R = cr3Var.a();
            kr3.a(cr3Var);
        } else {
            cr3Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.rx3
    public final long s(hx hxVar, long j) {
        xv1.f(hxVar, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount < 0: ").toString());
        }
        long j2 = this.S;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        hxVar.M(this, j);
        return j;
    }

    @Override // defpackage.rx
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            cr3 cr3Var = this.R;
            if (cr3Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, cr3Var.c - cr3Var.b);
            long j2 = iMin;
            this.S -= j2;
            j -= j2;
            int i = cr3Var.b + iMin;
            cr3Var.b = i;
            if (i == cr3Var.c) {
                this.R = cr3Var.a();
                kr3.a(cr3Var);
            }
        }
    }

    public final String toString() {
        return T().toString();
    }

    @Override // defpackage.qx
    public final /* bridge */ /* synthetic */ qx u(int i, byte[] bArr) {
        write(bArr, 0, i);
        return this;
    }

    public final boolean v() {
        return this.S == 0;
    }

    @Override // defpackage.qx
    public final /* bridge */ /* synthetic */ qx w(String str) {
        e0(str);
        return this;
    }

    @Override // defpackage.qx
    public final qx write(byte[] bArr) {
        xv1.f(bArr, "source");
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // defpackage.qx
    public final /* bridge */ /* synthetic */ qx writeByte(int i) {
        Y(i);
        return this;
    }

    @Override // defpackage.qx
    public final /* bridge */ /* synthetic */ qx writeInt(int i) {
        b0(i);
        return this;
    }

    @Override // defpackage.qx
    public final /* bridge */ /* synthetic */ qx writeShort(int i) {
        c0(i);
        return this;
    }

    @Override // defpackage.qx
    public final /* bridge */ /* synthetic */ qx y(uy uyVar) {
        W(uyVar);
        return this;
    }

    public final byte z(long j) {
        k16.b(this.S, j, 1L);
        cr3 cr3Var = this.R;
        if (cr3Var == null) {
            xv1.c(null);
            throw null;
        }
        long j2 = this.S;
        if (j2 - j < j) {
            while (j2 > j) {
                cr3Var = cr3Var.g;
                xv1.c(cr3Var);
                j2 -= (long) (cr3Var.c - cr3Var.b);
            }
            return cr3Var.a[(int) ((((long) cr3Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = cr3Var.c;
            int i2 = cr3Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return cr3Var.a[(int) ((((long) i2) + j) - j3)];
            }
            cr3Var = cr3Var.f;
            xv1.c(cr3Var);
            j3 = j4;
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        xv1.f(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            cr3 cr3VarV = V(1);
            int iMin = Math.min(i, 8192 - cr3VarV.c);
            byteBuffer.get(cr3VarV.a, cr3VarV.c, iMin);
            i -= iMin;
            cr3VarV.c += iMin;
        }
        this.S += (long) iRemaining;
        return iRemaining;
    }

    public final int read(byte[] bArr, int i, int i2) {
        k16.b(bArr.length, i, i2);
        cr3 cr3Var = this.R;
        if (cr3Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, cr3Var.c - cr3Var.b);
        byte[] bArr2 = cr3Var.a;
        int i3 = cr3Var.b;
        yg.q(bArr2, i, bArr, i3, i3 + iMin);
        int i4 = cr3Var.b + iMin;
        cr3Var.b = i4;
        this.S -= (long) iMin;
        if (i4 == cr3Var.c) {
            this.R = cr3Var.a();
            kr3.a(cr3Var);
        }
        return iMin;
    }

    public final void write(byte[] bArr, int i, int i2) {
        xv1.f(bArr, "source");
        long j = i2;
        k16.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            cr3 cr3VarV = V(1);
            int iMin = Math.min(i3 - i, 8192 - cr3VarV.c);
            int i4 = i + iMin;
            yg.q(bArr, cr3VarV.c, cr3VarV.a, i, i4);
            cr3VarV.c += iMin;
            i = i4;
        }
        this.S += j;
    }

    @Override // defpackage.rx
    public final hx b() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.kw3
    public final void close() {
    }

    @Override // defpackage.qx, defpackage.kw3, java.io.Flushable
    public final void flush() {
    }
}
