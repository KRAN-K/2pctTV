package androidx.media3.decoder.ffmpeg;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import defpackage.ao0;
import defpackage.bo0;
import defpackage.c73;
import defpackage.ck;
import defpackage.co0;
import defpackage.dk;
import defpackage.ek;
import defpackage.fo0;
import defpackage.go0;
import defpackage.gz2;
import defpackage.hk;
import defpackage.hp0;
import defpackage.ik;
import defpackage.io0;
import defpackage.ko0;
import defpackage.lc1;
import defpackage.lw4;
import defpackage.mc1;
import defpackage.ms;
import defpackage.nl2;
import defpackage.no3;
import defpackage.np0;
import defpackage.ny0;
import defpackage.oa2;
import defpackage.q61;
import defpackage.q7;
import defpackage.qi5;
import defpackage.r26;
import defpackage.rt0;
import defpackage.st1;
import defpackage.t65;
import defpackage.ui;
import defpackage.uj3;
import defpackage.xj;
import defpackage.xv3;
import defpackage.yb0;
import defpackage.yj;
import defpackage.ym;
import defpackage.zj;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class FfmpegAudioRenderer extends ms implements oa2 {
    public boolean A0;
    public boolean B0;
    public long C0;
    public final long[] D0;
    public int E0;
    public boolean F0;
    public final t65 i0;
    public final ik j0;
    public final io0 k0;
    public fo0 l0;
    public mc1 m0;
    public int n0;
    public int o0;
    public boolean p0;
    public ao0 q0;
    public io0 r0;
    public SimpleDecoderOutputBuffer s0;
    public ny0 t0;
    public ny0 u0;
    public int v0;
    public boolean w0;
    public boolean x0;
    public long y0;
    public boolean z0;

    public FfmpegAudioRenderer(Handler handler, ck ckVar, ik ikVar) {
        super(1);
        this.i0 = new t65(handler, ckVar);
        this.j0 = ikVar;
        ((np0) ikVar).s = new co0(this);
        this.k0 = new io0(0, 0);
        this.v0 = 0;
        this.x0 = true;
        J(-9223372036854775807L);
        this.D0 = new long[10];
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    @Override // defpackage.ms
    public final int B(mc1 mc1Var) {
        int i;
        String str = mc1Var.m;
        int i2 = mc1Var.B;
        int i3 = mc1Var.A;
        if (!nl2.j(str)) {
            return ms.a(0, 0, 0, 0);
        }
        String str2 = mc1Var.m;
        str2.getClass();
        if (!FfmpegLibrary.d() || !nl2.j(str2)) {
            i = 0;
        } else if (FfmpegLibrary.e(str2)) {
            mc1 mc1VarZ = lw4.z(2, i3, i2);
            ik ikVar = this.j0;
            i = 4;
            if (!((np0) ikVar).A(mc1VarZ)) {
                if (!((np0) ikVar).A(lw4.z(4, i3, i2))) {
                    i = 1;
                }
            }
            if (mc1Var.J != 0) {
                i = 2;
            }
        } else {
            i = 1;
        }
        if (i <= 2) {
            return ms.a(i, 0, 0, 0);
        }
        return i | 8 | (lw4.a >= 21 ? 32 : 0) | 128;
    }

    @Override // defpackage.ms
    public final int C() {
        return 8;
    }

    public final ao0 D(mc1 mc1Var) {
        Trace.beginSection("createFfmpegAudioDecoder");
        int i = mc1Var.n;
        int i2 = mc1Var.B;
        int i3 = mc1Var.A;
        if (i == -1) {
            i = 5760;
        }
        mc1 mc1VarZ = lw4.z(2, i3, i2);
        ik ikVar = this.j0;
        boolean zEquals = true;
        if (((np0) ikVar).A(mc1VarZ)) {
            zEquals = ((np0) ikVar).h(lw4.z(4, i3, i2)) != 2 ? false : true ^ "audio/ac3".equals(mc1Var.m);
        }
        FfmpegAudioDecoder ffmpegAudioDecoder = new FfmpegAudioDecoder(i, mc1Var, zEquals);
        Trace.endSection();
        return ffmpegAudioDecoder;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    public final boolean E() throws q61 {
        ik ikVar;
        SimpleDecoderOutputBuffer simpleDecoderOutputBuffer;
        if (this.s0 == null) {
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer2 = (SimpleDecoderOutputBuffer) ((xv3) this.q0).c();
            this.s0 = simpleDecoderOutputBuffer2;
            if (simpleDecoderOutputBuffer2 != null) {
                int i = simpleDecoderOutputBuffer2.U;
                if (i > 0) {
                    this.l0.f += i;
                    ((np0) this.j0).M = true;
                }
                if (simpleDecoderOutputBuffer2.c(134217728)) {
                    long[] jArr = this.D0;
                    ((np0) this.j0).M = true;
                    if (this.E0 != 0) {
                        J(jArr[0]);
                        int i2 = this.E0 - 1;
                        this.E0 = i2;
                        System.arraycopy(jArr, 1, jArr, 0, i2);
                    }
                }
                if (this.s0.c(4)) {
                    if (this.v0 == 2) {
                        I();
                        G();
                        this.x0 = true;
                        return false;
                    }
                    this.s0.y();
                    this.s0 = null;
                    try {
                        this.B0 = true;
                        ((np0) this.j0).t();
                        return false;
                    } catch (hk e) {
                        throw d(e, e.T, e.S, 5002);
                    }
                }
                if (this.x0) {
                    FfmpegAudioDecoder ffmpegAudioDecoder = (FfmpegAudioDecoder) this.q0;
                    ffmpegAudioDecoder.getClass();
                    lc1 lc1Var = new lc1();
                    lc1Var.l = nl2.n("audio/raw");
                    lc1Var.z = ffmpegAudioDecoder.u;
                    lc1Var.A = ffmpegAudioDecoder.v;
                    lc1Var.B = ffmpegAudioDecoder.q;
                    lc1 lc1VarA = new mc1(lc1Var).a();
                    lc1VarA.C = this.n0;
                    lc1VarA.D = this.o0;
                    mc1 mc1Var = this.m0;
                    lc1VarA.j = mc1Var.k;
                    lc1VarA.a = mc1Var.a;
                    lc1VarA.b = mc1Var.b;
                    lc1VarA.c = st1.m(mc1Var.c);
                    mc1 mc1Var2 = this.m0;
                    lc1VarA.d = mc1Var2.d;
                    lc1VarA.e = mc1Var2.e;
                    lc1VarA.f = mc1Var2.f;
                    ((np0) this.j0).b(new mc1(lc1VarA), null);
                    this.x0 = false;
                }
                ikVar = this.j0;
                simpleDecoderOutputBuffer = this.s0;
                if (((np0) ikVar).k(simpleDecoderOutputBuffer.X, simpleDecoderOutputBuffer.T, 1)) {
                    this.l0.e++;
                    this.s0.y();
                    this.s0 = null;
                    return true;
                }
            }
        } else {
            if (this.s0.c(4)) {
                if (this.v0 == 2) {
                    I();
                    G();
                    this.x0 = true;
                    return false;
                }
                this.s0.y();
                this.s0 = null;
                this.B0 = true;
                ((np0) this.j0).t();
                return false;
            }
            if (this.x0) {
                FfmpegAudioDecoder ffmpegAudioDecoder2 = (FfmpegAudioDecoder) this.q0;
                ffmpegAudioDecoder2.getClass();
                lc1 lc1Var2 = new lc1();
                lc1Var2.l = nl2.n("audio/raw");
                lc1Var2.z = ffmpegAudioDecoder2.u;
                lc1Var2.A = ffmpegAudioDecoder2.v;
                lc1Var2.B = ffmpegAudioDecoder2.q;
                lc1 lc1VarA2 = new mc1(lc1Var2).a();
                lc1VarA2.C = this.n0;
                lc1VarA2.D = this.o0;
                mc1 mc1Var3 = this.m0;
                lc1VarA2.j = mc1Var3.k;
                lc1VarA2.a = mc1Var3.a;
                lc1VarA2.b = mc1Var3.b;
                lc1VarA2.c = st1.m(mc1Var3.c);
                mc1 mc1Var4 = this.m0;
                lc1VarA2.d = mc1Var4.d;
                lc1VarA2.e = mc1Var4.e;
                lc1VarA2.f = mc1Var4.f;
                ((np0) this.j0).b(new mc1(lc1VarA2), null);
                this.x0 = false;
            }
            ikVar = this.j0;
            simpleDecoderOutputBuffer = this.s0;
            if (((np0) ikVar).k(simpleDecoderOutputBuffer.X, simpleDecoderOutputBuffer.T, 1)) {
                this.l0.e++;
                this.s0.y();
                this.s0 = null;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    public final boolean F() throws q61 {
        rt0 rt0Var;
        int iW;
        ao0 ao0Var = this.q0;
        if (ao0Var != null && this.v0 != 2 && !this.A0) {
            if (this.r0 == null) {
                io0 io0Var = (io0) ((xv3) ao0Var).d();
                this.r0 = io0Var;
                if (io0Var != null) {
                    if (this.v0 == 1) {
                        io0 io0Var2 = this.r0;
                        io0Var2.S = 4;
                        xv3 xv3Var = (xv3) this.q0;
                        xv3Var.getClass();
                        xv3Var.e(io0Var2);
                        this.r0 = null;
                        this.v0 = 2;
                        return false;
                    }
                    rt0Var = this.T;
                    rt0Var.p();
                    iW = w(rt0Var, this.r0, 0);
                    if (iW != -5) {
                        H(rt0Var);
                        return true;
                    }
                    if (iW != -4) {
                        if (this.r0.c(4)) {
                            this.A0 = true;
                            ao0 ao0Var2 = this.q0;
                            io0 io0Var3 = this.r0;
                            xv3 xv3Var2 = (xv3) ao0Var2;
                            xv3Var2.getClass();
                            xv3Var2.e(io0Var3);
                            this.r0 = null;
                            return false;
                        }
                        if (!this.p0) {
                            this.p0 = true;
                            this.r0.a(134217728);
                        }
                        this.r0.A();
                        io0 io0Var4 = this.r0;
                        io0Var4.T = this.m0;
                        xv3 xv3Var3 = (xv3) this.q0;
                        xv3Var3.getClass();
                        xv3Var3.e(io0Var4);
                        this.w0 = true;
                        this.l0.c++;
                        this.r0 = null;
                        return true;
                    }
                    if (iW != -3) {
                        throw new IllegalStateException();
                    }
                }
            } else {
                if (this.v0 == 1) {
                    io0 io0Var5 = this.r0;
                    io0Var5.S = 4;
                    xv3 xv3Var4 = (xv3) this.q0;
                    xv3Var4.getClass();
                    xv3Var4.e(io0Var5);
                    this.r0 = null;
                    this.v0 = 2;
                    return false;
                }
                rt0Var = this.T;
                rt0Var.p();
                iW = w(rt0Var, this.r0, 0);
                if (iW != -5) {
                    H(rt0Var);
                    return true;
                }
                if (iW != -4) {
                    if (this.r0.c(4)) {
                        this.A0 = true;
                        ao0 ao0Var3 = this.q0;
                        io0 io0Var6 = this.r0;
                        xv3 xv3Var5 = (xv3) ao0Var3;
                        xv3Var5.getClass();
                        xv3Var5.e(io0Var6);
                        this.r0 = null;
                        return false;
                    }
                    if (!this.p0) {
                        this.p0 = true;
                        this.r0.a(134217728);
                    }
                    this.r0.A();
                    io0 io0Var7 = this.r0;
                    io0Var7.T = this.m0;
                    xv3 xv3Var6 = (xv3) this.q0;
                    xv3Var6.getClass();
                    xv3Var6.e(io0Var7);
                    this.w0 = true;
                    this.l0.c++;
                    this.r0 = null;
                    return true;
                }
                if (iW != -3) {
                    throw new IllegalStateException();
                }
            }
        }
        return false;
    }

    public final void G() throws q61 {
        t65 t65Var = this.i0;
        if (this.q0 != null) {
            return;
        }
        ny0 ny0Var = this.u0;
        ny0.b(this.t0, ny0Var);
        this.t0 = ny0Var;
        if (ny0Var != null && ny0Var.g() == null && this.t0.getError() == null) {
            return;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Trace.beginSection("createAudioDecoder");
            ao0 ao0VarD = D(this.m0);
            this.q0 = ao0VarD;
            ((xv3) ao0VarD).a(this.c0);
            Trace.endSection();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            String strN = ((FfmpegAudioDecoder) this.q0).n();
            long j = jElapsedRealtime2 - jElapsedRealtime;
            Handler handler = (Handler) t65Var.S;
            if (handler != null) {
                handler.post(new zj(t65Var, strN, jElapsedRealtime2, j, 0));
            }
            this.l0.a++;
        } catch (go0 e) {
            qi5.e("DecoderAudioRenderer", "Audio codec error", e);
            Handler handler2 = (Handler) t65Var.S;
            if (handler2 != null) {
                handler2.post(new yj(t65Var, e, 0));
            }
            throw d(e, this.m0, false, 4001);
        } catch (OutOfMemoryError e2) {
            throw d(e2, this.m0, false, 4001);
        }
    }

    public final void H(rt0 rt0Var) throws q61 {
        mc1 mc1Var = (mc1) rt0Var.T;
        mc1Var.getClass();
        ny0 ny0Var = (ny0) rt0Var.S;
        ny0.b(this.u0, ny0Var);
        this.u0 = ny0Var;
        mc1 mc1Var2 = this.m0;
        this.m0 = mc1Var;
        this.n0 = mc1Var.D;
        this.o0 = mc1Var.E;
        ao0 ao0Var = this.q0;
        t65 t65Var = this.i0;
        if (ao0Var == null) {
            G();
            mc1 mc1Var3 = this.m0;
            Handler handler = (Handler) t65Var.S;
            if (handler != null) {
                handler.post(new q7(t65Var, mc1Var3, (Object) null, 4));
                return;
            }
            return;
        }
        ko0 ko0Var = ny0Var != this.t0 ? new ko0(((FfmpegAudioDecoder) ao0Var).n(), mc1Var2, mc1Var, 0, 128) : new ko0(((FfmpegAudioDecoder) ao0Var).n(), mc1Var2, mc1Var, 0, 1);
        if (ko0Var.d == 0) {
            if (this.w0) {
                this.v0 = 1;
            } else {
                I();
                G();
                this.x0 = true;
            }
        }
        mc1 mc1Var4 = this.m0;
        Handler handler2 = (Handler) t65Var.S;
        if (handler2 != null) {
            handler2.post(new q7(t65Var, mc1Var4, ko0Var, 4));
        }
    }

    public final void I() {
        this.r0 = null;
        this.s0 = null;
        this.v0 = 0;
        this.w0 = false;
        ao0 ao0Var = this.q0;
        if (ao0Var != null) {
            this.l0.b++;
            ((FfmpegAudioDecoder) ao0Var).release();
            String strN = ((FfmpegAudioDecoder) this.q0).n();
            t65 t65Var = this.i0;
            Handler handler = (Handler) t65Var.S;
            if (handler != null) {
                handler.post(new xj(t65Var, strN, 3));
            }
            this.q0 = null;
        }
        ny0.b(this.t0, null);
        this.t0 = null;
    }

    public final void J(long j) {
        this.C0 = j;
        if (j != -9223372036854775807L) {
            this.j0.getClass();
        }
    }

    public final void K() {
        long jF = ((np0) this.j0).f(i());
        if (jF != Long.MIN_VALUE) {
            if (!this.z0) {
                jF = Math.max(this.y0, jF);
            }
            this.y0 = jF;
            this.z0 = false;
        }
    }

    @Override // defpackage.oa2
    public final void b(gz2 gz2Var) {
        ((np0) this.j0).z(gz2Var);
    }

    @Override // defpackage.ms, defpackage.g73
    public final void c(int i, Object obj) {
        ik ikVar = this.j0;
        if (i == 2) {
            float fFloatValue = ((Float) obj).floatValue();
            np0 np0Var = (np0) ikVar;
            if (np0Var.P != fFloatValue) {
                np0Var.P = fFloatValue;
                if (np0Var.n()) {
                    if (lw4.a >= 21) {
                        np0Var.w.setVolume(np0Var.P);
                        return;
                    }
                    AudioTrack audioTrack = np0Var.w;
                    float f = np0Var.P;
                    audioTrack.setStereoVolume(f, f);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            ((np0) ikVar).w((ui) obj);
            return;
        }
        if (i == 6) {
            ((np0) ikVar).y((ym) obj);
            return;
        }
        if (i == 12) {
            if (lw4.a >= 23) {
                bo0.a(ikVar, obj);
                return;
            }
            return;
        }
        if (i == 9) {
            np0 np0Var2 = (np0) ikVar;
            np0Var2.E = ((Boolean) obj).booleanValue();
            hp0 hp0Var = new hp0(np0Var2.B() ? gz2.d : np0Var2.D, -9223372036854775807L, -9223372036854775807L);
            if (np0Var2.n()) {
                np0Var2.B = hp0Var;
                return;
            } else {
                np0Var2.C = hp0Var;
                return;
            }
        }
        if (i != 10) {
            return;
        }
        int iIntValue = ((Integer) obj).intValue();
        np0 np0Var3 = (np0) ikVar;
        if (np0Var3.a0 != iIntValue) {
            np0Var3.a0 = iIntValue;
            np0Var3.Z = iIntValue != 0;
            np0Var3.e();
        }
    }

    @Override // defpackage.ms
    public final String g() {
        return "FfmpegAudioRenderer";
    }

    @Override // defpackage.ms
    public final boolean i() {
        if (!this.B0) {
            return false;
        }
        np0 np0Var = (np0) this.j0;
        if (np0Var.n()) {
            return np0Var.V && !np0Var.l();
        }
        return true;
    }

    @Override // defpackage.oa2
    public final gz2 j() {
        return ((np0) this.j0).D;
    }

    @Override // defpackage.oa2
    public final long k() {
        if (this.Y == 2) {
            K();
        }
        return this.y0;
    }

    @Override // defpackage.oa2
    public final boolean l() {
        boolean z = this.F0;
        this.F0 = false;
        return z;
    }

    @Override // defpackage.ms
    public final boolean n() {
        boolean zF;
        if (((np0) this.j0).l()) {
            return true;
        }
        if (this.m0 == null) {
            return false;
        }
        if (h()) {
            zF = this.e0;
        } else {
            no3 no3Var = this.Z;
            no3Var.getClass();
            zF = no3Var.f();
        }
        return zF || this.s0 != null;
    }

    @Override // defpackage.ms
    public final void o() {
        t65 t65Var = this.i0;
        this.m0 = null;
        this.x0 = true;
        J(-9223372036854775807L);
        this.F0 = false;
        try {
            ny0.b(this.u0, null);
            this.u0 = null;
            I();
            ((np0) this.j0).v();
        } finally {
            t65Var.j(this.l0);
        }
    }

    @Override // defpackage.ms
    public final void p(boolean z, boolean z2) {
        fo0 fo0Var = new fo0();
        this.l0 = fo0Var;
        t65 t65Var = this.i0;
        Handler handler = (Handler) t65Var.S;
        if (handler != null) {
            handler.post(new xj(t65Var, fo0Var, 0));
        }
        uj3 uj3Var = this.U;
        uj3Var.getClass();
        boolean z3 = uj3Var.b;
        ik ikVar = this.j0;
        if (z3) {
            ((np0) ikVar).d();
        } else {
            np0 np0Var = (np0) ikVar;
            if (np0Var.d0) {
                np0Var.d0 = false;
                np0Var.e();
            }
        }
        c73 c73Var = this.W;
        c73Var.getClass();
        np0 np0Var2 = (np0) ikVar;
        np0Var2.r = c73Var;
        yb0 yb0Var = this.X;
        yb0Var.getClass();
        np0Var2.i.J = yb0Var;
    }

    @Override // defpackage.ms
    public final void q(long j, boolean z) throws q61 {
        ((np0) this.j0).e();
        this.y0 = j;
        this.F0 = false;
        this.z0 = true;
        this.A0 = false;
        this.B0 = false;
        if (this.q0 != null) {
            if (this.v0 != 0) {
                I();
                G();
                return;
            }
            this.r0 = null;
            SimpleDecoderOutputBuffer simpleDecoderOutputBuffer = this.s0;
            if (simpleDecoderOutputBuffer != null) {
                simpleDecoderOutputBuffer.y();
                this.s0 = null;
            }
            ao0 ao0Var = this.q0;
            ao0Var.getClass();
            xv3 xv3Var = (xv3) ao0Var;
            xv3Var.flush();
            xv3Var.a(this.c0);
            this.w0 = false;
        }
    }

    @Override // defpackage.ms
    public final void t() {
        ((np0) this.j0).r();
    }

    @Override // defpackage.ms
    public final void u() {
        K();
        ((np0) this.j0).q();
    }

    @Override // defpackage.ms
    public final void v(mc1[] mc1VarArr, long j, long j2) {
        this.p0 = false;
        if (this.C0 == -9223372036854775807L) {
            J(j2);
            return;
        }
        int i = this.E0;
        long[] jArr = this.D0;
        if (i == jArr.length) {
            qi5.g("Too many stream changes, so dropping offset: " + jArr[this.E0 - 1]);
        } else {
            this.E0 = i + 1;
        }
        jArr[this.E0 - 1] = j2;
    }

    @Override // defpackage.ms
    public final void x(long j, long j2) throws q61 {
        if (this.B0) {
            try {
                ((np0) this.j0).t();
                return;
            } catch (hk e) {
                throw d(e, e.T, e.S, 5002);
            }
        }
        if (this.m0 == null) {
            rt0 rt0Var = this.T;
            rt0Var.p();
            this.k0.x();
            int iW = w(rt0Var, this.k0, 2);
            if (iW != -5) {
                if (iW == -4) {
                    r26.g(this.k0.c(4));
                    this.A0 = true;
                    try {
                        this.B0 = true;
                        ((np0) this.j0).t();
                        return;
                    } catch (hk e2) {
                        throw d(e2, null, false, 5002);
                    }
                }
                return;
            }
            H(rt0Var);
        }
        G();
        if (this.q0 != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (E()) {
                }
                while (F()) {
                }
                Trace.endSection();
                synchronized (this.l0) {
                }
            } catch (dk e3) {
                throw d(e3, e3.R, false, 5001);
            } catch (ek e4) {
                throw d(e4, e4.T, e4.S, 5001);
            } catch (go0 e5) {
                qi5.e("DecoderAudioRenderer", "Audio codec error", e5);
                t65 t65Var = this.i0;
                Handler handler = (Handler) t65Var.S;
                if (handler != null) {
                    handler.post(new yj(t65Var, e5, 0));
                }
                throw d(e5, this.m0, false, 4003);
            } catch (hk e6) {
                throw d(e6, e6.T, e6.S, 5002);
            }
        }
    }

    @Override // defpackage.ms
    public final oa2 f() {
        return this;
    }
}
