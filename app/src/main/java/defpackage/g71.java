package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.Spatializer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g71 extends cs implements ExoPlayer {
    public int A0;
    public boolean B0;
    public ov3 C0;
    public oz2 D0;
    public bd2 E0;
    public bd2 F0;
    public mc1 G0;
    public mc1 H0;
    public AudioTrack I0;
    public Object J0;
    public Surface K0;
    public SurfaceHolder L0;
    public oy3 M0;
    public boolean N0;
    public TextureView O0;
    public final int P0;
    public int Q0;
    public lw3 R0;
    public final int S0;
    public final kj4 T;
    public ui T0;
    public final oz2 U;
    public float U0;
    public final dg0 V;
    public boolean V0;
    public final Context W;
    public il0 W0;
    public final g71 X;
    public final boolean X0;
    public final ms[] Y;
    public boolean Y0;
    public final d82 Z;
    public final int Z0;
    public final o74 a0;
    public boolean a1;
    public final a71 b0;
    public final su0 b1;
    public final n71 c0;
    public bz4 c1;
    public final e52 d0;
    public bd2 d1;
    public final CopyOnWriteArraySet e0;
    public fz2 e1;
    public final nb4 f0;
    public int f1;
    public final ArrayList g0;
    public long g1;
    public final boolean h0;
    public final zi2 i0;
    public final ap0 j0;
    public final Looper k0;
    public final ir l0;
    public final long m0;
    public final long n0;
    public final long o0;
    public final i74 p0;
    public final d71 q0;
    public final e71 r0;
    public final ea s0;
    public final qj t0;
    public final n34 u0;
    public final n34 v0;
    public final long w0;
    public int x0;
    public boolean y0;
    public int z0;

    static {
        uc2.a("media3.exoplayer");
    }

    public g71(s61 s61Var) {
        super(1);
        this.V = new dg0();
        try {
            qi5.f("Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.0] [" + lw4.e + "]");
            PlayerActivity playerActivity = s61Var.a;
            String str = s61Var.v;
            i74 i74Var = s61Var.b;
            Context applicationContext = playerActivity.getApplicationContext();
            this.W = applicationContext;
            ap0 ap0Var = new ap0(i74Var);
            this.j0 = ap0Var;
            this.Z0 = s61Var.i;
            this.T0 = s61Var.j;
            this.P0 = s61Var.k;
            int i = 0;
            this.Q0 = 0;
            this.V0 = false;
            this.w0 = s61Var.s;
            d71 d71Var = new d71(this);
            this.q0 = d71Var;
            this.r0 = new e71();
            Handler handler = new Handler(s61Var.h);
            ms[] msVarArrG = ((rh) s61Var.c.S).g(handler, d71Var, d71Var, d71Var, d71Var);
            this.Y = msVarArrG;
            r26.g(msVarArrG.length > 0);
            d82 d82Var = (d82) s61Var.e.get();
            this.Z = d82Var;
            this.i0 = (zi2) s61Var.d.get();
            ir irVar = (ir) s61Var.g.get();
            this.l0 = irVar;
            this.h0 = s61Var.l;
            wq3 wq3Var = s61Var.m;
            this.m0 = s61Var.n;
            this.n0 = s61Var.o;
            this.o0 = s61Var.p;
            Looper looper = s61Var.h;
            this.k0 = looper;
            this.p0 = i74Var;
            this.X = this;
            boolean z = true;
            this.d0 = new e52(looper, i74Var, new a71(this, i));
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.e0 = copyOnWriteArraySet;
            this.g0 = new ArrayList();
            this.C0 = new ov3();
            kj4 kj4Var = new kj4(new uj3[msVarArrG.length], new p71[msVarArrG.length], mj4.b, null);
            this.T = kj4Var;
            this.f0 = new nb4();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            int length = iArr.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = i2;
                int i4 = iArr[i3];
                r26.g(!false);
                sparseBooleanArray.append(i4, z);
                i2 = i3 + 1;
                iArr = iArr;
                z = true;
            }
            d82Var.getClass();
            r26.g(!false);
            sparseBooleanArray.append(29, true);
            r26.g(!false);
            db1 db1Var = new db1(sparseBooleanArray);
            this.U = new oz2(db1Var);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i5 = 0; i5 < db1Var.a.size(); i5++) {
                int iB = db1Var.b(i5);
                r26.g(!false);
                sparseBooleanArray2.append(iB, true);
            }
            r26.g(!false);
            sparseBooleanArray2.append(4, true);
            r26.g(!false);
            sparseBooleanArray2.append(10, true);
            r26.g(!false);
            this.D0 = new oz2(new db1(sparseBooleanArray2));
            this.a0 = i74Var.a(looper, null);
            a71 a71Var = new a71(this, 1);
            this.b0 = a71Var;
            this.e1 = fz2.i(kj4Var);
            ap0Var.r(this, looper);
            int i6 = lw4.a;
            this.c0 = new n71(msVarArrG, d82Var, kj4Var, (lr0) s61Var.f.get(), irVar, this.x0, this.y0, ap0Var, wq3Var, s61Var.q, s61Var.r, looper, i74Var, a71Var, i6 < 31 ? new c73(str) : c71.a(applicationContext, this, s61Var.t, str));
            this.U0 = 1.0f;
            this.x0 = 0;
            bd2 bd2Var = bd2.J;
            this.E0 = bd2Var;
            this.F0 = bd2Var;
            this.d1 = bd2Var;
            this.f1 = -1;
            if (i6 < 21) {
                AudioTrack audioTrack = this.I0;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.I0.release();
                    this.I0 = null;
                }
                if (this.I0 == null) {
                    this.I0 = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.S0 = this.I0.getAudioSessionId();
            } else {
                AudioManager audioManager = (AudioManager) this.W.getSystemService("audio");
                this.S0 = audioManager == null ? -1 : audioManager.generateAudioSessionId();
            }
            this.W0 = il0.c;
            this.X0 = true;
            z(this.j0);
            Handler handler2 = new Handler(looper);
            ap0 ap0Var2 = this.j0;
            pp0 pp0Var = (pp0) irVar;
            pp0Var.getClass();
            ap0Var2.getClass();
            hn3 hn3Var = pp0Var.b;
            hn3Var.getClass();
            CopyOnWriteArrayList<hr> copyOnWriteArrayList = (CopyOnWriteArrayList) hn3Var.S;
            for (hr hrVar : copyOnWriteArrayList) {
                if (hrVar.b == ap0Var2) {
                    hrVar.c = true;
                    copyOnWriteArrayList.remove(hrVar);
                }
            }
            copyOnWriteArrayList.add(new hr(handler2, ap0Var2));
            copyOnWriteArraySet.add(this.q0);
            ea eaVar = new ea(playerActivity, handler, this.q0);
            this.s0 = eaVar;
            eaVar.p();
            qj qjVar = new qj(playerActivity, handler, this.q0);
            this.t0 = qjVar;
            qjVar.b(null);
            n34 n34Var = new n34();
            playerActivity.getApplicationContext();
            this.u0 = n34Var;
            n34 n34Var2 = new n34();
            playerActivity.getApplicationContext();
            this.v0 = n34Var2;
            ru0 ru0Var = new ru0();
            ru0Var.a = 0;
            ru0Var.b = 0;
            this.b1 = new su0(ru0Var);
            this.c1 = bz4.e;
            this.R0 = lw3.c;
            this.Z.a(this.T0);
            w1(1, 10, Integer.valueOf(this.S0));
            w1(2, 10, Integer.valueOf(this.S0));
            w1(1, 3, this.T0);
            w1(2, 4, Integer.valueOf(this.P0));
            w1(2, 5, Integer.valueOf(this.Q0));
            w1(1, 9, Boolean.valueOf(this.V0));
            w1(2, 7, this.r0);
            w1(6, 8, this.r0);
            w1(-1, 16, Integer.valueOf(this.Z0));
        } finally {
            this.V.c();
        }
    }

    public static long o1(fz2 fz2Var) {
        pb4 pb4Var = new pb4();
        nb4 nb4Var = new nb4();
        fz2Var.a.getPeriodByUid(fz2Var.b.a, nb4Var);
        long j = fz2Var.c;
        return j == -9223372036854775807L ? fz2Var.a.getWindow(nb4Var.c, pb4Var).l : nb4Var.e + j;
    }

    public final void A1(q61 q61Var) {
        fz2 fz2Var = this.e1;
        fz2 fz2VarB = fz2Var.b(fz2Var.b);
        fz2VarB.q = fz2VarB.s;
        fz2VarB.r = 0L;
        fz2 fz2VarG = fz2VarB.g(1);
        if (q61Var != null) {
            fz2VarG = fz2VarG.e(q61Var);
        }
        fz2 fz2Var2 = fz2VarG;
        this.z0++;
        o74 o74Var = this.c0.Y;
        o74Var.getClass();
        n74 n74VarB = o74.b();
        n74VarB.a = o74Var.a.obtainMessage(6);
        n74VarB.b();
        D1(fz2Var2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final int B() {
        F1();
        if (this.e1.a.isEmpty()) {
            return 0;
        }
        fz2 fz2Var = this.e1;
        return fz2Var.a.getIndexOfPeriod(fz2Var.b.a);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final qb4 B0() {
        F1();
        return this.e1.a;
    }

    public final void B1() {
        oz2 oz2Var = this.D0;
        int i = lw4.a;
        g71 g71Var = this.X;
        boolean zM = g71Var.m();
        boolean zF0 = g71Var.f0();
        boolean zT0 = g71Var.T0();
        boolean zS0 = g71Var.S0();
        boolean zR0 = g71Var.R0();
        boolean zY0 = g71Var.y0();
        boolean zIsEmpty = g71Var.B0().isEmpty();
        qk5 qk5Var = new qk5(1, (byte) 0);
        ka kaVar = (ka) qk5Var.S;
        db1 db1Var = this.U.a;
        kaVar.getClass();
        for (int i2 = 0; i2 < db1Var.a.size(); i2++) {
            kaVar.b(db1Var.b(i2));
        }
        boolean z = !zM;
        qk5Var.p(4, z);
        qk5Var.p(5, zF0 && !zM);
        qk5Var.p(6, zT0 && !zM);
        qk5Var.p(7, !zIsEmpty && (zT0 || !zR0 || zF0) && !zM);
        qk5Var.p(8, zS0 && !zM);
        qk5Var.p(9, !zIsEmpty && (zS0 || (zR0 && zY0)) && !zM);
        qk5Var.p(10, z);
        qk5Var.p(11, zF0 && !zM);
        qk5Var.p(12, zF0 && !zM);
        oz2 oz2Var2 = new oz2(kaVar.e());
        this.D0 = oz2Var2;
        if (oz2Var2.equals(oz2Var)) {
            return;
        }
        this.d0.c(13, new a71(this, 3));
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void C(TextureView textureView) {
        F1();
        if (textureView == null || textureView != this.O0) {
            return;
        }
        h1();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final boolean C0() {
        F1();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final void C1(int i, int i2, boolean z) {
        ?? r14 = (!z || i == -1) ? 0 : 1;
        int i3 = i == 0 ? 1 : 0;
        fz2 fz2Var = this.e1;
        if (fz2Var.l == r14 && fz2Var.n == i3 && fz2Var.m == i2) {
            return;
        }
        this.z0++;
        boolean z2 = fz2Var.p;
        fz2 fz2VarA = fz2Var;
        if (z2) {
            fz2VarA = fz2Var.a();
        }
        fz2 fz2VarD = fz2VarA.d(i2, i3, r14);
        int i4 = (i3 << 4) | i2;
        o74 o74Var = this.c0.Y;
        o74Var.getClass();
        n74 n74VarB = o74.b();
        n74VarB.a = o74Var.a.obtainMessage(1, r14, i4);
        n74VarB.b();
        D1(fz2VarD, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final bz4 D() {
        F1();
        return this.c1;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final Looper D0() {
        return this.k0;
    }

    public final void D1(final fz2 fz2Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        Pair pair;
        int i4;
        tc2 tc2Var;
        int i5;
        Object obj;
        tc2 tc2Var2;
        Object obj2;
        int i6;
        long j2;
        long j3;
        long jO1;
        long jO2;
        Object obj3;
        tc2 tc2Var3;
        Object obj4;
        int i7;
        fz2 fz2Var2 = this.e1;
        this.e1 = fz2Var;
        boolean zEquals = fz2Var2.a.equals(fz2Var.a);
        pb4 pb4Var = (pb4) this.S;
        nb4 nb4Var = this.f0;
        qb4 qb4Var = fz2Var2.a;
        aj2 aj2Var = fz2Var2.b;
        qb4 qb4Var2 = fz2Var.a;
        aj2 aj2Var2 = fz2Var.b;
        if (qb4Var2.isEmpty() && qb4Var.isEmpty()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (qb4Var2.isEmpty() != qb4Var.isEmpty()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (!qb4Var.getWindow(qb4Var.getPeriodByUid(aj2Var.a, nb4Var).c, pb4Var).a.equals(qb4Var2.getWindow(qb4Var2.getPeriodByUid(aj2Var2.a, nb4Var).c, pb4Var).a)) {
            if (z && i2 == 0) {
                i4 = 1;
            } else if (z && i2 == 1) {
                i4 = 2;
            } else {
                if (zEquals) {
                    throw new IllegalStateException();
                }
                i4 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i4));
        } else if (z && i2 == 0 && aj2Var.d < aj2Var2.d) {
            pair = new Pair(Boolean.TRUE, 0);
        } else {
            pair = (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            tc2Var = fz2Var.a.isEmpty() ? null : fz2Var.a.getWindow(fz2Var.a.getPeriodByUid(fz2Var.b.a, this.f0).c, (pb4) this.S).c;
            this.d1 = bd2.J;
        } else {
            tc2Var = null;
        }
        if (zBooleanValue || !fz2Var2.j.equals(fz2Var.j)) {
            zc2 zc2VarA = this.d1.a();
            List list = fz2Var.j;
            for (int i8 = 0; i8 < list.size(); i8++) {
                zk2 zk2Var = (zk2) list.get(i8);
                int i9 = 0;
                while (true) {
                    yk2[] yk2VarArr = zk2Var.R;
                    if (i9 < yk2VarArr.length) {
                        yk2VarArr[i9].b(zc2VarA);
                        i9++;
                    }
                }
            }
            this.d1 = new bd2(zc2VarA);
        }
        bd2 bd2VarG1 = g1();
        boolean zEquals2 = bd2VarG1.equals(this.E0);
        this.E0 = bd2VarG1;
        boolean z3 = fz2Var2.l != fz2Var.l;
        boolean z4 = fz2Var2.e != fz2Var.e;
        if (z4 || z3) {
            E1();
        }
        boolean z5 = fz2Var2.g != fz2Var.g;
        if (!zEquals) {
            this.d0.c(0, new k60(fz2Var, i, 2));
        }
        if (z) {
            nb4 nb4Var2 = new nb4();
            if (fz2Var2.a.isEmpty()) {
                i5 = i3;
                obj = null;
                tc2Var2 = null;
                obj2 = null;
                i6 = -1;
            } else {
                Object obj5 = fz2Var2.b.a;
                fz2Var2.a.getPeriodByUid(obj5, nb4Var2);
                int i10 = nb4Var2.c;
                int indexOfPeriod = fz2Var2.a.getIndexOfPeriod(obj5);
                obj = fz2Var2.a.getWindow(i10, (pb4) this.S).a;
                obj2 = obj5;
                i5 = i10;
                i6 = indexOfPeriod;
                tc2Var2 = ((pb4) this.S).c;
            }
            if (i2 == 0) {
                if (fz2Var2.b.b()) {
                    aj2 aj2Var3 = fz2Var2.b;
                    jO1 = nb4Var2.a(aj2Var3.b, aj2Var3.c);
                    jO2 = o1(fz2Var2);
                } else {
                    if (fz2Var2.b.e != -1) {
                        jO1 = o1(this.e1);
                    } else {
                        j2 = nb4Var2.e;
                        j3 = nb4Var2.d;
                        jO1 = j2 + j3;
                    }
                    jO2 = jO1;
                }
            } else if (fz2Var2.b.b()) {
                jO1 = fz2Var2.s;
                jO2 = o1(fz2Var2);
            } else {
                j2 = nb4Var2.e;
                j3 = fz2Var2.s;
                jO1 = j2 + j3;
                jO2 = jO1;
            }
            long jE0 = lw4.e0(jO1);
            long jE1 = lw4.e0(jO2);
            aj2 aj2Var4 = fz2Var2.b;
            rz2 rz2Var = new rz2(obj, i5, tc2Var2, obj2, i6, jE0, jE1, aj2Var4.b, aj2Var4.c);
            pb4 pb4Var2 = (pb4) this.S;
            int iP0 = p0();
            if (this.e1.a.isEmpty()) {
                obj3 = null;
                tc2Var3 = null;
                obj4 = null;
                i7 = -1;
            } else {
                fz2 fz2Var3 = this.e1;
                Object obj6 = fz2Var3.b.a;
                fz2Var3.a.getPeriodByUid(obj6, this.f0);
                int indexOfPeriod2 = this.e1.a.getIndexOfPeriod(obj6);
                Object obj7 = this.e1.a.getWindow(iP0, pb4Var2).a;
                tc2Var3 = pb4Var2.c;
                i7 = indexOfPeriod2;
                obj4 = obj6;
                obj3 = obj7;
            }
            long jE2 = lw4.e0(j);
            long jE3 = this.e1.b.b() ? lw4.e0(o1(this.e1)) : jE2;
            aj2 aj2Var5 = this.e1.b;
            this.d0.c(11, new b71(i2, rz2Var, new rz2(obj3, iP0, tc2Var3, obj4, i7, jE2, jE3, aj2Var5.b, aj2Var5.c)));
        } else {
            zBooleanValue = zBooleanValue;
        }
        if (zBooleanValue) {
            this.d0.c(1, new k60(tc2Var, iIntValue, 3));
        }
        if (fz2Var2.f != fz2Var.f) {
            final int i11 = 7;
            this.d0.c(10, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj8) {
                    qz2 qz2Var = (qz2) obj8;
                    switch (i11) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
            if (fz2Var.f != null) {
                final int i12 = 8;
                this.d0.c(10, new b52() { // from class: v61
                    @Override // defpackage.b52
                    public final void invoke(Object obj8) {
                        qz2 qz2Var = (qz2) obj8;
                        switch (i12) {
                            case 0:
                                fz2 fz2Var4 = fz2Var;
                                qz2Var.onLoadingChanged(fz2Var4.g);
                                qz2Var.onIsLoadingChanged(fz2Var4.g);
                                break;
                            case 1:
                                fz2 fz2Var5 = fz2Var;
                                qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                                break;
                            case 2:
                                qz2Var.onPlaybackStateChanged(fz2Var.e);
                                break;
                            case 3:
                                fz2 fz2Var6 = fz2Var;
                                qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                                break;
                            case 4:
                                qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                                break;
                            case 5:
                                qz2Var.onIsPlayingChanged(fz2Var.k());
                                break;
                            case 6:
                                qz2Var.onPlaybackParametersChanged(fz2Var.o);
                                break;
                            case 7:
                                qz2Var.onPlayerErrorChanged(fz2Var.f);
                                break;
                            case 8:
                                qz2Var.onPlayerError(fz2Var.f);
                                break;
                            default:
                                qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                                break;
                        }
                    }
                });
            }
        }
        kj4 kj4Var = fz2Var2.i;
        kj4 kj4Var2 = fz2Var.i;
        if (kj4Var != kj4Var2) {
            d82 d82Var = this.Z;
            Object obj8 = kj4Var2.W;
            d82Var.getClass();
            final int i13 = 9;
            this.d0.c(2, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj9) {
                    qz2 qz2Var = (qz2) obj9;
                    switch (i13) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.d0.c(14, new u61(this.E0));
        }
        if (z5) {
            final int i14 = 0;
            this.d0.c(3, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj9) {
                    qz2 qz2Var = (qz2) obj9;
                    switch (i14) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
        }
        if (z4 || z3) {
            final int i15 = 1;
            this.d0.c(-1, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj9) {
                    qz2 qz2Var = (qz2) obj9;
                    switch (i15) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
        }
        if (z4) {
            final int i16 = 2;
            this.d0.c(4, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj9) {
                    qz2 qz2Var = (qz2) obj9;
                    switch (i16) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
        }
        if (z3 || fz2Var2.m != fz2Var.m) {
            final int i17 = 3;
            this.d0.c(5, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj9) {
                    qz2 qz2Var = (qz2) obj9;
                    switch (i17) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
        }
        if (fz2Var2.n != fz2Var.n) {
            final int i18 = 4;
            this.d0.c(6, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj9) {
                    qz2 qz2Var = (qz2) obj9;
                    switch (i18) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
        }
        if (fz2Var2.k() != fz2Var.k()) {
            final int i19 = 5;
            this.d0.c(7, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj9) {
                    qz2 qz2Var = (qz2) obj9;
                    switch (i19) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
        }
        if (!fz2Var2.o.equals(fz2Var.o)) {
            final int i20 = 6;
            this.d0.c(12, new b52() { // from class: v61
                @Override // defpackage.b52
                public final void invoke(Object obj9) {
                    qz2 qz2Var = (qz2) obj9;
                    switch (i20) {
                        case 0:
                            fz2 fz2Var4 = fz2Var;
                            qz2Var.onLoadingChanged(fz2Var4.g);
                            qz2Var.onIsLoadingChanged(fz2Var4.g);
                            break;
                        case 1:
                            fz2 fz2Var5 = fz2Var;
                            qz2Var.onPlayerStateChanged(fz2Var5.l, fz2Var5.e);
                            break;
                        case 2:
                            qz2Var.onPlaybackStateChanged(fz2Var.e);
                            break;
                        case 3:
                            fz2 fz2Var6 = fz2Var;
                            qz2Var.onPlayWhenReadyChanged(fz2Var6.l, fz2Var6.m);
                            break;
                        case 4:
                            qz2Var.onPlaybackSuppressionReasonChanged(fz2Var.n);
                            break;
                        case 5:
                            qz2Var.onIsPlayingChanged(fz2Var.k());
                            break;
                        case 6:
                            qz2Var.onPlaybackParametersChanged(fz2Var.o);
                            break;
                        case 7:
                            qz2Var.onPlayerErrorChanged(fz2Var.f);
                            break;
                        case 8:
                            qz2Var.onPlayerError(fz2Var.f);
                            break;
                        default:
                            qz2Var.onTracksChanged((mj4) fz2Var.i.V);
                            break;
                    }
                }
            });
        }
        B1();
        this.d0.b();
        if (fz2Var2.p != fz2Var.p) {
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((d71) it.next()).R.E1();
            }
        }
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void E0() {
        F1();
    }

    public final void E1() {
        int iE = e();
        n34 n34Var = this.v0;
        n34 n34Var2 = this.u0;
        if (iE != 1) {
            if (iE == 2 || iE == 3) {
                F1();
                boolean z = this.e1.p;
                s();
                n34Var2.getClass();
                s();
                n34Var.getClass();
                return;
            }
            if (iE != 4) {
                throw new IllegalStateException();
            }
        }
        n34Var2.getClass();
        n34Var.getClass();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final boolean F0() {
        F1();
        return this.y0;
    }

    public final void F1() {
        dg0 dg0Var = this.V;
        synchronized (dg0Var) {
            boolean z = false;
            while (!dg0Var.a) {
                try {
                    dg0Var.wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.k0.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.k0.getThread().getName();
            int i = lw4.a;
            Locale locale = Locale.US;
            String strB = cd2.B("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.X0) {
                throw new IllegalStateException(strB);
            }
            qi5.h(strB, this.Y0 ? null : new IllegalStateException());
            this.Y0 = true;
        }
    }

    @Override // defpackage.cs, defpackage.sz2
    public final ui G() {
        F1();
        return this.T0;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final jj4 G0() {
        F1();
        return ((ws0) this.Z).e();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void H(int i, boolean z) {
        F1();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long H0() {
        F1();
        if (this.e1.a.isEmpty()) {
            return this.g1;
        }
        fz2 fz2Var = this.e1;
        if (fz2Var.k.d != fz2Var.b.d) {
            return lw4.e0(fz2Var.a.getWindow(p0(), (pb4) this.S).m);
        }
        long j = fz2Var.q;
        if (this.e1.k.b()) {
            fz2 fz2Var2 = this.e1;
            nb4 periodByUid = fz2Var2.a.getPeriodByUid(fz2Var2.k.a, this.f0);
            long jB = periodByUid.b(this.e1.k.b);
            j = jB == Long.MIN_VALUE ? periodByUid.d : jB;
        }
        fz2 fz2Var3 = this.e1;
        qb4 qb4Var = fz2Var3.a;
        Object obj = fz2Var3.k.a;
        nb4 nb4Var = this.f0;
        qb4Var.getPeriodByUid(obj, nb4Var);
        return lw4.e0(j + nb4Var.e);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final su0 I() {
        F1();
        return this.b1;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void I0(int i) {
        F1();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void J() {
        F1();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void K(int i, int i2) {
        F1();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void L(int i) {
        F1();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void L0(TextureView textureView) {
        F1();
        if (textureView == null) {
            h1();
            return;
        }
        v1();
        this.O0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            qi5.g("Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.q0);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            z1(null);
            r1(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            z1(surface);
            this.K0 = surface;
            r1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // defpackage.cs, defpackage.sz2
    public final int M() {
        F1();
        if (m()) {
            return this.e1.b.c;
        }
        return -1;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void N(SurfaceView surfaceView) {
        F1();
        if (surfaceView instanceof jy4) {
            v1();
            z1(surfaceView);
            y1(surfaceView.getHolder());
            return;
        }
        boolean z = surfaceView instanceof oy3;
        d71 d71Var = this.q0;
        if (z) {
            v1();
            this.M0 = (oy3) surfaceView;
            h73 h73VarJ1 = j1(this.r0);
            r26.g(!h73VarJ1.g);
            h73VarJ1.d = ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
            oy3 oy3Var = this.M0;
            r26.g(true ^ h73VarJ1.g);
            h73VarJ1.e = oy3Var;
            h73VarJ1.c();
            this.M0.R.add(d71Var);
            z1(this.M0.getVideoSurface());
            y1(surfaceView.getHolder());
            return;
        }
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        F1();
        if (holder == null) {
            h1();
            return;
        }
        v1();
        this.N0 = true;
        this.L0 = holder;
        holder.addCallback(d71Var);
        Surface surface = holder.getSurface();
        if (surface == null || !surface.isValid()) {
            z1(null);
            r1(0, 0);
        } else {
            z1(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            r1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // defpackage.cs, defpackage.sz2
    public final bd2 N0() {
        F1();
        return this.E0;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void O(jj4 jj4Var) {
        F1();
        d82 d82Var = this.Z;
        d82Var.getClass();
        if (jj4Var.equals(((ws0) d82Var).e())) {
            return;
        }
        d82Var.b(jj4Var);
        this.d0.e(19, new l7(jj4Var, 16));
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void O0(List list) {
        F1();
        ArrayList arrayListI1 = i1(list);
        F1();
        x1(arrayListI1, -1, -9223372036854775807L, true);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long P0() {
        F1();
        return lw4.e0(l1(this.e1));
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long Q0() {
        F1();
        return this.m0;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void T(int i, int i2) {
        F1();
        r26.c(i >= 0 && i2 >= i);
        int size = this.g0.size();
        int iMin = Math.min(i2, size);
        if (i >= size || i == iMin) {
            return;
        }
        fz2 fz2VarT1 = t1(this.e1, i, iMin);
        D1(fz2VarT1, 0, !fz2VarT1.b.a.equals(this.e1.b.a), 4, l1(fz2VarT1), -1, false);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void U(float f) {
        F1();
        float fG = lw4.g(f, 0.0f, 1.0f);
        if (this.U0 == fG) {
            return;
        }
        this.U0 = fG;
        w1(1, 2, Float.valueOf(this.t0.g * fG));
        this.d0.e(22, new w61(fG, 0));
    }

    @Override // defpackage.cs
    public final void W0(int i, long j, boolean z) {
        F1();
        if (i == -1) {
            return;
        }
        r26.c(i >= 0);
        qb4 qb4Var = this.e1.a;
        if (qb4Var.isEmpty() || i < qb4Var.getWindowCount()) {
            ap0 ap0Var = this.j0;
            if (!ap0Var.Z) {
                u9 u9VarB = ap0Var.b();
                ap0Var.Z = true;
                ap0Var.q(u9VarB, -1, new wo0(3));
            }
            this.z0++;
            if (m()) {
                qi5.g("seekTo ignored because an ad is playing");
                k71 k71Var = new k71(this.e1);
                k71Var.f(1);
                g71 g71Var = this.b0.S;
                g71Var.a0.c(new mz0(g71Var, k71Var, 2));
                return;
            }
            fz2 fz2VarG = this.e1;
            int i2 = fz2VarG.e;
            if (i2 == 3 || (i2 == 4 && !qb4Var.isEmpty())) {
                fz2VarG = this.e1.g(2);
            }
            int iP0 = p0();
            fz2 fz2VarP1 = p1(fz2VarG, qb4Var, q1(qb4Var, i, j));
            this.c0.Y.a(3, new m71(qb4Var, i, lw4.Q(j))).b();
            D1(fz2VarP1, 0, true, 1, l1(fz2VarP1), iP0, z);
        }
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void X(List list, int i, long j) {
        F1();
        ArrayList arrayListI1 = i1(list);
        F1();
        x1(arrayListI1, i, j, false);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final ez2 Y() {
        F1();
        return this.e1.f;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void Z(boolean z) {
        F1();
        int iD = this.t0.d(e(), z);
        C1(iD, iD == -1 ? 2 : 1, z);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void a() {
        F1();
        boolean zS = s();
        int iD = this.t0.d(2, zS);
        C1(iD, iD == -1 ? 2 : 1, zS);
        fz2 fz2Var = this.e1;
        if (fz2Var.e != 1) {
            return;
        }
        fz2 fz2VarE = fz2Var.e(null);
        fz2 fz2VarG = fz2VarE.g(fz2VarE.a.isEmpty() ? 4 : 2);
        this.z0++;
        o74 o74Var = this.c0.Y;
        o74Var.getClass();
        n74 n74VarB = o74.b();
        n74VarB.a = o74Var.a.obtainMessage(29);
        n74VarB.b();
        D1(fz2VarG, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void b(gz2 gz2Var) {
        F1();
        if (this.e1.o.equals(gz2Var)) {
            return;
        }
        fz2 fz2VarF = this.e1.f(gz2Var);
        this.z0++;
        this.c0.Y.a(4, gz2Var).b();
        D1(fz2VarF, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long b0() {
        F1();
        return this.n0;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long c0() {
        F1();
        return k1(this.e1);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void d0(int i, List list) {
        F1();
        ArrayList arrayListI1 = i1(list);
        F1();
        r26.c(i >= 0);
        ArrayList arrayList = this.g0;
        int iMin = Math.min(i, arrayList.size());
        if (!arrayList.isEmpty()) {
            D1(f1(this.e1, iMin, arrayListI1), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.f1 == -1;
        F1();
        x1(arrayListI1, -1, -9223372036854775807L, z);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final int e() {
        F1();
        return this.e1.e;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long e0() {
        F1();
        if (!m()) {
            return H0();
        }
        fz2 fz2Var = this.e1;
        return fz2Var.k.equals(fz2Var.b) ? lw4.e0(this.e1.q) : getDuration();
    }

    public final ArrayList e1(int i, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            nj2 nj2Var = new nj2((cj2) list.get(i2), this.h0);
            arrayList.add(nj2Var);
            f71 f71Var = new f71(nj2Var.b, nj2Var.a);
            this.g0.add(i2 + i, f71Var);
        }
        this.C0 = this.C0.a(i, arrayList.size());
        return arrayList;
    }

    public final fz2 f1(fz2 fz2Var, int i, ArrayList arrayList) {
        qb4 qb4Var = fz2Var.a;
        this.z0++;
        ArrayList arrayListE1 = e1(i, arrayList);
        p73 p73Var = new p73(this.g0, this.C0);
        fz2 fz2VarP1 = p1(fz2Var, p73Var, n1(qb4Var, p73Var, m1(fz2Var), k1(fz2Var)));
        ov3 ov3Var = this.C0;
        o74 o74Var = this.c0.Y;
        i71 i71Var = new i71(arrayListE1, ov3Var, -1, -9223372036854775807L);
        o74Var.getClass();
        n74 n74VarB = o74.b();
        n74VarB.a = o74Var.a.obtainMessage(18, i, 0, i71Var);
        n74VarB.b();
        return fz2VarP1;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void g(int i) {
        F1();
        if (this.x0 != i) {
            this.x0 = i;
            o74 o74Var = this.c0.Y;
            o74Var.getClass();
            n74 n74VarB = o74.b();
            n74VarB.a = o74Var.a.obtainMessage(11, i, 0);
            n74VarB.b();
            yo0 yo0Var = new yo0(i, 1);
            e52 e52Var = this.d0;
            e52Var.c(8, yo0Var);
            B1();
            e52Var.b();
        }
    }

    public final bd2 g1() {
        qb4 qb4VarB0 = B0();
        if (qb4VarB0.isEmpty()) {
            return this.d1;
        }
        tc2 tc2Var = qb4VarB0.getWindow(p0(), (pb4) this.S).c;
        zc2 zc2VarA = this.d1.a();
        bd2 bd2Var = tc2Var.d;
        if (bd2Var != null) {
            byte[] bArr = bd2Var.k;
            CharSequence charSequence = bd2Var.a;
            if (charSequence != null) {
                zc2VarA.a = charSequence;
            }
            CharSequence charSequence2 = bd2Var.b;
            if (charSequence2 != null) {
                zc2VarA.b = charSequence2;
            }
            CharSequence charSequence3 = bd2Var.c;
            if (charSequence3 != null) {
                zc2VarA.c = charSequence3;
            }
            CharSequence charSequence4 = bd2Var.d;
            if (charSequence4 != null) {
                zc2VarA.d = charSequence4;
            }
            CharSequence charSequence5 = bd2Var.e;
            if (charSequence5 != null) {
                zc2VarA.e = charSequence5;
            }
            CharSequence charSequence6 = bd2Var.f;
            if (charSequence6 != null) {
                zc2VarA.f = charSequence6;
            }
            CharSequence charSequence7 = bd2Var.g;
            if (charSequence7 != null) {
                zc2VarA.g = charSequence7;
            }
            Long l = bd2Var.h;
            if (l != null) {
                r26.c(l.longValue() >= 0);
                zc2VarA.h = l;
            }
            tf3 tf3Var = bd2Var.i;
            if (tf3Var != null) {
                zc2VarA.i = tf3Var;
            }
            tf3 tf3Var2 = bd2Var.j;
            if (tf3Var2 != null) {
                zc2VarA.j = tf3Var2;
            }
            Uri uri = bd2Var.m;
            if (uri != null || bArr != null) {
                zc2VarA.m = uri;
                Integer num = bd2Var.l;
                zc2VarA.k = bArr == null ? null : (byte[]) bArr.clone();
                zc2VarA.l = num;
            }
            Integer num2 = bd2Var.n;
            if (num2 != null) {
                zc2VarA.n = num2;
            }
            Integer num3 = bd2Var.o;
            if (num3 != null) {
                zc2VarA.o = num3;
            }
            Integer num4 = bd2Var.p;
            if (num4 != null) {
                zc2VarA.p = num4;
            }
            Boolean bool = bd2Var.q;
            if (bool != null) {
                zc2VarA.q = bool;
            }
            Boolean bool2 = bd2Var.r;
            if (bool2 != null) {
                zc2VarA.r = bool2;
            }
            Integer num5 = bd2Var.s;
            if (num5 != null) {
                zc2VarA.s = num5;
            }
            Integer num6 = bd2Var.t;
            if (num6 != null) {
                zc2VarA.s = num6;
            }
            Integer num7 = bd2Var.u;
            if (num7 != null) {
                zc2VarA.t = num7;
            }
            Integer num8 = bd2Var.v;
            if (num8 != null) {
                zc2VarA.u = num8;
            }
            Integer num9 = bd2Var.w;
            if (num9 != null) {
                zc2VarA.v = num9;
            }
            Integer num10 = bd2Var.x;
            if (num10 != null) {
                zc2VarA.w = num10;
            }
            Integer num11 = bd2Var.y;
            if (num11 != null) {
                zc2VarA.x = num11;
            }
            CharSequence charSequence8 = bd2Var.z;
            if (charSequence8 != null) {
                zc2VarA.y = charSequence8;
            }
            CharSequence charSequence9 = bd2Var.A;
            if (charSequence9 != null) {
                zc2VarA.z = charSequence9;
            }
            CharSequence charSequence10 = bd2Var.B;
            if (charSequence10 != null) {
                zc2VarA.A = charSequence10;
            }
            Integer num12 = bd2Var.C;
            if (num12 != null) {
                zc2VarA.B = num12;
            }
            Integer num13 = bd2Var.D;
            if (num13 != null) {
                zc2VarA.C = num13;
            }
            CharSequence charSequence11 = bd2Var.E;
            if (charSequence11 != null) {
                zc2VarA.D = charSequence11;
            }
            CharSequence charSequence12 = bd2Var.F;
            if (charSequence12 != null) {
                zc2VarA.E = charSequence12;
            }
            CharSequence charSequence13 = bd2Var.G;
            if (charSequence13 != null) {
                zc2VarA.F = charSequence13;
            }
            Integer num14 = bd2Var.H;
            if (num14 != null) {
                zc2VarA.G = num14;
            }
            Bundle bundle = bd2Var.I;
            if (bundle != null) {
                zc2VarA.H = bundle;
            }
        }
        return new bd2(zc2VarA);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long getDuration() {
        F1();
        if (!m()) {
            return A();
        }
        fz2 fz2Var = this.e1;
        aj2 aj2Var = fz2Var.b;
        qb4 qb4Var = fz2Var.a;
        Object obj = aj2Var.a;
        nb4 nb4Var = this.f0;
        qb4Var.getPeriodByUid(obj, nb4Var);
        return lw4.e0(nb4Var.a(aj2Var.b, aj2Var.c));
    }

    @Override // defpackage.cs, defpackage.sz2
    public final float getVolume() {
        F1();
        return this.U0;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final boolean h() {
        F1();
        return this.e1.g;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void h0(int i) {
        F1();
    }

    public final void h1() {
        F1();
        v1();
        z1(null);
        r1(0, 0);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final int i() {
        F1();
        return this.x0;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final mj4 i0() {
        F1();
        return (mj4) this.e1.i.V;
    }

    public final ArrayList i1(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.i0.createMediaSource((tc2) list.get(i)));
        }
        return arrayList;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final gz2 j() {
        F1();
        return this.e1.o;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final bd2 j0() {
        F1();
        return this.F0;
    }

    public final h73 j1(g73 g73Var) {
        int iM1 = m1(this.e1);
        qb4 qb4Var = this.e1.a;
        if (iM1 == -1) {
            iM1 = 0;
        }
        i74 i74Var = this.p0;
        n71 n71Var = this.c0;
        return new h73(n71Var, g73Var, qb4Var, iM1, i74Var, n71Var.a0);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final int k() {
        F1();
        return 0;
    }

    public final long k1(fz2 fz2Var) {
        aj2 aj2Var = fz2Var.b;
        long j = fz2Var.c;
        qb4 qb4Var = fz2Var.a;
        if (!aj2Var.b()) {
            return lw4.e0(l1(fz2Var));
        }
        Object obj = fz2Var.b.a;
        nb4 nb4Var = this.f0;
        qb4Var.getPeriodByUid(obj, nb4Var);
        if (j == -9223372036854775807L) {
            return lw4.e0(qb4Var.getWindow(m1(fz2Var), (pb4) this.S).l);
        }
        return lw4.e0(j) + lw4.e0(nb4Var.e);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void l(Surface surface) {
        F1();
        v1();
        z1(surface);
        int i = surface == null ? 0 : -1;
        r1(i, i);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final il0 l0() {
        F1();
        return this.W0;
    }

    public final long l1(fz2 fz2Var) {
        if (fz2Var.a.isEmpty()) {
            return lw4.Q(this.g1);
        }
        long j = fz2Var.p ? fz2Var.j() : fz2Var.s;
        if (fz2Var.b.b()) {
            return j;
        }
        qb4 qb4Var = fz2Var.a;
        Object obj = fz2Var.b.a;
        nb4 nb4Var = this.f0;
        qb4Var.getPeriodByUid(obj, nb4Var);
        return j + nb4Var.e;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final boolean m() {
        F1();
        return this.e1.b.b();
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void m0(ui uiVar, boolean z) {
        F1();
        if (this.a1) {
            return;
        }
        boolean zA = lw4.a(this.T0, uiVar);
        e52 e52Var = this.d0;
        if (!zA) {
            this.T0 = uiVar;
            w1(1, 3, uiVar);
            e52Var.c(20, new l7(uiVar, 17));
        }
        ui uiVar2 = z ? uiVar : null;
        qj qjVar = this.t0;
        qjVar.b(uiVar2);
        this.Z.a(uiVar);
        boolean zS = s();
        int iD = qjVar.d(e(), zS);
        C1(iD, iD == -1 ? 2 : 1, zS);
        e52Var.b();
    }

    public final int m1(fz2 fz2Var) {
        return fz2Var.a.isEmpty() ? this.f1 : fz2Var.a.getPeriodByUid(fz2Var.b.a, this.f0).c;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void n0(bd2 bd2Var) {
        F1();
        if (bd2Var.equals(this.F0)) {
            return;
        }
        this.F0 = bd2Var;
        this.d0.e(15, new a71(this, 2));
    }

    public final Pair n1(qb4 qb4Var, p73 p73Var, int i, long j) {
        if (qb4Var.isEmpty() || p73Var.isEmpty()) {
            boolean z = !qb4Var.isEmpty() && p73Var.isEmpty();
            return q1(p73Var, z ? -1 : i, z ? -9223372036854775807L : j);
        }
        Pair<Object, Long> periodPositionUs = qb4Var.getPeriodPositionUs((pb4) this.S, this.f0, i, lw4.Q(j));
        Object obj = periodPositionUs.first;
        if (p73Var.getIndexOfPeriod(obj) != -1) {
            return periodPositionUs;
        }
        int iG = n71.G((pb4) this.S, this.f0, this.x0, this.y0, obj, qb4Var, p73Var);
        return iG != -1 ? q1(p73Var, iG, lw4.e0(p73Var.getWindow(iG, (pb4) this.S).l)) : q1(p73Var, -1, -9223372036854775807L);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long o() {
        F1();
        return lw4.e0(this.e1.r);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final int o0() {
        F1();
        if (m()) {
            return this.e1.b.b;
        }
        return -1;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final int p0() {
        F1();
        int iM1 = m1(this.e1);
        if (iM1 == -1) {
            return 0;
        }
        return iM1;
    }

    public final fz2 p1(fz2 fz2Var, qb4 qb4Var, Pair pair) {
        List list;
        r26.c(qb4Var.isEmpty() || pair != null);
        qb4 qb4Var2 = fz2Var.a;
        long jK1 = k1(fz2Var);
        fz2 fz2VarH = fz2Var.h(qb4Var);
        if (qb4Var.isEmpty()) {
            aj2 aj2Var = fz2.u;
            long jQ = lw4.Q(this.g1);
            fz2 fz2VarB = fz2VarH.c(aj2Var, jQ, jQ, jQ, 0L, bj4.d, this.T, dj3.V).b(aj2Var);
            fz2VarB.q = fz2VarB.s;
            return fz2VarB;
        }
        Object obj = fz2VarH.b.a;
        int i = lw4.a;
        boolean zEquals = obj.equals(pair.first);
        aj2 aj2Var2 = !zEquals ? new aj2(pair.first) : fz2VarH.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jQ2 = lw4.Q(jK1);
        if (!qb4Var2.isEmpty()) {
            jQ2 -= qb4Var2.getPeriodByUid(obj, this.f0).e;
        }
        if (!zEquals || jLongValue < jQ2) {
            aj2 aj2Var3 = aj2Var2;
            r26.g(!aj2Var3.b());
            bj4 bj4Var = !zEquals ? bj4.d : fz2VarH.h;
            kj4 kj4Var = !zEquals ? this.T : fz2VarH.i;
            if (zEquals) {
                list = fz2VarH.j;
            } else {
                qt1 qt1Var = st1.S;
                list = dj3.V;
            }
            fz2 fz2VarB2 = fz2VarH.c(aj2Var3, jLongValue, jLongValue, jLongValue, 0L, bj4Var, kj4Var, list).b(aj2Var3);
            fz2VarB2.q = jLongValue;
            return fz2VarB2;
        }
        if (jLongValue != jQ2) {
            aj2 aj2Var4 = aj2Var2;
            r26.g(!aj2Var4.b());
            long jMax = Math.max(0L, fz2VarH.r - (jLongValue - jQ2));
            long j = fz2VarH.q;
            if (fz2VarH.k.equals(fz2VarH.b)) {
                j = jLongValue + jMax;
            }
            fz2 fz2VarC = fz2VarH.c(aj2Var4, jLongValue, jLongValue, jLongValue, jMax, fz2VarH.h, fz2VarH.i, fz2VarH.j);
            fz2VarC.q = j;
            return fz2VarC;
        }
        int indexOfPeriod = qb4Var.getIndexOfPeriod(fz2VarH.k.a);
        if (indexOfPeriod != -1 && qb4Var.getPeriod(indexOfPeriod, this.f0).c == qb4Var.getPeriodByUid(aj2Var2.a, this.f0).c) {
            return fz2VarH;
        }
        qb4Var.getPeriodByUid(aj2Var2.a, this.f0);
        long jA = aj2Var2.b() ? this.f0.a(aj2Var2.b, aj2Var2.c) : this.f0.d;
        aj2 aj2Var5 = aj2Var2;
        fz2 fz2VarB3 = fz2VarH.c(aj2Var5, fz2VarH.s, fz2VarH.s, fz2VarH.d, jA - fz2VarH.s, fz2VarH.h, fz2VarH.i, fz2VarH.j).b(aj2Var5);
        fz2VarB3.q = jA;
        return fz2VarB3;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final oz2 q() {
        F1();
        return this.D0;
    }

    public final Pair q1(qb4 qb4Var, int i, long j) {
        if (qb4Var.isEmpty()) {
            this.f1 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.g1 = j;
            return null;
        }
        if (i == -1 || i >= qb4Var.getWindowCount()) {
            i = qb4Var.getFirstWindowIndex(this.y0);
            j = lw4.e0(qb4Var.getWindow(i, (pb4) this.S).l);
        }
        return qb4Var.getPeriodPositionUs((pb4) this.S, this.f0, i, lw4.Q(j));
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void r0(boolean z) {
        F1();
    }

    public final void r1(int i, int i2) {
        lw3 lw3Var = this.R0;
        if (i == lw3Var.a && i2 == lw3Var.b) {
            return;
        }
        this.R0 = new lw3(i, i2);
        this.d0.e(24, new x61(i, i2, 0));
        w1(2, 14, new lw3(i, i2));
    }

    @Override // defpackage.cs, defpackage.sz2
    public final boolean s() {
        F1();
        return this.e1.l;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void s0(qz2 qz2Var) {
        F1();
        qz2Var.getClass();
        e52 e52Var = this.d0;
        e52Var.f();
        CopyOnWriteArraySet<d52> copyOnWriteArraySet = e52Var.d;
        for (d52 d52Var : copyOnWriteArraySet) {
            if (d52Var.a.equals(qz2Var)) {
                c52 c52Var = e52Var.c;
                d52Var.d = true;
                if (d52Var.c) {
                    d52Var.c = false;
                    c52Var.e(d52Var.a, d52Var.b.e());
                }
                copyOnWriteArraySet.remove(d52Var);
            }
        }
    }

    public final void s1() {
        String str;
        boolean z;
        rs0 rs0Var;
        AudioTrack audioTrack;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.4.0] [");
        sb.append(lw4.e);
        sb.append("] [");
        HashSet hashSet = uc2.a;
        synchronized (uc2.class) {
            str = uc2.b;
        }
        sb.append(str);
        sb.append("]");
        qi5.f(sb.toString());
        F1();
        int i = lw4.a;
        if (i < 21 && (audioTrack = this.I0) != null) {
            audioTrack.release();
            this.I0 = null;
        }
        this.s0.p();
        this.u0.getClass();
        this.v0.getClass();
        qj qjVar = this.t0;
        qjVar.c = null;
        qjVar.a();
        int i2 = 0;
        qjVar.c(0);
        n71 n71Var = this.c0;
        synchronized (n71Var) {
            if (n71Var.q0 || !n71Var.a0.getThread().isAlive()) {
                z = true;
            } else {
                n71Var.Y.e(7);
                n71Var.j0(new or0(n71Var, 6), n71Var.l0);
                z = n71Var.q0;
            }
        }
        if (!z) {
            this.d0.e(10, new y61(i2));
        }
        this.d0.d();
        this.a0.a.removeCallbacksAndMessages(null);
        ir irVar = this.l0;
        ap0 ap0Var = this.j0;
        CopyOnWriteArrayList<hr> copyOnWriteArrayList = (CopyOnWriteArrayList) ((pp0) irVar).b.S;
        for (hr hrVar : copyOnWriteArrayList) {
            if (hrVar.b == ap0Var) {
                hrVar.c = true;
                copyOnWriteArrayList.remove(hrVar);
            }
        }
        fz2 fz2Var = this.e1;
        if (fz2Var.p) {
            this.e1 = fz2Var.a();
        }
        fz2 fz2VarG = this.e1.g(1);
        this.e1 = fz2VarG;
        fz2 fz2VarB = fz2VarG.b(fz2VarG.b);
        this.e1 = fz2VarB;
        fz2VarB.q = fz2VarB.s;
        this.e1.r = 0L;
        ap0 ap0Var2 = this.j0;
        o74 o74Var = ap0Var2.Y;
        r26.h(o74Var);
        o74Var.c(new d3(ap0Var2, 29));
        ws0 ws0Var = (ws0) this.Z;
        synchronized (ws0Var.c) {
            if (i >= 32) {
                try {
                    qa1 qa1Var = ws0Var.h;
                    if (qa1Var != null && (rs0Var = (rs0) qa1Var.e) != null && ((Handler) qa1Var.d) != null) {
                        ((Spatializer) qa1Var.b).removeOnSpatializerStateChangedListener(rs0Var);
                        ((Handler) qa1Var.d).removeCallbacksAndMessages(null);
                        qa1Var.d = null;
                        qa1Var.e = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ws0Var.a = null;
        ws0Var.b = null;
        v1();
        Surface surface = this.K0;
        if (surface != null) {
            surface.release();
            this.K0 = null;
        }
        this.W0 = il0.c;
        this.a1 = true;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        F1();
        w1(4, 15, imageOutput);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void stop() {
        F1();
        this.t0.d(1, s());
        A1(null);
        this.W0 = new il0(this.e1.s, dj3.V);
    }

    public final fz2 t1(fz2 fz2Var, int i, int i2) {
        int iM1 = m1(fz2Var);
        long jK1 = k1(fz2Var);
        qb4 qb4Var = fz2Var.a;
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        this.z0++;
        u1(i, i2);
        p73 p73Var = new p73(arrayList, this.C0);
        fz2 fz2VarP1 = p1(fz2Var, p73Var, n1(qb4Var, p73Var, iM1, jK1));
        int i3 = fz2VarP1.e;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && iM1 >= fz2VarP1.a.getWindowCount()) {
            fz2VarP1 = fz2VarP1.g(4);
        }
        ov3 ov3Var = this.C0;
        o74 o74Var = this.c0.Y;
        o74Var.getClass();
        n74 n74VarB = o74.b();
        n74VarB.a = o74Var.a.obtainMessage(20, i, i2, ov3Var);
        n74VarB.b();
        return fz2VarP1;
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void u0(List list, int i, int i2) {
        F1();
        r26.c(i >= 0 && i2 >= i);
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int iMin = Math.min(i2, size);
        if (iMin - i == list.size()) {
            int i3 = i;
            while (true) {
                if (i3 >= iMin) {
                    this.z0++;
                    o74 o74Var = this.c0.Y;
                    o74Var.getClass();
                    n74 n74VarB = o74.b();
                    n74VarB.a = o74Var.a.obtainMessage(27, i, iMin, list);
                    n74VarB.b();
                    for (int i4 = i; i4 < iMin; i4++) {
                        f71 f71Var = (f71) arrayList.get(i4);
                        f71Var.c = new vs3(f71Var.c, (tc2) list.get(i4 - i));
                    }
                    D1(this.e1.h(new p73(arrayList, this.C0)), 0, false, 4, -9223372036854775807L, -1, false);
                    return;
                }
                if (!((f71) arrayList.get(i3)).b.R.canUpdateMediaItem((tc2) list.get(i3 - i))) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        ArrayList arrayListI1 = i1(list);
        if (!arrayList.isEmpty()) {
            fz2 fz2VarT1 = t1(f1(this.e1, iMin, arrayListI1), i, iMin);
            D1(fz2VarT1, 0, !fz2VarT1.b.a.equals(this.e1.b.a), 4, l1(fz2VarT1), -1, false);
        } else {
            boolean z = this.f1 == -1;
            F1();
            x1(arrayListI1, -1, -9223372036854775807L, z);
        }
    }

    public final void u1(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.g0.remove(i3);
        }
        ov3 ov3Var = this.C0;
        int i4 = i2 - i;
        int[] iArr = ov3Var.b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 < i || i7 >= i2) {
                int i8 = i6 - i5;
                if (i7 >= i) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            } else {
                i5++;
            }
        }
        this.C0 = new ov3(iArr2, new Random(ov3Var.a.nextLong()));
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void v(boolean z) {
        F1();
        if (this.y0 != z) {
            this.y0 = z;
            o74 o74Var = this.c0.Y;
            o74Var.getClass();
            n74 n74VarB = o74.b();
            n74VarB.a = o74Var.a.obtainMessage(12, z ? 1 : 0, 0);
            n74VarB.b();
            z61 z61Var = new z61(0, z);
            e52 e52Var = this.d0;
            e52Var.c(9, z61Var);
            B1();
            e52Var.b();
        }
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void v0(SurfaceView surfaceView) {
        F1();
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        F1();
        if (holder == null || holder != this.L0) {
            return;
        }
        h1();
    }

    public final void v1() {
        oy3 oy3Var = this.M0;
        d71 d71Var = this.q0;
        if (oy3Var != null) {
            h73 h73VarJ1 = j1(this.r0);
            r26.g(!h73VarJ1.g);
            h73VarJ1.d = ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
            r26.g(!h73VarJ1.g);
            h73VarJ1.e = null;
            h73VarJ1.c();
            this.M0.R.remove(d71Var);
            this.M0 = null;
        }
        TextureView textureView = this.O0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != d71Var) {
                qi5.g("SurfaceTextureListener already unset or replaced.");
            } else {
                this.O0.setSurfaceTextureListener(null);
            }
            this.O0 = null;
        }
        SurfaceHolder surfaceHolder = this.L0;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(d71Var);
            this.L0 = null;
        }
    }

    public final void w1(int i, int i2, Object obj) {
        for (ms msVar : this.Y) {
            if (i == -1 || msVar.S == i) {
                h73 h73VarJ1 = j1(msVar);
                r26.g(!h73VarJ1.g);
                h73VarJ1.d = i2;
                r26.g(!h73VarJ1.g);
                h73VarJ1.e = obj;
                h73VarJ1.c();
            }
        }
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void x0(int i, int i2, int i3) {
        F1();
        r26.c(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int iMin = Math.min(i2, size);
        int iMin2 = Math.min(i3, size - (iMin - i));
        if (i >= size || i == iMin || i == iMin2) {
            return;
        }
        qb4 qb4VarB0 = B0();
        this.z0++;
        lw4.P(arrayList, i, iMin, iMin2);
        p73 p73Var = new p73(arrayList, this.C0);
        fz2 fz2Var = this.e1;
        fz2 fz2VarP1 = p1(fz2Var, p73Var, n1(qb4VarB0, p73Var, m1(fz2Var), k1(this.e1)));
        ov3 ov3Var = this.C0;
        n71 n71Var = this.c0;
        n71Var.getClass();
        n71Var.Y.a(19, new j71(i, iMin, iMin2, ov3Var)).b();
        D1(fz2VarP1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    public final void x1(List list, int i, long j, boolean z) {
        long j2;
        int i2;
        int i3;
        fz2 fz2VarG;
        boolean z2;
        int firstWindowIndex = i;
        int iM1 = m1(this.e1);
        long jP0 = P0();
        this.z0++;
        ArrayList arrayList = this.g0;
        if (!arrayList.isEmpty()) {
            u1(0, arrayList.size());
        }
        ArrayList arrayListE1 = e1(0, list);
        p73 p73Var = new p73(arrayList, this.C0);
        boolean zIsEmpty = p73Var.isEmpty();
        int i4 = p73Var.c;
        if (!zIsEmpty && firstWindowIndex >= i4) {
            throw new bc0();
        }
        if (!z) {
            if (firstWindowIndex == -1) {
                i2 = iM1;
                j2 = jP0;
            } else {
                j2 = j;
            }
            fz2 fz2VarP1 = p1(this.e1, p73Var, q1(p73Var, i2, j2));
            i3 = fz2VarP1.e;
            if (i2 != -1 && i3 != 1) {
                if (!p73Var.isEmpty() || i2 >= i4) {
                    i3 = 4;
                } else {
                    i3 = 2;
                }
            }
            fz2VarG = fz2VarP1.g(i3);
            this.c0.Y.a(17, new i71(arrayListE1, this.C0, i2, lw4.Q(j2))).b();
            if (!this.e1.b.a.equals(fz2VarG.b.a) || this.e1.a.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            D1(fz2VarG, 0, z2, 4, l1(fz2VarG), -1, false);
        }
        firstWindowIndex = p73Var.getFirstWindowIndex(this.y0);
        j2 = -9223372036854775807L;
        i2 = firstWindowIndex;
        fz2 fz2VarP2 = p1(this.e1, p73Var, q1(p73Var, i2, j2));
        i3 = fz2VarP2.e;
        if (i2 != -1) {
            if (p73Var.isEmpty()) {
                i3 = 4;
            } else {
                i3 = 4;
            }
        }
        fz2VarG = fz2VarP2.g(i3);
        this.c0.Y.a(17, new i71(arrayListE1, this.C0, i2, lw4.Q(j2))).b();
        if (this.e1.b.a.equals(fz2VarG.b.a)) {
            z2 = false;
        } else {
            z2 = false;
        }
        D1(fz2VarG, 0, z2, 4, l1(fz2VarG), -1, false);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final long y() {
        F1();
        return this.o0;
    }

    public final void y1(SurfaceHolder surfaceHolder) {
        this.N0 = false;
        this.L0 = surfaceHolder;
        surfaceHolder.addCallback(this.q0);
        Surface surface = this.L0.getSurface();
        if (surface == null || !surface.isValid()) {
            r1(0, 0);
        } else {
            Rect surfaceFrame = this.L0.getSurfaceFrame();
            r1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // defpackage.cs, defpackage.sz2
    public final void z(qz2 qz2Var) {
        qz2Var.getClass();
        this.d0.a(qz2Var);
    }

    @Override // defpackage.cs, defpackage.sz2
    public final int z0() {
        F1();
        return this.e1.n;
    }

    public final void z1(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (ms msVar : this.Y) {
            if (msVar.S == 2) {
                h73 h73VarJ1 = j1(msVar);
                r26.g(!h73VarJ1.g);
                h73VarJ1.d = 1;
                r26.g(true ^ h73VarJ1.g);
                h73VarJ1.e = obj;
                h73VarJ1.c();
                arrayList.add(h73VarJ1);
            }
        }
        Object obj2 = this.J0;
        if (obj2 != null && obj2 != obj) {
            try {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((h73) obj3).a(this.w0);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            Object obj4 = this.J0;
            Surface surface = this.K0;
            if (obj4 == surface) {
                surface.release();
                this.K0 = null;
            }
        }
        this.J0 = obj;
        if (z) {
            A1(new q61(2, 1003, new ke0("Detaching surface timed out.")));
        }
    }
}
