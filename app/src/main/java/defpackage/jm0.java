package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jm0 extends fs {
    public final boolean R;
    public final an0 S;
    public final ne1 T;
    public final hl0 U;
    public final uy0 V;
    public final q52 W;
    public final r74 X;
    public final long Y;
    public final long Z;
    public final fj2 a0;
    public final ox2 b0;
    public final hn3 c0;
    public final Object d0;
    public final SparseArray e0;
    public final dm0 f0;
    public final dm0 g0;
    public final gm0 h0;
    public final b62 i0;
    public bn0 j0;
    public a62 k0;
    public pj4 l0;
    public am0 m0;
    public Handler n0;
    public nc2 o0;
    public Uri p0;
    public final Uri q0;
    public xl0 r0;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public int w0;
    public long x0;
    public int y0;
    public tc2 z0;

    static {
        uc2.a("media3.exoplayer.dash");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [dm0] */
    /* JADX WARN: Type inference failed for: r2v12, types: [dm0] */
    public jm0(tc2 tc2Var, an0 an0Var, ox2 ox2Var, ne1 ne1Var, hl0 hl0Var, uy0 uy0Var, q52 q52Var, long j, long j2) {
        this.z0 = tc2Var;
        this.o0 = tc2Var.c;
        oc2 oc2Var = tc2Var.b;
        oc2Var.getClass();
        Uri uri = oc2Var.a;
        this.p0 = uri;
        this.q0 = uri;
        this.r0 = null;
        this.S = an0Var;
        this.b0 = ox2Var;
        this.T = ne1Var;
        this.V = uy0Var;
        this.W = q52Var;
        this.Y = j;
        this.Z = j2;
        this.U = hl0Var;
        this.X = new r74(7);
        this.R = false;
        this.a0 = createEventDispatcher(null);
        this.d0 = new Object();
        this.e0 = new SparseArray();
        this.h0 = new gm0(this);
        this.x0 = -9223372036854775807L;
        this.v0 = -9223372036854775807L;
        this.c0 = new hn3(this, 23);
        this.i0 = new em0(this);
        final int i = 0;
        this.f0 = new Runnable(this) { // from class: dm0
            public final /* synthetic */ jm0 S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        this.S.r();
                        break;
                    default:
                        this.S.q(false);
                        break;
                }
            }
        };
        final int i2 = 1;
        this.g0 = new Runnable(this) { // from class: dm0
            public final /* synthetic */ jm0 S;

            {
                this.S = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        this.S.r();
                        break;
                    default:
                        this.S.q(false);
                        break;
                }
            }
        };
    }

    public static boolean h(ay2 ay2Var) {
        List list = ay2Var.c;
        for (int i = 0; i < list.size(); i++) {
            int i2 = ((g8) list.get(i)).b;
            if (i2 == 1 || i2 == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.cj2
    public final boolean canUpdateMediaItem(tc2 tc2Var) {
        tc2 mediaItem = getMediaItem();
        oc2 oc2Var = mediaItem.b;
        oc2Var.getClass();
        oc2 oc2Var2 = tc2Var.b;
        return oc2Var2 != null && oc2Var2.a.equals(oc2Var.a) && oc2Var2.e.equals(oc2Var.e) && lw4.a(oc2Var2.c, oc2Var.c) && mediaItem.c.equals(tc2Var.c);
    }

    @Override // defpackage.cj2
    public final jd2 createPeriod(aj2 aj2Var, p9 p9Var, long j) {
        int iIntValue = ((Integer) aj2Var.a).intValue() - this.y0;
        fj2 fj2VarCreateEventDispatcher = createEventDispatcher(aj2Var);
        qy0 qy0VarCreateDrmEventDispatcher = createDrmEventDispatcher(aj2Var);
        int i = this.y0 + iIntValue;
        cm0 cm0Var = new cm0(i, this.r0, this.X, iIntValue, this.T, this.l0, this.V, qy0VarCreateDrmEventDispatcher, this.W, fj2VarCreateEventDispatcher, this.v0, this.i0, p9Var, this.U, this.h0, getPlayerId());
        this.e0.put(i, cm0Var);
        return cm0Var;
    }

    @Override // defpackage.cj2
    public final synchronized tc2 getMediaItem() {
        return this.z0;
    }

    public final void l() {
        boolean z;
        a62 a62Var = this.k0;
        em0 em0Var = new em0(this);
        synchronized (ck5.b) {
            z = ck5.c;
        }
        if (z) {
            em0Var.b();
            return;
        }
        if (a62Var == null) {
            a62Var = new a62("SntpClient");
        }
        a62Var.f(new gl0(29), new ze1(em0Var, 20), 1);
    }

    @Override // defpackage.cj2
    public final void maybeThrowSourceInfoRefreshError() {
        this.i0.a();
    }

    public final void n(px2 px2Var, long j) {
        long j2 = px2Var.R;
        k04 k04Var = px2Var.U;
        r52 r52Var = new r52(j2, k04Var.T, k04Var.U, j, k04Var.S);
        this.W.getClass();
        this.a0.c(r52Var, px2Var.T, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void p(IOException iOException) {
        qi5.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.v0 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        q(true);
    }

    @Override // defpackage.fs
    public final void prepareSourceInternal(pj4 pj4Var) {
        this.l0 = pj4Var;
        Looper looperMyLooper = Looper.myLooper();
        c73 playerId = getPlayerId();
        uy0 uy0Var = this.V;
        uy0Var.d(looperMyLooper, playerId);
        uy0Var.a();
        if (this.R) {
            q(false);
            return;
        }
        this.j0 = this.S.I();
        this.k0 = new a62("DashMediaSource");
        this.n0 = lw4.l(null);
        r();
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0291  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:159:0x0301  */
    /* JADX WARN: Code duplicated, block: B:195:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:196:0x03bd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18, types: [int] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r15v10, types: [int] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r5v34, types: [p71] */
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
    public final void q(boolean z) {
        long j;
        long jMax;
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        long j4;
        long j5;
        int i;
        long jMin;
        float f;
        float f2;
        long jE0;
        long jQ;
        long jMin2;
        boolean z4;
        boolean z5 = false;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.e0;
            if (i2 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            if (iKeyAt >= this.y0) {
                cm0 cm0Var = (cm0) sparseArray.valueAt(i2);
                xl0 xl0Var = this.r0;
                int i3 = iKeyAt - this.y0;
                cm0Var.l0 = xl0Var;
                cm0Var.m0 = i3;
                a73 a73Var = cm0Var.d0;
                a73Var.Y = z5;
                a73Var.W = xl0Var;
                Iterator it = a73Var.V.entrySet().iterator();
                while (it.hasNext()) {
                    if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < a73Var.W.h) {
                        it.remove();
                    }
                }
                u90[] u90VarArr = cm0Var.i0;
                if (u90VarArr != null) {
                    int length = u90VarArr.length;
                    for (?? r10 = z5; r10 < length; r10++) {
                        wp0 wp0Var = u90VarArr[r10].V;
                        up0[] up0VarArr = wp0Var.i;
                        try {
                            wp0Var.k = xl0Var;
                            wp0Var.l = i3;
                            long jD = xl0Var.d(i3);
                            ArrayList arrayListA = wp0Var.a();
                            for (?? r15 = z5; r15 < up0VarArr.length; r15++) {
                                try {
                                    up0VarArr[r15] = up0VarArr[r15].a(jD, (bk3) arrayListA.get(wp0Var.j.j(r15)));
                                } catch (rt e) {
                                    e = e;
                                    wp0Var.m = e;
                                }
                            }
                        } catch (rt e2) {
                            e = e2;
                        }
                        z5 = false;
                    }
                    z4 = true;
                    cm0Var.h0.s(cm0Var);
                } else {
                    z4 = true;
                }
                cm0Var.n0 = xl0Var.b(i3).d;
                for (o51 o51Var : cm0Var.j0) {
                    for (q51 q51Var : cm0Var.n0) {
                        if (q51Var.a().equals(o51Var.V.a())) {
                            o51Var.b(q51Var, (xl0Var.d && i3 == xl0Var.m.size() + (-1)) ? z4 : false);
                            break;
                        }
                    }
                }
            }
            i2++;
            z5 = false;
        }
        int i4 = 1;
        ay2 ay2VarB = this.r0.b(0);
        int size = this.r0.m.size() - 1;
        ay2 ay2VarB2 = this.r0.b(size);
        long jD2 = this.r0.d(size);
        long jQ2 = lw4.Q(lw4.x(this.v0));
        long jD3 = this.r0.d(0);
        long j6 = ay2VarB.b;
        List list = ay2VarB.c;
        long jQ3 = lw4.Q(j6);
        boolean zH = h(ay2VarB);
        long jMax2 = jQ3;
        int i5 = 0;
        while (true) {
            long j7 = jQ3;
            if (i5 >= list.size()) {
                j = 0;
                jMax = jMax2;
                break;
            }
            g8 g8Var = (g8) list.get(i5);
            j = 0;
            List list2 = g8Var.c;
            int i6 = g8Var.b;
            boolean z6 = (i6 == i4 || i6 == 2) ? false : true;
            if ((!zH || !z6) && !list2.isEmpty()) {
                km0 km0VarD = ((bk3) list2.get(0)).d();
                if (km0VarD == null || km0VarD.B(jD3, jQ2) == 0) {
                    jMax = j7;
                    break;
                }
                jMax2 = Math.max(jMax2, km0VarD.a(km0VarD.g(jD3, jQ2)) + j7);
            }
            i5++;
            jQ3 = j7;
            i4 = 1;
        }
        long j8 = ay2VarB2.b;
        List list3 = ay2VarB2.c;
        long jQ4 = lw4.Q(j8);
        boolean zH2 = h(ay2VarB2);
        long jMin3 = Long.MAX_VALUE;
        int i7 = 0;
        while (true) {
            if (i7 >= list3.size()) {
                j2 = jMin3;
                break;
            }
            g8 g8Var2 = (g8) list3.get(i7);
            boolean z7 = zH2;
            List list4 = g8Var2.c;
            int i8 = g8Var2.b;
            long j9 = jQ4;
            boolean z8 = (i8 == 1 || i8 == 2) ? false : true;
            if ((!z7 || !z8) && !list4.isEmpty()) {
                km0 km0VarD2 = ((bk3) list4.get(0)).d();
                if (km0VarD2 == null) {
                    j2 = j9 + jD2;
                    break;
                }
                long jB = km0VarD2.B(jD2, jQ2);
                if (jB == j) {
                    j2 = j9;
                    break;
                } else {
                    long jG = (km0VarD2.g(jD2, jQ2) + jB) - 1;
                    jMin3 = Math.min(jMin3, km0VarD2.c(jG, jD2) + km0VarD2.a(jG) + j9);
                }
            }
            i7++;
            zH2 = z7;
            jQ4 = j9;
        }
        if (!this.r0.d) {
            z2 = false;
            break;
        }
        int i9 = 0;
        while (true) {
            if (i9 >= list3.size()) {
                z2 = true;
                break;
            }
            km0 km0VarD3 = ((bk3) ((g8) list3.get(i9)).c.get(0)).d();
            if (km0VarD3 == null || km0VarD3.u()) {
                z2 = false;
                break;
            }
            i9++;
        }
        if (z2) {
            long j10 = this.r0.f;
            if (j10 != -9223372036854775807L) {
                jMax = Math.max(jMax, j2 - lw4.Q(j10));
            }
        }
        long j11 = j2 - jMax;
        xl0 xl0Var2 = this.r0;
        if (xl0Var2.d) {
            r26.g(xl0Var2.a != -9223372036854775807L);
            long jQ5 = (jQ2 - lw4.Q(this.r0.a)) - jMax;
            nc2 nc2Var = getMediaItem().c;
            long jE1 = lw4.e0(jQ5);
            long j12 = nc2Var.c;
            if (j12 != -9223372036854775807L) {
                jMin = Math.min(jE1, j12);
            } else {
                mc2 mc2Var = this.r0.j;
                if (mc2Var != null) {
                    long j13 = mc2Var.c;
                    if (j13 != -9223372036854775807L) {
                        jMin = Math.min(jE1, j13);
                    } else {
                        jMin = jE1;
                    }
                } else {
                    jMin = jE1;
                }
            }
            long jE2 = lw4.e0(jQ5 - j11);
            if (jE2 < j && jMin > j) {
                jE2 = j;
            }
            j3 = -9223372036854775807L;
            long j14 = this.r0.c;
            if (j14 != -9223372036854775807L) {
                jE2 = Math.min(jE2 + j14, jE1);
            }
            long jI = jE2;
            long j15 = nc2Var.b;
            if (j15 != -9223372036854775807L) {
                jI = lw4.i(j15, jI, jE1);
            } else {
                mc2 mc2Var2 = this.r0.j;
                if (mc2Var2 != null) {
                    long j16 = mc2Var2.b;
                    if (j16 != -9223372036854775807L) {
                        jI = lw4.i(j16, jI, jE1);
                    }
                }
            }
            long j17 = jI;
            long j18 = j17 > jMin ? j17 : jMin;
            long j19 = this.o0.a;
            if (j19 == -9223372036854775807L) {
                xl0 xl0Var3 = this.r0;
                mc2 mc2Var3 = xl0Var3.j;
                if (mc2Var3 != null) {
                    long j20 = mc2Var3.a;
                    if (j20 != -9223372036854775807L) {
                        j19 = j20;
                    } else {
                        j19 = xl0Var3.g;
                        if (j19 == -9223372036854775807L) {
                            j19 = this.Y;
                        }
                    }
                } else {
                    j19 = xl0Var3.g;
                    if (j19 == -9223372036854775807L) {
                        j19 = this.Y;
                    }
                }
            }
            if (j19 < j17) {
                j19 = j17;
            }
            long j21 = this.Z;
            long jI2 = j19 > j18 ? lw4.i(lw4.e0(jQ5 - Math.min(j21, j11 / 2)), j17, j18) : j19;
            z3 = z2;
            long j22 = j18;
            float f3 = nc2Var.d;
            if (f3 == -3.4028235E38f) {
                mc2 mc2Var4 = this.r0.j;
                f3 = mc2Var4 != null ? mc2Var4.d : -3.4028235E38f;
            }
            float f4 = nc2Var.e;
            if (f4 == -3.4028235E38f) {
                mc2 mc2Var5 = this.r0.j;
                f4 = mc2Var5 != null ? mc2Var5.e : -3.4028235E38f;
            }
            if (f3 == -3.4028235E38f && f4 == -3.4028235E38f) {
                mc2 mc2Var6 = this.r0.j;
                if (mc2Var6 == null || mc2Var6.a == -9223372036854775807L) {
                    f2 = 1.0f;
                    f = 1.0f;
                }
                mc2 mc2Var7 = new mc2();
                mc2Var7.a = jI2;
                mc2Var7.b = j17;
                mc2Var7.c = j22;
                mc2Var7.d = f2;
                mc2Var7.e = f;
                this.o0 = new nc2(mc2Var7);
                jE0 = lw4.e0(jMax) + this.r0.a;
                jQ = jQ5 - lw4.Q(this.o0.a);
                jMin2 = Math.min(j21, j11 / 2);
                if (jQ < jMin2) {
                    j5 = jMin2;
                    j4 = jE0;
                } else {
                    j4 = jE0;
                    j5 = jQ;
                }
            }
            f2 = f3;
            f = f4;
            mc2 mc2Var8 = new mc2();
            mc2Var8.a = jI2;
            mc2Var8.b = j17;
            mc2Var8.c = j22;
            mc2Var8.d = f2;
            mc2Var8.e = f;
            this.o0 = new nc2(mc2Var8);
            jE0 = lw4.e0(jMax) + this.r0.a;
            jQ = jQ5 - lw4.Q(this.o0.a);
            jMin2 = Math.min(j21, j11 / 2);
            if (jQ < jMin2) {
                j5 = jMin2;
                j4 = jE0;
            } else {
                j4 = jE0;
                j5 = jQ;
            }
        } else {
            z3 = z2;
            j3 = -9223372036854775807L;
            j4 = -9223372036854775807L;
            j5 = j;
        }
        long jQ6 = jMax - lw4.Q(ay2VarB.b);
        xl0 xl0Var4 = this.r0;
        refreshSourceInfo(new fm0(xl0Var4.a, j4, this.v0, this.y0, jQ6, j11, j5, xl0Var4, getMediaItem(), this.r0.d ? this.o0 : null));
        if (this.R) {
            return;
        }
        Handler handler = this.n0;
        dm0 dm0Var = this.g0;
        handler.removeCallbacks(dm0Var);
        if (z3) {
            Handler handler2 = this.n0;
            xl0 xl0Var5 = this.r0;
            long jX = lw4.x(this.v0);
            int size2 = xl0Var5.m.size() - 1;
            ay2 ay2VarB3 = xl0Var5.b(size2);
            long j23 = ay2VarB3.b;
            List list5 = ay2VarB3.c;
            long jQ7 = lw4.Q(j23);
            long jD4 = xl0Var5.d(size2);
            long jQ8 = lw4.Q(jX);
            long jQ9 = lw4.Q(xl0Var5.a);
            long jQ10 = lw4.Q(5000L);
            int i10 = 0;
            while (i10 < list5.size()) {
                List list6 = ((g8) list5.get(i10)).c;
                if (list6.isEmpty()) {
                    i = i10;
                } else {
                    i = i10;
                    km0 km0VarD4 = ((bk3) list6.get(0)).d();
                    if (km0VarD4 != null) {
                        long jH = (km0VarD4.h(jD4, jQ8) + (jQ9 + jQ7)) - jQ8;
                        if (jH < jQ10 - 100000 || (jH > jQ10 && jH < jQ10 + 100000)) {
                            jQ10 = jH;
                        }
                    }
                }
                i10 = i + 1;
            }
            handler2.postDelayed(dm0Var, jj5.c(jQ10, 1000L, RoundingMode.CEILING));
        }
        if (this.s0) {
            r();
            return;
        }
        if (z) {
            xl0 xl0Var6 = this.r0;
            if (xl0Var6.d) {
                long j24 = xl0Var6.e;
                if (j24 != j3) {
                    this.n0.postDelayed(this.f0, Math.max(j, (this.t0 + (j24 == j ? 5000L : j24)) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    public final void r() {
        Uri uri;
        this.n0.removeCallbacks(this.f0);
        if (this.k0.c()) {
            return;
        }
        if (this.k0.d()) {
            this.s0 = true;
            return;
        }
        synchronized (this.d0) {
            uri = this.p0;
        }
        this.s0 = false;
        px2 px2Var = new px2(this.j0, uri, 4, this.b0);
        this.k0.f(px2Var, this.c0, this.W.m(4));
        this.a0.j(new r52(px2Var.R, px2Var.S), px2Var.T, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // defpackage.cj2
    public final void releasePeriod(jd2 jd2Var) {
        cm0 cm0Var = (cm0) jd2Var;
        a73 a73Var = cm0Var.d0;
        a73Var.Z = true;
        a73Var.U.removeCallbacksAndMessages(null);
        for (u90 u90Var : cm0Var.i0) {
            u90Var.y(cm0Var);
        }
        cm0Var.h0 = null;
        this.e0.remove(cm0Var.R);
    }

    @Override // defpackage.fs
    public final void releaseSourceInternal() {
        this.s0 = false;
        this.j0 = null;
        a62 a62Var = this.k0;
        if (a62Var != null) {
            a62Var.e(null);
            this.k0 = null;
        }
        this.t0 = 0L;
        this.u0 = 0L;
        this.p0 = this.q0;
        this.m0 = null;
        Handler handler = this.n0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.n0 = null;
        }
        this.v0 = -9223372036854775807L;
        this.w0 = 0;
        this.x0 = -9223372036854775807L;
        this.e0.clear();
        r74 r74Var = this.X;
        ((HashMap) r74Var.S).clear();
        ((HashMap) r74Var.T).clear();
        ((HashMap) r74Var.U).clear();
        this.V.release();
    }

    @Override // defpackage.cj2
    public final synchronized void updateMediaItem(tc2 tc2Var) {
        this.z0 = tc2Var;
    }
}
