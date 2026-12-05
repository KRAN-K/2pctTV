package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class db2 extends ms {
    public static final byte[] v1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public float A0;
    public float B0;
    public ra2 C0;
    public mc1 D0;
    public MediaFormat E0;
    public boolean F0;
    public float G0;
    public ArrayDeque H0;
    public ab2 I0;
    public wa2 J0;
    public int K0;
    public boolean L0;
    public boolean M0;
    public boolean N0;
    public boolean O0;
    public boolean P0;
    public boolean Q0;
    public boolean R0;
    public boolean S0;
    public boolean T0;
    public long U0;
    public int V0;
    public int W0;
    public ByteBuffer X0;
    public boolean Y0;
    public boolean Z0;
    public boolean a1;
    public boolean b1;
    public boolean c1;
    public boolean d1;
    public int e1;
    public int f1;
    public int g1;
    public boolean h1;
    public final qa2 i0;
    public boolean i1;
    public final eb2 j0;
    public boolean j1;
    public final boolean k0;
    public long k1;
    public final float l0;
    public long l1;
    public final io0 m0;
    public boolean m1;
    public final io0 n0;
    public boolean n1;
    public final io0 o0;
    public boolean o1;
    public final kt p0;
    public boolean p1;
    public final MediaCodec.BufferInfo q0;
    public q61 q1;
    public final ArrayDeque r0;
    public fo0 r1;
    public final lt2 s0;
    public cb2 s1;
    public mc1 t0;
    public long t1;
    public mc1 u0;
    public boolean u1;
    public ny0 v0;
    public ny0 w0;
    public h71 x0;
    public MediaCrypto y0;
    public final long z0;

    public db2(int i, qa2 qa2Var, eb2 eb2Var, boolean z, float f) {
        super(i);
        this.i0 = qa2Var;
        eb2Var.getClass();
        this.j0 = eb2Var;
        this.k0 = z;
        this.l0 = f;
        this.m0 = new io0(0, 0);
        this.n0 = new io0(0, 0);
        this.o0 = new io0(2, 0);
        kt ktVar = new kt(2, 0);
        ktVar.d0 = 32;
        this.p0 = ktVar;
        this.q0 = new MediaCodec.BufferInfo();
        this.A0 = 1.0f;
        this.B0 = 1.0f;
        this.z0 = -9223372036854775807L;
        this.r0 = new ArrayDeque();
        this.s1 = cb2.e;
        ktVar.z(0);
        ktVar.V.order(ByteOrder.nativeOrder());
        lt2 lt2Var = new lt2(0, false);
        lt2Var.U = wj.a;
        lt2Var.T = 0;
        lt2Var.S = 2;
        this.s0 = lt2Var;
        this.G0 = -1.0f;
        this.K0 = 0;
        this.e1 = 0;
        this.V0 = -1;
        this.W0 = -1;
        this.U0 = -9223372036854775807L;
        this.k1 = -9223372036854775807L;
        this.l1 = -9223372036854775807L;
        this.t1 = -9223372036854775807L;
        this.f1 = 0;
        this.g1 = 0;
        this.r1 = new fo0();
    }

    @Override // defpackage.ms
    public void A(float f, float f2) throws q61 {
        this.A0 = f;
        this.B0 = f2;
        t0(this.D0);
    }

    @Override // defpackage.ms
    public final int B(mc1 mc1Var) throws q61 {
        try {
            return s0(this.j0, mc1Var);
        } catch (gb2 e) {
            throw d(e, mc1Var, false, 4002);
        }
    }

    @Override // defpackage.ms
    public final int C() {
        return 8;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0320  */
    /* JADX WARN: Code duplicated, block: B:120:0x0328 A[LOOP:0: B:25:0x008e->B:120:0x0328, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.nio.Buffer, java.nio.ByteBuffer] */
    public final boolean D(long j, long j2) throws q61 {
        kt ktVar;
        int length;
        ByteBuffer byteBuffer;
        ?? r2;
        r26.g(!this.n1);
        kt ktVar2 = this.p0;
        if (ktVar2.C()) {
            ByteBuffer byteBuffer2 = ktVar2.V;
            int i = this.W0;
            int i2 = ktVar2.c0;
            long j3 = ktVar2.X;
            boolean zU = U(this.c0, ktVar2.b0);
            boolean zC = ktVar2.c(4);
            mc1 mc1Var = this.u0;
            mc1Var.getClass();
            ktVar = ktVar2;
            if (i0(j, j2, null, byteBuffer2, i, 0, i2, j3, zU, zC, mc1Var)) {
                d0(ktVar.b0);
                ktVar.x();
            }
        }
        ktVar = ktVar2;
        if (this.m1) {
            this.n1 = true;
            return false;
        }
        boolean z = false;
        boolean z2 = this.b1;
        io0 io0Var = this.o0;
        if (z2) {
            r26.g(ktVar.B(io0Var));
            this.b1 = false;
        }
        if (this.c1) {
            if (ktVar.C()) {
                return true;
            }
            G();
            this.c1 = false;
            V();
            if (!this.a1) {
                return false;
            }
        }
        r26.g(!this.m1);
        rt0 rt0Var = this.T;
        rt0Var.p();
        io0Var.x();
        while (true) {
            io0Var.x();
            int iW = w(rt0Var, io0Var, z ? 1 : 0);
            if (iW == -5) {
                a0(rt0Var);
            } else if (iW != -4) {
                if (iW != -3) {
                    throw new IllegalStateException();
                }
                if (h()) {
                    this.l1 = this.k1;
                }
            } else if (io0Var.c(4)) {
                this.m1 = true;
                this.l1 = this.k1;
            } else {
                this.k1 = Math.max(this.k1, io0Var.X);
                if (h() || this.n0.c(536870912)) {
                    this.l1 = this.k1;
                }
                byte[] bArr = null;
                if (this.o1) {
                    mc1 mc1Var2 = this.t0;
                    mc1Var2.getClass();
                    this.u0 = mc1Var2;
                    if (Objects.equals(mc1Var2.m, "audio/opus") && !this.u0.p.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.u0.p.get(z ? 1 : 0);
                        int i3 = (bArr2[10] & 255) | ((bArr2[11] & 255) << 8);
                        mc1 mc1Var3 = this.u0;
                        mc1Var3.getClass();
                        lc1 lc1VarA = mc1Var3.a();
                        lc1VarA.C = i3;
                        this.u0 = new mc1(lc1VarA);
                    }
                    b0(this.u0, null);
                    this.o1 = z;
                }
                io0Var.A();
                mc1 mc1Var4 = this.u0;
                if (mc1Var4 != null && Objects.equals(mc1Var4.m, "audio/opus")) {
                    if (io0Var.c(268435456)) {
                        io0Var.T = this.u0;
                        S(io0Var);
                    }
                    if (this.c0 - io0Var.X <= 80000) {
                        mc1 mc1Var5 = this.u0;
                        mc1Var5.getClass();
                        List list = mc1Var5.p;
                        lt2 lt2Var = this.s0;
                        lt2Var.getClass();
                        io0Var.V.getClass();
                        if (io0Var.V.limit() - io0Var.V.position() != 0) {
                            if (lt2Var.S == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(z ? 1 : 0);
                            }
                            ?? r5 = io0Var.V;
                            int iPosition = r5.position();
                            int iLimit = r5.limit();
                            int i4 = iLimit - iPosition;
                            int i5 = (i4 + 255) / 255;
                            int i6 = i5 + 27 + i4;
                            if (lt2Var.S == 2) {
                                length = bArr != null ? bArr.length + 28 : 47;
                                i6 = (length == true ? 1 : 0) + 44 + i6;
                            } else {
                                length = z ? 1 : 0;
                            }
                            int i7 = i6;
                            if (((ByteBuffer) lt2Var.U).capacity() < i7) {
                                lt2Var.U = ByteBuffer.allocate(i7).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                ((ByteBuffer) lt2Var.U).clear();
                            }
                            ByteBuffer byteBuffer3 = (ByteBuffer) lt2Var.U;
                            if (lt2Var.S == 2) {
                                if (bArr != null) {
                                    lt2.g(byteBuffer3, 0L, 0, 1, true);
                                    byteBuffer = byteBuffer3;
                                    long length2 = bArr.length;
                                    l26.b(length2, "out of range: %s", (length2 >> 8) == 0);
                                    byteBuffer.put((byte) length2);
                                    byteBuffer.put(bArr);
                                    byteBuffer.putInt(22, lw4.k(byteBuffer.arrayOffset(), byteBuffer.array(), bArr.length + 28, 0));
                                    byteBuffer.position(bArr.length + 28);
                                } else {
                                    byteBuffer = byteBuffer3;
                                    byteBuffer.put(lt2.V);
                                }
                                byteBuffer.put(lt2.W);
                                r2 = 0;
                            } else {
                                io0Var = io0Var;
                                byteBuffer = byteBuffer3;
                                r2 = z;
                            }
                            int iB = lt2Var.T + ((int) ((i16.b(r5.get(r2), r5.limit() > 1 ? r5.get(1) : (byte) 0) * 48000) / 1000000));
                            lt2Var.T = iB;
                            lt2.g(byteBuffer, iB, lt2Var.S, i5, false);
                            for (int i8 = 0; i8 < i5; i8++) {
                                if (i4 >= 255) {
                                    byteBuffer.put((byte) -1);
                                    i4 -= 255;
                                } else {
                                    byteBuffer.put((byte) i4);
                                    i4 = 0;
                                }
                            }
                            while (iPosition < iLimit) {
                                byteBuffer.put(r5.get(iPosition));
                                iPosition++;
                            }
                            r5.position(r5.limit());
                            byteBuffer.flip();
                            if (lt2Var.S == 2) {
                                byteBuffer.putInt(length + 66, lw4.k(byteBuffer.arrayOffset() + length + 44, byteBuffer.array(), byteBuffer.limit() - byteBuffer.position(), 0));
                            } else {
                                byteBuffer.putInt(22, lw4.k(byteBuffer.arrayOffset(), byteBuffer.array(), byteBuffer.limit() - byteBuffer.position(), 0));
                            }
                            lt2Var.S++;
                            lt2Var.U = byteBuffer;
                            io0Var.x();
                            io0Var = io0Var;
                            io0Var.z(((ByteBuffer) lt2Var.U).remaining());
                            io0Var.V.put((ByteBuffer) lt2Var.U);
                            io0Var.A();
                        }
                    }
                }
                if (ktVar.C()) {
                    long j4 = this.c0;
                    if (U(j4, ktVar.b0) == U(j4, io0Var.X)) {
                        if (!ktVar.B(io0Var)) {
                            z = false;
                        }
                    }
                } else if (!ktVar.B(io0Var)) {
                    z = false;
                }
                this.b1 = true;
            }
            if (ktVar.C()) {
                ktVar.A();
            }
            return ktVar.C() || this.m1 || this.c1;
        }
    }

    public abstract ko0 E(wa2 wa2Var, mc1 mc1Var, mc1 mc1Var2);

    public va2 F(IllegalStateException illegalStateException, wa2 wa2Var) {
        return new va2(illegalStateException, wa2Var);
    }

    public final void G() {
        this.c1 = false;
        this.p0.x();
        this.o0.x();
        this.b1 = false;
        this.a1 = false;
        lt2 lt2Var = this.s0;
        lt2Var.getClass();
        lt2Var.U = wj.a;
        lt2Var.T = 0;
        lt2Var.S = 2;
    }

    public final boolean H() throws q61 {
        if (!this.h1) {
            u0();
            return true;
        }
        this.f1 = 1;
        if (this.M0 || this.O0) {
            this.g1 = 3;
            return false;
        }
        this.g1 = 2;
        return true;
    }

    public final boolean I(long j, long j2) throws q61 {
        boolean z;
        MediaCodec.BufferInfo bufferInfo;
        boolean zI0;
        int iO;
        ra2 ra2Var = this.C0;
        ra2Var.getClass();
        int i = this.W0;
        MediaCodec.BufferInfo bufferInfo2 = this.q0;
        if (i < 0) {
            if (this.P0 && this.i1) {
                try {
                    iO = ra2Var.o(bufferInfo2);
                } catch (IllegalStateException unused) {
                    h0();
                    if (this.n1) {
                        k0();
                    }
                }
            } else {
                iO = ra2Var.o(bufferInfo2);
            }
            if (iO < 0) {
                if (iO != -2) {
                    if (this.T0 && (this.m1 || this.f1 == 2)) {
                        h0();
                        return false;
                    }
                    return false;
                }
                this.j1 = true;
                ra2 ra2Var2 = this.C0;
                ra2Var2.getClass();
                MediaFormat mediaFormatH = ra2Var2.h();
                if (this.K0 != 0 && mediaFormatH.getInteger("width") == 32 && mediaFormatH.getInteger("height") == 32) {
                    this.S0 = true;
                    return true;
                }
                this.E0 = mediaFormatH;
                this.F0 = true;
                return true;
            }
            if (this.S0) {
                this.S0 = false;
                ra2Var.q(iO, false);
                return true;
            }
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                h0();
                return false;
            }
            this.W0 = iO;
            ByteBuffer byteBufferY = ra2Var.y(iO);
            this.X0 = byteBufferY;
            if (byteBufferY != null) {
                byteBufferY.position(bufferInfo2.offset);
                this.X0.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.Q0 && bufferInfo2.presentationTimeUs == 0 && (bufferInfo2.flags & 4) != 0 && this.k1 != -9223372036854775807L) {
                bufferInfo2.presentationTimeUs = this.l1;
            }
            long j3 = bufferInfo2.presentationTimeUs;
            this.Y0 = j3 < this.c0;
            long j4 = this.l1;
            this.Z0 = j4 != -9223372036854775807L && j4 <= j3;
            v0(j3);
        }
        if (this.P0 && this.i1) {
            try {
                ByteBuffer byteBuffer = this.X0;
                int i2 = this.W0;
                int i3 = bufferInfo2.flags;
                long j5 = bufferInfo2.presentationTimeUs;
                boolean z2 = this.Y0;
                boolean z3 = this.Z0;
                mc1 mc1Var = this.u0;
                mc1Var.getClass();
                z = false;
                bufferInfo = bufferInfo2;
                try {
                    zI0 = i0(j, j2, ra2Var, byteBuffer, i2, i3, 1, j5, z2, z3, mc1Var);
                } catch (IllegalStateException unused2) {
                    h0();
                    if (!this.n1) {
                        return z;
                    }
                    k0();
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            bufferInfo = bufferInfo2;
            ByteBuffer byteBuffer2 = this.X0;
            int i4 = this.W0;
            int i5 = bufferInfo.flags;
            long j6 = bufferInfo.presentationTimeUs;
            boolean z4 = this.Y0;
            boolean z5 = this.Z0;
            mc1 mc1Var2 = this.u0;
            mc1Var2.getClass();
            zI0 = i0(j, j2, ra2Var, byteBuffer2, i4, i5, 1, j6, z4, z5, mc1Var2);
        }
        if (!zI0) {
            return z;
        }
        d0(bufferInfo.presentationTimeUs);
        boolean z6 = (bufferInfo.flags & 4) != 0 ? true : z;
        this.W0 = -1;
        this.X0 = null;
        if (!z6) {
            return r15;
        }
        h0();
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x019a  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:116:0x01df  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fa A[Catch: CryptoException -> 0x0202, TRY_ENTER, TryCatch #0 {CryptoException -> 0x0202, blocks: (B:122:0x01fa, B:125:0x0204), top: B:134:0x01f8 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0204 A[Catch: CryptoException -> 0x0202, TRY_LEAVE, TryCatch #0 {CryptoException -> 0x0202, blocks: (B:122:0x01fa, B:125:0x0204), top: B:134:0x01f8 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0091 A[EDGE_INSN: B:140:0x0091->B:33:0x0091 BREAK  A[LOOP:0: B:30:0x006f->B:32:0x007c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[LOOP:0: B:30:0x006f->B:32:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7 A[Catch: CryptoException -> 0x00f7, TRY_LEAVE, TryCatch #2 {CryptoException -> 0x00f7, blocks: (B:58:0x00e1, B:61:0x00e7), top: B:138:0x00e1 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0107  */
    /* JADX WARN: Code duplicated, block: B:74:0x011b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0123  */
    /* JADX WARN: Code duplicated, block: B:78:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x012b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0131  */
    /* JADX WARN: Code duplicated, block: B:85:0x0148 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x0159  */
    /* JADX WARN: Code duplicated, block: B:91:0x0162  */
    /* JADX WARN: Code duplicated, block: B:92:0x0164  */
    /* JADX WARN: Code duplicated, block: B:95:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    /* JADX WARN: Code duplicated, block: B:98:0x0188  */
    public final boolean J() throws q61 {
        int iPosition;
        rt0 rt0Var;
        int iW;
        boolean zC;
        long j;
        int iN;
        ArrayDeque arrayDeque;
        ByteBuffer byteBuffer;
        int iPosition2;
        int i;
        int i2;
        int i3;
        ByteBuffer byteBuffer2;
        int i4;
        hg0 hg0Var;
        int i5;
        mc1 mc1Var;
        ra2 ra2Var = this.C0;
        if (ra2Var != null && this.f1 != 2 && !this.m1) {
            int i6 = this.V0;
            io0 io0Var = this.n0;
            if (i6 < 0) {
                int iM = ra2Var.m();
                this.V0 = iM;
                if (iM >= 0) {
                    io0Var.V = ra2Var.w(iM);
                    io0Var.x();
                    if (this.f1 == 1) {
                        if (!this.T0) {
                            this.i1 = true;
                            ra2Var.e(this.V0, 0, 0L, 4);
                            this.V0 = -1;
                            io0Var.V = null;
                        }
                        this.f1 = 2;
                        return false;
                    }
                    if (this.R0) {
                        this.R0 = false;
                        ByteBuffer byteBuffer3 = io0Var.V;
                        byteBuffer3.getClass();
                        byteBuffer3.put(v1);
                        ra2Var.e(this.V0, 38, 0L, 0);
                        this.V0 = -1;
                        io0Var.V = null;
                        this.h1 = true;
                        return true;
                    }
                    if (this.e1 == 1) {
                        i5 = 0;
                        while (true) {
                            mc1Var = this.D0;
                            mc1Var.getClass();
                            if (i5 < mc1Var.p.size()) {
                                break;
                            }
                            byte[] bArr = (byte[]) this.D0.p.get(i5);
                            ByteBuffer byteBuffer4 = io0Var.V;
                            byteBuffer4.getClass();
                            byteBuffer4.put(bArr);
                            i5++;
                        }
                        this.e1 = 2;
                    }
                    ByteBuffer byteBuffer5 = io0Var.V;
                    byteBuffer5.getClass();
                    iPosition = byteBuffer5.position();
                    rt0Var = this.T;
                    rt0Var.p();
                    try {
                        iW = w(rt0Var, io0Var, 0);
                        if (iW == -3) {
                            if (h()) {
                                this.l1 = this.k1;
                                return false;
                            }
                        } else {
                            if (iW == -5) {
                                if (this.e1 == 2) {
                                    io0Var.x();
                                    this.e1 = 1;
                                }
                                a0(rt0Var);
                                return true;
                            }
                            if (io0Var.c(4)) {
                                if (!this.h1 || io0Var.c(1)) {
                                    zC = io0Var.c(1073741824);
                                    if (zC) {
                                        hg0Var = io0Var.U;
                                        if (iPosition == 0) {
                                            hg0Var.getClass();
                                        } else {
                                            if (((int[]) hg0Var.g) == null) {
                                                int[] iArr = new int[1];
                                                hg0Var.g = iArr;
                                                ((MediaCodec.CryptoInfo) hg0Var.i).numBytesOfClearData = iArr;
                                            }
                                            int[] iArr2 = (int[]) hg0Var.g;
                                            iArr2[0] = iArr2[0] + iPosition;
                                        }
                                    }
                                    if (this.L0 && !zC) {
                                        byteBuffer = io0Var.V;
                                        byteBuffer.getClass();
                                        iPosition2 = byteBuffer.position();
                                        i = 0;
                                        i2 = 0;
                                        while (true) {
                                            i3 = i + 1;
                                            if (i3 >= iPosition2) {
                                                byteBuffer.clear();
                                                break;
                                            }
                                            i4 = byteBuffer.get(i) & 255;
                                            if (i2 == 3) {
                                                if (i4 == 1 && (byteBuffer.get(i3) & 31) == 7) {
                                                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                                                    byteBufferDuplicate.position(i - 3);
                                                    byteBufferDuplicate.limit(iPosition2);
                                                    byteBuffer.position(0);
                                                    byteBuffer.put(byteBufferDuplicate);
                                                    break;
                                                }
                                            } else if (i4 == 0) {
                                                i2++;
                                            }
                                            if (i4 != 0) {
                                                i2 = 0;
                                            }
                                            i = i3;
                                        }
                                        byteBuffer2 = io0Var.V;
                                        byteBuffer2.getClass();
                                        if (byteBuffer2.position() != 0) {
                                            this.L0 = false;
                                        }
                                    }
                                    j = io0Var.X;
                                    if (this.o1) {
                                        arrayDeque = this.r0;
                                        if (arrayDeque.isEmpty()) {
                                            di diVar = this.s1.d;
                                            mc1 mc1Var2 = this.t0;
                                            mc1Var2.getClass();
                                            diVar.a(mc1Var2, j);
                                        } else {
                                            di diVar2 = ((cb2) arrayDeque.peekLast()).d;
                                            mc1 mc1Var3 = this.t0;
                                            mc1Var3.getClass();
                                            diVar2.a(mc1Var3, j);
                                        }
                                        this.o1 = false;
                                    }
                                    this.k1 = Math.max(this.k1, j);
                                    if (h() || io0Var.c(536870912)) {
                                        this.l1 = this.k1;
                                    }
                                    io0Var.A();
                                    if (io0Var.c(268435456)) {
                                        S(io0Var);
                                    }
                                    f0(io0Var);
                                    iN = N(io0Var);
                                    try {
                                        if (zC) {
                                            ra2Var.a(this.V0, io0Var.U, j, iN);
                                        } else {
                                            int i7 = this.V0;
                                            ByteBuffer byteBuffer6 = io0Var.V;
                                            byteBuffer6.getClass();
                                            ra2Var.e(i7, byteBuffer6.limit(), j, iN);
                                        }
                                        this.V0 = -1;
                                        io0Var.V = null;
                                        this.h1 = true;
                                        this.e1 = 0;
                                        this.r1.c++;
                                        return true;
                                    } catch (MediaCodec.CryptoException e) {
                                        throw d(e, this.t0, false, lw4.t(e.getErrorCode()));
                                    }
                                }
                                io0Var.x();
                                if (this.e1 == 2) {
                                    this.e1 = 1;
                                    return true;
                                }
                                return true;
                            }
                            this.l1 = this.k1;
                            if (this.e1 == 2) {
                                io0Var.x();
                                this.e1 = 1;
                            }
                            this.m1 = true;
                            if (!this.h1) {
                                h0();
                                return false;
                            }
                            try {
                                if (this.T0) {
                                    this.i1 = true;
                                    ra2Var.e(this.V0, 0, 0L, 4);
                                    this.V0 = -1;
                                    io0Var.V = null;
                                    return false;
                                }
                            } catch (MediaCodec.CryptoException e2) {
                                throw d(e2, this.t0, false, lw4.t(e2.getErrorCode()));
                            }
                        }
                    } catch (ho0 e3) {
                        X(e3);
                        j0(0);
                        K();
                        return true;
                    }
                }
            } else {
                if (this.f1 == 1) {
                    if (!this.T0) {
                        this.i1 = true;
                        ra2Var.e(this.V0, 0, 0L, 4);
                        this.V0 = -1;
                        io0Var.V = null;
                    }
                    this.f1 = 2;
                    return false;
                }
                if (this.R0) {
                    this.R0 = false;
                    ByteBuffer byteBuffer7 = io0Var.V;
                    byteBuffer7.getClass();
                    byteBuffer7.put(v1);
                    ra2Var.e(this.V0, 38, 0L, 0);
                    this.V0 = -1;
                    io0Var.V = null;
                    this.h1 = true;
                    return true;
                }
                if (this.e1 == 1) {
                    i5 = 0;
                    while (true) {
                        mc1Var = this.D0;
                        mc1Var.getClass();
                        if (i5 < mc1Var.p.size()) {
                            break;
                            break;
                        }
                        byte[] bArr2 = (byte[]) this.D0.p.get(i5);
                        ByteBuffer byteBuffer8 = io0Var.V;
                        byteBuffer8.getClass();
                        byteBuffer8.put(bArr2);
                        i5++;
                    }
                    this.e1 = 2;
                }
                ByteBuffer byteBuffer9 = io0Var.V;
                byteBuffer9.getClass();
                iPosition = byteBuffer9.position();
                rt0Var = this.T;
                rt0Var.p();
                iW = w(rt0Var, io0Var, 0);
                if (iW == -3) {
                    if (h()) {
                        this.l1 = this.k1;
                        return false;
                    }
                } else {
                    if (iW == -5) {
                        if (this.e1 == 2) {
                            io0Var.x();
                            this.e1 = 1;
                        }
                        a0(rt0Var);
                        return true;
                    }
                    if (io0Var.c(4)) {
                        if (this.h1) {
                            zC = io0Var.c(1073741824);
                            if (zC) {
                                hg0Var = io0Var.U;
                                if (iPosition == 0) {
                                    hg0Var.getClass();
                                } else {
                                    if (((int[]) hg0Var.g) == null) {
                                        int[] iArr3 = new int[1];
                                        hg0Var.g = iArr3;
                                        ((MediaCodec.CryptoInfo) hg0Var.i).numBytesOfClearData = iArr3;
                                    }
                                    int[] iArr4 = (int[]) hg0Var.g;
                                    iArr4[0] = iArr4[0] + iPosition;
                                }
                            }
                            if (this.L0) {
                                byteBuffer = io0Var.V;
                                byteBuffer.getClass();
                                iPosition2 = byteBuffer.position();
                                i = 0;
                                i2 = 0;
                                while (true) {
                                    i3 = i + 1;
                                    if (i3 >= iPosition2) {
                                        byteBuffer.clear();
                                        break;
                                    }
                                    i4 = byteBuffer.get(i) & 255;
                                    if (i2 == 3) {
                                        if (i4 == 1) {
                                            ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
                                            byteBufferDuplicate2.position(i - 3);
                                            byteBufferDuplicate2.limit(iPosition2);
                                            byteBuffer.position(0);
                                            byteBuffer.put(byteBufferDuplicate2);
                                            break;
                                        }
                                    } else if (i4 == 0) {
                                        i2++;
                                    }
                                    if (i4 != 0) {
                                        i2 = 0;
                                    }
                                    i = i3;
                                }
                                byteBuffer2 = io0Var.V;
                                byteBuffer2.getClass();
                                if (byteBuffer2.position() != 0) {
                                    this.L0 = false;
                                }
                            }
                            j = io0Var.X;
                            if (this.o1) {
                                arrayDeque = this.r0;
                                if (arrayDeque.isEmpty()) {
                                    di diVar3 = ((cb2) arrayDeque.peekLast()).d;
                                    mc1 mc1Var4 = this.t0;
                                    mc1Var4.getClass();
                                    diVar3.a(mc1Var4, j);
                                } else {
                                    di diVar4 = this.s1.d;
                                    mc1 mc1Var5 = this.t0;
                                    mc1Var5.getClass();
                                    diVar4.a(mc1Var5, j);
                                }
                                this.o1 = false;
                            }
                            this.k1 = Math.max(this.k1, j);
                            if (h()) {
                                this.l1 = this.k1;
                            } else {
                                this.l1 = this.k1;
                            }
                            io0Var.A();
                            if (io0Var.c(268435456)) {
                                S(io0Var);
                            }
                            f0(io0Var);
                            iN = N(io0Var);
                            if (zC) {
                                ra2Var.a(this.V0, io0Var.U, j, iN);
                            } else {
                                int i8 = this.V0;
                                ByteBuffer byteBuffer10 = io0Var.V;
                                byteBuffer10.getClass();
                                ra2Var.e(i8, byteBuffer10.limit(), j, iN);
                            }
                            this.V0 = -1;
                            io0Var.V = null;
                            this.h1 = true;
                            this.e1 = 0;
                            this.r1.c++;
                            return true;
                        }
                        zC = io0Var.c(1073741824);
                        if (zC) {
                            hg0Var = io0Var.U;
                            if (iPosition == 0) {
                                hg0Var.getClass();
                            } else {
                                if (((int[]) hg0Var.g) == null) {
                                    int[] iArr5 = new int[1];
                                    hg0Var.g = iArr5;
                                    ((MediaCodec.CryptoInfo) hg0Var.i).numBytesOfClearData = iArr5;
                                }
                                int[] iArr6 = (int[]) hg0Var.g;
                                iArr6[0] = iArr6[0] + iPosition;
                            }
                        }
                        if (this.L0) {
                            byteBuffer = io0Var.V;
                            byteBuffer.getClass();
                            iPosition2 = byteBuffer.position();
                            i = 0;
                            i2 = 0;
                            while (true) {
                                i3 = i + 1;
                                if (i3 >= iPosition2) {
                                    byteBuffer.clear();
                                    break;
                                }
                                i4 = byteBuffer.get(i) & 255;
                                if (i2 == 3) {
                                    if (i4 == 1) {
                                        ByteBuffer byteBufferDuplicate3 = byteBuffer.duplicate();
                                        byteBufferDuplicate3.position(i - 3);
                                        byteBufferDuplicate3.limit(iPosition2);
                                        byteBuffer.position(0);
                                        byteBuffer.put(byteBufferDuplicate3);
                                        break;
                                    }
                                } else if (i4 == 0) {
                                    i2++;
                                }
                                if (i4 != 0) {
                                    i2 = 0;
                                }
                                i = i3;
                            }
                            byteBuffer2 = io0Var.V;
                            byteBuffer2.getClass();
                            if (byteBuffer2.position() != 0) {
                                this.L0 = false;
                            }
                        }
                        j = io0Var.X;
                        if (this.o1) {
                            arrayDeque = this.r0;
                            if (arrayDeque.isEmpty()) {
                                di diVar5 = ((cb2) arrayDeque.peekLast()).d;
                                mc1 mc1Var6 = this.t0;
                                mc1Var6.getClass();
                                diVar5.a(mc1Var6, j);
                            } else {
                                di diVar6 = this.s1.d;
                                mc1 mc1Var7 = this.t0;
                                mc1Var7.getClass();
                                diVar6.a(mc1Var7, j);
                            }
                            this.o1 = false;
                        }
                        this.k1 = Math.max(this.k1, j);
                        if (h()) {
                            this.l1 = this.k1;
                        } else {
                            this.l1 = this.k1;
                        }
                        io0Var.A();
                        if (io0Var.c(268435456)) {
                            S(io0Var);
                        }
                        f0(io0Var);
                        iN = N(io0Var);
                        if (zC) {
                            ra2Var.a(this.V0, io0Var.U, j, iN);
                        } else {
                            int i9 = this.V0;
                            ByteBuffer byteBuffer11 = io0Var.V;
                            byteBuffer11.getClass();
                            ra2Var.e(i9, byteBuffer11.limit(), j, iN);
                        }
                        this.V0 = -1;
                        io0Var.V = null;
                        this.h1 = true;
                        this.e1 = 0;
                        this.r1.c++;
                        return true;
                        return true;
                    }
                    this.l1 = this.k1;
                    if (this.e1 == 2) {
                        io0Var.x();
                        this.e1 = 1;
                    }
                    this.m1 = true;
                    if (!this.h1) {
                        h0();
                        return false;
                    }
                    if (this.T0) {
                        this.i1 = true;
                        ra2Var.e(this.V0, 0, 0L, 4);
                        this.V0 = -1;
                        io0Var.V = null;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void K() {
        try {
            ra2 ra2Var = this.C0;
            r26.h(ra2Var);
            ra2Var.flush();
        } finally {
            m0();
        }
    }

    public final boolean L() {
        if (this.C0 == null) {
            return false;
        }
        int i = this.g1;
        if (i == 3 || this.M0 || ((this.N0 && !this.j1) || (this.O0 && this.i1))) {
            k0();
            return true;
        }
        if (i == 2) {
            int i2 = lw4.a;
            r26.g(i2 >= 23);
            if (i2 >= 23) {
                try {
                    u0();
                } catch (q61 e) {
                    qi5.h("Failed to update the DRM session, releasing the codec instead.", e);
                    k0();
                    return true;
                }
            }
        }
        K();
        return false;
    }

    public final List M(boolean z) {
        mc1 mc1Var = this.t0;
        mc1Var.getClass();
        eb2 eb2Var = this.j0;
        ArrayList arrayListQ = Q(eb2Var, mc1Var, z);
        if (!arrayListQ.isEmpty() || !z) {
            return arrayListQ;
        }
        ArrayList arrayListQ2 = Q(eb2Var, mc1Var, false);
        if (!arrayListQ2.isEmpty()) {
            qi5.g("Drm session requires secure decoder for " + mc1Var.m + ", but no secure decoder available. Trying to proceed with " + arrayListQ2 + ".");
        }
        return arrayListQ2;
    }

    public int N(io0 io0Var) {
        return 0;
    }

    public boolean O() {
        return false;
    }

    public abstract float P(float f, mc1[] mc1VarArr);

    public abstract ArrayList Q(eb2 eb2Var, mc1 mc1Var, boolean z);

    public abstract pa2 R(wa2 wa2Var, mc1 mc1Var, MediaCrypto mediaCrypto, float f);

    public abstract void S(io0 io0Var);

    /* JADX WARN: Code duplicated, block: B:159:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:174:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:212:0x0465  */
    /* JADX WARN: Code duplicated, block: B:239:0x04c3  */
    public final void T(wa2 wa2Var, MediaCrypto mediaCrypto) {
        float fP;
        int i;
        int i2;
        boolean z;
        boolean z2;
        char c;
        String str;
        String str2;
        mc1 mc1Var = this.t0;
        mc1Var.getClass();
        String str3 = wa2Var.a;
        int i3 = lw4.a;
        if (i3 < 23) {
            fP = -1.0f;
        } else {
            float f = this.B0;
            mc1[] mc1VarArr = this.a0;
            mc1VarArr.getClass();
            fP = P(f, mc1VarArr);
        }
        if (fP <= this.l0) {
            fP = -1.0f;
        }
        g0(mc1Var);
        this.X.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        pa2 pa2VarR = R(wa2Var, mc1Var, mediaCrypto, fP);
        if (i3 >= 31) {
            c73 c73Var = this.W;
            c73Var.getClass();
            za2.a(pa2VarR, c73Var);
        }
        try {
            Trace.beginSection("createCodec:" + str3);
            ra2 ra2VarK = this.i0.k(pa2VarR);
            this.C0 = ra2VarK;
            if (i3 >= 21) {
                ya2.a(ra2VarK, new bb2(this));
            }
            Trace.endSection();
            this.X.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (wa2Var.d(mc1Var)) {
                i = 2;
            } else {
                int i4 = mc1Var.f;
                int i5 = mc1Var.e;
                st1 st1Var = mc1Var.c;
                String str4 = mc1Var.d;
                i = 2;
                int i6 = mc1Var.B;
                int i7 = mc1Var.A;
                float f2 = mc1Var.u;
                rc0 rc0Var = mc1Var.z;
                int i8 = mc1Var.t;
                int i9 = mc1Var.s;
                ly0 ly0Var = mc1Var.q;
                String str5 = mc1Var.j;
                int i10 = mc1Var.i;
                String str6 = mc1Var.l;
                StringBuilder sb = new StringBuilder();
                sb.append("id=");
                sb.append(mc1Var.a);
                sb.append(", mimeType=");
                sb.append(mc1Var.m);
                if (str6 != null) {
                    sb.append(", container=");
                    sb.append(str6);
                }
                int i11 = -1;
                if (i10 != -1) {
                    sb.append(", bitrate=");
                    sb.append(i10);
                }
                if (str5 != null) {
                    sb.append(", codecs=");
                    sb.append(str5);
                }
                if (ly0Var != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int i12 = 0;
                    c = ',';
                    while (i12 < ly0Var.U) {
                        UUID uuid = ly0Var.R[i12].S;
                        if (uuid.equals(wy.b)) {
                            linkedHashSet.add("cenc");
                        } else if (uuid.equals(wy.c)) {
                            linkedHashSet.add("clearkey");
                        } else if (uuid.equals(wy.e)) {
                            linkedHashSet.add("playready");
                        } else if (uuid.equals(wy.d)) {
                            linkedHashSet.add("widevine");
                        } else {
                            if (uuid.equals(wy.a)) {
                                linkedHashSet.add("universal");
                            } else {
                                linkedHashSet.add("unknown (" + uuid + ")");
                            }
                            i12++;
                            ly0Var = ly0Var;
                        }
                        i12++;
                        ly0Var = ly0Var;
                    }
                    sb.append(", drm=[");
                    new y11(String.valueOf(',')).a(sb, linkedHashSet.iterator());
                    sb.append(']');
                    i11 = -1;
                } else {
                    c = ',';
                }
                if (i9 != i11 && i8 != i11) {
                    sb.append(", res=");
                    sb.append(i9);
                    sb.append("x");
                    sb.append(i8);
                }
                if (rc0Var != null) {
                    int i13 = rc0Var.f;
                    int i14 = rc0Var.e;
                    if ((i14 != -1 && i13 != -1) || rc0Var.d()) {
                        sb.append(", color=");
                        if (rc0Var.d()) {
                            String strB = rc0.b(rc0Var.a);
                            String strA = rc0.a(rc0Var.b);
                            String strC = rc0.c(rc0Var.c);
                            int i15 = lw4.a;
                            Locale locale = Locale.US;
                            str = strB + "/" + strA + "/" + strC;
                        } else {
                            str = "NA/NA/NA";
                        }
                        if (i14 == -1 || i13 == -1) {
                            str2 = "NA/NA";
                        } else {
                            str2 = i14 + "/" + i13;
                        }
                        sb.append(str + "/" + str2);
                    }
                }
                if (f2 != -1.0f) {
                    sb.append(", fps=");
                    sb.append(f2);
                }
                if (i7 != -1) {
                    sb.append(", channels=");
                    sb.append(i7);
                }
                if (i6 != -1) {
                    sb.append(", sample_rate=");
                    sb.append(i6);
                }
                if (str4 != null) {
                    sb.append(", language=");
                    sb.append(str4);
                }
                if (!st1Var.isEmpty()) {
                    sb.append(", labels=[");
                    new y11(String.valueOf(c)).a(sb, st1Var.iterator());
                    sb.append("]");
                }
                if (i5 != 0) {
                    sb.append(", selectionFlags=[");
                    y11 y11Var = new y11(String.valueOf(c));
                    int i16 = lw4.a;
                    ArrayList arrayList = new ArrayList();
                    if ((i5 & 4) != 0) {
                        arrayList.add("auto");
                    }
                    if ((i5 & 1) != 0) {
                        arrayList.add("default");
                    }
                    if ((i5 & 2) != 0) {
                        arrayList.add("forced");
                    }
                    y11Var.a(sb, arrayList.iterator());
                    sb.append("]");
                }
                if (i4 != 0) {
                    sb.append(", roleFlags=[");
                    y11 y11Var2 = new y11(String.valueOf(c));
                    int i17 = lw4.a;
                    ArrayList arrayList2 = new ArrayList();
                    if ((i4 & 1) != 0) {
                        arrayList2.add("main");
                    }
                    if ((i4 & 2) != 0) {
                        arrayList2.add("alt");
                    }
                    if ((i4 & 4) != 0) {
                        arrayList2.add("supplementary");
                    }
                    if ((i4 & 8) != 0) {
                        arrayList2.add("commentary");
                    }
                    if ((i4 & 16) != 0) {
                        arrayList2.add("dub");
                    }
                    if ((i4 & 32) != 0) {
                        arrayList2.add("emergency");
                    }
                    if ((i4 & 64) != 0) {
                        arrayList2.add("caption");
                    }
                    if ((i4 & 128) != 0) {
                        arrayList2.add("subtitle");
                    }
                    if ((i4 & 256) != 0) {
                        arrayList2.add("sign");
                    }
                    if ((i4 & 512) != 0) {
                        arrayList2.add("describes-video");
                    }
                    if ((i4 & 1024) != 0) {
                        arrayList2.add("describes-music");
                    }
                    if ((i4 & 2048) != 0) {
                        arrayList2.add("enhanced-intelligibility");
                    }
                    if ((i4 & 4096) != 0) {
                        arrayList2.add("transcribes-dialog");
                    }
                    if ((i4 & 8192) != 0) {
                        arrayList2.add("easy-read");
                    }
                    if ((i4 & 16384) != 0) {
                        arrayList2.add("trick-play");
                    }
                    y11Var2.a(sb, arrayList2.iterator());
                    sb.append("]");
                }
                String string = sb.toString();
                Locale locale2 = Locale.US;
                qi5.g("Format exceeds selected codec's capabilities [" + string + ", " + str3 + "]");
            }
            this.J0 = wa2Var;
            this.G0 = fP;
            this.D0 = mc1Var;
            int i18 = lw4.a;
            if (i18 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str3)) {
                String str7 = lw4.d;
                if (str7.startsWith("SM-T585") || str7.startsWith("SM-A510") || str7.startsWith("SM-A520") || str7.startsWith("SM-J700")) {
                    i2 = i;
                } else if (i18 < 24) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
            } else if (i18 < 24 || !("OMX.Nvidia.h264.decode".equals(str3) || "OMX.Nvidia.h264.decode.secure".equals(str3))) {
                i2 = 0;
            } else {
                String str8 = lw4.b;
                if ("flounder".equals(str8) || "flounder_lte".equals(str8) || "grouper".equals(str8) || "tilapia".equals(str8)) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            }
            this.K0 = i2;
            mc1 mc1Var2 = this.D0;
            mc1Var2.getClass();
            this.L0 = i18 < 21 && mc1Var2.p.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str3);
            this.M0 = i18 == 19 && lw4.d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str3) || "OMX.Exynos.avc.dec.secure".equals(str3));
            this.N0 = i18 == 29 && "c2.android.aac.decoder".equals(str3);
            if (i18 > 23 || !"OMX.google.vorbis.decoder".equals(str3)) {
                if (i18 == 19) {
                    String str9 = lw4.b;
                    z = ("hb2000".equals(str9) || "stvm8".equals(str9)) && ("OMX.amlogic.avc.decoder.awesome".equals(str3) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str3));
                }
            }
            this.O0 = z;
            this.P0 = i18 == 21 && "OMX.google.aac.decoder".equals(str3);
            if (i18 < 21 && "OMX.SEC.mp3.dec".equals(str3) && "samsung".equals(lw4.c)) {
                String str10 = lw4.b;
                if (str10.startsWith("baffin") || str10.startsWith("grand") || str10.startsWith("fortuna") || str10.startsWith("gprimelte") || str10.startsWith("j2y18lte") || str10.startsWith("ms01")) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            this.Q0 = z2;
            String str11 = wa2Var.a;
            this.T0 = (i18 <= 25 && "OMX.rk.video_decoder.avc".equals(str11)) || (i18 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str11) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str11) || "OMX.bcm.vdec.avc.tunnel".equals(str11) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str11) || "OMX.bcm.vdec.hevc.tunnel".equals(str11) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str11))) || (("Amazon".equals(lw4.c) && "AFTS".equals(lw4.d) && wa2Var.f) || O());
            this.C0.getClass();
            if (this.Y == i) {
                this.X.getClass();
                this.U0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.r1.a++;
            Y(jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime, str3);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean U(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        mc1 mc1Var = this.u0;
        return mc1Var == null || !Objects.equals(mc1Var.m, "audio/opus") || j - j2 > 80000;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad A[Catch: ab2 -> 0x00b7, TryCatch #1 {ab2 -> 0x00b7, blocks: (B:52:0x00a9, B:54:0x00ad, B:60:0x00ba), top: B:72:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9  */
    public final void V() throws q61 {
        mc1 mc1Var;
        ny0 ny0Var;
        if (this.C0 != null || this.a1 || (mc1Var = this.t0) == null) {
            return;
        }
        String str = mc1Var.m;
        boolean z = true;
        if (this.w0 == null && r0(mc1Var)) {
            G();
            boolean zEquals = "audio/mp4a-latm".equals(str);
            kt ktVar = this.p0;
            if (zEquals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                ktVar.getClass();
                ktVar.d0 = 32;
            } else {
                ktVar.getClass();
                ktVar.d0 = 1;
            }
            this.a1 = true;
            return;
        }
        o0(this.w0);
        if (this.v0 == null) {
            try {
                ny0Var = this.v0;
                if (ny0Var != null) {
                    r26.h(str);
                    if (!ny0Var.f(str)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                W(this.y0, z);
            } catch (ab2 e) {
                throw d(e, mc1Var, false, 4001);
            }
        } else {
            r26.g(this.y0 == null);
            ny0 ny0Var2 = this.v0;
            dl0 dl0VarG = ny0Var2.g();
            if (ke1.c && (dl0VarG instanceof ke1)) {
                int state = ny0Var2.getState();
                if (state == 1) {
                    my0 error = ny0Var2.getError();
                    error.getClass();
                    throw d(error, this.t0, false, error.R);
                }
                if (state == 4) {
                    if (dl0VarG == null) {
                        if (ny0Var2.getError() != null) {
                        }
                    } else if (dl0VarG instanceof ke1) {
                        ke1 ke1Var = (ke1) dl0VarG;
                        this.y0 = new MediaCrypto(ke1Var.a, ke1Var.b);
                    }
                    ny0Var = this.v0;
                    if (ny0Var != null) {
                        r26.h(str);
                        if (!ny0Var.f(str)) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    W(this.y0, z);
                }
            } else {
                if (dl0VarG == null) {
                    if (ny0Var2.getError() != null) {
                    }
                } else if (dl0VarG instanceof ke1) {
                    ke1 ke1Var2 = (ke1) dl0VarG;
                    try {
                        this.y0 = new MediaCrypto(ke1Var2.a, ke1Var2.b);
                    } catch (MediaCryptoException e2) {
                        throw d(e2, this.t0, false, 6006);
                    }
                }
                ny0Var = this.v0;
                if (ny0Var != null) {
                    r26.h(str);
                    if (!ny0Var.f(str)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                W(this.y0, z);
            }
        }
        MediaCrypto mediaCrypto = this.y0;
        if (mediaCrypto == null || this.C0 != null) {
            return;
        }
        mediaCrypto.release();
        this.y0 = null;
    }

    public final void W(MediaCrypto mediaCrypto, boolean z) throws ab2 {
        String diagnosticInfo;
        mc1 mc1Var = this.t0;
        mc1Var.getClass();
        if (this.H0 == null) {
            try {
                List listM = M(z);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.H0 = arrayDeque;
                if (this.k0) {
                    arrayDeque.addAll(listM);
                } else {
                    ArrayList arrayList = (ArrayList) listM;
                    if (!arrayList.isEmpty()) {
                        this.H0.add((wa2) arrayList.get(0));
                    }
                }
                this.I0 = null;
            } catch (gb2 e) {
                throw new ab2(mc1Var, e, z, -49998);
            }
        }
        if (this.H0.isEmpty()) {
            throw new ab2(mc1Var, null, z, -49999);
        }
        ArrayDeque arrayDeque2 = this.H0;
        arrayDeque2.getClass();
        while (this.C0 == null) {
            wa2 wa2Var = (wa2) arrayDeque2.peekFirst();
            wa2Var.getClass();
            if (!q0(wa2Var)) {
                return;
            }
            try {
                T(wa2Var, mediaCrypto);
            } catch (Exception e2) {
                qi5.h("Failed to initialize decoder: " + wa2Var, e2);
                arrayDeque2.removeFirst();
                String str = "Decoder init failed: " + wa2Var.a + ", " + mc1Var;
                String str2 = mc1Var.m;
                if (lw4.a >= 21) {
                    diagnosticInfo = e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null;
                } else {
                    diagnosticInfo = null;
                }
                ab2 ab2Var = new ab2(str, e2, str2, z, wa2Var, diagnosticInfo);
                X(ab2Var);
                ab2 ab2Var2 = this.I0;
                if (ab2Var2 == null) {
                    this.I0 = ab2Var;
                } else {
                    this.I0 = new ab2(ab2Var2.getMessage(), ab2Var2.getCause(), ab2Var2.R, ab2Var2.S, ab2Var2.T, ab2Var2.U);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.I0;
                }
            }
        }
        this.H0 = null;
    }

    public abstract void X(Exception exc);

    public abstract void Y(long j, long j2, String str);

    public abstract void Z(String str);

    /* JADX WARN: Code duplicated, block: B:69:0x00f6  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c5, code lost:
    
        if (r4.f(r2) != false) goto L124;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.ko0 a0(defpackage.rt0 r13) throws defpackage.q61 {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db2.a0(rt0):ko0");
    }

    public abstract void b0(mc1 mc1Var, MediaFormat mediaFormat);

    public void d0(long j) {
        this.t1 = j;
        while (true) {
            ArrayDeque arrayDeque = this.r0;
            if (arrayDeque.isEmpty() || j < ((cb2) arrayDeque.peek()).a) {
                return;
            }
            cb2 cb2Var = (cb2) arrayDeque.poll();
            cb2Var.getClass();
            p0(cb2Var);
            e0();
        }
    }

    public abstract void e0();

    public final void h0() throws q61 {
        int i = this.g1;
        if (i == 1) {
            K();
            return;
        }
        if (i == 2) {
            K();
            u0();
        } else if (i != 3) {
            this.n1 = true;
            l0();
        } else {
            k0();
            V();
        }
    }

    public abstract boolean i0(long j, long j2, ra2 ra2Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, mc1 mc1Var);

    public final boolean j0(int i) throws q61 {
        rt0 rt0Var = this.T;
        rt0Var.p();
        io0 io0Var = this.m0;
        io0Var.x();
        int iW = w(rt0Var, io0Var, i | 4);
        if (iW == -5) {
            a0(rt0Var);
            return true;
        }
        if (iW != -4 || !io0Var.c(4)) {
            return false;
        }
        this.m1 = true;
        h0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        try {
            ra2 ra2Var = this.C0;
            if (ra2Var != null) {
                ra2Var.release();
                this.r1.b++;
                wa2 wa2Var = this.J0;
                wa2Var.getClass();
                Z(wa2Var.a);
            }
            this.C0 = null;
            try {
                MediaCrypto mediaCrypto = this.y0;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.y0 = null;
                o0(null);
                n0();
            }
        } catch (Throwable th) {
            this.C0 = null;
            try {
                MediaCrypto mediaCrypto2 = this.y0;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.y0 = null;
                o0(null);
                n0();
            }
        }
    }

    public void m0() {
        this.V0 = -1;
        this.n0.V = null;
        this.W0 = -1;
        this.X0 = null;
        this.U0 = -9223372036854775807L;
        this.i1 = false;
        this.h1 = false;
        this.R0 = false;
        this.S0 = false;
        this.Y0 = false;
        this.Z0 = false;
        this.k1 = -9223372036854775807L;
        this.l1 = -9223372036854775807L;
        this.t1 = -9223372036854775807L;
        this.f1 = 0;
        this.g1 = 0;
        this.e1 = this.d1 ? 1 : 0;
    }

    @Override // defpackage.ms
    public boolean n() {
        boolean zF;
        if (this.t0 != null) {
            if (h()) {
                zF = this.e0;
            } else {
                no3 no3Var = this.Z;
                no3Var.getClass();
                zF = no3Var.f();
            }
            if (!zF) {
                if (!(this.W0 >= 0)) {
                    if (this.U0 != -9223372036854775807L) {
                        this.X.getClass();
                        if (SystemClock.elapsedRealtime() < this.U0) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void n0() {
        m0();
        this.q1 = null;
        this.H0 = null;
        this.J0 = null;
        this.D0 = null;
        this.E0 = null;
        this.F0 = false;
        this.j1 = false;
        this.G0 = -1.0f;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        this.N0 = false;
        this.O0 = false;
        this.P0 = false;
        this.Q0 = false;
        this.T0 = false;
        this.d1 = false;
        this.e1 = 0;
    }

    @Override // defpackage.ms
    public void o() {
        this.t0 = null;
        p0(cb2.e);
        this.r0.clear();
        L();
    }

    public final void o0(ny0 ny0Var) {
        ny0.b(this.v0, ny0Var);
        this.v0 = ny0Var;
    }

    public final void p0(cb2 cb2Var) {
        this.s1 = cb2Var;
        if (cb2Var.c != -9223372036854775807L) {
            this.u1 = true;
            c0();
        }
    }

    @Override // defpackage.ms
    public void q(long j, boolean z) throws q61 {
        this.m1 = false;
        this.n1 = false;
        this.p1 = false;
        if (this.a1) {
            this.p0.x();
            this.o0.x();
            this.b1 = false;
            lt2 lt2Var = this.s0;
            lt2Var.getClass();
            lt2Var.U = wj.a;
            lt2Var.T = 0;
            lt2Var.S = 2;
        } else if (L()) {
            V();
        }
        if (this.s1.d.h() > 0) {
            this.o1 = true;
        }
        this.s1.d.b();
        this.r0.clear();
    }

    public boolean q0(wa2 wa2Var) {
        return true;
    }

    public boolean r0(mc1 mc1Var) {
        return false;
    }

    public abstract int s0(eb2 eb2Var, mc1 mc1Var);

    public final boolean t0(mc1 mc1Var) throws q61 {
        if (lw4.a >= 23 && this.C0 != null && this.g1 != 3 && this.Y != 0) {
            float f = this.B0;
            mc1Var.getClass();
            mc1[] mc1VarArr = this.a0;
            mc1VarArr.getClass();
            float fP = P(f, mc1VarArr);
            float f2 = this.G0;
            if (f2 != fP) {
                if (fP == -1.0f) {
                    if (this.h1) {
                        this.f1 = 1;
                        this.g1 = 3;
                        return false;
                    }
                    k0();
                    V();
                    return false;
                }
                if (f2 != -1.0f || fP > this.l0) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fP);
                    ra2 ra2Var = this.C0;
                    ra2Var.getClass();
                    ra2Var.d(bundle);
                    this.G0 = fP;
                }
            }
        }
        return true;
    }

    public final void u0() throws q61 {
        ny0 ny0Var = this.w0;
        ny0Var.getClass();
        dl0 dl0VarG = ny0Var.g();
        if (dl0VarG instanceof ke1) {
            try {
                MediaCrypto mediaCrypto = this.y0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(((ke1) dl0VarG).b);
            } catch (MediaCryptoException e) {
                throw d(e, this.t0, false, 6006);
            }
        }
        o0(this.w0);
        this.f1 = 0;
        this.g1 = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // defpackage.ms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(defpackage.mc1[] r13, long r14, long r16) {
        /*
            r12 = this;
            cb2 r13 = r12.s1
            long r0 = r13.c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L1e
            cb2 r4 = new cb2
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r14
            r9 = r16
            r4.<init>(r5, r7, r9)
            r12.p0(r4)
            return
        L1e:
            java.util.ArrayDeque r13 = r12.r0
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L52
            long r0 = r12.k1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L36
            long r4 = r12.t1
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L52
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L52
        L36:
            cb2 r5 = new cb2
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.p0(r5)
            cb2 r13 = r12.s1
            long r13 = r13.c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L51
            r12.e0()
        L51:
            return
        L52:
            cb2 r5 = new cb2
            long r6 = r12.k1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r13.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db2.v(mc1[], long, long):void");
    }

    public final void v0(long j) {
        mc1 mc1Var = (mc1) this.s1.d.f(j);
        if (mc1Var == null && this.u1 && this.E0 != null) {
            mc1Var = (mc1) this.s1.d.e();
        }
        if (mc1Var != null) {
            this.u0 = mc1Var;
        } else if (!this.F0 || this.u0 == null) {
            return;
        }
        mc1 mc1Var2 = this.u0;
        mc1Var2.getClass();
        b0(mc1Var2, this.E0);
        this.F0 = false;
        this.u1 = false;
    }

    @Override // defpackage.ms
    public void x(long j, long j2) throws q61 {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.p1) {
            this.p1 = false;
            h0();
        }
        q61 q61Var = this.q1;
        if (q61Var != null) {
            this.q1 = null;
            throw q61Var;
        }
        try {
            if (this.n1) {
                l0();
                return;
            }
            if (this.t0 != null || j0(2)) {
                V();
                if (this.a1) {
                    Trace.beginSection("bypassRender");
                    while (D(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.C0 != null) {
                    this.X.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (I(j, j2)) {
                        long j3 = this.z0;
                        if (j3 != -9223372036854775807L) {
                            this.X.getClass();
                            z2 = SystemClock.elapsedRealtime() - jElapsedRealtime < j3;
                        }
                        if (!z2) {
                            break;
                        }
                    }
                    while (J()) {
                        long j4 = this.z0;
                        if (j4 != -9223372036854775807L) {
                            this.X.getClass();
                            z = SystemClock.elapsedRealtime() - jElapsedRealtime < j4;
                        }
                        if (!z) {
                            break;
                        }
                    }
                    Trace.endSection();
                } else {
                    fo0 fo0Var = this.r1;
                    int i = fo0Var.d;
                    no3 no3Var = this.Z;
                    no3Var.getClass();
                    fo0Var.d = i + no3Var.k(j - this.b0);
                    j0(1);
                }
                synchronized (this.r1) {
                }
            }
        } catch (IllegalStateException e) {
            int i2 = lw4.a;
            if (i2 < 21 || !(e instanceof MediaCodec.CodecException)) {
                StackTraceElement[] stackTrace = e.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e;
                }
            }
            X(e);
            if (i2 >= 21) {
                if (e instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e).isRecoverable() : false) {
                    z3 = true;
                }
            }
            if (z3) {
                k0();
            }
            va2 va2VarF = F(e, this.J0);
            throw d(va2VarF, this.t0, z3, va2VarF.R == 1101 ? 4006 : 4003);
        }
    }

    public void c0() {
    }

    public void l0() {
    }

    public void f0(io0 io0Var) {
    }

    public void g0(mc1 mc1Var) {
    }
}
