package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hj1 implements rx3 {
    public byte R;
    public final cg3 S;
    public final Inflater T;
    public final iu1 U;
    public final CRC32 V;

    public hj1(rx3 rx3Var) {
        xv1.f(rx3Var, "source");
        cg3 cg3Var = new cg3(rx3Var);
        this.S = cg3Var;
        Inflater inflater = new Inflater(true);
        this.T = inflater;
        this.U = new iu1(cg3Var, inflater);
        this.V = new CRC32();
    }

    public static void a(int i, int i2, String str) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.S.R.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.U.close();
    }

    public final void d(hx hxVar, long j, long j2) {
        cr3 cr3Var = hxVar.R;
        xv1.c(cr3Var);
        while (true) {
            int i = cr3Var.c;
            int i2 = cr3Var.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            cr3Var = cr3Var.f;
            xv1.c(cr3Var);
        }
        while (j2 > 0) {
            int i3 = (int) (((long) cr3Var.b) + j);
            int iMin = (int) Math.min(cr3Var.c - i3, j2);
            this.V.update(cr3Var.a, i3, iMin);
            j2 -= (long) iMin;
            cr3Var = cr3Var.f;
            xv1.c(cr3Var);
            j = 0;
        }
    }

    @Override // defpackage.rx3
    public final long s(hx hxVar, long j) throws IOException {
        hj1 hj1Var = this;
        xv1.f(hxVar, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount < 0: ").toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b = hj1Var.R;
        CRC32 crc32 = hj1Var.V;
        cg3 cg3Var = hj1Var.S;
        if (b == 0) {
            cg3Var.O(10L);
            hx hxVar2 = cg3Var.S;
            byte bZ = hxVar2.z(3L);
            boolean z = ((bZ >> 1) & 1) == 1;
            if (z) {
                hj1Var.d(hxVar2, 0L, 10L);
            }
            a(8075, cg3Var.readShort(), "ID1ID2");
            cg3Var.skip(8L);
            if (((bZ >> 2) & 1) == 1) {
                cg3Var.O(2L);
                if (z) {
                    d(hxVar2, 0L, 2L);
                }
                short s = hxVar2.readShort();
                long j2 = ((short) (((s & 255) << 8) | ((s & 65280) >>> 8))) & 65535;
                cg3Var.O(j2);
                if (z) {
                    d(hxVar2, 0L, j2);
                }
                cg3Var.skip(j2);
            }
            if (((bZ >> 3) & 1) == 1) {
                long jD = cg3Var.d((byte) 0, 0L, Long.MAX_VALUE);
                if (jD == -1) {
                    throw new EOFException();
                }
                if (z) {
                    d(hxVar2, 0L, jD + 1);
                }
                cg3Var.skip(jD + 1);
            }
            if (((bZ >> 4) & 1) == 1) {
                long jD2 = cg3Var.d((byte) 0, 0L, Long.MAX_VALUE);
                if (jD2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    hj1Var = this;
                    hj1Var.d(hxVar2, 0L, jD2 + 1);
                } else {
                    hj1Var = this;
                }
                cg3Var.skip(jD2 + 1);
            } else {
                hj1Var = this;
            }
            if (z) {
                cg3Var.O(2L);
                short s2 = hxVar2.readShort();
                a((short) (((s2 & 255) << 8) | ((s2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            hj1Var.R = (byte) 1;
        }
        if (hj1Var.R == 1) {
            long j3 = hxVar.S;
            long jS = hj1Var.U.s(hxVar, j);
            if (jS != -1) {
                hj1Var.d(hxVar, j3, jS);
                return jS;
            }
            hj1Var.R = (byte) 2;
        }
        if (hj1Var.R == 2) {
            a(cg3Var.k(), (int) crc32.getValue(), "CRC");
            a(cg3Var.k(), (int) hj1Var.T.getBytesWritten(), "ISIZE");
            hj1Var.R = (byte) 3;
            if (!cg3Var.a()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
