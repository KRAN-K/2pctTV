package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n71 implements Handler.Callback, id2, f73 {
    public static final long K0 = lw4.e0(ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS);
    public boolean A0;
    public int B0;
    public m71 C0;
    public long D0;
    public long E0;
    public int F0;
    public boolean G0;
    public q61 H0;
    public long I0;
    public t61 J0;
    public final ms[] R;
    public final Set S;
    public final ms[] T;
    public final d82 U;
    public final kj4 V;
    public final lr0 W;
    public final ir X;
    public final o74 Y;
    public final HandlerThread Z;
    public final Looper a0;
    public final pb4 b0;
    public final nb4 c0;
    public final long d0;
    public final mr0 e0;
    public final ArrayList f0;
    public final yb0 g0;
    public final a71 h0;
    public final md2 i0;
    public final oj2 j0;
    public final jr0 k0;
    public final long l0;
    public final c73 m0;
    public wq3 n0;
    public fz2 o0;
    public k71 p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public long u0;
    public boolean v0;
    public int w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public n71(ms[] msVarArr, d82 d82Var, kj4 kj4Var, lr0 lr0Var, ir irVar, int i, boolean z, ap0 ap0Var, wq3 wq3Var, jr0 jr0Var, long j, Looper looper, i74 i74Var, a71 a71Var, c73 c73Var) {
        t61 t61Var = t61.a;
        this.h0 = a71Var;
        this.R = msVarArr;
        this.U = d82Var;
        this.V = kj4Var;
        this.W = lr0Var;
        this.X = irVar;
        this.w0 = i;
        this.x0 = z;
        this.n0 = wq3Var;
        this.k0 = jr0Var;
        this.l0 = j;
        this.r0 = false;
        this.g0 = i74Var;
        this.m0 = c73Var;
        this.J0 = t61Var;
        this.I0 = -9223372036854775807L;
        this.u0 = -9223372036854775807L;
        this.d0 = lr0Var.g;
        lr0Var.getClass();
        qb4 qb4Var = qb4.EMPTY;
        fz2 fz2VarI = fz2.i(kj4Var);
        this.o0 = fz2VarI;
        this.p0 = new k71(fz2VarI);
        this.T = new ms[msVarArr.length];
        ws0 ws0Var = (ws0) d82Var;
        ws0Var.getClass();
        for (int i2 = 0; i2 < msVarArr.length; i2++) {
            ms msVar = msVarArr[i2];
            msVar.V = i2;
            msVar.W = c73Var;
            msVar.X = i74Var;
            ms[] msVarArr2 = this.T;
            msVar.getClass();
            msVarArr2[i2] = msVar;
            ms msVar2 = this.T[i2];
            synchronized (msVar2.R) {
                msVar2.h0 = ws0Var;
            }
        }
        this.e0 = new mr0(this, i74Var);
        this.f0 = new ArrayList();
        this.S = Collections.newSetFromMap(new IdentityHashMap());
        this.b0 = new pb4();
        this.c0 = new nb4();
        d82Var.a = this;
        d82Var.b = irVar;
        this.G0 = true;
        o74 o74VarA = i74Var.a(looper, null);
        this.i0 = new md2(ap0Var, o74VarA, new l7(this, 21));
        this.j0 = new oj2(this, ap0Var, o74VarA, c73Var);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.Z = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.a0 = looper2;
        this.Y = i74Var.a(looper2, this);
    }

    public static Pair F(qb4 qb4Var, m71 m71Var, boolean z, int i, boolean z2, pb4 pb4Var, nb4 nb4Var) {
        int iG;
        qb4 qb4Var2 = m71Var.a;
        if (qb4Var.isEmpty()) {
            return null;
        }
        qb4 qb4Var3 = qb4Var2.isEmpty() ? qb4Var : qb4Var2;
        try {
            Pair<Object, Long> periodPositionUs = qb4Var3.getPeriodPositionUs(pb4Var, nb4Var, m71Var.b, m71Var.c);
            if (qb4Var.equals(qb4Var3)) {
                return periodPositionUs;
            }
            if (qb4Var.getIndexOfPeriod(periodPositionUs.first) != -1) {
                return (qb4Var3.getPeriodByUid(periodPositionUs.first, nb4Var).f && qb4Var3.getWindow(nb4Var.c, pb4Var).n == qb4Var3.getIndexOfPeriod(periodPositionUs.first)) ? qb4Var.getPeriodPositionUs(pb4Var, nb4Var, qb4Var.getPeriodByUid(periodPositionUs.first, nb4Var).c, m71Var.c) : periodPositionUs;
            }
            if (!z || (iG = G(pb4Var, nb4Var, i, z2, periodPositionUs.first, qb4Var3, qb4Var)) == -1) {
                return null;
            }
            return qb4Var.getPeriodPositionUs(pb4Var, nb4Var, iG, -9223372036854775807L);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    public static int G(pb4 pb4Var, nb4 nb4Var, int i, boolean z, Object obj, qb4 qb4Var, qb4 qb4Var2) {
        nb4 nb4Var2;
        Object obj2 = qb4Var.getWindow(qb4Var.getPeriodByUid(obj, nb4Var).c, pb4Var).a;
        int i2 = 0;
        for (int i3 = 0; i3 < qb4Var2.getWindowCount(); i3++) {
            if (qb4Var2.getWindow(i3, pb4Var).a.equals(obj2)) {
                return i3;
            }
        }
        int indexOfPeriod = qb4Var.getIndexOfPeriod(obj);
        int periodCount = qb4Var.getPeriodCount();
        int nextPeriodIndex = indexOfPeriod;
        int indexOfPeriod2 = -1;
        while (i2 < periodCount && indexOfPeriod2 == -1) {
            pb4 pb4Var2 = pb4Var;
            nb4Var2 = nb4Var;
            int i4 = i;
            boolean z2 = z;
            qb4 qb4Var3 = qb4Var;
            nextPeriodIndex = qb4Var3.getNextPeriodIndex(nextPeriodIndex, nb4Var2, pb4Var2, i4, z2);
            if (nextPeriodIndex == -1) {
                if (indexOfPeriod2 == -1) {
                    return -1;
                }
                return qb4Var2.getPeriod(indexOfPeriod2, nb4Var2).c;
            }
            indexOfPeriod2 = qb4Var2.getIndexOfPeriod(qb4Var3.getUidOfPeriod(nextPeriodIndex));
            i2++;
            qb4Var = qb4Var3;
            nb4Var = nb4Var2;
            pb4Var = pb4Var2;
            i = i4;
            z = z2;
        }
        nb4Var2 = nb4Var;
        if (indexOfPeriod2 == -1) {
            return -1;
        }
        return qb4Var2.getPeriod(indexOfPeriod2, nb4Var2).c;
    }

    public static void N(ms msVar, long j) {
        msVar.e0 = true;
        if (msVar instanceof ia4) {
            ia4 ia4Var = (ia4) msVar;
            r26.g(ia4Var.e0);
            ia4Var.B0 = j;
        }
    }

    public static boolean p(ms msVar) {
        return msVar.Y != 0;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0104  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public final void A() throws q61 {
        int i;
        int i2;
        float f = this.e0.j().a;
        md2 md2Var = this.i0;
        kd2 kd2Var = md2Var.i;
        kd2 kd2Var2 = md2Var.j;
        kj4 kj4Var = null;
        kd2 kd2Var3 = kd2Var;
        boolean z = true;
        while (kd2Var3 != null && kd2Var3.d) {
            kj4 kj4VarH = kd2Var3.h(f, this.o0.a);
            kj4 kj4Var2 = kd2Var3 == this.i0.i ? kj4VarH : kj4Var;
            kj4 kj4Var3 = kd2Var3.n;
            p71[] p71VarArr = (p71[]) kj4VarH.U;
            if (kj4Var3 != null && ((p71[]) kj4Var3.U).length == p71VarArr.length) {
                int i3 = 0;
                while (true) {
                    if (i3 >= p71VarArr.length) {
                        if (kd2Var3 == kd2Var2) {
                            z = false;
                        }
                        kd2Var3 = kd2Var3.l;
                        kj4Var = kj4Var2;
                    } else if (kj4VarH.E(kj4Var3, i3)) {
                        i3++;
                    }
                }
            }
            if (!z) {
                i = 4;
                this.i0.l(kd2Var3);
                if (kd2Var3.d) {
                    i2 = 4;
                    kd2Var3.a(kj4VarH, Math.max(kd2Var3.f.b, this.D0 - kd2Var3.o), false, new boolean[kd2Var3.i.length]);
                }
                j(true);
                if (this.o0.e != i2) {
                    r();
                    g0();
                    this.Y.e(2);
                    return;
                }
                return;
            }
            md2 md2Var2 = this.i0;
            kd2 kd2Var4 = md2Var2.i;
            boolean zL = md2Var2.l(kd2Var4);
            boolean[] zArr = new boolean[this.R.length];
            kj4Var2.getClass();
            long jA = kd2Var4.a(kj4Var2, this.o0.s, zL, zArr);
            fz2 fz2Var = this.o0;
            boolean z2 = (fz2Var.e == 4 || jA == fz2Var.s) ? false : true;
            fz2 fz2Var2 = this.o0;
            i = 4;
            this.o0 = n(fz2Var2.b, jA, fz2Var2.c, fz2Var2.d, z2, 5);
            if (z2) {
                D(jA);
            }
            boolean[] zArr2 = new boolean[this.R.length];
            int i4 = 0;
            while (true) {
                ms[] msVarArr = this.R;
                if (i4 >= msVarArr.length) {
                    break;
                }
                ms msVar = msVarArr[i4];
                boolean zP = p(msVar);
                zArr2[i4] = zP;
                no3 no3Var = kd2Var4.c[i4];
                if (zP) {
                    if (no3Var != msVar.Z) {
                        b(msVar);
                    } else if (zArr[i4]) {
                        long j = this.D0;
                        msVar.e0 = false;
                        msVar.c0 = j;
                        msVar.d0 = j;
                        msVar.q(j, false);
                    }
                }
                i4++;
            }
            d(zArr2, this.D0);
            i2 = i;
            j(true);
            if (this.o0.e != i2) {
                r();
                g0();
                this.Y.e(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0 A[PHI: r5 r6 r8
  0x00c0: PHI (r5v4 aj2) = (r5v3 aj2), (r5v14 aj2) binds: [B:35:0x0096, B:37:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r6v2 long) = (r6v1 long), (r6v15 long) binds: [B:35:0x0096, B:37:0x00bb] A[DONT_GENERATE, DONT_INLINE]
  0x00c0: PHI (r8v3 long) = (r8v2 long), (r8v11 long) binds: [B:35:0x0096, B:37:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:0x0136  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x014c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:78:0x018b A[LOOP:3: B:76:0x0183->B:78:0x018b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b0  */
    public final void B(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        boolean z5;
        qb4 p73Var;
        aj2 aj2Var;
        fz2 fz2Var;
        bj4 bj4Var;
        kj4 kj4Var;
        List list;
        md2 md2Var;
        int i;
        this.Y.d(2);
        this.H0 = null;
        i0(false, true);
        mr0 mr0Var = this.e0;
        mr0Var.W = false;
        wf2 wf2Var = mr0Var.R;
        if (wf2Var.R) {
            wf2Var.a(wf2Var.k());
            wf2Var.R = false;
        }
        this.D0 = 1000000000000L;
        for (ms msVar : this.R) {
            try {
                b(msVar);
            } catch (RuntimeException | q61 e) {
                qi5.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        if (z) {
            for (ms msVar2 : this.R) {
                if (this.S.remove(msVar2)) {
                    try {
                        msVar2.z();
                    } catch (RuntimeException e2) {
                        qi5.e("ExoPlayerImplInternal", "Reset failed.", e2);
                    }
                }
            }
        }
        this.B0 = 0;
        fz2 fz2Var2 = this.o0;
        aj2 aj2Var2 = fz2Var2.b;
        long jLongValue = fz2Var2.s;
        if (this.o0.b.b()) {
            j = this.o0.c;
        } else {
            fz2 fz2Var3 = this.o0;
            nb4 nb4Var = this.c0;
            aj2 aj2Var3 = fz2Var3.b;
            qb4 qb4Var = fz2Var3.a;
            if (qb4Var.isEmpty() || qb4Var.getPeriodByUid(aj2Var3.a, nb4Var).f) {
                j = this.o0.c;
            } else {
                j = this.o0.s;
            }
        }
        if (z2) {
            this.C0 = null;
            Pair pairG = g(this.o0.a);
            aj2Var2 = (aj2) pairG.first;
            jLongValue = ((Long) pairG.second).longValue();
            j = -9223372036854775807L;
            z5 = aj2Var2.equals(this.o0.b) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        this.i0.b();
        this.v0 = false;
        qb4 qb4Var2 = this.o0.a;
        if (z3 && (qb4Var2 instanceof p73)) {
            p73 p73Var2 = (p73) qb4Var2;
            ov3 ov3Var = (ov3) this.j0.k;
            qb4[] qb4VarArr = p73Var2.g;
            qb4[] qb4VarArr2 = new qb4[qb4VarArr.length];
            for (int i2 = 0; i2 < qb4VarArr.length; i2++) {
                qb4VarArr2[i2] = new vs3(qb4VarArr[i2]);
            }
            p73Var = new p73(qb4VarArr2, p73Var2.h, ov3Var);
            if (aj2Var2.b != -1) {
                p73Var.getPeriodByUid(aj2Var2.a, this.c0);
                if (p73Var.getWindow(this.c0.c, this.b0).a()) {
                    aj2Var = new aj2(aj2Var2.a, aj2Var2.d);
                }
            }
            fz2Var = this.o0;
            int i3 = fz2Var.e;
            q61 q61Var = z4 ? null : fz2Var.f;
            if (z5) {
                bj4Var = bj4.d;
            } else {
                bj4Var = fz2Var.h;
            }
            bj4 bj4Var2 = bj4Var;
            if (z5) {
                kj4Var = this.V;
            } else {
                kj4Var = fz2Var.i;
            }
            kj4 kj4Var2 = kj4Var;
            if (z5) {
                qt1 qt1Var = st1.S;
                list = dj3.V;
            } else {
                list = fz2Var.j;
            }
            this.o0 = new fz2(p73Var, aj2Var, j3, j2, i3, q61Var, false, bj4Var2, kj4Var2, list, aj2Var, fz2Var.l, fz2Var.m, fz2Var.n, fz2Var.o, j2, 0L, j2, 0L, false);
            if (z3) {
                md2Var = this.i0;
                if (!md2Var.o.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (i = 0; i < md2Var.o.size(); i++) {
                        ((kd2) md2Var.o.get(i)).g();
                    }
                    md2Var.o = arrayList;
                }
                oj2 oj2Var = this.j0;
                HashMap map = (HashMap) oj2Var.f;
                for (mj2 mj2Var : map.values()) {
                    try {
                        mj2Var.a.releaseSource(mj2Var.b);
                    } catch (RuntimeException e3) {
                        qi5.e("MediaSourceList", "Failed to release child source.", e3);
                    }
                    cj2 cj2Var = mj2Var.a;
                    rt0 rt0Var = mj2Var.c;
                    cj2Var.removeEventListener(rt0Var);
                    mj2Var.a.removeDrmEventListener(rt0Var);
                }
                map.clear();
                ((HashSet) oj2Var.h).clear();
                oj2Var.a = false;
            }
        }
        p73Var = qb4Var2;
        aj2Var = aj2Var2;
        fz2Var = this.o0;
        int i4 = fz2Var.e;
        q61 q61Var2 = z4 ? null : fz2Var.f;
        if (z5) {
            bj4Var = bj4.d;
        } else {
            bj4Var = fz2Var.h;
        }
        bj4 bj4Var3 = bj4Var;
        if (z5) {
            kj4Var = this.V;
        } else {
            kj4Var = fz2Var.i;
        }
        kj4 kj4Var3 = kj4Var;
        if (z5) {
            qt1 qt1Var2 = st1.S;
            list = dj3.V;
        } else {
            list = fz2Var.j;
        }
        this.o0 = new fz2(p73Var, aj2Var, j3, j2, i4, q61Var2, false, bj4Var3, kj4Var3, list, aj2Var, fz2Var.l, fz2Var.m, fz2Var.n, fz2Var.o, j2, 0L, j2, 0L, false);
        if (z3) {
            md2Var = this.i0;
            if (!md2Var.o.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                while (i < md2Var.o.size()) {
                    ((kd2) md2Var.o.get(i)).g();
                }
                md2Var.o = arrayList2;
            }
            oj2 oj2Var2 = this.j0;
            HashMap map2 = (HashMap) oj2Var2.f;
            while (r5.hasNext()) {
                mj2Var.a.releaseSource(mj2Var.b);
                cj2 cj2Var2 = mj2Var.a;
                rt0 rt0Var2 = mj2Var.c;
                cj2Var2.removeEventListener(rt0Var2);
                mj2Var.a.removeDrmEventListener(rt0Var2);
            }
            map2.clear();
            ((HashSet) oj2Var2.h).clear();
            oj2Var2.a = false;
        }
    }

    public final void C() {
        kd2 kd2Var = this.i0.i;
        this.s0 = kd2Var != null && kd2Var.f.h && this.r0;
    }

    public final void D(long j) {
        kd2 kd2Var = this.i0.i;
        long j2 = j + (kd2Var == null ? 1000000000000L : kd2Var.o);
        this.D0 = j2;
        this.e0.R.a(j2);
        for (ms msVar : this.R) {
            if (p(msVar)) {
                long j3 = this.D0;
                msVar.e0 = false;
                msVar.c0 = j3;
                msVar.d0 = j3;
                msVar.q(j3, false);
            }
        }
        for (kd2 kd2Var2 = r0.i; kd2Var2 != null; kd2Var2 = kd2Var2.l) {
            for (p71 p71Var : (p71[]) kd2Var2.n.U) {
                if (p71Var != null) {
                    p71Var.s();
                }
            }
        }
    }

    public final void E(qb4 qb4Var, qb4 qb4Var2) {
        if (qb4Var.isEmpty() && qb4Var2.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.f0;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            cd2.z(arrayList.get(size));
            throw null;
        }
    }

    public final void H(long j) {
        this.Y.a.sendEmptyMessageAtTime(2, j + ((this.o0.e != 3 || Y()) ? K0 : 1000L));
    }

    public final void I(boolean z) throws q61 {
        aj2 aj2Var = this.i0.i.f.a;
        long jK = K(aj2Var, this.o0.s, true, false);
        if (jK != this.o0.s) {
            fz2 fz2Var = this.o0;
            this.o0 = n(aj2Var, jK, fz2Var.c, fz2Var.d, z, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:31:0x00ad, B:33:0x00b3, B:34:0x00b6, B:36:0x00be, B:40:0x00ce, B:44:0x00d6), top: B:98:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:31:0x00ad, B:33:0x00b3, B:34:0x00b6, B:36:0x00be, B:40:0x00ce, B:44:0x00d6), top: B:98:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:31:0x00ad, B:33:0x00b3, B:34:0x00b6, B:36:0x00be, B:40:0x00ce, B:44:0x00d6), top: B:98:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00be A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:31:0x00ad, B:33:0x00b3, B:34:0x00b6, B:36:0x00be, B:40:0x00ce, B:44:0x00d6), top: B:98:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x0110  */
    /* JADX WARN: Code duplicated, block: B:64:0x011a  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0125  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, jd2] */
    public final void J(m71 m71Var) throws Throwable {
        long jLongValue;
        aj2 aj2VarN;
        long j;
        boolean z;
        long j2;
        long j3;
        kd2 kd2Var;
        long jE;
        fz2 fz2Var;
        int i;
        long j4;
        aj2 aj2Var;
        int i2;
        long j5;
        boolean z2;
        md2 md2Var;
        boolean z3;
        long jK;
        boolean z4;
        aj2 aj2Var2;
        long j6;
        n71 n71Var = this;
        n71Var.p0.f(1);
        Pair pairF = F(n71Var.o0.a, m71Var, true, n71Var.w0, n71Var.x0, n71Var.b0, n71Var.c0);
        try {
            if (pairF != null) {
                Object obj = pairF.first;
                jLongValue = ((Long) pairF.second).longValue();
                long j7 = m71Var.c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                aj2VarN = n71Var.i0.n(n71Var.o0.a, obj, jLongValue);
                if (aj2VarN.b()) {
                    n71Var.o0.a.getPeriodByUid(aj2VarN.a, n71Var.c0);
                    jLongValue = n71Var.c0.d(aj2VarN.b) == aj2VarN.c ? n71Var.c0.g.c : 0L;
                    z = true;
                    j2 = j7;
                } else {
                    j = 0;
                    z = m71Var.c == -9223372036854775807L;
                    j2 = j7;
                }
                if (n71Var.o0.a.isEmpty()) {
                    if (pairF == null) {
                        if (n71Var.o0.e != 1) {
                            n71Var.X(4);
                        }
                        n71Var.B(false, true, false, true);
                    } else {
                        if (aj2VarN.equals(n71Var.o0.b)) {
                            try {
                                kd2Var = n71Var.i0.i;
                                if (kd2Var == null && kd2Var.d && jLongValue != j) {
                                    jE = kd2Var.a.e(jLongValue, n71Var.n0);
                                } else {
                                    jE = jLongValue;
                                }
                                if (lw4.e0(jE) != lw4.e0(n71Var.o0.s) && ((i = (fz2Var = n71Var.o0).e) == 2 || i == 3)) {
                                    j4 = fz2Var.s;
                                    z = z;
                                    aj2Var = aj2VarN;
                                    i2 = 2;
                                    j5 = j4;
                                }
                            } catch (Throwable th) {
                                th = th;
                                aj2VarN = aj2VarN;
                                j3 = jLongValue;
                                n71Var.o0 = n71Var.n(aj2VarN, j3, j2, j3, z, 2);
                                throw th;
                            }
                        } else {
                            jE = jLongValue;
                        }
                        try {
                            if (n71Var.o0.e == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            md2Var = n71Var.i0;
                            if (md2Var.i != md2Var.j) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            jK = n71Var.K(aj2VarN, jE, z3, z2);
                            if (jLongValue != jK) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z |= z4;
                            try {
                                fz2 fz2Var2 = n71Var.o0;
                                aj2Var2 = aj2VarN;
                                try {
                                    qb4 qb4Var = fz2Var2.a;
                                    j6 = j2;
                                    try {
                                        n71Var.h0(qb4Var, aj2Var2, qb4Var, fz2Var2.b, j6, true);
                                        aj2Var = aj2Var2;
                                        j2 = j6;
                                        j4 = jK;
                                        i2 = 2;
                                        j5 = j4;
                                        n71Var = this;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        aj2VarN = aj2Var2;
                                        j2 = j6;
                                        j3 = jK;
                                        n71Var.o0 = n71Var.n(aj2VarN, j3, j2, j3, z, 2);
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    aj2VarN = aj2Var2;
                                    j2 = j2;
                                    j3 = jK;
                                    n71Var.o0 = n71Var.n(aj2VarN, j3, j2, j3, z, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            j2 = j2;
                            j3 = jLongValue;
                            n71Var.o0 = n71Var.n(aj2VarN, j3, j2, j3, z, 2);
                            throw th;
                        }
                    }
                    n71Var.o0 = n71Var.n(aj2Var, j4, j2, j5, z, i2);
                    return;
                }
                n71Var.C0 = m71Var;
                z = z;
                aj2Var = aj2VarN;
                j4 = jLongValue;
                i2 = 2;
                j5 = j4;
                n71Var = this;
                n71Var.o0 = n71Var.n(aj2Var, j4, j2, j5, z, i2);
                return;
            }
            Pair pairG = n71Var.g(n71Var.o0.a);
            aj2VarN = (aj2) pairG.first;
            jLongValue = ((Long) pairG.second).longValue();
            z = !n71Var.o0.a.isEmpty();
            j2 = -9223372036854775807L;
            if (n71Var.o0.a.isEmpty()) {
                if (pairF == null) {
                    if (n71Var.o0.e != 1) {
                        n71Var.X(4);
                    }
                    n71Var.B(false, true, false, true);
                } else {
                    if (aj2VarN.equals(n71Var.o0.b)) {
                        kd2Var = n71Var.i0.i;
                        if (kd2Var == null) {
                            jE = jLongValue;
                        } else {
                            jE = jLongValue;
                        }
                        if (lw4.e0(jE) != lw4.e0(n71Var.o0.s)) {
                        }
                    } else {
                        jE = jLongValue;
                    }
                    if (n71Var.o0.e == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    md2Var = n71Var.i0;
                    if (md2Var.i != md2Var.j) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jK = n71Var.K(aj2VarN, jE, z3, z2);
                    if (jLongValue != jK) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z |= z4;
                    fz2 fz2Var3 = n71Var.o0;
                    aj2Var2 = aj2VarN;
                    qb4 qb4Var2 = fz2Var3.a;
                    j6 = j2;
                    n71Var.h0(qb4Var2, aj2Var2, qb4Var2, fz2Var3.b, j6, true);
                    aj2Var = aj2Var2;
                    j2 = j6;
                    j4 = jK;
                    i2 = 2;
                    j5 = j4;
                    n71Var = this;
                }
                n71Var.o0 = n71Var.n(aj2Var, j4, j2, j5, z, i2);
                return;
            }
            n71Var.C0 = m71Var;
            z = z;
            aj2Var = aj2VarN;
            j4 = jLongValue;
            i2 = 2;
            j5 = j4;
            n71Var = this;
            n71Var.o0 = n71Var.n(aj2Var, j4, j2, j5, z, i2);
            return;
        } catch (Throwable th6) {
            th = th6;
        }
        j = 0;
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, jd2] */
    public final long K(aj2 aj2Var, long j, boolean z, boolean z2) throws q61 {
        c0();
        i0(false, true);
        if (z2 || this.o0.e == 3) {
            X(2);
        }
        md2 md2Var = this.i0;
        kd2 kd2Var = md2Var.i;
        kd2 kd2Var2 = kd2Var;
        while (kd2Var2 != null && !aj2Var.equals(kd2Var2.f.a)) {
            kd2Var2 = kd2Var2.l;
        }
        if (z || kd2Var != kd2Var2 || (kd2Var2 != null && kd2Var2.o + j < 0)) {
            ms[] msVarArr = this.R;
            for (ms msVar : msVarArr) {
                b(msVar);
            }
            if (kd2Var2 != null) {
                while (md2Var.i != kd2Var2) {
                    md2Var.a();
                }
                md2Var.l(kd2Var2);
                kd2Var2.o = 1000000000000L;
                d(new boolean[msVarArr.length], md2Var.j.e());
            }
        }
        if (kd2Var2 != null) {
            ?? r9 = kd2Var2.a;
            md2Var.l(kd2Var2);
            if (!kd2Var2.d) {
                kd2Var2.f = kd2Var2.f.b(j);
            } else if (kd2Var2.e) {
                j = r9.i(j);
                r9.j(j - this.d0);
            }
            D(j);
            r();
        } else {
            md2Var.b();
            D(j);
        }
        j(false);
        this.Y.e(2);
        return j;
    }

    public final void L(h73 h73Var) {
        o74 o74Var = this.Y;
        if (h73Var.f != this.a0) {
            o74Var.a(15, h73Var).b();
            return;
        }
        synchronized (h73Var) {
        }
        try {
            h73Var.a.c(h73Var.d, h73Var.e);
            h73Var.b(true);
            int i = this.o0.e;
            if (i == 3 || i == 2) {
                o74Var.e(2);
            }
        } catch (Throwable th) {
            h73Var.b(true);
            throw th;
        }
    }

    public final void M(h73 h73Var) {
        Looper looper = h73Var.f;
        if (looper.getThread().isAlive()) {
            ((i74) this.g0).a(looper, null).c(new dp0(this, h73Var, 15));
        } else {
            qi5.g("Trying to send message on a dead thread.");
            h73Var.b(false);
        }
    }

    public final void O(AtomicBoolean atomicBoolean, boolean z) {
        if (this.y0 != z) {
            this.y0 = z;
            if (!z) {
                for (ms msVar : this.R) {
                    if (!p(msVar) && this.S.remove(msVar)) {
                        msVar.z();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void P(i71 i71Var) throws Throwable {
        this.p0.f(1);
        int i = i71Var.c;
        ov3 ov3Var = i71Var.b;
        ArrayList arrayList = i71Var.a;
        if (i != -1) {
            this.C0 = new m71(new p73(arrayList, ov3Var), i71Var.c, i71Var.d);
        }
        oj2 oj2Var = this.j0;
        ArrayList arrayList2 = (ArrayList) oj2Var.c;
        oj2Var.i(0, arrayList2.size());
        k(oj2Var.a(arrayList2.size(), arrayList, ov3Var), false);
    }

    public final void Q(boolean z) throws q61 {
        this.r0 = z;
        C();
        if (this.s0) {
            md2 md2Var = this.i0;
            if (md2Var.j != md2Var.i) {
                I(true);
                j(false);
            }
        }
    }

    public final void R(int i, int i2, boolean z, boolean z2) {
        this.p0.f(z2 ? 1 : 0);
        this.o0 = this.o0.d(i2, i, z);
        i0(false, false);
        for (kd2 kd2Var = this.i0.i; kd2Var != null; kd2Var = kd2Var.l) {
            for (p71 p71Var : (p71[]) kd2Var.n.U) {
                if (p71Var != null) {
                    p71Var.g(z);
                }
            }
        }
        if (!Y()) {
            c0();
            g0();
            return;
        }
        int i3 = this.o0.e;
        o74 o74Var = this.Y;
        if (i3 != 3) {
            if (i3 == 2) {
                o74Var.e(2);
            }
        } else {
            mr0 mr0Var = this.e0;
            mr0Var.W = true;
            mr0Var.R.c();
            a0();
            o74Var.e(2);
        }
    }

    public final void S(gz2 gz2Var) {
        this.Y.d(16);
        mr0 mr0Var = this.e0;
        mr0Var.b(gz2Var);
        gz2 gz2VarJ = mr0Var.j();
        m(gz2VarJ, gz2VarJ.a, true, true);
    }

    public final void T(t61 t61Var) {
        this.J0 = t61Var;
        qb4 qb4Var = this.o0.a;
        md2 md2Var = this.i0;
        md2Var.getClass();
        t61Var.getClass();
        if (md2Var.o.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < md2Var.o.size(); i++) {
            ((kd2) md2Var.o.get(i)).g();
        }
        md2Var.o = arrayList;
    }

    public final void U(int i) throws q61 {
        this.w0 = i;
        qb4 qb4Var = this.o0.a;
        md2 md2Var = this.i0;
        md2Var.g = i;
        if (!md2Var.p(qb4Var)) {
            I(true);
        }
        j(false);
    }

    public final void V(boolean z) throws q61 {
        this.x0 = z;
        qb4 qb4Var = this.o0.a;
        md2 md2Var = this.i0;
        md2Var.h = z;
        if (!md2Var.p(qb4Var)) {
            I(true);
        }
        j(false);
    }

    public final void W(ov3 ov3Var) throws Throwable {
        this.p0.f(1);
        oj2 oj2Var = this.j0;
        int size = ((ArrayList) oj2Var.c).size();
        if (ov3Var.b.length != size) {
            ov3Var = new ov3(new Random(ov3Var.a.nextLong())).a(0, size);
        }
        oj2Var.k = ov3Var;
        k(oj2Var.c(), false);
    }

    public final void X(int i) {
        fz2 fz2Var = this.o0;
        if (fz2Var.e != i) {
            if (i != 2) {
                this.I0 = -9223372036854775807L;
            }
            this.o0 = fz2Var.g(i);
        }
    }

    public final boolean Y() {
        fz2 fz2Var = this.o0;
        return fz2Var.l && fz2Var.n == 0;
    }

    public final boolean Z(qb4 qb4Var, aj2 aj2Var) {
        if (!aj2Var.b() && !qb4Var.isEmpty()) {
            int i = qb4Var.getPeriodByUid(aj2Var.a, this.c0).c;
            pb4 pb4Var = this.b0;
            qb4Var.getWindow(i, pb4Var);
            if (pb4Var.a() && pb4Var.i && pb4Var.f != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }

    public final void a(i71 i71Var, int i) throws Throwable {
        this.p0.f(1);
        oj2 oj2Var = this.j0;
        if (i == -1) {
            i = ((ArrayList) oj2Var.c).size();
        }
        k(oj2Var.a(i, i71Var.a, i71Var.b), false);
    }

    public final void a0() {
        kd2 kd2Var = this.i0.i;
        if (kd2Var == null) {
            return;
        }
        kj4 kj4Var = kd2Var.n;
        int i = 0;
        while (true) {
            ms[] msVarArr = this.R;
            if (i >= msVarArr.length) {
                return;
            }
            if (kj4Var.F(i)) {
                ms msVar = msVarArr[i];
                int i2 = msVar.Y;
                if (i2 == 1) {
                    r26.g(i2 == 1);
                    msVar.Y = 2;
                    msVar.t();
                }
            }
            i++;
        }
    }

    public final void b(ms msVar) {
        if (p(msVar)) {
            mr0 mr0Var = this.e0;
            if (msVar == mr0Var.T) {
                mr0Var.U = null;
                mr0Var.T = null;
                mr0Var.V = true;
            }
            int i = msVar.Y;
            if (i == 2) {
                r26.g(i == 2);
                msVar.Y = 1;
                msVar.u();
            }
            r26.g(msVar.Y == 1);
            msVar.T.p();
            msVar.Y = 0;
            msVar.Z = null;
            msVar.a0 = null;
            msVar.e0 = false;
            msVar.o();
            this.B0--;
        }
    }

    public final void b0(boolean z, boolean z2) {
        B(z || !this.y0, false, true, false);
        this.p0.f(z2 ? 1 : 0);
        lr0 lr0Var = this.W;
        if (lr0Var.h.remove(this.m0) != null) {
            lr0Var.d();
        }
        X(1);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0292  */
    /* JADX WARN: Code duplicated, block: B:141:0x0296  */
    /* JADX WARN: Code duplicated, block: B:144:0x029a  */
    /* JADX WARN: Code duplicated, block: B:146:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:171:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:173:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:179:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:181:0x0302  */
    /* JADX WARN: Code duplicated, block: B:183:0x030a  */
    /* JADX WARN: Code duplicated, block: B:184:0x030f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0315 A[LOOP:1: B:186:0x0313->B:187:0x0315, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x0339 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x034b  */
    /* JADX WARN: Code duplicated, block: B:197:0x0351  */
    /* JADX WARN: Code duplicated, block: B:198:0x0355  */
    /* JADX WARN: Code duplicated, block: B:201:0x035c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0395  */
    /* JADX WARN: Code duplicated, block: B:222:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:224:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:229:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:232:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:236:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:238:0x0404  */
    /* JADX WARN: Code duplicated, block: B:321:0x0523  */
    /* JADX WARN: Code duplicated, block: B:404:0x0660  */
    /* JADX WARN: Code duplicated, block: B:407:0x0666  */
    /* JADX WARN: Code duplicated, block: B:409:0x066e  */
    /* JADX WARN: Code duplicated, block: B:415:0x0689  */
    /* JADX WARN: Code duplicated, block: B:420:0x069a  */
    /* JADX WARN: Code duplicated, block: B:422:0x069d  */
    /* JADX WARN: Code duplicated, block: B:423:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:425:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:426:0x06be  */
    /* JADX WARN: Code duplicated, block: B:430:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:433:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:436:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:440:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:443:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:445:0x074f  */
    /* JADX WARN: Code duplicated, block: B:448:0x0758  */
    /* JADX WARN: Code duplicated, block: B:461:0x0775  */
    /* JADX WARN: Code duplicated, block: B:466:0x035a A[EDGE_INSN: B:466:0x035a->B:200:0x035a BREAK  A[LOOP:0: B:166:0x02dc->B:199:0x0357], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x0357 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x0409 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x0683 A[EDGE_INSN: B:489:0x0683->B:413:0x0683 BREAK  A[LOOP:5: B:405:0x0661->B:412:0x0680], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x0680 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x02c3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0175  */
    /* JADX WARN: Code duplicated, block: B:73:0x0180 A[EDGE_INSN: B:73:0x0180->B:158:0x02c6 BREAK  A[LOOP:8: B:83:0x0194->B:100:0x01c7]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0183  */
    /* JADX WARN: Code duplicated, block: B:78:0x018b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [kj4] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object, jd2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, jd2] */
    /* JADX WARN: Type inference failed for: r3v61, types: [java.lang.Object, jd2] */
    /* JADX WARN: Type inference failed for: r3v68, types: [java.lang.Object, jd2] */
    /* JADX WARN: Type inference failed for: r4v104 */
    /* JADX WARN: Type inference failed for: r4v105 */
    /* JADX WARN: Type inference failed for: r4v95, types: [int] */
    /* JADX WARN: Type inference failed for: r6v62, types: [java.lang.Object, zr3] */
    /* JADX WARN: Type inference failed for: r7v62, types: [p71[]] */
    /* JADX WARN: Type inference failed for: r7v63, types: [p71] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [int] */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c() throws q61 {
        long j;
        boolean z;
        boolean z2;
        boolean z3;
        long j2;
        boolean z4;
        int i;
        boolean zQ;
        boolean z5;
        boolean z6;
        fz2 fz2Var;
        boolean z7;
        int i2;
        int i3;
        ms[] msVarArr;
        fz2 fz2Var2;
        no3 no3Var;
        ld2 ld2VarD;
        long j3;
        kd2 kd2Var;
        ms[] msVarArr2;
        kd2 kd2Var2;
        boolean z8;
        int i4;
        no3 no3Var2;
        kd2 kd2Var3;
        md2 md2Var;
        boolean z9;
        kd2 kd2Var4;
        kd2 kd2Var5;
        kd2 kd2VarA;
        boolean z10;
        ms[] msVarArr3;
        kj4 kj4Var;
        int i5;
        aj2 aj2Var;
        aj2 aj2Var2;
        ?? r0;
        no3[] no3VarArr;
        boolean z11;
        ?? r4;
        ms[] msVarArr4;
        ms msVar;
        boolean z12;
        ?? r7;
        int length;
        mc1[] mc1VarArr;
        ?? r10;
        boolean z13;
        ((i74) this.g0).getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.Y.d(2);
        long j4 = -9223372036854775807L;
        if (this.o0.a.isEmpty() || !this.j0.a) {
            j = -9223372036854775807L;
            z = true;
        } else {
            md2 md2Var2 = this.i0;
            long j5 = this.D0;
            kd2 kd2Var6 = md2Var2.k;
            if (kd2Var6 != null) {
                r26.g(kd2Var6.l == null);
                if (kd2Var6.d) {
                    kd2Var6.a.t(j5 - kd2Var6.o);
                }
            }
            md2 md2Var3 = this.i0;
            kd2 kd2Var7 = md2Var3.k;
            if (kd2Var7 == null || (!kd2Var7.f.i && kd2Var7.f() && md2Var3.k.f.e != -9223372036854775807L && md2Var3.l < 100)) {
                md2 md2Var4 = this.i0;
                long j6 = this.D0;
                fz2 fz2Var3 = this.o0;
                kd2 kd2Var8 = md2Var4.k;
                if (kd2Var8 == null) {
                    z = true;
                    ld2VarD = md2Var4.e(fz2Var3.a, fz2Var3.b, fz2Var3.c, fz2Var3.s);
                } else {
                    z = true;
                    ld2VarD = md2Var4.d(fz2Var3.a, kd2Var8, j6);
                }
                if (ld2VarD != null) {
                    md2 md2Var5 = this.i0;
                    kd2 kd2Var9 = md2Var5.k;
                    long j7 = kd2Var9 == null ? 1000000000000L : (kd2Var9.o + kd2Var9.f.e) - ld2VarD.b;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= md2Var5.o.size()) {
                            j3 = j4;
                            kd2Var = null;
                            break;
                        }
                        ld2 ld2Var = ((kd2) md2Var5.o.get(i6)).f;
                        long j8 = ld2Var.e;
                        j3 = j4;
                        long j9 = ld2VarD.e;
                        if ((j8 == j3 || j8 == j9) && ld2Var.b == ld2VarD.b && ld2Var.a.equals(ld2VarD.a)) {
                            kd2Var = (kd2) md2Var5.o.remove(i6);
                            break;
                        } else {
                            i6++;
                            j4 = j3;
                        }
                    }
                    if (kd2Var == null) {
                        n71 n71Var = (n71) md2Var5.e.S;
                        kd2Var = new kd2(n71Var.T, j7, n71Var.U, n71Var.W.a, n71Var.j0, ld2VarD, n71Var.V);
                    } else {
                        kd2Var.f = ld2VarD;
                        kd2Var.o = j7;
                    }
                    kd2 kd2Var10 = md2Var5.k;
                    if (kd2Var10 == null) {
                        md2Var5.i = kd2Var;
                        md2Var5.j = kd2Var;
                    } else if (kd2Var != kd2Var10.l) {
                        kd2Var10.b();
                        kd2Var10.l = kd2Var;
                        kd2Var10.c();
                    }
                    md2Var5.m = null;
                    md2Var5.k = kd2Var;
                    md2Var5.l++;
                    md2Var5.k();
                    kd2Var.a.n(this, ld2VarD.b);
                    if (this.i0.i == kd2Var) {
                        D(ld2VarD.b);
                    }
                    j(false);
                }
                if (this.v0) {
                    this.v0 = o();
                    d0();
                } else {
                    r();
                }
                msVarArr2 = this.R;
                md2 md2Var6 = this.i0;
                kd2Var2 = md2Var6.j;
                if (kd2Var2 != null) {
                    z8 = false;
                    break;
                }
                if (kd2Var2.l == null && !this.s0) {
                    if (!kd2Var2.d) {
                        z8 = false;
                        break;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= msVarArr2.length) {
                            kd2 kd2Var11 = kd2Var2.l;
                            if (kd2Var11.d || this.D0 >= kd2Var11.e()) {
                                kj4 kj4Var2 = kd2Var2.n;
                                kd2 kd2Var12 = md2Var6.j;
                                r26.h(kd2Var12);
                                md2Var6.j = kd2Var12.l;
                                md2Var6.k();
                                kd2 kd2Var13 = md2Var6.j;
                                r26.h(kd2Var13);
                                kj4 kj4Var3 = kd2Var13.n;
                                qb4 qb4Var = this.o0.a;
                                z8 = false;
                                h0(qb4Var, kd2Var13.f.a, qb4Var, kd2Var2.f.a, -9223372036854775807L, false);
                                if (kd2Var13.d && kd2Var13.a.m() != j3) {
                                    long jE = kd2Var13.e();
                                    for (ms msVar2 : msVarArr2) {
                                        if (msVar2.Z != null) {
                                            N(msVar2, jE);
                                        }
                                    }
                                    if (!kd2Var13.f()) {
                                        md2Var6.l(kd2Var13);
                                        j(false);
                                        r();
                                        break;
                                    }
                                    break;
                                }
                                for (int i8 = 0; i8 < msVarArr2.length; i8++) {
                                    boolean zF = kj4Var2.F(i8);
                                    boolean zF2 = kj4Var3.F(i8);
                                    if (zF && !msVarArr2[i8].e0) {
                                        boolean z14 = this.T[i8].S == -2 ? z : false;
                                        uj3 uj3Var = ((uj3[]) kj4Var2.T)[i8];
                                        uj3 uj3Var2 = ((uj3[]) kj4Var3.T)[i8];
                                        if (!zF2 || !uj3Var2.equals(uj3Var) || z14) {
                                            N(msVarArr2[i8], kd2Var13.e());
                                        }
                                    }
                                }
                                break;
                            }
                        } else {
                            ms msVar3 = msVarArr2[i7];
                            no3 no3Var3 = kd2Var2.c[i7];
                            if (msVar3.Z == no3Var3) {
                                if (no3Var3 != null && !msVar3.h()) {
                                    kd2 kd2Var14 = kd2Var2.l;
                                    if (!kd2Var2.f.f || !kd2Var14.d || (!(msVar3 instanceof ia4) && !(msVar3 instanceof fl2) && msVar3.d0 < kd2Var14.e())) {
                                    }
                                }
                                i7++;
                            }
                        }
                        z8 = false;
                        break;
                    }
                }
                z8 = false;
                if (kd2Var2.f.i || this.s0) {
                    for (i4 = 0; i4 < msVarArr2.length; i4++) {
                        ms msVar4 = msVarArr2[i4];
                        no3Var2 = kd2Var2.c[i4];
                        if (no3Var2 == null && msVar4.Z == no3Var2 && msVar4.h()) {
                            long j10 = kd2Var2.f.e;
                            N(msVar4, (j10 == j3 || j10 == Long.MIN_VALUE) ? j3 : kd2Var2.o + j10);
                        }
                    }
                }
                md2 md2Var7 = this.i0;
                kd2Var3 = md2Var7.j;
                if (kd2Var3 != null && md2Var7.i != kd2Var3 && !kd2Var3.g) {
                    r0 = kd2Var3.n;
                    no3VarArr = kd2Var3.c;
                    boolean z15 = z8;
                    z11 = z15;
                    r4 = z15;
                    while (true) {
                        msVarArr4 = this.R;
                        if (r4 < msVarArr4.length) {
                            break;
                        }
                        msVar = msVarArr4[r4];
                        if (p(msVar)) {
                            if (msVar.Z != no3VarArr[r4]) {
                                z12 = z;
                            } else {
                                z12 = z8;
                            }
                            if (r0.F(r4) || z12) {
                                if (!msVar.e0) {
                                    r7 = ((p71[]) r0.U)[r4];
                                    if (r7 != 0) {
                                        length = r7.length();
                                    } else {
                                        length = z8;
                                    }
                                    mc1VarArr = new mc1[length];
                                    for (r10 = z8; r10 < length; r10++) {
                                        mc1VarArr[r10] = r7.h(r10);
                                    }
                                    msVar.y(mc1VarArr, no3VarArr[r4], kd2Var3.e(), kd2Var3.o, kd2Var3.f.a);
                                    z13 = this.A0;
                                    if (!z13 && z13) {
                                        this.A0 = z8;
                                        if (this.o0.p) {
                                            this.Y.e(2);
                                        }
                                    }
                                } else if (msVar.i()) {
                                    b(msVar);
                                } else {
                                    z11 = z;
                                }
                            }
                        }
                        r4++;
                        z11 = z11;
                    }
                    if (!z11) {
                        d(new boolean[msVarArr4.length], this.i0.j.e());
                    }
                }
                md2Var = this.i0;
                z9 = z8;
                while (Y() && !this.s0 && (kd2Var4 = md2Var.i) != null && (kd2Var5 = kd2Var4.l) != null && this.D0 >= kd2Var5.e() && kd2Var5.g) {
                    if (z9) {
                        t();
                    }
                    kd2VarA = md2Var.a();
                    kd2VarA.getClass();
                    if (this.o0.b.a.equals(kd2VarA.f.a.a)) {
                        aj2Var = this.o0.b;
                        if (aj2Var.b == -1) {
                            aj2Var2 = kd2VarA.f.a;
                            if (aj2Var2.b == -1 || aj2Var.e == aj2Var2.e) {
                                z10 = z8;
                            } else {
                                z10 = z;
                            }
                        } else {
                            z10 = z8;
                        }
                    } else {
                        z10 = z8;
                    }
                    ld2 ld2Var2 = kd2VarA.f;
                    aj2 aj2Var3 = ld2Var2.a;
                    boolean z16 = z10;
                    long j11 = ld2Var2.b;
                    long j12 = j3;
                    this.o0 = n(aj2Var3, j11, ld2Var2.c, j11, !z16, 0);
                    C();
                    g0();
                    if (this.o0.e == 3) {
                        a0();
                    }
                    msVarArr3 = this.R;
                    kj4Var = md2Var.i.n;
                    for (i5 = 0; i5 < msVarArr3.length; i5++) {
                        if (kj4Var.F(i5)) {
                            msVarArr3[i5].e();
                        }
                    }
                    j3 = j12;
                    z9 = z;
                    z8 = false;
                }
                j = j3;
                this.J0.getClass();
            } else {
                z = true;
            }
            j3 = -9223372036854775807L;
            if (this.v0) {
                this.v0 = o();
                d0();
            } else {
                r();
            }
            msVarArr2 = this.R;
            md2 md2Var8 = this.i0;
            kd2Var2 = md2Var8.j;
            if (kd2Var2 != null) {
                z8 = false;
                break;
            }
            if (kd2Var2.l == null) {
                z8 = false;
                if (kd2Var2.f.i) {
                    while (i4 < msVarArr2.length) {
                        ms msVar5 = msVarArr2[i4];
                        no3Var2 = kd2Var2.c[i4];
                        if (no3Var2 == null) {
                        }
                    }
                } else {
                    while (i4 < msVarArr2.length) {
                        ms msVar6 = msVarArr2[i4];
                        no3Var2 = kd2Var2.c[i4];
                        if (no3Var2 == null) {
                        }
                    }
                }
            } else {
                z8 = false;
                if (kd2Var2.f.i) {
                    while (i4 < msVarArr2.length) {
                        ms msVar7 = msVarArr2[i4];
                        no3Var2 = kd2Var2.c[i4];
                        if (no3Var2 == null) {
                        }
                    }
                } else {
                    while (i4 < msVarArr2.length) {
                        ms msVar8 = msVarArr2[i4];
                        no3Var2 = kd2Var2.c[i4];
                        if (no3Var2 == null) {
                        }
                    }
                }
            }
            md2 md2Var9 = this.i0;
            kd2Var3 = md2Var9.j;
            if (kd2Var3 != null) {
                r0 = kd2Var3.n;
                no3VarArr = kd2Var3.c;
                boolean z17 = z8;
                z11 = z17;
                r4 = z17;
                while (true) {
                    msVarArr4 = this.R;
                    if (r4 < msVarArr4.length) {
                        break;
                        break;
                    }
                    msVar = msVarArr4[r4];
                    if (p(msVar)) {
                        if (msVar.Z != no3VarArr[r4]) {
                            z12 = z;
                        } else {
                            z12 = z8;
                        }
                        if (r0.F(r4)) {
                            if (!msVar.e0) {
                                r7 = ((p71[]) r0.U)[r4];
                                if (r7 != 0) {
                                    length = r7.length();
                                } else {
                                    length = z8;
                                }
                                mc1VarArr = new mc1[length];
                                while (r10 < length) {
                                    mc1VarArr[r10] = r7.h(r10);
                                }
                                msVar.y(mc1VarArr, no3VarArr[r4], kd2Var3.e(), kd2Var3.o, kd2Var3.f.a);
                                z13 = this.A0;
                                if (!z13) {
                                }
                            } else if (msVar.i()) {
                                b(msVar);
                            } else {
                                z11 = z;
                            }
                        } else if (!msVar.e0) {
                            r7 = ((p71[]) r0.U)[r4];
                            if (r7 != 0) {
                                length = r7.length();
                            } else {
                                length = z8;
                            }
                            mc1VarArr = new mc1[length];
                            while (r10 < length) {
                                mc1VarArr[r10] = r7.h(r10);
                            }
                            msVar.y(mc1VarArr, no3VarArr[r4], kd2Var3.e(), kd2Var3.o, kd2Var3.f.a);
                            z13 = this.A0;
                            if (!z13) {
                            }
                        } else if (msVar.i()) {
                            b(msVar);
                        } else {
                            z11 = z;
                        }
                    }
                    r4++;
                    z11 = z11;
                }
                if (!z11) {
                    d(new boolean[msVarArr4.length], this.i0.j.e());
                }
            }
            md2Var = this.i0;
            z9 = z8;
            while (Y()) {
                if (z9) {
                    t();
                }
                kd2VarA = md2Var.a();
                kd2VarA.getClass();
                if (this.o0.b.a.equals(kd2VarA.f.a.a)) {
                    aj2Var = this.o0.b;
                    if (aj2Var.b == -1) {
                        aj2Var2 = kd2VarA.f.a;
                        if (aj2Var2.b == -1) {
                            z10 = z8;
                        } else {
                            z10 = z8;
                        }
                    } else {
                        z10 = z8;
                    }
                } else {
                    z10 = z8;
                }
                ld2 ld2Var3 = kd2VarA.f;
                aj2 aj2Var4 = ld2Var3.a;
                boolean z18 = z10;
                long j13 = ld2Var3.b;
                long j14 = j3;
                this.o0 = n(aj2Var4, j13, ld2Var3.c, j13, !z18, 0);
                C();
                g0();
                if (this.o0.e == 3) {
                    a0();
                }
                msVarArr3 = this.R;
                kj4Var = md2Var.i.n;
                while (i5 < msVarArr3.length) {
                    if (kj4Var.F(i5)) {
                        msVarArr3[i5].e();
                    }
                }
                j3 = j14;
                z9 = z;
                z8 = false;
            }
            j = j3;
            this.J0.getClass();
        }
        int i9 = this.o0.e;
        if (i9 == z || i9 == 4) {
            return;
        }
        kd2 kd2Var15 = this.i0.i;
        if (kd2Var15 == null) {
            H(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        g0();
        if (kd2Var15.d) {
            ((i74) this.g0).getClass();
            this.E0 = lw4.Q(SystemClock.elapsedRealtime());
            kd2Var15.a.j(this.o0.s - this.d0);
            int i10 = 0;
            boolean z19 = true;
            z3 = true;
            while (true) {
                ms[] msVarArr5 = this.R;
                if (i10 >= msVarArr5.length) {
                    break;
                }
                ms msVar9 = msVarArr5[i10];
                if (p(msVar9)) {
                    msVar9.x(this.D0, this.E0);
                    z19 = z19 && msVar9.i();
                    boolean z20 = kd2Var15.c[i10] != msVar9.Z;
                    boolean z21 = z20 || (!z20 && msVar9.h()) || msVar9.n() || msVar9.i();
                    z3 = z3 && z21;
                    if (!z21) {
                        no3 no3Var4 = msVar9.Z;
                        no3Var4.getClass();
                        no3Var4.a();
                    }
                }
                i10++;
            }
            z2 = z19;
        } else {
            kd2Var15.a.g();
            z2 = true;
            z3 = true;
        }
        long j15 = kd2Var15.f.e;
        boolean z22 = z2 && kd2Var15.d && (j15 == j || j15 <= this.o0.s);
        if (z22 && this.s0) {
            this.s0 = false;
            R(this.o0.n, 5, false, false);
        }
        if (!z22 || !kd2Var15.f.i) {
            fz2 fz2Var4 = this.o0;
            if (fz2Var4.e == 2) {
                md2 md2Var10 = this.i0;
                if (this.B0 == 0) {
                    zQ = q();
                    jUptimeMillis = jUptimeMillis;
                    j2 = j;
                } else {
                    if (z3) {
                        if (fz2Var4.g) {
                            long j16 = Z(fz2Var4.a, md2Var10.i.f.a) ? this.k0.h : j;
                            kd2 kd2Var16 = md2Var10.k;
                            boolean z23 = kd2Var16.f() && kd2Var16.f.i;
                            boolean z24 = kd2Var16.f.a.b() && !kd2Var16.d;
                            if (z23 || z24) {
                                jUptimeMillis = jUptimeMillis;
                                j2 = j;
                            } else {
                                lr0 lr0Var = this.W;
                                fz2 fz2Var5 = this.o0;
                                qb4 qb4Var2 = fz2Var5.a;
                                long j17 = fz2Var5.q;
                                kd2 kd2Var17 = this.i0.k;
                                j2 = j;
                                long jMax = kd2Var17 == null ? 0L : Math.max(0L, j17 - (this.D0 - kd2Var17.o));
                                float f = this.e0.j().a;
                                boolean z25 = this.o0.l;
                                boolean z26 = this.t0;
                                lr0Var.getClass();
                                long jB = lw4.B(jMax, f);
                                long jMin = z26 ? lr0Var.e : lr0Var.d;
                                if (j16 != j2) {
                                    jMin = Math.min(j16 / 2, jMin);
                                }
                                if (jMin > 0 && jB < jMin) {
                                    po0 po0Var = lr0Var.a;
                                    synchronized (po0Var) {
                                        i = po0Var.d * po0Var.b;
                                    }
                                    if (i >= lr0Var.b()) {
                                    }
                                }
                            }
                        } else {
                            jUptimeMillis = jUptimeMillis;
                            j2 = j;
                        }
                        zQ = true;
                    } else {
                        jUptimeMillis = jUptimeMillis;
                        j2 = j;
                    }
                    zQ = false;
                }
                if (zQ) {
                    X(3);
                    this.H0 = null;
                    if (Y()) {
                        i0(false, false);
                        mr0 mr0Var = this.e0;
                        z4 = true;
                        mr0Var.W = true;
                        mr0Var.R.c();
                        a0();
                    }
                }
                if (this.o0.e == 2) {
                    i3 = 0;
                    while (true) {
                        msVarArr = this.R;
                        if (i3 >= msVarArr.length) {
                            break;
                        }
                        if (!p(msVarArr[i3]) && (no3Var = this.R[i3].Z) == kd2Var15.c[i3]) {
                            no3Var.getClass();
                            no3Var.a();
                        }
                        i3++;
                    }
                    fz2Var2 = this.o0;
                    if (fz2Var2.g && fz2Var2.r < 500000 && o()) {
                        z5 = z4;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (!z5) {
                    this.I0 = -9223372036854775807L;
                } else if (this.I0 == -9223372036854775807L) {
                    ((i74) this.g0).getClass();
                    this.I0 = SystemClock.elapsedRealtime();
                } else {
                    ((i74) this.g0).getClass();
                    if (SystemClock.elapsedRealtime() - this.I0 >= 4000) {
                        throw new IllegalStateException("Playback stuck buffering and not loading");
                    }
                }
                if (Y() || this.o0.e != 3) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
                if (this.A0 || !this.z0 || !z6) {
                    z4 = false;
                }
                fz2Var = this.o0;
                if (fz2Var.p != z4) {
                    z7 = z4;
                    this.o0 = new fz2(fz2Var.a, fz2Var.b, fz2Var.c, fz2Var.d, fz2Var.e, fz2Var.f, fz2Var.g, fz2Var.h, fz2Var.i, fz2Var.j, fz2Var.k, fz2Var.l, fz2Var.m, fz2Var.n, fz2Var.o, fz2Var.q, fz2Var.r, fz2Var.s, fz2Var.t, z7);
                } else {
                    z7 = z4;
                }
                this.z0 = false;
                if (!z7 && (i2 = this.o0.e) != 4 && (z6 || i2 == 2 || (i2 == 3 && this.B0 != 0))) {
                    H(jUptimeMillis);
                }
                Trace.endSection();
            }
            jUptimeMillis = jUptimeMillis;
            j2 = j;
            z4 = true;
            if (this.o0.e == 3 && (this.B0 != 0 ? !z3 : !q())) {
                i0(Y(), false);
                X(2);
                if (this.t0) {
                    for (kd2 kd2Var18 = this.i0.i; kd2Var18 != null; kd2Var18 = kd2Var18.l) {
                        for (p71 p71Var : (p71[]) kd2Var18.n.U) {
                            if (p71Var != null) {
                                p71Var.t();
                            }
                        }
                    }
                    jr0 jr0Var = this.k0;
                    long j18 = jr0Var.h;
                    if (j18 != j2) {
                        long j19 = j18 + jr0Var.b;
                        jr0Var.h = j19;
                        long j20 = jr0Var.g;
                        if (j20 != j2 && j19 > j20) {
                            jr0Var.h = j20;
                        }
                        jr0Var.l = j2;
                    }
                }
                c0();
            }
            if (this.o0.e == 2) {
                i3 = 0;
                while (true) {
                    msVarArr = this.R;
                    if (i3 >= msVarArr.length) {
                        break;
                        break;
                    } else {
                        if (!p(msVarArr[i3])) {
                        }
                        i3++;
                    }
                }
                fz2Var2 = this.o0;
                if (fz2Var2.g) {
                    z5 = false;
                } else {
                    z5 = false;
                }
            } else {
                z5 = false;
            }
            if (!z5) {
                this.I0 = -9223372036854775807L;
            } else if (this.I0 == -9223372036854775807L) {
                ((i74) this.g0).getClass();
                this.I0 = SystemClock.elapsedRealtime();
            } else {
                ((i74) this.g0).getClass();
                if (SystemClock.elapsedRealtime() - this.I0 >= 4000) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            }
            if (Y()) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (this.A0) {
                z4 = false;
            } else {
                z4 = false;
            }
            fz2Var = this.o0;
            if (fz2Var.p != z4) {
                z7 = z4;
                this.o0 = new fz2(fz2Var.a, fz2Var.b, fz2Var.c, fz2Var.d, fz2Var.e, fz2Var.f, fz2Var.g, fz2Var.h, fz2Var.i, fz2Var.j, fz2Var.k, fz2Var.l, fz2Var.m, fz2Var.n, fz2Var.o, fz2Var.q, fz2Var.r, fz2Var.s, fz2Var.t, z7);
            } else {
                z7 = z4;
            }
            this.z0 = false;
            if (!z7) {
                H(jUptimeMillis);
            }
            Trace.endSection();
        }
        X(4);
        c0();
        jUptimeMillis = jUptimeMillis;
        z4 = true;
        if (this.o0.e == 2) {
            i3 = 0;
            while (true) {
                msVarArr = this.R;
                if (i3 >= msVarArr.length) {
                    break;
                    break;
                } else {
                    if (!p(msVarArr[i3])) {
                    }
                    i3++;
                }
            }
            fz2Var2 = this.o0;
            if (fz2Var2.g) {
                z5 = false;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        if (!z5) {
            this.I0 = -9223372036854775807L;
        } else if (this.I0 == -9223372036854775807L) {
            ((i74) this.g0).getClass();
            this.I0 = SystemClock.elapsedRealtime();
        } else {
            ((i74) this.g0).getClass();
            if (SystemClock.elapsedRealtime() - this.I0 >= 4000) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        }
        if (Y()) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (this.A0) {
            z4 = false;
        } else {
            z4 = false;
        }
        fz2Var = this.o0;
        if (fz2Var.p != z4) {
            z7 = z4;
            this.o0 = new fz2(fz2Var.a, fz2Var.b, fz2Var.c, fz2Var.d, fz2Var.e, fz2Var.f, fz2Var.g, fz2Var.h, fz2Var.i, fz2Var.j, fz2Var.k, fz2Var.l, fz2Var.m, fz2Var.n, fz2Var.o, fz2Var.q, fz2Var.r, fz2Var.s, fz2Var.t, z7);
        } else {
            z7 = z4;
        }
        this.z0 = false;
        if (!z7) {
            H(jUptimeMillis);
        }
        Trace.endSection();
    }

    public final void c0() {
        int i;
        mr0 mr0Var = this.e0;
        mr0Var.W = false;
        wf2 wf2Var = mr0Var.R;
        if (wf2Var.R) {
            wf2Var.a(wf2Var.k());
            wf2Var.R = false;
        }
        for (ms msVar : this.R) {
            if (p(msVar) && (i = msVar.Y) == 2) {
                r26.g(i == 2);
                msVar.Y = 1;
                msVar.u();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    public final void d(boolean[] zArr, long j) throws q61 {
        ms[] msVarArr;
        Set set;
        md2 md2Var;
        oa2 oa2Var;
        md2 md2Var2 = this.i0;
        kd2 kd2Var = md2Var2.j;
        kj4 kj4Var = kd2Var.n;
        int i = 0;
        while (true) {
            msVarArr = this.R;
            int length = msVarArr.length;
            set = this.S;
            if (i >= length) {
                break;
            }
            if (!kj4Var.F(i) && set.remove(msVarArr[i])) {
                msVarArr[i].z();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < msVarArr.length) {
            if (kj4Var.F(i2)) {
                boolean z = zArr[i2];
                ms msVar = msVarArr[i2];
                if (p(msVar)) {
                    md2Var = md2Var2;
                } else {
                    kd2 kd2Var2 = md2Var2.j;
                    boolean z2 = kd2Var2 == md2Var2.i;
                    kj4 kj4Var2 = kd2Var2.n;
                    uj3 uj3Var = ((uj3[]) kj4Var2.T)[i2];
                    p71 p71Var = ((p71[]) kj4Var2.U)[i2];
                    int length2 = p71Var != null ? p71Var.length() : 0;
                    mc1[] mc1VarArr = new mc1[length2];
                    for (int i3 = 0; i3 < length2; i3++) {
                        mc1VarArr[i3] = p71Var.h(i3);
                    }
                    boolean z3 = Y() && this.o0.e == 3;
                    boolean z4 = !z && z3;
                    this.B0++;
                    set.add(msVar);
                    no3 no3Var = kd2Var2.c[i2];
                    md2Var = md2Var2;
                    long j2 = kd2Var2.o;
                    aj2 aj2Var = kd2Var2.f.a;
                    r26.g(msVar.Y == 0);
                    msVar.U = uj3Var;
                    msVar.Y = 1;
                    msVar.p(z4, z2);
                    boolean z5 = z2;
                    msVar.y(mc1VarArr, no3Var, j, j2, aj2Var);
                    msVar.e0 = false;
                    msVar.c0 = j;
                    msVar.d0 = j;
                    msVar.q(j, z4);
                    msVar.c(11, new h71(this));
                    mr0 mr0Var = this.e0;
                    mr0Var.getClass();
                    oa2 oa2VarF = msVar.f();
                    if (oa2VarF != null && oa2VarF != (oa2Var = mr0Var.U)) {
                        if (oa2Var != null) {
                            throw new q61(2, 1000, new IllegalStateException("Multiple renderer media clocks enabled."));
                        }
                        mr0Var.U = oa2VarF;
                        mr0Var.T = msVar;
                        oa2VarF.b((gz2) mr0Var.R.V);
                    }
                    if (z3 && z5) {
                        r26.g(msVar.Y == 1);
                        msVar.Y = 2;
                        msVar.t();
                    }
                }
            } else {
                md2Var = md2Var2;
            }
            i2++;
            md2Var2 = md2Var;
        }
        kd2Var.g = true;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, zr3] */
    public final void d0() {
        kd2 kd2Var = this.i0.k;
        boolean z = this.v0 || (kd2Var != null && kd2Var.a.h());
        fz2 fz2Var = this.o0;
        if (z != fz2Var.g) {
            this.o0 = new fz2(fz2Var.a, fz2Var.b, fz2Var.c, fz2Var.d, fz2Var.e, fz2Var.f, z, fz2Var.h, fz2Var.i, fz2Var.j, fz2Var.k, fz2Var.l, fz2Var.m, fz2Var.n, fz2Var.o, fz2Var.q, fz2Var.r, fz2Var.s, fz2Var.t, fz2Var.p);
        }
    }

    public final long e(qb4 qb4Var, Object obj, long j) {
        nb4 nb4Var = this.c0;
        int i = qb4Var.getPeriodByUid(obj, nb4Var).c;
        pb4 pb4Var = this.b0;
        qb4Var.getWindow(i, pb4Var);
        if (pb4Var.f != -9223372036854775807L && pb4Var.a() && pb4Var.i) {
            return lw4.Q(lw4.x(pb4Var.g) - pb4Var.f) - (j + nb4Var.e);
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void e0(kj4 kj4Var) {
        qb4 qb4Var = this.o0.a;
        p71[] p71VarArr = (p71[]) kj4Var.U;
        lr0 lr0Var = this.W;
        kr0 kr0Var = (kr0) lr0Var.h.get(this.m0);
        kr0Var.getClass();
        int iMax = lr0Var.f;
        if (iMax == -1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                ms[] msVarArr = this.R;
                int i3 = 13107200;
                if (i < msVarArr.length) {
                    if (p71VarArr[i] != null) {
                        switch (msVarArr[i].S) {
                            case 0:
                                i3 = 144310272;
                                i2 += i3;
                                break;
                            case 1:
                                i2 += i3;
                                break;
                            case 2:
                                i3 = 131072000;
                                i2 += i3;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i3 = 131072;
                                i2 += i3;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i++;
                } else {
                    iMax = Math.max(13107200, i2);
                }
            }
        }
        kr0Var.b = iMax;
        lr0Var.d();
    }

    @Override // defpackage.id2
    public final void f(jd2 jd2Var) {
        this.Y.a(8, jd2Var).b();
    }

    public final void f0(List list, int i, int i2) throws Throwable {
        this.p0.f(1);
        oj2 oj2Var = this.j0;
        oj2Var.getClass();
        ArrayList arrayList = (ArrayList) oj2Var.c;
        r26.c(i >= 0 && i <= i2 && i2 <= arrayList.size());
        r26.c(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((nj2) arrayList.get(i3)).a.updateMediaItem((tc2) list.get(i3 - i));
        }
        k(oj2Var.c(), false);
    }

    public final Pair g(qb4 qb4Var) {
        if (qb4Var.isEmpty()) {
            return Pair.create(fz2.u, 0L);
        }
        Pair<Object, Long> periodPositionUs = qb4Var.getPeriodPositionUs(this.b0, this.c0, qb4Var.getFirstWindowIndex(this.x0), -9223372036854775807L);
        aj2 aj2VarN = this.i0.n(qb4Var, periodPositionUs.first, 0L);
        long jLongValue = ((Long) periodPositionUs.second).longValue();
        if (aj2VarN.b()) {
            Object obj = aj2VarN.a;
            nb4 nb4Var = this.c0;
            qb4Var.getPeriodByUid(obj, nb4Var);
            jLongValue = aj2VarN.c == nb4Var.d(aj2VarN.b) ? nb4Var.g.c : 0L;
        }
        return Pair.create(aj2VarN, Long.valueOf(jLongValue));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object, jd2] */
    public final void g0() {
        gz2 gz2VarJ;
        int i;
        long jMax;
        kd2 kd2Var = this.i0.i;
        if (kd2Var == null) {
            return;
        }
        long jM = kd2Var.d ? kd2Var.a.m() : -9223372036854775807L;
        if (jM != -9223372036854775807L) {
            if (!kd2Var.f()) {
                this.i0.l(kd2Var);
                j(false);
                r();
            }
            D(jM);
            if (jM != this.o0.s) {
                fz2 fz2Var = this.o0;
                this.o0 = n(fz2Var.b, jM, fz2Var.c, jM, true, 5);
            }
        } else {
            mr0 mr0Var = this.e0;
            boolean z = kd2Var != this.i0.j;
            wf2 wf2Var = mr0Var.R;
            ms msVar = mr0Var.T;
            if (msVar == null || msVar.i() || ((z && mr0Var.T.Y != 2) || (!mr0Var.T.n() && (z || mr0Var.T.h())))) {
                mr0Var.V = true;
                if (mr0Var.W) {
                    wf2Var.c();
                }
            } else {
                oa2 oa2Var = mr0Var.U;
                oa2Var.getClass();
                long jK = oa2Var.k();
                if (!mr0Var.V) {
                    wf2Var.a(jK);
                    gz2VarJ = oa2Var.j();
                    if (!gz2VarJ.equals((gz2) wf2Var.V)) {
                        wf2Var.b(gz2VarJ);
                        mr0Var.S.Y.a(16, gz2VarJ).b();
                    }
                } else if (jK >= wf2Var.k()) {
                    mr0Var.V = false;
                    if (mr0Var.W) {
                        wf2Var.c();
                    }
                    wf2Var.a(jK);
                    gz2VarJ = oa2Var.j();
                    if (!gz2VarJ.equals((gz2) wf2Var.V)) {
                        wf2Var.b(gz2VarJ);
                        mr0Var.S.Y.a(16, gz2VarJ).b();
                    }
                } else if (wf2Var.R) {
                    wf2Var.a(wf2Var.k());
                    wf2Var.R = false;
                }
            }
            long jK2 = mr0Var.k();
            this.D0 = jK2;
            long j = jK2 - kd2Var.o;
            long j2 = this.o0.s;
            if (!this.f0.isEmpty() && !this.o0.b.b()) {
                if (this.G0) {
                    this.G0 = false;
                }
                fz2 fz2Var2 = this.o0;
                fz2Var2.a.getIndexOfPeriod(fz2Var2.b.a);
                int iMin = Math.min(this.F0, this.f0.size());
                if (iMin > 0 && this.f0.get(iMin - 1) != null) {
                    throw new ClassCastException();
                }
                if (iMin < this.f0.size() && this.f0.get(iMin) != null) {
                    throw new ClassCastException();
                }
                this.F0 = iMin;
            }
            if (this.e0.l()) {
                boolean z2 = !this.p0.e;
                fz2 fz2Var3 = this.o0;
                this.o0 = n(fz2Var3.b, j, fz2Var3.c, j, z2, 6);
            } else {
                fz2 fz2Var4 = this.o0;
                fz2Var4.s = j;
                fz2Var4.t = SystemClock.elapsedRealtime();
            }
        }
        this.o0.q = this.i0.k.d();
        fz2 fz2Var5 = this.o0;
        long j3 = fz2Var5.q;
        kd2 kd2Var2 = this.i0.k;
        fz2Var5.r = kd2Var2 == null ? 0L : Math.max(0L, j3 - (this.D0 - kd2Var2.o));
        fz2 fz2Var6 = this.o0;
        if (fz2Var6.l && fz2Var6.e == 3 && Z(fz2Var6.a, fz2Var6.b)) {
            fz2 fz2Var7 = this.o0;
            float f = 1.0f;
            if (fz2Var7.o.a == 1.0f) {
                jr0 jr0Var = this.k0;
                long jE = e(fz2Var7.a, fz2Var7.b.a, fz2Var7.s);
                long j4 = this.o0.q;
                kd2 kd2Var3 = this.i0.k;
                if (kd2Var3 == null) {
                    jMax = 0;
                    i = 1;
                } else {
                    i = 1;
                    jMax = Math.max(0L, j4 - (this.D0 - kd2Var3.o));
                }
                if (jr0Var.c != r10) {
                    long j5 = jE - jMax;
                    long j6 = jr0Var.m;
                    if (j6 == r10) {
                        jr0Var.m = j5;
                        jr0Var.n = 0L;
                    } else {
                        long jMax2 = Math.max(j5, (long) ((j5 * 9.999871E-4f) + (j6 * 0.999f)));
                        jr0Var.m = jMax2;
                        jr0Var.n = (long) ((9.999871E-4f * Math.abs(j5 - jMax2)) + (0.999f * jr0Var.n));
                    }
                    if (jr0Var.l == r10 || SystemClock.elapsedRealtime() - jr0Var.l >= 1000) {
                        jr0Var.l = SystemClock.elapsedRealtime();
                        long j7 = (jr0Var.n * 3) + jr0Var.m;
                        if (jr0Var.h > j7) {
                            float fQ = lw4.Q(1000L);
                            long j8 = ((long) ((jr0Var.k - 1.0f) * fQ)) + ((long) ((jr0Var.i - 1.0f) * fQ));
                            long j9 = jr0Var.e;
                            long j10 = jr0Var.h - j8;
                            long[] jArr = new long[3];
                            jArr[r15] = j7;
                            jArr[i] = j9;
                            jArr[2] = j10;
                            long j11 = jArr[r15];
                            for (int i2 = i; i2 < 3; i2++) {
                                long j12 = jArr[i2];
                                if (j12 > j11) {
                                    j11 = j12;
                                }
                            }
                            jr0Var.h = j11;
                        } else {
                            long jI = lw4.i(jE - ((long) (Math.max(0.0f, jr0Var.k - 1.0f) / 1.0E-7f)), jr0Var.h, j7);
                            jr0Var.h = jI;
                            long j13 = jr0Var.g;
                            if (j13 != -9223372036854775807 && jI > j13) {
                                jr0Var.h = j13;
                            }
                        }
                        long j14 = jE - jr0Var.h;
                        if (Math.abs(j14) < jr0Var.a) {
                            jr0Var.k = 1.0f;
                        } else {
                            jr0Var.k = lw4.g((1.0E-7f * j14) + 1.0f, jr0Var.j, jr0Var.i);
                        }
                        f = jr0Var.k;
                    } else {
                        f = jr0Var.k;
                    }
                }
                if (this.e0.j().a != f) {
                    gz2 gz2Var = new gz2(f, this.o0.o.b);
                    this.Y.d(16);
                    this.e0.b(gz2Var);
                    m(this.o0.o, this.e0.j().a, false, false);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, zr3] */
    public final void h(jd2 jd2Var) {
        kd2 kd2Var = this.i0.k;
        if (kd2Var == null || kd2Var.a != jd2Var) {
            return;
        }
        long j = this.D0;
        if (kd2Var != null) {
            r26.g(kd2Var.l == null);
            if (kd2Var.d) {
                kd2Var.a.t(j - kd2Var.o);
            }
        }
        r();
    }

    public final void h0(qb4 qb4Var, aj2 aj2Var, qb4 qb4Var2, aj2 aj2Var2, long j, boolean z) {
        boolean Z = Z(qb4Var, aj2Var);
        Object obj = aj2Var.a;
        if (!Z) {
            gz2 gz2Var = aj2Var.b() ? gz2.d : this.o0.o;
            mr0 mr0Var = this.e0;
            if (mr0Var.j().equals(gz2Var)) {
                return;
            }
            this.Y.d(16);
            mr0Var.b(gz2Var);
            m(this.o0.o, gz2Var.a, false, false);
            return;
        }
        nb4 nb4Var = this.c0;
        int i = qb4Var.getPeriodByUid(obj, nb4Var).c;
        pb4 pb4Var = this.b0;
        qb4Var.getWindow(i, pb4Var);
        nc2 nc2Var = pb4Var.j;
        jr0 jr0Var = this.k0;
        jr0Var.getClass();
        jr0Var.c = lw4.Q(nc2Var.a);
        jr0Var.f = lw4.Q(nc2Var.b);
        jr0Var.g = lw4.Q(nc2Var.c);
        float f = nc2Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        jr0Var.j = f;
        float f2 = nc2Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        jr0Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            jr0Var.c = -9223372036854775807L;
        }
        jr0Var.a();
        if (j != -9223372036854775807L) {
            jr0Var.d = e(qb4Var, obj, j);
            jr0Var.a();
            return;
        }
        if (!lw4.a(!qb4Var2.isEmpty() ? qb4Var2.getWindow(qb4Var2.getPeriodByUid(aj2Var2.a, nb4Var).c, pb4Var).a : null, pb4Var.a) || z) {
            jr0Var.d = -9223372036854775807L;
            jr0Var.a();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        kd2 kd2Var;
        int i;
        kd2 kd2Var2;
        int i2;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i4 = message.arg2;
                    R(i4 >> 4, i4 & 15, z, true);
                    break;
                case 2:
                    c();
                    break;
                case 3:
                    J((m71) message.obj);
                    break;
                case 4:
                    S((gz2) message.obj);
                    break;
                case 5:
                    this.n0 = (wq3) message.obj;
                    break;
                case 6:
                    b0(false, true);
                    break;
                case 7:
                    x();
                    return true;
                case 8:
                    l((jd2) message.obj);
                    break;
                case 9:
                    h((jd2) message.obj);
                    break;
                case 10:
                    A();
                    break;
                case 11:
                    U(message.arg1);
                    break;
                case 12:
                    V(message.arg1 != 0);
                    break;
                case 13:
                    O((AtomicBoolean) message.obj, message.arg1 != 0);
                    break;
                case 14:
                    h73 h73Var = (h73) message.obj;
                    h73Var.getClass();
                    L(h73Var);
                    break;
                case 15:
                    M((h73) message.obj);
                    break;
                case 16:
                    gz2 gz2Var = (gz2) message.obj;
                    m(gz2Var, gz2Var.a, true, false);
                    break;
                case 17:
                    P((i71) message.obj);
                    break;
                case 18:
                    a((i71) message.obj, message.arg1);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    v((j71) message.obj);
                    break;
                case 20:
                    z(message.arg1, message.arg2, (ov3) message.obj);
                    break;
                case 21:
                    W((ov3) message.obj);
                    break;
                case 22:
                    u();
                    break;
                case 23:
                    Q(message.arg1 != 0);
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                default:
                    return false;
                case 25:
                    A();
                    I(true);
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    A();
                    I(true);
                    break;
                case 27:
                    f0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    T((t61) message.obj);
                    break;
                case 29:
                    w();
                    break;
            }
        } catch (fn0 e) {
            i(e.R, e);
        } catch (my0 e2) {
            i(e2.R, e2);
        } catch (nx2 e3) {
            boolean z2 = e3.R;
            int i5 = e3.S;
            if (i5 == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (i5 == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                i(i3, e3);
            }
            i3 = i2;
            i(i3, e3);
        } catch (rt e4) {
            i(1002, e4);
        } catch (IOException e5) {
            i(2000, e5);
        } catch (RuntimeException e6) {
            q61 q61Var = new q61(2, ((e6 instanceof IllegalStateException) || (e6 instanceof IllegalArgumentException)) ? 1004 : 1000, e6);
            qi5.e("ExoPlayerImplInternal", "Playback error", q61Var);
            b0(true, false);
            this.o0 = this.o0.e(q61Var);
        } catch (q61 e7) {
            e = e7;
            int i6 = e.a0;
            md2 md2Var = this.i0;
            if (i6 == 1 && (kd2Var2 = md2Var.j) != null) {
                e = e.b(kd2Var2.f.a);
            }
            if (e.g0 && (this.H0 == null || (i = e.R) == 5004 || i == 5003)) {
                qi5.h("Recoverable renderer error", e);
                q61 q61Var2 = this.H0;
                if (q61Var2 != null) {
                    q61Var2.addSuppressed(e);
                    e = this.H0;
                } else {
                    this.H0 = e;
                }
                o74 o74Var = this.Y;
                n74 n74VarA = o74Var.a(25, e);
                Handler handler = o74Var.a;
                Message message2 = n74VarA.a;
                message2.getClass();
                handler.sendMessageAtFrontOfQueue(message2);
                n74VarA.a();
            } else {
                q61 q61Var3 = this.H0;
                if (q61Var3 != null) {
                    q61Var3.addSuppressed(e);
                    e = this.H0;
                }
                qi5.e("ExoPlayerImplInternal", "Playback error", e);
                if (e.a0 == 1 && md2Var.i != md2Var.j) {
                    while (true) {
                        kd2Var = md2Var.i;
                        if (kd2Var == md2Var.j) {
                            break;
                        }
                        md2Var.a();
                    }
                    kd2Var.getClass();
                    t();
                    ld2 ld2Var = kd2Var.f;
                    aj2 aj2Var = ld2Var.a;
                    long j = ld2Var.b;
                    this.o0 = n(aj2Var, j, ld2Var.c, j, true, 0);
                }
                b0(true, false);
                this.o0 = this.o0.e(e);
            }
        }
        t();
        return true;
    }

    public final void i(int i, IOException iOException) {
        q61 q61Var = new q61(0, i, iOException);
        kd2 kd2Var = this.i0.i;
        if (kd2Var != null) {
            q61Var = q61Var.b(kd2Var.f.a);
        }
        qi5.e("ExoPlayerImplInternal", "Playback error", q61Var);
        b0(false, false);
        this.o0 = this.o0.e(q61Var);
    }

    public final void i0(boolean z, boolean z2) {
        long jElapsedRealtime;
        this.t0 = z;
        if (!z || z2) {
            jElapsedRealtime = -9223372036854775807L;
        } else {
            ((i74) this.g0).getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.u0 = jElapsedRealtime;
    }

    public final void j(boolean z) {
        kd2 kd2Var = this.i0.k;
        aj2 aj2Var = kd2Var == null ? this.o0.b : kd2Var.f.a;
        boolean zEquals = this.o0.k.equals(aj2Var);
        if (!zEquals) {
            this.o0 = this.o0.b(aj2Var);
        }
        fz2 fz2Var = this.o0;
        fz2Var.q = kd2Var == null ? fz2Var.s : kd2Var.d();
        fz2 fz2Var2 = this.o0;
        long j = fz2Var2.q;
        kd2 kd2Var2 = this.i0.k;
        fz2Var2.r = kd2Var2 != null ? Math.max(0L, j - (this.D0 - kd2Var2.o)) : 0L;
        if ((!zEquals || z) && kd2Var != null && kd2Var.d) {
            e0(kd2Var.n);
        }
    }

    public final synchronized void j0(or0 or0Var, long j) {
        ((i74) this.g0).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) or0Var.get()).booleanValue() && j > 0) {
            try {
                this.g0.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            ((i74) this.g0).getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Code duplicated, block: B:208:0x037c  */
    /* JADX WARN: Code duplicated, block: B:209:0x037e  */
    /* JADX WARN: Code duplicated, block: B:214:0x0393  */
    /* JADX WARN: Code duplicated, block: B:216:0x039d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:225:0x03be  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:231:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:236:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:237:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:240:0x040a  */
    /* JADX WARN: Code duplicated, block: B:242:0x0412  */
    /* JADX WARN: Code duplicated, block: B:244:0x041c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:250:0x0432  */
    /* JADX WARN: Code duplicated, block: B:253:0x043f  */
    /* JADX WARN: Code duplicated, block: B:255:0x0442  */
    /* JADX WARN: Code duplicated, block: B:259:0x0462  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r34v0, types: [n71] */
    /* JADX WARN: Type inference failed for: r3v46, types: [long] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35, types: [long] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v20 */
    public final void k(qb4 qb4Var, boolean z) throws Throwable {
        long j;
        aj2 aj2Var;
        pb4 pb4Var;
        Object obj;
        int i;
        int firstWindowIndex;
        Object obj2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        qb4 qb4Var2;
        long j2;
        boolean z6;
        l71 l71Var;
        int i2;
        long jLongValue;
        int firstWindowIndex2;
        boolean z7;
        boolean z8;
        long j3;
        boolean z9;
        boolean z10;
        ?? r14;
        aj2 aj2Var2;
        ?? r21;
        ?? r6;
        aj2 aj2Var3;
        Object obj3;
        ?? r9;
        int i3;
        boolean z11;
        long j4;
        boolean z12;
        ?? r22;
        long j5;
        ms[] msVarArr;
        long j6;
        boolean z13;
        long jK;
        long j7;
        aj2 aj2Var4;
        Object obj4;
        boolean z14;
        int i4;
        fz2 fz2Var = this.o0;
        m71 m71Var = this.C0;
        md2 md2Var = this.i0;
        int i5 = this.w0;
        boolean z15 = this.x0;
        pb4 pb4Var2 = this.b0;
        nb4 nb4Var = this.c0;
        long j8 = 4;
        if (qb4Var.isEmpty()) {
            r22 = -9223372036854775807;
            qb4Var2 = qb4Var;
            l71Var = new l71(fz2.u, 0L, -9223372036854775807L, false, true, false);
            j = -9223372036854775807L;
        } else {
            aj2 aj2Var5 = fz2Var.b;
            j = -9223372036854775807L;
            Object obj5 = aj2Var5.a;
            qb4 qb4Var3 = fz2Var.a;
            boolean z16 = qb4Var3.isEmpty() || qb4Var3.getPeriodByUid(aj2Var5.a, nb4Var).f;
            long jLongValue2 = (fz2Var.b.b() || z16) ? fz2Var.c : fz2Var.s;
            if (m71Var != null) {
                aj2Var = aj2Var5;
                Pair pairF = F(qb4Var, m71Var, true, i5, z15, pb4Var2, nb4Var);
                if (pairF == null) {
                    firstWindowIndex2 = qb4Var.getFirstWindowIndex(z15);
                    j3 = jLongValue2;
                    z8 = false;
                    z10 = true;
                    z9 = false;
                } else {
                    if (m71Var.c == -9223372036854775807L) {
                        firstWindowIndex2 = qb4Var.getPeriodByUid(pairF.first, nb4Var).c;
                        jLongValue = jLongValue2;
                        z7 = false;
                    } else {
                        obj5 = pairF.first;
                        jLongValue = ((Long) pairF.second).longValue();
                        firstWindowIndex2 = -1;
                        z7 = true;
                    }
                    boolean z17 = z7;
                    z8 = fz2Var.e == 4;
                    j3 = jLongValue;
                    z9 = z17;
                    z10 = false;
                }
                firstWindowIndex = firstWindowIndex2;
                jLongValue2 = j3;
                pb4Var = pb4Var2;
                z2 = z8;
                obj = obj5;
                z3 = z10;
                z4 = z9;
                i = -1;
            } else {
                aj2Var = aj2Var5;
                if (fz2Var.a.isEmpty()) {
                    firstWindowIndex = qb4Var.getFirstWindowIndex(z15);
                    pb4Var = pb4Var2;
                    obj = obj5;
                    i = -1;
                } else if (qb4Var.getIndexOfPeriod(obj5) == -1) {
                    i = -1;
                    obj = obj5;
                    int iG = G(pb4Var2, nb4Var, i5, z15, obj, fz2Var.a, qb4Var);
                    pb4Var = pb4Var2;
                    nb4Var = nb4Var;
                    if (iG == -1) {
                        firstWindowIndex = qb4Var.getFirstWindowIndex(z15);
                        z5 = true;
                    } else {
                        firstWindowIndex = iG;
                        z5 = false;
                    }
                    z3 = z5;
                    jLongValue2 = jLongValue2;
                    z2 = false;
                    z4 = false;
                } else {
                    pb4Var = pb4Var2;
                    obj = obj5;
                    i = -1;
                    if (jLongValue2 == -9223372036854775807L) {
                        firstWindowIndex = qb4Var.getPeriodByUid(obj, nb4Var).c;
                    } else if (z16) {
                        fz2Var.a.getPeriodByUid(aj2Var.a, nb4Var);
                        if (fz2Var.a.getWindow(nb4Var.c, pb4Var).n == fz2Var.a.getIndexOfPeriod(aj2Var.a)) {
                            Pair<Object, Long> periodPositionUs = qb4Var.getPeriodPositionUs(pb4Var, nb4Var, qb4Var.getPeriodByUid(obj, nb4Var).c, nb4Var.e + jLongValue2);
                            obj2 = periodPositionUs.first;
                            jLongValue2 = ((Long) periodPositionUs.second).longValue();
                        } else {
                            obj2 = obj;
                            jLongValue2 = jLongValue2;
                        }
                        obj = obj2;
                        firstWindowIndex = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                    } else {
                        firstWindowIndex = -1;
                    }
                }
                z2 = false;
                z3 = false;
                z4 = false;
            }
            if (firstWindowIndex != i) {
                qb4Var2 = qb4Var;
                Pair<Object, Long> periodPositionUs2 = qb4Var2.getPeriodPositionUs(pb4Var, nb4Var, firstWindowIndex, -9223372036854775807L);
                obj = periodPositionUs2.first;
                jLongValue2 = ((Long) periodPositionUs2.second).longValue();
                j2 = -9223372036854775807L;
            } else {
                qb4Var2 = qb4Var;
                j2 = jLongValue2;
            }
            aj2 aj2VarN = md2Var.n(qb4Var2, obj, jLongValue2);
            int i6 = aj2VarN.e;
            boolean z18 = aj2Var.a.equals(obj) && !aj2Var.b() && !aj2VarN.b() && (i6 == i || ((i2 = aj2Var.e) != i && i6 >= i2));
            nb4 periodByUid = qb4Var2.getPeriodByUid(obj, nb4Var);
            if (z16 || jLongValue2 != j2) {
                z6 = false;
            } else {
                Object obj6 = aj2Var.a;
                int i7 = aj2Var.c;
                int i8 = aj2Var.b;
                if (obj6.equals(aj2VarN.a) && (!(aj2Var.b() && periodByUid.f(i8)) ? aj2VarN.b() && periodByUid.f(aj2VarN.b) : !(periodByUid.c(i8, i7) == 4 || periodByUid.c(i8, i7) == 2))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
            aj2 aj2Var6 = (z18 || z6) ? aj2Var : aj2VarN;
            if (aj2Var6.b()) {
                if (aj2Var6.equals(aj2Var)) {
                    jLongValue2 = fz2Var.s;
                } else {
                    qb4Var2.getPeriodByUid(aj2Var6.a, nb4Var);
                    jLongValue2 = aj2Var6.c == nb4Var.d(aj2Var6.b) ? nb4Var.g.c : 0L;
                }
            }
            l71Var = new l71(aj2Var6, jLongValue2, j2, z2, z3, z4);
        }
        aj2 aj2Var7 = l71Var.a;
        long j9 = l71Var.c;
        boolean z19 = l71Var.d;
        long j10 = l71Var.b;
        boolean z20 = (this.o0.b.equals(aj2Var7) && j10 == this.o0.s) ? false : true;
        try {
            if (l71Var.e) {
                try {
                    z11 = true;
                    if (this.o0.e != 1) {
                        try {
                            X(4);
                        } catch (Throwable th) {
                            th = th;
                            j4 = j10;
                            z12 = z11;
                            aj2Var2 = aj2Var7;
                            r14 = j4;
                            r21 = z12;
                            fz2 fz2Var2 = this.o0;
                            qb4 qb4Var4 = fz2Var2.a;
                            aj2 aj2Var8 = fz2Var2.b;
                            if (l71Var.f) {
                                r6 = r14;
                            } else {
                                r6 = j;
                            }
                            aj2Var3 = aj2Var2;
                            h0(qb4Var, aj2Var3, qb4Var4, aj2Var8, r6, false);
                            if (z20) {
                                fz2 fz2Var3 = this.o0;
                                obj3 = fz2Var3.b.a;
                                qb4 qb4Var5 = fz2Var3.a;
                                if (z20) {
                                    r9 = 0;
                                } else {
                                    r9 = 0;
                                }
                                long j11 = this.o0.d;
                                if (qb4Var.getIndexOfPeriod(obj3) == -1) {
                                    i3 = 4;
                                } else {
                                    i3 = 3;
                                }
                                this.o0 = n(aj2Var3, r14, j9, j11, r9, i3);
                            } else {
                                fz2 fz2Var4 = this.o0;
                                obj3 = fz2Var4.b.a;
                                qb4 qb4Var6 = fz2Var4.a;
                                if (z20) {
                                    r9 = 0;
                                } else {
                                    r9 = 0;
                                }
                                long j12 = this.o0.d;
                                if (qb4Var.getIndexOfPeriod(obj3) == -1) {
                                    i3 = 4;
                                } else {
                                    i3 = 3;
                                }
                                this.o0 = n(aj2Var3, r14, j9, j12, r9, i3);
                            }
                            C();
                            E(qb4Var, this.o0.a);
                            this.o0 = this.o0.h(qb4Var);
                            if (!qb4Var.isEmpty()) {
                                this.C0 = null;
                            }
                            j(false);
                            this.Y.e(2);
                            throw th;
                        }
                    }
                    B(false, false, false, true);
                } catch (Throwable th2) {
                    th = th2;
                    z11 = true;
                    j4 = j10;
                    z12 = z11;
                    aj2Var2 = aj2Var7;
                    r14 = j4;
                    r21 = z12;
                    fz2 fz2Var5 = this.o0;
                    qb4 qb4Var7 = fz2Var5.a;
                    aj2 aj2Var9 = fz2Var5.b;
                    if (l71Var.f) {
                        r6 = r14;
                    } else {
                        r6 = j;
                    }
                    aj2Var3 = aj2Var2;
                    h0(qb4Var, aj2Var3, qb4Var7, aj2Var9, r6, false);
                    if (z20) {
                        fz2 fz2Var6 = this.o0;
                        obj3 = fz2Var6.b.a;
                        qb4 qb4Var8 = fz2Var6.a;
                        if (z20) {
                            r9 = 0;
                        } else {
                            r9 = 0;
                        }
                        long j13 = this.o0.d;
                        if (qb4Var.getIndexOfPeriod(obj3) == -1) {
                            i3 = 4;
                        } else {
                            i3 = 3;
                        }
                        this.o0 = n(aj2Var3, r14, j9, j13, r9, i3);
                    } else {
                        fz2 fz2Var7 = this.o0;
                        obj3 = fz2Var7.b.a;
                        qb4 qb4Var9 = fz2Var7.a;
                        if (z20) {
                            r9 = 0;
                        } else {
                            r9 = 0;
                        }
                        long j14 = this.o0.d;
                        if (qb4Var.getIndexOfPeriod(obj3) == -1) {
                            i3 = 4;
                        } else {
                            i3 = 3;
                        }
                        this.o0 = n(aj2Var3, r14, j9, j14, r9, i3);
                    }
                    C();
                    E(qb4Var, this.o0.a);
                    this.o0 = this.o0.h(qb4Var);
                    if (!qb4Var.isEmpty()) {
                        this.C0 = null;
                    }
                    j(false);
                    this.Y.e(2);
                    throw th;
                }
            } else {
                z11 = true;
            }
            ms[] msVarArr2 = this.R;
            int length = msVarArr2.length;
            int i9 = 0;
            while (i9 < length) {
                ms msVar = msVarArr2[i9];
                if (!lw4.a(msVar.g0, qb4Var2)) {
                    msVar.g0 = qb4Var2;
                }
                i9++;
                j8 = 4;
            }
            try {
                if (z20) {
                    qb4 qb4Var10 = qb4Var2;
                    j8 = j10;
                    z13 = true;
                    z13 = true;
                    z12 = true;
                    z12 = true;
                    if (!qb4Var10.isEmpty()) {
                        try {
                            for (kd2 kd2Var = this.i0.i; kd2Var != null; kd2Var = kd2Var.l) {
                                if (kd2Var.f.a.equals(aj2Var7)) {
                                    kd2Var.f = this.i0.h(qb4Var10, kd2Var.f);
                                    kd2Var.i();
                                }
                            }
                            md2 md2Var2 = this.i0;
                            aj2Var2 = aj2Var7;
                            try {
                                jK = K(aj2Var2, j8, md2Var2.i != md2Var2.j, z19);
                            } catch (Throwable th3) {
                                th = th3;
                                j4 = j8;
                                r14 = j4;
                                r21 = z12;
                                fz2 fz2Var8 = this.o0;
                                qb4 qb4Var11 = fz2Var8.a;
                                aj2 aj2Var10 = fz2Var8.b;
                                if (l71Var.f) {
                                    r6 = r14;
                                } else {
                                    r6 = j;
                                }
                                aj2Var3 = aj2Var2;
                                h0(qb4Var, aj2Var3, qb4Var11, aj2Var10, r6, false);
                                if (z20) {
                                    fz2 fz2Var9 = this.o0;
                                    obj3 = fz2Var9.b.a;
                                    qb4 qb4Var12 = fz2Var9.a;
                                    if (z20) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                    }
                                    long j15 = this.o0.d;
                                    if (qb4Var.getIndexOfPeriod(obj3) == -1) {
                                        i3 = 4;
                                    } else {
                                        i3 = 3;
                                    }
                                    this.o0 = n(aj2Var3, r14, j9, j15, r9, i3);
                                } else {
                                    fz2 fz2Var10 = this.o0;
                                    obj3 = fz2Var10.b.a;
                                    qb4 qb4Var13 = fz2Var10.a;
                                    if (z20) {
                                        r9 = 0;
                                    } else {
                                        r9 = 0;
                                    }
                                    long j16 = this.o0.d;
                                    if (qb4Var.getIndexOfPeriod(obj3) == -1) {
                                        i3 = 4;
                                    } else {
                                        i3 = 3;
                                    }
                                    this.o0 = n(aj2Var3, r14, j9, j16, r9, i3);
                                }
                                C();
                                E(qb4Var, this.o0.a);
                                this.o0 = this.o0.h(qb4Var);
                                if (!qb4Var.isEmpty()) {
                                    this.C0 = null;
                                }
                                j(false);
                                this.Y.e(2);
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            aj2Var2 = aj2Var7;
                            j4 = j8;
                        }
                    }
                    fz2 fz2Var11 = this.o0;
                    qb4 qb4Var14 = fz2Var11.a;
                    aj2 aj2Var11 = fz2Var11.b;
                    if (l71Var.f) {
                        j7 = jK;
                    } else {
                        j7 = j;
                    }
                    aj2Var4 = aj2Var2;
                    h0(qb4Var, aj2Var4, qb4Var14, aj2Var11, j7, false);
                    if (z20 || j9 != this.o0.c) {
                        fz2 fz2Var12 = this.o0;
                        obj4 = fz2Var12.b.a;
                        qb4 qb4Var15 = fz2Var12.a;
                        if (z20 || !z || qb4Var15.isEmpty() || qb4Var15.getPeriodByUid(obj4, this.c0).f) {
                            z14 = false;
                        } else {
                            z14 = z13;
                        }
                        long j17 = this.o0.d;
                        if (qb4Var.getIndexOfPeriod(obj4) == -1) {
                            i4 = 4;
                        } else {
                            i4 = 3;
                        }
                        this.o0 = n(aj2Var4, jK, j9, j17, z14, i4);
                    }
                    C();
                    E(qb4Var, this.o0.a);
                    this.o0 = this.o0.h(qb4Var);
                    if (!qb4Var.isEmpty()) {
                        this.C0 = null;
                    }
                    j(false);
                    this.Y.e(2);
                }
                try {
                    md2 md2Var3 = this.i0;
                    j8 = j10;
                    try {
                        long j18 = this.D0;
                        try {
                            ms[] msVarArr3 = this.R;
                            kd2 kd2Var2 = md2Var3.j;
                            if (kd2Var2 != null) {
                                long jMax = kd2Var2.o;
                                if (kd2Var2.d) {
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 >= msVarArr3.length) {
                                            j5 = jMax;
                                            md2Var3 = md2Var3;
                                            break;
                                        }
                                        if (p(msVarArr3[i10])) {
                                            ms msVar2 = msVarArr3[i10];
                                            msVarArr = msVarArr3;
                                            j6 = j18;
                                            if (msVar2.Z == kd2Var2.c[i10]) {
                                                long j19 = msVar2.d0;
                                                if (j19 == Long.MIN_VALUE) {
                                                    md2Var3 = md2Var3;
                                                    j18 = j6;
                                                    j5 = Long.MIN_VALUE;
                                                    break;
                                                }
                                                jMax = Math.max(j19, jMax);
                                                aj2Var2 = aj2Var7;
                                                r14 = j8;
                                                r21 = r22;
                                                fz2 fz2Var13 = this.o0;
                                                qb4 qb4Var16 = fz2Var13.a;
                                                aj2 aj2Var12 = fz2Var13.b;
                                                if (l71Var.f) {
                                                    r6 = r14;
                                                } else {
                                                    r6 = j;
                                                }
                                                aj2Var3 = aj2Var2;
                                                h0(qb4Var, aj2Var3, qb4Var16, aj2Var12, r6, false);
                                                if (z20 || j9 != this.o0.c) {
                                                    fz2 fz2Var14 = this.o0;
                                                    obj3 = fz2Var14.b.a;
                                                    qb4 qb4Var17 = fz2Var14.a;
                                                    if (z20 || !z || qb4Var17.isEmpty() || qb4Var17.getPeriodByUid(obj3, this.c0).f) {
                                                        r9 = 0;
                                                    } else {
                                                        r9 = r21;
                                                    }
                                                    long j110 = this.o0.d;
                                                    if (qb4Var.getIndexOfPeriod(obj3) == -1) {
                                                        i3 = 4;
                                                    } else {
                                                        i3 = 3;
                                                    }
                                                    this.o0 = n(aj2Var3, r14, j9, j110, r9, i3);
                                                }
                                                C();
                                                E(qb4Var, this.o0.a);
                                                this.o0 = this.o0.h(qb4Var);
                                                if (!qb4Var.isEmpty()) {
                                                    this.C0 = null;
                                                }
                                                j(false);
                                                this.Y.e(2);
                                                throw th;
                                            }
                                        } else {
                                            msVarArr = msVarArr3;
                                            j6 = j18;
                                        }
                                        i10++;
                                        msVarArr3 = msVarArr;
                                        j18 = j6;
                                    }
                                } else {
                                    j5 = jMax;
                                }
                            } else {
                                j5 = 0;
                            }
                            r22 = 1;
                            z13 = true;
                            z13 = true;
                            try {
                                if (!md2Var3.q(qb4Var, j18, j5)) {
                                    I(false);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            j8 = j8;
                            r22 = 1;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    j8 = j10;
                    r22 = 1;
                }
                aj2Var2 = aj2Var7;
                jK = j8;
                fz2 fz2Var15 = this.o0;
                qb4 qb4Var18 = fz2Var15.a;
                aj2 aj2Var13 = fz2Var15.b;
                if (l71Var.f) {
                    j7 = jK;
                } else {
                    j7 = j;
                }
                aj2Var4 = aj2Var2;
                h0(qb4Var, aj2Var4, qb4Var18, aj2Var13, j7, false);
                if (z20) {
                    fz2 fz2Var16 = this.o0;
                    obj4 = fz2Var16.b.a;
                    qb4 qb4Var19 = fz2Var16.a;
                    if (z20) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    long j111 = this.o0.d;
                    if (qb4Var.getIndexOfPeriod(obj4) == -1) {
                        i4 = 4;
                    } else {
                        i4 = 3;
                    }
                    this.o0 = n(aj2Var4, jK, j9, j111, z14, i4);
                } else {
                    fz2 fz2Var17 = this.o0;
                    obj4 = fz2Var17.b.a;
                    qb4 qb4Var110 = fz2Var17.a;
                    if (z20) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    long j112 = this.o0.d;
                    if (qb4Var.getIndexOfPeriod(obj4) == -1) {
                        i4 = 4;
                    } else {
                        i4 = 3;
                    }
                    this.o0 = n(aj2Var4, jK, j9, j112, z14, i4);
                }
                C();
                E(qb4Var, this.o0.a);
                this.o0 = this.o0.h(qb4Var);
                if (!qb4Var.isEmpty()) {
                    this.C0 = null;
                }
                j(false);
                this.Y.e(2);
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            r14 = j10;
            aj2Var2 = aj2Var7;
            r21 = 1;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, jd2] */
    public final void l(jd2 jd2Var) throws q61 {
        md2 md2Var = this.i0;
        kd2 kd2Var = md2Var.k;
        if (kd2Var == null || kd2Var.a != jd2Var) {
            return;
        }
        float f = this.e0.j().a;
        qb4 qb4Var = this.o0.a;
        kd2Var.d = true;
        kd2Var.m = kd2Var.a.o();
        kj4 kj4VarH = kd2Var.h(f, qb4Var);
        ld2 ld2Var = kd2Var.f;
        long jMax = ld2Var.b;
        long j = ld2Var.e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jA = kd2Var.a(kj4VarH, jMax, false, new boolean[kd2Var.i.length]);
        long j2 = kd2Var.o;
        ld2 ld2Var2 = kd2Var.f;
        kd2Var.o = (ld2Var2.b - jA) + j2;
        kd2Var.f = ld2Var2.b(jA);
        e0(kd2Var.n);
        if (kd2Var == md2Var.i) {
            D(kd2Var.f.b);
            d(new boolean[this.R.length], md2Var.j.e());
            fz2 fz2Var = this.o0;
            aj2 aj2Var = fz2Var.b;
            long j3 = kd2Var.f.b;
            this.o0 = n(aj2Var, j3, fz2Var.c, j3, false, 5);
        }
        r();
    }

    public final void m(gz2 gz2Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.p0.f(1);
            }
            this.o0 = this.o0.f(gz2Var);
        }
        float f2 = gz2Var.a;
        kd2 kd2Var = this.i0.i;
        while (true) {
            i = 0;
            if (kd2Var == null) {
                break;
            }
            p71[] p71VarArr = (p71[]) kd2Var.n.U;
            int length = p71VarArr.length;
            while (i < length) {
                p71 p71Var = p71VarArr[i];
                if (p71Var != null) {
                    p71Var.q(f2);
                }
                i++;
            }
            kd2Var = kd2Var.l;
        }
        ms[] msVarArr = this.R;
        int length2 = msVarArr.length;
        while (i < length2) {
            ms msVar = msVarArr[i];
            if (msVar != null) {
                msVar.A(f, gz2Var.a);
            }
            i++;
        }
    }

    public final fz2 n(aj2 aj2Var, long j, long j2, long j3, boolean z, int i) {
        dj3 dj3VarF;
        boolean z2;
        this.G0 = (!this.G0 && j == this.o0.s && aj2Var.equals(this.o0.b)) ? false : true;
        C();
        fz2 fz2Var = this.o0;
        bj4 bj4Var = fz2Var.h;
        kj4 kj4Var = fz2Var.i;
        List list = fz2Var.j;
        if (this.j0.a) {
            kd2 kd2Var = this.i0.i;
            bj4Var = kd2Var == null ? bj4.d : kd2Var.m;
            kj4Var = kd2Var == null ? this.V : kd2Var.n;
            p71[] p71VarArr = (p71[]) kj4Var.U;
            pt1 pt1Var = new pt1(4);
            boolean z3 = false;
            for (p71 p71Var : p71VarArr) {
                if (p71Var != null) {
                    zk2 zk2Var = p71Var.h(0).k;
                    if (zk2Var == null) {
                        pt1Var.a(new zk2(new yk2[0]));
                    } else {
                        pt1Var.a(zk2Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                dj3VarF = pt1Var.f();
            } else {
                qt1 qt1Var = st1.S;
                dj3VarF = dj3.V;
            }
            list = dj3VarF;
            if (kd2Var != null) {
                ld2 ld2Var = kd2Var.f;
                if (ld2Var.c != j2) {
                    kd2Var.f = ld2Var.a(j2);
                }
            }
            ms[] msVarArr = this.R;
            kd2 kd2Var2 = this.i0.i;
            if (kd2Var2 != null) {
                kj4 kj4Var2 = kd2Var2.n;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= msVarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (kj4Var2.F(i2)) {
                        if (msVarArr[i2].S != 1) {
                            z2 = false;
                            break;
                        }
                        if (((uj3[]) kj4Var2.T)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.A0) {
                    this.A0 = z5;
                    if (!z5 && this.o0.p) {
                        this.Y.e(2);
                    }
                }
            }
        } else if (!aj2Var.equals(fz2Var.b)) {
            bj4Var = bj4.d;
            kj4Var = this.V;
            list = dj3.V;
        }
        bj4 bj4Var2 = bj4Var;
        kj4 kj4Var3 = kj4Var;
        List list2 = list;
        if (z) {
            k71 k71Var = this.p0;
            if (!k71Var.e || k71Var.c == 5) {
                k71Var.d = true;
                k71Var.e = true;
                k71Var.c = i;
            } else {
                r26.c(i == 5);
            }
        }
        fz2 fz2Var2 = this.o0;
        long j4 = fz2Var2.q;
        kd2 kd2Var3 = this.i0.k;
        return fz2Var2.c(aj2Var, j, j2, j3, kd2Var3 == null ? 0L : Math.max(0L, j4 - (this.D0 - kd2Var3.o)), bj4Var2, kj4Var3, list2);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, zr3] */
    public final boolean o() {
        kd2 kd2Var = this.i0.k;
        if (kd2Var == null) {
            return false;
        }
        return (!kd2Var.d ? 0L : kd2Var.a.d()) != Long.MIN_VALUE;
    }

    public final boolean q() {
        kd2 kd2Var = this.i0.i;
        long j = kd2Var.f.e;
        if (kd2Var.d) {
            return j == -9223372036854775807L || this.o0.s < j || !Y();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object, jd2] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, zr3] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, zr3] */
    public final void r() {
        boolean zC;
        if (o()) {
            kd2 kd2Var = this.i0.k;
            long jD = !kd2Var.d ? 0L : kd2Var.a.d();
            kd2 kd2Var2 = this.i0.k;
            long jMax = kd2Var2 == null ? 0L : Math.max(0L, jD - (this.D0 - kd2Var2.o));
            kd2 kd2Var3 = this.i0.i;
            long j = Z(this.o0.a, kd2Var.f.a) ? this.k0.h : -9223372036854775807L;
            c73 c73Var = this.m0;
            qb4 qb4Var = this.o0.a;
            float f = this.e0.j().a;
            boolean z = this.o0.l;
            n52 n52Var = new n52(c73Var, jMax, f, this.t0, j);
            zC = this.W.c(n52Var);
            kd2 kd2Var4 = this.i0.i;
            if (!zC && kd2Var4.d && jMax < 500000 && this.d0 > 0) {
                kd2Var4.a.j(this.o0.s);
                zC = this.W.c(n52Var);
            }
        } else {
            zC = false;
        }
        this.v0 = zC;
        if (zC) {
            kd2 kd2Var5 = this.i0.k;
            long j2 = this.D0;
            float f2 = this.e0.j().a;
            long j3 = this.u0;
            r26.g(kd2Var5.l == null);
            long j4 = j2 - kd2Var5.o;
            ?? r1 = kd2Var5.a;
            d62 d62Var = new d62();
            d62Var.a = j4;
            r26.c(f2 > 0.0f || f2 == -3.4028235E38f);
            d62Var.b = f2;
            r26.c(j3 >= 0 || j3 == -9223372036854775807L);
            d62Var.c = j3;
            r1.p(new e62(d62Var));
        }
        d0();
    }

    @Override // defpackage.yr3
    public final void s(zr3 zr3Var) {
        this.Y.a(9, (jd2) zr3Var).b();
    }

    public final void t() {
        k71 k71Var = this.p0;
        fz2 fz2Var = this.o0;
        boolean z = k71Var.d | (((fz2) k71Var.f) != fz2Var);
        k71Var.d = z;
        k71Var.f = fz2Var;
        if (z) {
            g71 g71Var = this.h0.S;
            g71Var.a0.c(new mz0(g71Var, k71Var, 2));
            this.p0 = new k71(this.o0);
        }
    }

    public final void u() throws Throwable {
        k(this.j0.c(), true);
    }

    public final void v(j71 j71Var) throws Throwable {
        qb4 qb4VarC;
        this.p0.f(1);
        int i = j71Var.a;
        int i2 = j71Var.b;
        int i3 = j71Var.c;
        ov3 ov3Var = j71Var.d;
        oj2 oj2Var = this.j0;
        ArrayList arrayList = (ArrayList) oj2Var.c;
        r26.c(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        oj2Var.k = ov3Var;
        if (i == i2 || i == i3) {
            qb4VarC = oj2Var.c();
        } else {
            int iMin = Math.min(i, i3);
            int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int windowCount = ((nj2) arrayList.get(iMin)).d;
            lw4.P(arrayList, i, i2, i3);
            while (iMin <= iMax) {
                nj2 nj2Var = (nj2) arrayList.get(iMin);
                nj2Var.d = windowCount;
                windowCount += nj2Var.a.V.getWindowCount();
                iMin++;
            }
            qb4VarC = oj2Var.c();
        }
        k(qb4VarC, false);
    }

    public final void w() {
        this.p0.f(1);
        B(false, false, false, true);
        lr0 lr0Var = this.W;
        HashMap map = lr0Var.h;
        long id = Thread.currentThread().getId();
        long j = lr0Var.i;
        r26.f("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        lr0Var.i = id;
        c73 c73Var = this.m0;
        if (!map.containsKey(c73Var)) {
            map.put(c73Var, new kr0());
        }
        kr0 kr0Var = (kr0) map.get(c73Var);
        kr0Var.getClass();
        int i = lr0Var.f;
        if (i == -1) {
            i = 13107200;
        }
        kr0Var.b = i;
        kr0Var.a = false;
        X(this.o0.a.isEmpty() ? 4 : 2);
        pp0 pp0Var = (pp0) this.X;
        pp0Var.getClass();
        oj2 oj2Var = this.j0;
        ArrayList arrayList = (ArrayList) oj2Var.c;
        r26.g(!oj2Var.a);
        oj2Var.l = pp0Var;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            nj2 nj2Var = (nj2) arrayList.get(i2);
            oj2Var.g(nj2Var);
            ((HashSet) oj2Var.h).add(nj2Var);
        }
        oj2Var.a = true;
        this.Y.e(2);
    }

    public final void x() {
        try {
            B(true, false, true, false);
            y();
            lr0 lr0Var = this.W;
            if (lr0Var.h.remove(this.m0) != null) {
                lr0Var.d();
            }
            if (lr0Var.h.isEmpty()) {
                lr0Var.i = -1L;
            }
            X(1);
            HandlerThread handlerThread = this.Z;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.q0 = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.Z;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.q0 = true;
                notifyAll();
                throw th;
            }
        }
    }

    public final void y() {
        for (int i = 0; i < this.R.length; i++) {
            ms msVar = this.T[i];
            synchronized (msVar.R) {
                msVar.h0 = null;
            }
            ms msVar2 = this.R[i];
            r26.g(msVar2.Y == 0);
            msVar2.r();
        }
    }

    public final void z(int i, int i2, ov3 ov3Var) throws Throwable {
        this.p0.f(1);
        oj2 oj2Var = this.j0;
        oj2Var.getClass();
        r26.c(i >= 0 && i <= i2 && i2 <= ((ArrayList) oj2Var.c).size());
        oj2Var.k = ov3Var;
        oj2Var.i(i, i2);
        k(oj2Var.c(), false);
    }
}
