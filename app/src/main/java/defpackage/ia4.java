package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ia4 extends ms implements Handler.Callback {
    public long A0;
    public long B0;
    public final gl0 i0;
    public final io0 j0;
    public jl0 k0;
    public final g34 l0;
    public boolean m0;
    public int n0;
    public d34 o0;
    public k34 p0;
    public m34 q0;
    public m34 r0;
    public int s0;
    public final Handler t0;
    public final d71 u0;
    public final rt0 v0;
    public boolean w0;
    public boolean x0;
    public mc1 y0;
    public long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ia4(d71 d71Var, Looper looper) {
        Handler handler;
        super(3);
        f34 f34Var = g34.A;
        this.u0 = d71Var;
        if (looper == null) {
            handler = null;
        } else {
            int i = lw4.a;
            handler = new Handler(looper, this);
        }
        this.t0 = handler;
        this.l0 = f34Var;
        this.i0 = new gl0(0);
        this.j0 = new io0(1, 0);
        this.v0 = new rt0(9, 0 == true ? 1 : 0);
        this.B0 = -9223372036854775807L;
        this.z0 = -9223372036854775807L;
        this.A0 = -9223372036854775807L;
    }

    @Override // defpackage.ms
    public final int B(mc1 mc1Var) {
        boolean zEquals = Objects.equals(mc1Var.m, "application/x-media3-cues");
        String str = mc1Var.m;
        if (!zEquals) {
            f34 f34Var = (f34) this.l0;
            f34Var.getClass();
            if (!((gl0) f34Var.S).c(mc1Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return nl2.l(str) ? ms.a(1, 0, 0, 0) : ms.a(0, 0, 0, 0);
            }
        }
        return ms.a(mc1Var.J == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void D() {
        r26.f("Legacy decoding is disabled, can't handle " + this.y0.m + " samples (expected application/x-media3-cues).", Objects.equals(this.y0.m, "application/cea-608") || Objects.equals(this.y0.m, "application/x-mp4-cea-608") || Objects.equals(this.y0.m, "application/cea-708"));
    }

    public final long E() {
        if (this.s0 == -1) {
            return Long.MAX_VALUE;
        }
        this.q0.getClass();
        if (this.s0 >= this.q0.u()) {
            return Long.MAX_VALUE;
        }
        return this.q0.m(this.s0);
    }

    public final long F(long j) {
        r26.g(j != -9223372036854775807L);
        r26.g(this.z0 != -9223372036854775807L);
        return j - this.z0;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    public final void G() {
        d34 iuVar;
        byte b = 1;
        this.m0 = true;
        mc1 mc1Var = this.y0;
        mc1Var.getClass();
        gl0 gl0Var = (gl0) ((f34) this.l0).S;
        String str = mc1Var.m;
        int i = mc1Var.F;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    b = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 0;
                    break;
                case 1566015601:
                    if (!str.equals("application/cea-608")) {
                        b = -1;
                    }
                    break;
                case 1566016562:
                    b = !str.equals("application/cea-708") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                    iuVar = new g70(str, i);
                    break;
                case 2:
                    iuVar = new k70(i, mc1Var.p);
                    break;
                default:
                    if (gl0Var.c(mc1Var)) {
                        throw new IllegalArgumentException(t00.z("Attempted to create decoder for unsupported MIME type: ", str));
                    }
                    q34 q34VarG = gl0Var.g(mc1Var);
                    iuVar = new iu(q34VarG.getClass().getSimpleName().concat("Decoder"), q34VarG);
                    break;
                    break;
            }
        } else {
            if (gl0Var.c(mc1Var)) {
                throw new IllegalArgumentException(t00.z("Attempted to create decoder for unsupported MIME type: ", str));
            }
            q34 q34VarG2 = gl0Var.g(mc1Var);
            iuVar = new iu(q34VarG2.getClass().getSimpleName().concat("Decoder"), q34VarG2);
        }
        this.o0 = iuVar;
        iuVar.a(this.c0);
    }

    public final void H(il0 il0Var) {
        st1 st1Var = il0Var.a;
        d71 d71Var = this.u0;
        d71Var.R.d0.e(27, new vo0(st1Var, 1));
        g71 g71Var = d71Var.R;
        g71Var.W0 = il0Var;
        g71Var.d0.e(27, new l7(il0Var, 18));
    }

    public final void I() {
        this.p0 = null;
        this.s0 = -1;
        m34 m34Var = this.q0;
        if (m34Var != null) {
            m34Var.y();
            this.q0 = null;
        }
        m34 m34Var2 = this.r0;
        if (m34Var2 != null) {
            m34Var2.y();
            this.r0 = null;
        }
    }

    @Override // defpackage.ms
    public final String g() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        H((il0) message.obj);
        return true;
    }

    @Override // defpackage.ms
    public final boolean i() {
        return this.x0;
    }

    @Override // defpackage.ms
    public final boolean n() {
        return true;
    }

    @Override // defpackage.ms
    public final void o() {
        this.y0 = null;
        this.B0 = -9223372036854775807L;
        il0 il0Var = new il0(F(this.A0), dj3.V);
        Handler handler = this.t0;
        if (handler != null) {
            handler.obtainMessage(1, il0Var).sendToTarget();
        } else {
            H(il0Var);
        }
        this.z0 = -9223372036854775807L;
        this.A0 = -9223372036854775807L;
        if (this.o0 != null) {
            I();
            d34 d34Var = this.o0;
            d34Var.getClass();
            d34Var.release();
            this.o0 = null;
            this.n0 = 0;
        }
    }

    @Override // defpackage.ms
    public final void q(long j, boolean z) {
        this.A0 = j;
        jl0 jl0Var = this.k0;
        if (jl0Var != null) {
            jl0Var.clear();
        }
        il0 il0Var = new il0(F(this.A0), dj3.V);
        Handler handler = this.t0;
        if (handler != null) {
            handler.obtainMessage(1, il0Var).sendToTarget();
        } else {
            H(il0Var);
        }
        this.w0 = false;
        this.x0 = false;
        this.B0 = -9223372036854775807L;
        mc1 mc1Var = this.y0;
        if (mc1Var == null || Objects.equals(mc1Var.m, "application/x-media3-cues")) {
            return;
        }
        if (this.n0 == 0) {
            I();
            d34 d34Var = this.o0;
            d34Var.getClass();
            d34Var.flush();
            d34Var.a(this.c0);
            return;
        }
        I();
        d34 d34Var2 = this.o0;
        d34Var2.getClass();
        d34Var2.release();
        this.o0 = null;
        this.n0 = 0;
        G();
    }

    @Override // defpackage.ms
    public final void v(mc1[] mc1VarArr, long j, long j2) {
        this.z0 = j2;
        mc1 mc1Var = mc1VarArr[0];
        this.y0 = mc1Var;
        if (Objects.equals(mc1Var.m, "application/x-media3-cues")) {
            this.k0 = this.y0.G == 1 ? new uk2() : new m31(2);
            return;
        }
        D();
        if (this.o0 != null) {
            this.n0 = 1;
        } else {
            G();
        }
    }

    @Override // defpackage.ms
    public final void x(long j, long j2) {
        boolean z;
        rt0 rt0Var;
        long jM;
        if (this.e0) {
            long j3 = this.B0;
            if (j3 != -9223372036854775807L && j >= j3) {
                I();
                this.x0 = true;
            }
        }
        if (this.x0) {
            return;
        }
        mc1 mc1Var = this.y0;
        mc1Var.getClass();
        boolean zEquals = Objects.equals(mc1Var.m, "application/x-media3-cues");
        Handler handler = this.t0;
        rt0 rt0Var2 = this.v0;
        boolean zB = false;
        if (zEquals) {
            this.k0.getClass();
            if (!this.w0) {
                io0 io0Var = this.j0;
                if (w(rt0Var2, io0Var, 0) == -4) {
                    if (io0Var.c(4)) {
                        this.w0 = true;
                    } else {
                        io0Var.A();
                        ByteBuffer byteBuffer = io0Var.V;
                        byteBuffer.getClass();
                        long j4 = io0Var.X;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.i0.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        kl0 kl0Var = new kl0(j4, bundle.getLong("d"), xx.b(new i2(9), parcelableArrayList));
                        io0Var.x();
                        zB = this.k0.b(kl0Var, j);
                    }
                }
            }
            long jA = this.k0.a(this.A0);
            if (jA == Long.MIN_VALUE && this.w0 && !zB) {
                this.x0 = true;
            }
            if (jA != Long.MIN_VALUE && jA <= j) {
                zB = true;
            }
            if (zB) {
                st1 st1VarC = this.k0.c(j);
                long jD = this.k0.d(j);
                il0 il0Var = new il0(F(jD), st1VarC);
                if (handler != null) {
                    handler.obtainMessage(1, il0Var).sendToTarget();
                } else {
                    H(il0Var);
                }
                this.k0.e(jD);
            }
            this.A0 = j;
            return;
        }
        D();
        this.A0 = j;
        if (this.r0 == null) {
            d34 d34Var = this.o0;
            d34Var.getClass();
            d34Var.b(j);
            try {
                d34 d34Var2 = this.o0;
                d34Var2.getClass();
                this.r0 = (m34) d34Var2.c();
            } catch (e34 e) {
                qi5.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.y0, e);
                il0 il0Var2 = new il0(F(this.A0), dj3.V);
                if (handler != null) {
                    handler.obtainMessage(1, il0Var2).sendToTarget();
                } else {
                    H(il0Var2);
                }
                I();
                d34 d34Var3 = this.o0;
                d34Var3.getClass();
                d34Var3.release();
                this.o0 = null;
                this.n0 = 0;
                G();
                return;
            }
        }
        if (this.Y != 2) {
            return;
        }
        if (this.q0 != null) {
            long jE = E();
            z = false;
            while (jE <= j) {
                this.s0++;
                jE = E();
                z = true;
            }
        } else {
            z = false;
        }
        m34 m34Var = this.r0;
        if (m34Var == null) {
            rt0Var = rt0Var2;
        } else if (m34Var.c(4)) {
            if (!z && E() == Long.MAX_VALUE) {
                if (this.n0 == 2) {
                    I();
                    d34 d34Var4 = this.o0;
                    d34Var4.getClass();
                    d34Var4.release();
                    this.o0 = null;
                    this.n0 = 0;
                    G();
                } else {
                    I();
                    this.x0 = true;
                }
            }
            rt0Var = rt0Var2;
        } else {
            rt0Var = rt0Var2;
            if (m34Var.T <= j) {
                m34 m34Var2 = this.q0;
                if (m34Var2 != null) {
                    m34Var2.y();
                }
                this.s0 = m34Var.j(j);
                this.q0 = m34Var;
                this.r0 = null;
                z = true;
            }
        }
        if (z) {
            this.q0.getClass();
            int iJ = this.q0.j(j);
            if (iJ == 0 || this.q0.u() == 0) {
                jM = this.q0.T;
            } else if (iJ == -1) {
                m34 m34Var3 = this.q0;
                jM = m34Var3.m(m34Var3.u() - 1);
            } else {
                jM = this.q0.m(iJ - 1);
            }
            il0 il0Var3 = new il0(F(jM), this.q0.q(j));
            if (handler != null) {
                handler.obtainMessage(1, il0Var3).sendToTarget();
            } else {
                H(il0Var3);
            }
        }
        if (this.n0 == 2) {
            return;
        }
        while (!this.w0) {
            try {
                k34 k34Var = this.p0;
                if (k34Var == null) {
                    d34 d34Var5 = this.o0;
                    d34Var5.getClass();
                    k34Var = (k34) d34Var5.d();
                    if (k34Var == null) {
                        return;
                    } else {
                        this.p0 = k34Var;
                    }
                }
                if (this.n0 == 1) {
                    k34Var.S = 4;
                    d34 d34Var6 = this.o0;
                    d34Var6.getClass();
                    d34Var6.e(k34Var);
                    this.p0 = null;
                    this.n0 = 2;
                    return;
                }
                int iW = w(rt0Var, k34Var, 0);
                if (iW == -4) {
                    if (k34Var.c(4)) {
                        this.w0 = true;
                        this.m0 = false;
                    } else {
                        mc1 mc1Var2 = (mc1) rt0Var.T;
                        if (mc1Var2 == null) {
                            return;
                        }
                        k34Var.b0 = mc1Var2.r;
                        k34Var.A();
                        this.m0 &= !k34Var.c(1);
                    }
                    if (!this.m0) {
                        d34 d34Var7 = this.o0;
                        d34Var7.getClass();
                        d34Var7.e(k34Var);
                        this.p0 = null;
                    }
                } else if (iW == -3) {
                    return;
                }
            } catch (e34 e2) {
                qi5.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.y0, e2);
                il0 il0Var4 = new il0(F(this.A0), dj3.V);
                if (handler != null) {
                    handler.obtainMessage(1, il0Var4).sendToTarget();
                } else {
                    H(il0Var4);
                }
                I();
                d34 d34Var8 = this.o0;
                d34Var8.getClass();
                d34Var8.release();
                this.o0 = null;
                this.n0 = 0;
                G();
                return;
            }
        }
    }
}
