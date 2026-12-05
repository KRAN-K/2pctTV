package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cg3 implements rx {
    public final rx3 R;
    public final hx S;
    public boolean T;

    public cg3(rx3 rx3Var) {
        xv1.f(rx3Var, "source");
        this.R = rx3Var;
        this.S = new hx();
    }

    @Override // defpackage.rx
    public final String A(Charset charset) {
        rx3 rx3Var = this.R;
        hx hxVar = this.S;
        hxVar.X(rx3Var);
        return hxVar.K(hxVar.S, charset);
    }

    @Override // defpackage.rx
    public final uy C() {
        rx3 rx3Var = this.R;
        hx hxVar = this.S;
        hxVar.X(rx3Var);
        return hxVar.g(hxVar.S);
    }

    @Override // defpackage.rx
    public final boolean F(long j) {
        hx hxVar;
        if (j < 0) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount < 0: ").toString());
        }
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        do {
            hxVar = this.S;
            if (hxVar.S >= j) {
                return true;
            }
        } while (this.R.s(hxVar, 8192L) != -1);
        return false;
    }

    @Override // defpackage.rx
    public final String I() {
        return o(Long.MAX_VALUE);
    }

    @Override // defpackage.rx
    public final long N(hx hxVar) {
        hx hxVar2;
        long j = 0;
        while (true) {
            rx3 rx3Var = this.R;
            hxVar2 = this.S;
            if (rx3Var.s(hxVar2, 8192L) == -1) {
                break;
            }
            long jQ = hxVar2.q();
            if (jQ > 0) {
                j += jQ;
                hxVar.M(hxVar2, jQ);
            }
        }
        long j2 = hxVar2.S;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        hxVar.M(hxVar2, j2);
        return j3;
    }

    @Override // defpackage.rx
    public final void O(long j) throws EOFException {
        if (!F(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.rx
    public final long R() throws EOFException {
        hx hxVar;
        O(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zF = F(i2);
            hxVar = this.S;
            if (!zF) {
                break;
            }
            byte bZ = hxVar.z(i);
            if ((bZ < 48 || bZ > 57) && ((bZ < 97 || bZ > 102) && (bZ < 65 || bZ > 70))) {
                if (i != 0) {
                    break;
                }
                p66.a(16);
                p66.a(16);
                String string = Integer.toString(bZ, 16);
                xv1.e(string, "toString(this, checkRadix(radix))");
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return hxVar.R();
    }

    @Override // defpackage.rx
    public final InputStream S() {
        return new fx(this, 1);
    }

    public final boolean a() {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        hx hxVar = this.S;
        return hxVar.v() && this.R.s(hxVar, 8192L) == -1;
    }

    @Override // defpackage.rx
    public final hx b() {
        return this.S;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.R.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.T) {
            return;
        }
        this.T = true;
        this.R.close();
        this.S.a();
    }

    public final long d(byte b, long j, long j2) {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        if (0 > j2) {
            throw new IllegalArgumentException(cd2.n(j2, "fromIndex=0 toIndex=").toString());
        }
        long jMax = 0;
        while (jMax < j2) {
            hx hxVar = this.S;
            byte b2 = b;
            long j3 = j2;
            long jE = hxVar.E(b2, jMax, j3);
            if (jE != -1) {
                return jE;
            }
            long j4 = hxVar.S;
            if (j4 >= j3 || this.R.s(hxVar, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    public final long f() throws EOFException {
        hx hxVar;
        long j;
        byte b;
        O(1L);
        long j2 = 0;
        while (true) {
            long j3 = j2 + 1;
            boolean zF = F(j3);
            hxVar = this.S;
            if (!zF) {
                break;
            }
            byte bZ = hxVar.z(j2);
            if ((bZ < 48 || bZ > 57) && !(j2 == 0 && bZ == 45)) {
                if (j2 != 0) {
                    break;
                }
                p66.a(16);
                p66.a(16);
                String string = Integer.toString(bZ, 16);
                xv1.e(string, "toString(this, checkRadix(radix))");
                throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
            }
            j2 = j3;
        }
        long j4 = 0;
        if (hxVar.S == 0) {
            throw new EOFException();
        }
        int i = 0;
        boolean z = false;
        long j5 = 0;
        long j6 = -7;
        boolean z2 = false;
        loop1: while (true) {
            cr3 cr3Var = hxVar.R;
            xv1.c(cr3Var);
            byte[] bArr = cr3Var.a;
            int i2 = cr3Var.b;
            int i3 = cr3Var.c;
            while (true) {
                if (i2 >= i3) {
                    j = j4;
                    break;
                }
                b = bArr[i2];
                j = j4;
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j5 < -922337203685477580L || (j5 == -922337203685477580L && i4 < j6)) {
                        break loop1;
                    }
                    j5 = (j5 * 10) + ((long) i4);
                } else {
                    if (b != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j6--;
                    z = true;
                }
                i2++;
                i++;
                j4 = j;
                z2 = z2;
            }
            if (i2 == i3) {
                hxVar.R = cr3Var.a();
                kr3.a(cr3Var);
            } else {
                cr3Var.b = i2;
            }
            if (z2 || hxVar.R == null) {
                long j7 = hxVar.S - ((long) i);
                hxVar.S = j7;
                if (i >= (z ? 2 : 1)) {
                    return z ? j5 : -j5;
                }
                if (j7 == j) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + k16.d(hxVar.z(j)));
            }
            j4 = j;
        }
        hx hxVar2 = new hx();
        hxVar2.Z(j5);
        hxVar2.Y(b);
        if (!z) {
            hxVar2.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(hxVar2.L()));
    }

    @Override // defpackage.rx
    public final uy g(long j) throws EOFException {
        O(j);
        return this.S.g(j);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.T;
    }

    @Override // defpackage.rx
    public final byte[] j() {
        rx3 rx3Var = this.R;
        hx hxVar = this.S;
        hxVar.X(rx3Var);
        return hxVar.G(hxVar.S);
    }

    public final int k() throws EOFException {
        O(4L);
        int i = this.S.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // defpackage.rx
    public final int l(kv2 kv2Var) throws EOFException {
        hx hxVar;
        xv1.f(kv2Var, "options");
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        do {
            hxVar = this.S;
            int iB = e.b(hxVar, kv2Var, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                hxVar.skip(kv2Var.R[iB].c());
                return iB;
            }
        } while (this.R.s(hxVar, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.rx
    public final String m() throws EOFException {
        long jD = d((byte) 10, 0L, Long.MAX_VALUE);
        hx hxVar = this.S;
        if (jD != -1) {
            return e.a(hxVar, jD);
        }
        long j = hxVar.S;
        if (j == 0) {
            return null;
        }
        O(j);
        return hxVar.K(j, u80.a);
    }

    @Override // defpackage.rx
    public final String o(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(cd2.n(j, "limit < 0: ").toString());
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jD = d((byte) 10, 0L, j2);
        hx hxVar = this.S;
        if (jD != -1) {
            return e.a(hxVar, jD);
        }
        if (j2 < Long.MAX_VALUE && F(j2) && hxVar.z(j2 - 1) == 13 && F(j2 + 1) && hxVar.z(j2) == 10) {
            return e.a(hxVar, j2);
        }
        hx hxVar2 = new hx();
        hxVar.r(hxVar2, 0L, Math.min(32, hxVar.S));
        throw new EOFException("\\n not found: limit=" + Math.min(hxVar.S, j) + " content=" + hxVar2.g(hxVar2.S).d() + (char) 8230);
    }

    @Override // defpackage.rx
    public final cg3 peek() {
        return d16.b(new yx2(this));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        xv1.f(byteBuffer, "sink");
        hx hxVar = this.S;
        if (hxVar.S == 0 && this.R.s(hxVar, 8192L) == -1) {
            return -1;
        }
        return hxVar.read(byteBuffer);
    }

    @Override // defpackage.rx
    public final byte readByte() throws EOFException {
        O(1L);
        return this.S.readByte();
    }

    @Override // defpackage.rx
    public final int readInt() throws EOFException {
        O(4L);
        return this.S.readInt();
    }

    @Override // defpackage.rx
    public final short readShort() throws EOFException {
        O(2L);
        return this.S.readShort();
    }

    @Override // defpackage.rx3
    public final long s(hx hxVar, long j) {
        xv1.f(hxVar, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount < 0: ").toString());
        }
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        hx hxVar2 = this.S;
        if (hxVar2.S == 0 && this.R.s(hxVar2, 8192L) == -1) {
            return -1L;
        }
        return hxVar2.s(hxVar, Math.min(j, hxVar2.S));
    }

    @Override // defpackage.rx
    public final void skip(long j) throws EOFException {
        if (this.T) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            hx hxVar = this.S;
            if (hxVar.S == 0 && this.R.s(hxVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, hxVar.S);
            hxVar.skip(jMin);
            j -= jMin;
        }
    }

    public final String toString() {
        return "buffer(" + this.R + ')';
    }
}
