package defpackage;

import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o94 extends mr {
    public final nj i;

    public o94(nj njVar) {
        njVar.getClass();
        this.i = njVar;
    }

    @Override // defpackage.wj
    public final void c(ByteBuffer byteBuffer) {
        int i;
        int i2;
        int i3;
        int i4;
        int iRemaining = byteBuffer.remaining();
        if (iRemaining == 0) {
            return;
        }
        nj njVar = this.i;
        int i5 = lw4.a;
        ByteBuffer byteBufferOrder = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
        njVar.getClass();
        xv1.f(byteBufferOrder, "buffer");
        long j = njVar.O;
        njVar.O = 1 + j;
        if (j % 400 == 0 && njVar.i != null) {
            String.format("%+.1f", Arrays.copyOf(new Object[]{Double.valueOf(Math.log10(njVar.w) * ((double) 20))}, 1));
        }
        try {
            synchronized (njVar.a) {
                try {
                    if (njVar.D == 4) {
                        FloatBuffer floatBufferAsFloatBuffer = byteBufferOrder.asFloatBuffer();
                        int iRemaining2 = floatBufferAsFloatBuffer.remaining();
                        int i6 = 0;
                        while (i6 < iRemaining2) {
                            int i7 = i6;
                            float f = 0.0f;
                            float fAbs = 0.0f;
                            int i8 = 0;
                            while (true) {
                                i3 = njVar.C;
                                if (i8 >= i3 || i7 >= iRemaining2) {
                                    break;
                                }
                                float f2 = floatBufferAsFloatBuffer.get(i7);
                                f += f2;
                                fAbs += Math.abs(f2);
                                i7++;
                                i8++;
                            }
                            njVar.m(f / i3);
                            int i9 = njVar.C;
                            njVar.n((i9 < 6 || (i4 = i6 + 2) >= iRemaining2) ? f / i9 : ((floatBufferAsFloatBuffer.get(i6) + floatBufferAsFloatBuffer.get(i6 + 1)) * 0.15f) + (floatBufferAsFloatBuffer.get(i4) * 0.7f));
                            njVar.l(fAbs / njVar.C);
                            i6 = i7;
                        }
                    } else {
                        ShortBuffer shortBufferAsShortBuffer = byteBufferOrder.asShortBuffer();
                        int iRemaining3 = shortBufferAsShortBuffer.remaining();
                        int i10 = 0;
                        while (i10 < iRemaining3) {
                            int i11 = i10;
                            float f3 = 0.0f;
                            float fAbs2 = 0.0f;
                            int i12 = 0;
                            while (true) {
                                i = njVar.C;
                                if (i12 >= i || i11 >= iRemaining3) {
                                    break;
                                }
                                float f4 = shortBufferAsShortBuffer.get(i11) / 32768.0f;
                                f3 += f4;
                                fAbs2 += Math.abs(f4);
                                i11++;
                                i12++;
                            }
                            njVar.m(f3 / i);
                            int i13 = njVar.C;
                            njVar.n((i13 < 6 || (i2 = i10 + 2) >= iRemaining3) ? f3 / i13 : (((shortBufferAsShortBuffer.get(i10) / 32768.0f) + (shortBufferAsShortBuffer.get(i10 + 1) / 32768.0f)) * 0.15f) + ((shortBufferAsShortBuffer.get(i2) / 32768.0f) * 0.7f));
                            njVar.l(fAbs2 / njVar.C);
                            i10 = i11;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
        k(iRemaining).put(byteBuffer).flip();
    }

    @Override // defpackage.mr
    public final void h() {
        l();
    }

    @Override // defpackage.mr
    public final void i() {
        l();
    }

    @Override // defpackage.mr
    public final void j() {
        l();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    public final void l() {
        boolean z;
        if (a()) {
            nj njVar = this.i;
            uj ujVar = this.b;
            int i = ujVar.a;
            int i2 = ujVar.b;
            int i3 = ujVar.c;
            synchronized (njVar.a) {
                try {
                    if ((i < 8000 ? 8000 : i) != njVar.B) {
                        z = false;
                    } else {
                        if ((i2 < 1 ? 1 : i2) == njVar.C && i3 == njVar.D) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (i < 8000) {
                        i = 8000;
                    }
                    njVar.B = i;
                    if (i2 < 1) {
                        i2 = 1;
                    }
                    njVar.C = i2;
                    njVar.D = i3;
                    njVar.E = (i * 50) / 1000;
                    njVar.F = 0.0d;
                    njVar.G = 0;
                    njVar.L = 0.0d;
                    njVar.M = 0.0d;
                    njVar.N = 0;
                    njVar.m = 0.0d;
                    njVar.n = 0.0d;
                    njVar.o = 0;
                    njVar.l = 0;
                    njVar.p = 0;
                    njVar.q = 0;
                    njVar.u = 0;
                    njVar.v = 0;
                    njVar.z = 0.0d;
                    long j = njVar.c;
                    njVar.c = Long.MIN_VALUE;
                    long j2 = njVar.e;
                    njVar.e = Long.MIN_VALUE;
                    if (j2 != Long.MIN_VALUE) {
                        njVar.b(j2);
                    } else if (j != Long.MIN_VALUE && SystemClock.uptimeMillis() - njVar.d < 3000) {
                        njVar.b(j);
                    } else if (!z) {
                        njVar.g = 0;
                        njVar.A = Long.MIN_VALUE;
                        njVar.J = 0L;
                        njVar.K = Long.MIN_VALUE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.mr
    public final uj g(uj ujVar) {
        return ujVar;
    }
}
