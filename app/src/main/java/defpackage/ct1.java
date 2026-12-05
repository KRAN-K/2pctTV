package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.exoplayer.image.ImageOutput;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ct1 extends ms {
    public int A0;
    public final ns1 i0;
    public final io0 j0;
    public final ArrayDeque k0;
    public boolean l0;
    public boolean m0;
    public bt1 n0;
    public long o0;
    public long p0;
    public int q0;
    public int r0;
    public mc1 s0;
    public iu t0;
    public io0 u0;
    public ImageOutput v0;
    public Bitmap w0;
    public boolean x0;
    public h30 y0;
    public h30 z0;

    public ct1(ns1 ns1Var) {
        super(4);
        this.i0 = ns1Var;
        this.v0 = ImageOutput.a;
        this.j0 = new io0(0, 0);
        this.n0 = bt1.c;
        this.k0 = new ArrayDeque();
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        this.q0 = 0;
        this.r0 = 1;
    }

    @Override // defpackage.ms
    public final int B(mc1 mc1Var) {
        return ((hn3) this.i0).w(mc1Var);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0106  */
    /* JADX WARN: Code duplicated, block: B:77:0x012f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0148  */
    public final boolean D(long j) throws q61 {
        boolean z;
        h30 h30Var;
        Bitmap bitmap;
        long j2;
        boolean z2;
        int i;
        boolean z3;
        int i2;
        int i3;
        mc1 mc1Var;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap2 = this.w0;
        if ((bitmap2 == null || this.y0 != null) && (this.r0 != 0 || this.Y == 2)) {
            ArrayDeque arrayDeque = this.k0;
            if (bitmap2 == null) {
                r26.h(this.t0);
                hu huVar = (hu) this.t0.c();
                if (huVar != null) {
                    if (!huVar.c(4)) {
                        r26.i(huVar.W, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.w0 = huVar.W;
                        huVar.y();
                        if (this.x0 && this.w0 != null && this.y0 != null) {
                            r26.h(this.s0);
                            mc1 mc1Var2 = this.s0;
                            int i4 = mc1Var2.H;
                            int i5 = mc1Var2.I;
                            z = ((i4 != 1 && i5 == 1) || i4 == -1 || i5 == -1) ? false : true;
                            h30Var = this.y0;
                            if (((Bitmap) h30Var.c) == null) {
                                if (z) {
                                    int i6 = h30Var.a;
                                    r26.h(this.w0);
                                    int width = this.w0.getWidth();
                                    mc1 mc1Var3 = this.s0;
                                    r26.h(mc1Var3);
                                    int i7 = width / mc1Var3.H;
                                    int height = this.w0.getHeight();
                                    mc1 mc1Var4 = this.s0;
                                    r26.h(mc1Var4);
                                    int i8 = height / mc1Var4.I;
                                    int i9 = this.s0.H;
                                    bitmapCreateBitmap = Bitmap.createBitmap(this.w0, (i6 % i9) * i7, (i6 / i9) * i8, i7, i8);
                                } else {
                                    bitmapCreateBitmap = this.w0;
                                    r26.h(bitmapCreateBitmap);
                                }
                                h30Var.c = bitmapCreateBitmap;
                            }
                            bitmap = (Bitmap) this.y0.c;
                            r26.h(bitmap);
                            j2 = this.y0.b;
                            long j3 = j2 - j;
                            if (this.Y == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i = this.r0;
                            if (i != 0) {
                                if (i != 1) {
                                    z2 = true;
                                } else {
                                    if (i == 3) {
                                        throw new IllegalStateException();
                                    }
                                    z2 = false;
                                }
                            }
                            if (!z2 || j3 < 30000) {
                                this.v0.onImageAvailable(j2 - this.n0.b, bitmap);
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                h30 h30Var2 = this.y0;
                                r26.h(h30Var2);
                                long j4 = h30Var2.b;
                                this.o0 = j4;
                                while (!arrayDeque.isEmpty() && j4 >= ((bt1) arrayDeque.peek()).a) {
                                    this.n0 = (bt1) arrayDeque.removeFirst();
                                }
                                this.r0 = 3;
                                if (z) {
                                    h30 h30Var3 = this.y0;
                                    r26.h(h30Var3);
                                    i2 = h30Var3.a;
                                    mc1 mc1Var5 = this.s0;
                                    r26.h(mc1Var5);
                                    i3 = mc1Var5.I;
                                    mc1Var = this.s0;
                                    r26.h(mc1Var);
                                    if (i2 == (i3 * mc1Var.H) - 1) {
                                        this.w0 = null;
                                    }
                                } else {
                                    this.w0 = null;
                                }
                                this.y0 = this.z0;
                                this.z0 = null;
                                return true;
                            }
                        }
                    } else {
                        if (this.q0 == 3) {
                            G();
                            r26.h(this.s0);
                            F();
                            return false;
                        }
                        huVar.y();
                        if (arrayDeque.isEmpty()) {
                            this.m0 = true;
                            return false;
                        }
                    }
                }
            } else if (this.x0) {
                r26.h(this.s0);
                mc1 mc1Var6 = this.s0;
                int i10 = mc1Var6.H;
                int i11 = mc1Var6.I;
                if (i10 != 1) {
                }
                h30Var = this.y0;
                if (((Bitmap) h30Var.c) == null) {
                    if (z) {
                        int i12 = h30Var.a;
                        r26.h(this.w0);
                        int width2 = this.w0.getWidth();
                        mc1 mc1Var7 = this.s0;
                        r26.h(mc1Var7);
                        int i13 = width2 / mc1Var7.H;
                        int height2 = this.w0.getHeight();
                        mc1 mc1Var8 = this.s0;
                        r26.h(mc1Var8);
                        int i14 = height2 / mc1Var8.I;
                        int i15 = this.s0.H;
                        bitmapCreateBitmap = Bitmap.createBitmap(this.w0, (i12 % i15) * i13, (i12 / i15) * i14, i13, i14);
                    } else {
                        bitmapCreateBitmap = this.w0;
                        r26.h(bitmapCreateBitmap);
                    }
                    h30Var.c = bitmapCreateBitmap;
                }
                bitmap = (Bitmap) this.y0.c;
                r26.h(bitmap);
                j2 = this.y0.b;
                long j5 = j2 - j;
                if (this.Y == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i = this.r0;
                if (i != 0) {
                    if (i != 1) {
                        z2 = true;
                    } else {
                        if (i == 3) {
                            throw new IllegalStateException();
                        }
                        z2 = false;
                    }
                }
                if (z2) {
                    this.v0.onImageAvailable(j2 - this.n0.b, bitmap);
                    z3 = true;
                } else {
                    this.v0.onImageAvailable(j2 - this.n0.b, bitmap);
                    z3 = true;
                }
                if (z3) {
                    h30 h30Var4 = this.y0;
                    r26.h(h30Var4);
                    long j6 = h30Var4.b;
                    this.o0 = j6;
                    while (!arrayDeque.isEmpty()) {
                        this.n0 = (bt1) arrayDeque.removeFirst();
                    }
                    this.r0 = 3;
                    if (z) {
                        h30 h30Var5 = this.y0;
                        r26.h(h30Var5);
                        i2 = h30Var5.a;
                        mc1 mc1Var9 = this.s0;
                        r26.h(mc1Var9);
                        i3 = mc1Var9.I;
                        mc1Var = this.s0;
                        r26.h(mc1Var);
                        if (i2 == (i3 * mc1Var.H) - 1) {
                            this.w0 = null;
                        }
                    } else {
                        this.w0 = null;
                    }
                    this.y0 = this.z0;
                    this.z0 = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00be  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    /* JADX WARN: Code duplicated, block: B:82:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0120  */
    /* JADX WARN: Code duplicated, block: B:86:0x0131  */
    /* JADX WARN: Code duplicated, block: B:87:0x0134  */
    /* JADX WARN: Code duplicated, block: B:90:0x0140  */
    public final boolean E(long j) {
        int iW;
        ByteBuffer byteBuffer;
        boolean z;
        io0 io0Var;
        long j2;
        boolean z2;
        h30 h30Var;
        boolean z3;
        mc1 mc1Var;
        boolean z4;
        boolean z5;
        mc1 mc1Var2;
        int i;
        io0 io0Var2;
        io0 io0Var3;
        if (!this.x0 || this.y0 == null) {
            rt0 rt0Var = this.T;
            rt0Var.p();
            iu iuVar = this.t0;
            if (iuVar != null && this.q0 != 3 && !this.l0) {
                if (this.u0 == null) {
                    io0 io0Var4 = (io0) iuVar.d();
                    this.u0 = io0Var4;
                    if (io0Var4 != null) {
                        if (this.q0 == 2) {
                            r26.h(this.u0);
                            this.u0.S = 4;
                            iu iuVar2 = this.t0;
                            r26.h(iuVar2);
                            iuVar2.e(this.u0);
                            this.u0 = null;
                            this.q0 = 3;
                            return false;
                        }
                        iW = w(rt0Var, this.u0, 0);
                        if (iW != -5) {
                            mc1 mc1Var3 = (mc1) rt0Var.T;
                            r26.h(mc1Var3);
                            this.s0 = mc1Var3;
                            this.q0 = 2;
                            return true;
                        }
                        if (iW != -4) {
                            this.u0.A();
                            byteBuffer = this.u0.V;
                            r26.h(byteBuffer);
                            if (byteBuffer.remaining() <= 0) {
                                io0Var3 = this.u0;
                                r26.h(io0Var3);
                                if (io0Var3.c(4)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            if (z) {
                                iu iuVar3 = this.t0;
                                r26.h(iuVar3);
                                io0 io0Var5 = this.u0;
                                r26.h(io0Var5);
                                iuVar3.e(io0Var5);
                                this.A0 = 0;
                            }
                            io0Var = this.u0;
                            r26.h(io0Var);
                            if (io0Var.c(4)) {
                                this.x0 = true;
                            } else {
                                int i2 = this.A0;
                                j2 = io0Var.X;
                                h30 h30Var2 = new h30();
                                h30Var2.a = i2;
                                h30Var2.b = j2;
                                this.z0 = h30Var2;
                                this.A0 = i2 + 1;
                                if (this.x0) {
                                    this.y0 = this.z0;
                                    this.z0 = null;
                                } else {
                                    if (j2 - 30000 <= j || j > 30000 + j2) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    h30Var = this.y0;
                                    if (h30Var != null || h30Var.b > j || j >= j2) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    mc1Var = this.s0;
                                    r26.h(mc1Var);
                                    if (mc1Var.H != -1 || (i = (mc1Var2 = this.s0).I) == -1 || i2 == (i * mc1Var2.H) - 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (!z2 || z3 || z4) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    this.x0 = z5;
                                    if (z3 || z2) {
                                        this.y0 = this.z0;
                                        this.z0 = null;
                                    }
                                }
                            }
                            io0Var2 = this.u0;
                            r26.h(io0Var2);
                            if (io0Var2.c(4)) {
                                this.l0 = true;
                                this.u0 = null;
                                return false;
                            }
                            long j3 = this.p0;
                            io0 io0Var6 = this.u0;
                            r26.h(io0Var6);
                            this.p0 = Math.max(j3, io0Var6.X);
                            if (z) {
                                this.u0 = null;
                            } else {
                                io0 io0Var7 = this.u0;
                                r26.h(io0Var7);
                                io0Var7.x();
                            }
                            return !this.x0;
                        }
                        if (iW != -3) {
                            throw new IllegalStateException();
                        }
                    }
                } else {
                    if (this.q0 == 2) {
                        r26.h(this.u0);
                        this.u0.S = 4;
                        iu iuVar4 = this.t0;
                        r26.h(iuVar4);
                        iuVar4.e(this.u0);
                        this.u0 = null;
                        this.q0 = 3;
                        return false;
                    }
                    iW = w(rt0Var, this.u0, 0);
                    if (iW != -5) {
                        mc1 mc1Var4 = (mc1) rt0Var.T;
                        r26.h(mc1Var4);
                        this.s0 = mc1Var4;
                        this.q0 = 2;
                        return true;
                    }
                    if (iW != -4) {
                        this.u0.A();
                        byteBuffer = this.u0.V;
                        r26.h(byteBuffer);
                        if (byteBuffer.remaining() <= 0) {
                            io0Var3 = this.u0;
                            r26.h(io0Var3);
                            if (io0Var3.c(4)) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                        if (z) {
                            iu iuVar5 = this.t0;
                            r26.h(iuVar5);
                            io0 io0Var8 = this.u0;
                            r26.h(io0Var8);
                            iuVar5.e(io0Var8);
                            this.A0 = 0;
                        }
                        io0Var = this.u0;
                        r26.h(io0Var);
                        if (io0Var.c(4)) {
                            this.x0 = true;
                        } else {
                            int i3 = this.A0;
                            j2 = io0Var.X;
                            h30 h30Var3 = new h30();
                            h30Var3.a = i3;
                            h30Var3.b = j2;
                            this.z0 = h30Var3;
                            this.A0 = i3 + 1;
                            if (this.x0) {
                                this.y0 = this.z0;
                                this.z0 = null;
                            } else {
                                if (j2 - 30000 <= j) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                h30Var = this.y0;
                                if (h30Var != null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                mc1Var = this.s0;
                                r26.h(mc1Var);
                                if (mc1Var.H != -1) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                if (z2) {
                                    z5 = true;
                                } else {
                                    z5 = true;
                                }
                                this.x0 = z5;
                                if (z3) {
                                    this.y0 = this.z0;
                                    this.z0 = null;
                                } else {
                                    this.y0 = this.z0;
                                    this.z0 = null;
                                }
                            }
                        }
                        io0Var2 = this.u0;
                        r26.h(io0Var2);
                        if (io0Var2.c(4)) {
                            this.l0 = true;
                            this.u0 = null;
                            return false;
                        }
                        long j4 = this.p0;
                        io0 io0Var9 = this.u0;
                        r26.h(io0Var9);
                        this.p0 = Math.max(j4, io0Var9.X);
                        if (z) {
                            this.u0 = null;
                        } else {
                            io0 io0Var10 = this.u0;
                            r26.h(io0Var10);
                            io0Var10.x();
                        }
                        return !this.x0;
                    }
                    if (iW != -3) {
                        throw new IllegalStateException();
                    }
                }
            }
        }
        return false;
    }

    public final void F() throws q61 {
        mc1 mc1Var = this.s0;
        hn3 hn3Var = (hn3) this.i0;
        int iW = hn3Var.w(mc1Var);
        if (iW != ms.a(4, 0, 0, 0) && iW != ms.a(3, 0, 0, 0)) {
            throw d(new os1("Provided decoder factory can't create decoder for format."), this.s0, false, 4005);
        }
        iu iuVar = this.t0;
        if (iuVar != null) {
            iuVar.release();
        }
        this.t0 = new iu((i2) hn3Var.S);
    }

    public final void G() {
        this.u0 = null;
        this.q0 = 0;
        this.p0 = -9223372036854775807L;
        iu iuVar = this.t0;
        if (iuVar != null) {
            iuVar.release();
            this.t0 = null;
        }
    }

    @Override // defpackage.ms, defpackage.g73
    public final void c(int i, Object obj) {
        if (i != 15) {
            return;
        }
        ImageOutput imageOutput = obj instanceof ImageOutput ? (ImageOutput) obj : null;
        if (imageOutput == null) {
            imageOutput = ImageOutput.a;
        }
        this.v0 = imageOutput;
    }

    @Override // defpackage.ms
    public final String g() {
        return "ImageRenderer";
    }

    @Override // defpackage.ms
    public final boolean i() {
        return this.m0;
    }

    @Override // defpackage.ms
    public final boolean n() {
        int i = this.r0;
        if (i != 3) {
            return i == 0 && this.x0;
        }
        return true;
    }

    @Override // defpackage.ms
    public final void o() {
        this.s0 = null;
        this.n0 = bt1.c;
        this.k0.clear();
        G();
        this.v0.a();
    }

    @Override // defpackage.ms
    public final void p(boolean z, boolean z2) {
        this.r0 = z2 ? 1 : 0;
    }

    @Override // defpackage.ms
    public final void q(long j, boolean z) {
        this.r0 = Math.min(this.r0, 1);
        this.m0 = false;
        this.l0 = false;
        this.w0 = null;
        this.y0 = null;
        this.z0 = null;
        this.x0 = false;
        this.u0 = null;
        iu iuVar = this.t0;
        if (iuVar != null) {
            iuVar.flush();
        }
        this.k0.clear();
    }

    @Override // defpackage.ms
    public final void r() {
        G();
    }

    @Override // defpackage.ms
    public final void s() {
        G();
        this.r0 = Math.min(this.r0, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r7) goto L15;
     */
    @Override // defpackage.ms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v(defpackage.mc1[] r6, long r7, long r9) {
        /*
            r5 = this;
            bt1 r6 = r5.n0
            long r6 = r6.b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 == 0) goto L31
            java.util.ArrayDeque r6 = r5.k0
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L26
            long r7 = r5.p0
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 == 0) goto L31
            long r2 = r5.o0
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 == 0) goto L26
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 < 0) goto L26
            goto L31
        L26:
            bt1 r7 = new bt1
            long r0 = r5.p0
            r7.<init>(r0, r9)
            r6.add(r7)
            return
        L31:
            bt1 r6 = new bt1
            r6.<init>(r0, r9)
            r5.n0 = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct1.v(mc1[], long, long):void");
    }

    @Override // defpackage.ms
    public final void x(long j, long j2) throws q61 {
        if (this.m0) {
            return;
        }
        if (this.s0 == null) {
            rt0 rt0Var = this.T;
            rt0Var.p();
            io0 io0Var = this.j0;
            io0Var.x();
            int iW = w(rt0Var, io0Var, 2);
            if (iW != -5) {
                if (iW == -4) {
                    r26.g(io0Var.c(4));
                    this.l0 = true;
                    this.m0 = true;
                    return;
                }
                return;
            }
            mc1 mc1Var = (mc1) rt0Var.T;
            r26.h(mc1Var);
            this.s0 = mc1Var;
            F();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (D(j)) {
            }
            while (E(j)) {
            }
            Trace.endSection();
        } catch (os1 e) {
            throw d(e, null, false, 4003);
        }
    }
}
