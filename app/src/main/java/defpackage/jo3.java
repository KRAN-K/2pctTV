package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jo3 {
    public final p9 a;
    public final int b;
    public final jx2 c;
    public bi d;
    public bi e;
    public bi f;
    public long g;

    public jo3(p9 p9Var) {
        this.a = p9Var;
        int i = ((po0) p9Var).b;
        this.b = i;
        this.c = new jx2(32);
        bi biVar = new bi(i, 0L);
        this.d = biVar;
        this.e = biVar;
        this.f = biVar;
    }

    public static bi d(bi biVar, long j, ByteBuffer byteBuffer, int i) {
        while (j >= biVar.S) {
            biVar = (bi) biVar.U;
        }
        while (i > 0) {
            int iMin = Math.min(i, (int) (biVar.S - j));
            o9 o9Var = (o9) biVar.T;
            byteBuffer.put(o9Var.a, ((int) (j - biVar.R)) + o9Var.b, iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == biVar.S) {
                biVar = (bi) biVar.U;
            }
        }
        return biVar;
    }

    public static bi e(bi biVar, long j, byte[] bArr, int i) {
        while (j >= biVar.S) {
            biVar = (bi) biVar.U;
        }
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (biVar.S - j));
            o9 o9Var = (o9) biVar.T;
            System.arraycopy(o9Var.a, ((int) (j - biVar.R)) + o9Var.b, bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == biVar.S) {
                biVar = (bi) biVar.U;
            }
        }
        return biVar;
    }

    public static bi f(bi biVar, io0 io0Var, h30 h30Var, jx2 jx2Var) {
        if (io0Var.c(1073741824)) {
            long j = h30Var.b;
            int iA = 1;
            jx2Var.D(1);
            bi biVarE = e(biVar, j, jx2Var.a, 1);
            long j2 = j + 1;
            byte b = jx2Var.a[0];
            boolean z = (b & 128) != 0;
            int i = b & 127;
            hg0 hg0Var = io0Var.U;
            byte[] bArr = (byte[]) hg0Var.e;
            if (bArr == null) {
                hg0Var.e = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            biVar = e(biVarE, j2, (byte[]) hg0Var.e, i);
            long j3 = j2 + ((long) i);
            if (z) {
                jx2Var.D(2);
                biVar = e(biVar, j3, jx2Var.a, 2);
                j3 += 2;
                iA = jx2Var.A();
            }
            int[] iArr = (int[]) hg0Var.g;
            if (iArr == null || iArr.length < iA) {
                iArr = new int[iA];
            }
            int[] iArr2 = (int[]) hg0Var.h;
            if (iArr2 == null || iArr2.length < iA) {
                iArr2 = new int[iA];
            }
            if (z) {
                int i2 = iA * 6;
                jx2Var.D(i2);
                biVar = e(biVar, j3, jx2Var.a, i2);
                j3 += (long) i2;
                jx2Var.G(0);
                for (int i3 = 0; i3 < iA; i3++) {
                    iArr[i3] = jx2Var.A();
                    iArr2[i3] = jx2Var.y();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = h30Var.a - ((int) (j3 - h30Var.b));
            }
            cj4 cj4Var = (cj4) h30Var.c;
            int i4 = lw4.a;
            byte[] bArr2 = cj4Var.b;
            byte[] bArr3 = (byte[]) hg0Var.e;
            int i5 = cj4Var.a;
            int i6 = cj4Var.c;
            int i7 = cj4Var.d;
            hg0Var.b = iA;
            hg0Var.g = iArr;
            hg0Var.h = iArr2;
            hg0Var.f = bArr2;
            hg0Var.e = bArr3;
            hg0Var.a = i5;
            hg0Var.c = i6;
            hg0Var.d = i7;
            MediaCodec.CryptoInfo cryptoInfo = (MediaCodec.CryptoInfo) hg0Var.i;
            cryptoInfo.numSubSamples = iA;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i5;
            if (lw4.a >= 24) {
                rt0 rt0Var = (rt0) hg0Var.j;
                rt0Var.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) rt0Var.T;
                pattern.set(i6, i7);
                ((MediaCodec.CryptoInfo) rt0Var.S).setPattern(pattern);
            }
            long j4 = h30Var.b;
            int i8 = (int) (j3 - j4);
            h30Var.b = j4 + ((long) i8);
            h30Var.a -= i8;
        }
        if (!io0Var.c(268435456)) {
            io0Var.z(h30Var.a);
            return d(biVar, h30Var.b, io0Var.V, h30Var.a);
        }
        jx2Var.D(4);
        bi biVarE2 = e(biVar, h30Var.b, jx2Var.a, 4);
        int iY = jx2Var.y();
        h30Var.b += 4;
        h30Var.a -= 4;
        io0Var.z(iY);
        bi biVarD = d(biVarE2, h30Var.b, io0Var.V, iY);
        h30Var.b += (long) iY;
        int i9 = h30Var.a - iY;
        h30Var.a = i9;
        ByteBuffer byteBuffer = io0Var.Y;
        if (byteBuffer == null || byteBuffer.capacity() < i9) {
            io0Var.Y = ByteBuffer.allocate(i9);
        } else {
            io0Var.Y.clear();
        }
        return d(biVarD, h30Var.b, io0Var.Y, h30Var.a);
    }

    public final void a(bi biVar) {
        if (((o9) biVar.T) == null) {
            return;
        }
        po0 po0Var = (po0) this.a;
        synchronized (po0Var) {
            bi biVar2 = biVar;
            while (biVar2 != null) {
                try {
                    o9[] o9VarArr = po0Var.f;
                    int i = po0Var.e;
                    po0Var.e = i + 1;
                    o9 o9Var = (o9) biVar2.T;
                    o9Var.getClass();
                    o9VarArr[i] = o9Var;
                    po0Var.d--;
                    biVar2 = (bi) biVar2.U;
                    if (biVar2 == null || ((o9) biVar2.T) == null) {
                        biVar2 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            po0Var.notifyAll();
        }
        biVar.T = null;
        biVar.U = null;
    }

    public final void b(long j) {
        bi biVar;
        if (j == -1) {
            return;
        }
        while (true) {
            biVar = this.d;
            if (j < biVar.S) {
                break;
            }
            p9 p9Var = this.a;
            o9 o9Var = (o9) biVar.T;
            po0 po0Var = (po0) p9Var;
            synchronized (po0Var) {
                o9[] o9VarArr = po0Var.f;
                int i = po0Var.e;
                po0Var.e = i + 1;
                o9VarArr[i] = o9Var;
                po0Var.d--;
                po0Var.notifyAll();
            }
            bi biVar2 = this.d;
            biVar2.T = null;
            bi biVar3 = (bi) biVar2.U;
            biVar2.U = null;
            this.d = biVar3;
        }
        if (this.e.R < biVar.R) {
            this.e = biVar;
        }
    }

    public final int c(int i) {
        o9 o9Var;
        bi biVar = this.f;
        if (((o9) biVar.T) == null) {
            po0 po0Var = (po0) this.a;
            synchronized (po0Var) {
                try {
                    int i2 = po0Var.d + 1;
                    po0Var.d = i2;
                    int i3 = po0Var.e;
                    if (i3 > 0) {
                        o9[] o9VarArr = po0Var.f;
                        int i4 = i3 - 1;
                        po0Var.e = i4;
                        o9Var = o9VarArr[i4];
                        o9Var.getClass();
                        po0Var.f[po0Var.e] = null;
                    } else {
                        o9 o9Var2 = new o9(new byte[po0Var.b], 0);
                        o9[] o9VarArr2 = po0Var.f;
                        if (i2 > o9VarArr2.length) {
                            po0Var.f = (o9[]) Arrays.copyOf(o9VarArr2, o9VarArr2.length * 2);
                        }
                        o9Var = o9Var2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            bi biVar2 = new bi(this.b, this.f.S);
            biVar.T = o9Var;
            biVar.U = biVar2;
        }
        return Math.min(i, (int) (this.f.S - this.g));
    }
}
