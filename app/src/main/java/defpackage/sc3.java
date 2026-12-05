package defpackage;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sc3 implements jd2, w71, u52, y52, lo3 {
    public static final Map F0;
    public static final mc1 G0;
    public boolean B0;
    public int C0;
    public boolean D0;
    public boolean E0;
    public final Uri R;
    public final bn0 S;
    public final uy0 T;
    public final q52 U;
    public final fj2 V;
    public final qy0 W;
    public final vc3 X;
    public final p9 Y;
    public final String Z;
    public final long a0;
    public final long b0;
    public final l65 d0;
    public id2 i0;
    public jr1 j0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public r74 q0;
    public vq3 r0;
    public long s0;
    public boolean t0;
    public boolean v0;
    public boolean w0;
    public int x0;
    public boolean y0;
    public long z0;
    public final a62 c0 = new a62("ProgressiveMediaPeriod");
    public final dg0 e0 = new dg0();
    public final nc3 f0 = new nc3(this, 1);
    public final nc3 g0 = new nc3(this, 2);
    public final Handler h0 = lw4.l(null);
    public rc3[] l0 = new rc3[0];
    public mo3[] k0 = new mo3[0];
    public long A0 = -9223372036854775807L;
    public int u0 = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        F0 = Collections.unmodifiableMap(map);
        lc1 lc1Var = new lc1();
        lc1Var.a = "icy";
        lc1Var.l = nl2.n("application/x-icy");
        G0 = new mc1(lc1Var);
    }

    public sc3(Uri uri, bn0 bn0Var, l65 l65Var, uy0 uy0Var, qy0 qy0Var, q52 q52Var, fj2 fj2Var, vc3 vc3Var, p9 p9Var, String str, int i, long j) {
        this.R = uri;
        this.S = bn0Var;
        this.T = uy0Var;
        this.W = qy0Var;
        this.U = q52Var;
        this.V = fj2Var;
        this.X = vc3Var;
        this.Y = p9Var;
        this.Z = str;
        this.a0 = i;
        this.d0 = l65Var;
        this.b0 = j;
    }

    @Override // defpackage.w71
    public final void A(vq3 vq3Var) {
        this.h0.post(new mz0(this, vq3Var, 25));
    }

    public final boolean B() {
        return this.w0 || s();
    }

    @Override // defpackage.lo3
    public final void a() {
        this.h0.post(this.f0);
    }

    @Override // defpackage.y52
    public final void b() {
        for (mo3 mo3Var : this.k0) {
            mo3Var.w(true);
            ny0 ny0Var = mo3Var.h;
            if (ny0Var != null) {
                ny0Var.d(mo3Var.e);
                mo3Var.h = null;
                mo3Var.g = null;
            }
        }
        l65 l65Var = this.d0;
        u71 u71Var = (u71) l65Var.T;
        if (u71Var != null) {
            u71Var.release();
            l65Var.T = null;
        }
        l65Var.U = null;
    }

    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) {
        p71 p71Var;
        f();
        r74 r74Var = this.q0;
        bj4 bj4Var = (bj4) r74Var.S;
        boolean[] zArr3 = (boolean[]) r74Var.U;
        int i = this.x0;
        int i2 = 0;
        for (int i3 = 0; i3 < p71VarArr.length; i3++) {
            no3 no3Var = no3VarArr[i3];
            if (no3Var != null && (p71VarArr[i3] == null || !zArr[i3])) {
                int i4 = ((qc3) no3Var).R;
                r26.g(zArr3[i4]);
                this.x0--;
                zArr3[i4] = false;
                no3VarArr[i3] = null;
            }
        }
        boolean z = !this.v0 ? j == 0 || this.p0 : i != 0;
        for (int i5 = 0; i5 < p71VarArr.length; i5++) {
            if (no3VarArr[i5] == null && (p71Var = p71VarArr[i5]) != null) {
                r26.g(p71Var.length() == 1);
                r26.g(p71Var.j(0) == 0);
                int iB = bj4Var.b(p71Var.c());
                r26.g(!zArr3[iB]);
                this.x0++;
                zArr3[iB] = true;
                no3VarArr[i5] = new qc3(this, iB);
                zArr2[i5] = true;
                if (!z) {
                    mo3 mo3Var = this.k0[iB];
                    z = (mo3Var.m() == 0 || mo3Var.y(j, true)) ? false : true;
                }
            }
        }
        if (this.x0 == 0) {
            this.B0 = false;
            this.w0 = false;
            a62 a62Var = this.c0;
            if (a62Var.d()) {
                mo3[] mo3VarArr = this.k0;
                int length = mo3VarArr.length;
                while (i2 < length) {
                    mo3VarArr[i2].g();
                    i2++;
                }
                a62Var.b();
            } else {
                this.D0 = false;
                for (mo3 mo3Var2 : this.k0) {
                    mo3Var2.w(false);
                }
            }
        } else if (z) {
            j = i(j);
            while (i2 < no3VarArr.length) {
                if (no3VarArr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.v0 = true;
        return j;
    }

    @Override // defpackage.zr3
    public final long d() {
        return q();
    }

    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        f();
        if (!this.r0.e()) {
            return 0L;
        }
        uq3 uq3VarI = this.r0.i(j);
        return wq3Var.a(j, uq3VarI.a.a, uq3VarI.b.a);
    }

    public final void f() {
        r26.g(this.n0);
        this.q0.getClass();
        this.r0.getClass();
    }

    @Override // defpackage.jd2
    public final void g() throws IOException {
        int iM = this.U.m(this.u0);
        a62 a62Var = this.c0;
        IOException iOException = a62Var.c;
        if (iOException != null) {
            throw iOException;
        }
        w52 w52Var = a62Var.b;
        if (w52Var != null) {
            if (iM == Integer.MIN_VALUE) {
                iM = w52Var.R;
            }
            IOException iOException2 = w52Var.V;
            if (iOException2 != null && w52Var.W > iM) {
                throw iOException2;
            }
        }
        if (this.D0 && !this.n0) {
            throw nx2.a(null, "Loading finished before preparation is complete.");
        }
    }

    @Override // defpackage.zr3
    public final boolean h() {
        boolean z;
        if (!this.c0.d()) {
            return false;
        }
        dg0 dg0Var = this.e0;
        synchronized (dg0Var) {
            z = dg0Var.a;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070 A[LOOP:1: B:35:0x006e->B:36:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085 A[LOOP:2: B:40:0x0083->B:41:0x0085, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x006b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x007c, please report this as an issue */
    @Override // defpackage.jd2
    public final long i(long j) {
        int i;
        boolean z;
        f();
        boolean[] zArr = (boolean[]) this.q0.T;
        if (!this.r0.e()) {
            j = 0;
        }
        this.w0 = false;
        this.z0 = j;
        if (s()) {
            this.A0 = j;
            return j;
        }
        int i2 = this.u0;
        a62 a62Var = this.c0;
        if (i2 == 7 || !(this.D0 || a62Var.d())) {
            this.B0 = false;
            this.A0 = j;
            this.D0 = false;
            if (a62Var.d()) {
                for (mo3 mo3Var : this.k0) {
                    mo3Var.g();
                }
                a62Var.b();
                return j;
            }
            a62Var.c = null;
            for (mo3 mo3Var2 : this.k0) {
                mo3Var2.w(false);
            }
        } else {
            int length = this.k0.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z = true;
                    break;
                }
                mo3 mo3Var3 = this.k0[i3];
                if (!(this.p0 ? mo3Var3.x(mo3Var3.q) : mo3Var3.y(j, false)) && (zArr[i3] || !this.o0)) {
                    z = false;
                    break;
                }
                i3++;
            }
            if (!z) {
                this.B0 = false;
                this.A0 = j;
                this.D0 = false;
                if (a62Var.d()) {
                    while (i < r2) {
                        mo3Var.g();
                    }
                    a62Var.b();
                    return j;
                }
                a62Var.c = null;
                while (i < r2) {
                    mo3Var2.w(false);
                }
            }
        }
        return j;
    }

    @Override // defpackage.jd2
    public final void j(long j) throws Throwable {
        if (this.p0) {
            return;
        }
        f();
        if (s()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.q0.U;
        int length = this.k0.length;
        for (int i = 0; i < length; i++) {
            this.k0[i].f(j, zArr[i]);
        }
    }

    public final int k() {
        int i = 0;
        for (mo3 mo3Var : this.k0) {
            i += mo3Var.q + mo3Var.p;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long l(boolean z) {
        mo3 mo3Var;
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.k0.length; i++) {
            if (z) {
                mo3Var = this.k0[i];
                synchronized (mo3Var) {
                    jMax = Math.max(jMax, mo3Var.v);
                }
            } else {
                r74 r74Var = this.q0;
                r74Var.getClass();
                if (((boolean[]) r74Var.U)[i]) {
                    mo3Var = this.k0[i];
                    synchronized (mo3Var) {
                    }
                    jMax = Math.max(jMax, mo3Var.v);
                } else {
                    continue;
                }
            }
        }
        return jMax;
    }

    @Override // defpackage.jd2
    public final long m() {
        if (!this.w0) {
            return -9223372036854775807L;
        }
        if (!this.D0 && k() <= this.C0) {
            return -9223372036854775807L;
        }
        this.w0 = false;
        return this.z0;
    }

    @Override // defpackage.jd2
    public final void n(id2 id2Var, long j) {
        this.i0 = id2Var;
        this.e0.c();
        y();
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        f();
        return (bj4) this.q0.S;
    }

    @Override // defpackage.u52
    public final void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
        pc3 pc3Var = (pc3) x52Var;
        k04 k04Var = pc3Var.T;
        r52 r52Var = new r52(pc3Var.R, k04Var.T, k04Var.U, j2, k04Var.S);
        this.U.getClass();
        this.V.c(r52Var, 1, -1, null, 0, null, pc3Var.a0, this.s0);
        if (z) {
            return;
        }
        for (mo3 mo3Var : this.k0) {
            mo3Var.w(false);
        }
        if (this.x0 > 0) {
            id2 id2Var = this.i0;
            id2Var.getClass();
            id2Var.s(this);
        }
    }

    @Override // defpackage.u52
    public final void onLoadCompleted(x52 x52Var, long j, long j2) {
        vq3 vq3Var;
        pc3 pc3Var = (pc3) x52Var;
        if (this.s0 == -9223372036854775807L && (vq3Var = this.r0) != null) {
            boolean zE = vq3Var.e();
            long jL = l(true);
            long j3 = jL == Long.MIN_VALUE ? 0L : jL + ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS;
            this.s0 = j3;
            this.X.l(j3, zE, this.t0);
        }
        k04 k04Var = pc3Var.T;
        r52 r52Var = new r52(pc3Var.R, k04Var.T, k04Var.U, j2, k04Var.S);
        this.U.getClass();
        this.V.e(r52Var, 1, -1, null, 0, null, pc3Var.a0, this.s0);
        this.D0 = true;
        id2 id2Var = this.i0;
        id2Var.getClass();
        id2Var.s(this);
    }

    @Override // defpackage.u52
    public final v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        v52 v52Var;
        vq3 vq3Var;
        pc3 pc3Var = (pc3) x52Var;
        k04 k04Var = pc3Var.T;
        r52 r52Var = new r52(pc3Var.R, k04Var.T, k04Var.U, j2, k04Var.S);
        lw4.e0(pc3Var.a0);
        lw4.e0(this.s0);
        long j3 = this.U.j(new jf4(iOException, i, 7));
        if (j3 == -9223372036854775807L) {
            v52Var = a62.f;
        } else {
            int iK = k();
            int i2 = iK > this.C0 ? 1 : 0;
            if (this.y0 || !((vq3Var = this.r0) == null || vq3Var.k() == -9223372036854775807L)) {
                this.C0 = iK;
            } else if (!this.n0 || B()) {
                this.w0 = this.n0;
                this.z0 = 0L;
                this.C0 = 0;
                for (mo3 mo3Var : this.k0) {
                    mo3Var.w(false);
                }
                pc3Var.X.a = 0L;
                pc3Var.a0 = 0L;
                pc3Var.Z = true;
                pc3Var.d0 = false;
            } else {
                this.B0 = true;
                v52Var = a62.e;
            }
            v52Var = new v52(i2, j3);
        }
        this.V.g(r52Var, 1, -1, null, 0, null, pc3Var.a0, this.s0, iOException, !v52Var.a());
        return v52Var;
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        if (this.D0) {
            return false;
        }
        a62 a62Var = this.c0;
        if (a62Var.c() || this.B0) {
            return false;
        }
        if (this.n0 && this.x0 == 0) {
            return false;
        }
        boolean zC = this.e0.c();
        if (a62Var.d()) {
            return zC;
        }
        y();
        return true;
    }

    @Override // defpackage.zr3
    public final long q() {
        long jL;
        boolean z;
        long j;
        f();
        if (this.D0 || this.x0 == 0) {
            return Long.MIN_VALUE;
        }
        if (s()) {
            return this.A0;
        }
        if (this.o0) {
            int length = this.k0.length;
            jL = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                r74 r74Var = this.q0;
                if (((boolean[]) r74Var.T)[i] && ((boolean[]) r74Var.U)[i]) {
                    mo3 mo3Var = this.k0[i];
                    synchronized (mo3Var) {
                        z = mo3Var.w;
                    }
                    if (z) {
                        continue;
                    } else {
                        mo3 mo3Var2 = this.k0[i];
                        synchronized (mo3Var2) {
                            j = mo3Var2.v;
                        }
                        jL = Math.min(jL, j);
                    }
                }
            }
        } else {
            jL = Long.MAX_VALUE;
        }
        if (jL == Long.MAX_VALUE) {
            jL = l(false);
        }
        return jL == Long.MIN_VALUE ? this.z0 : jL;
    }

    @Override // defpackage.w71
    public final void r() {
        this.m0 = true;
        this.h0.post(this.f0);
    }

    public final boolean s() {
        return this.A0 != -9223372036854775807L;
    }

    public final void u() {
        long j;
        if (this.E0 || this.n0 || !this.m0 || this.r0 == null) {
            return;
        }
        for (mo3 mo3Var : this.k0) {
            if (mo3Var.p() == null) {
                return;
            }
        }
        this.e0.b();
        int length = this.k0.length;
        aj4[] aj4VarArr = new aj4[length];
        boolean[] zArr = new boolean[length];
        int i = 0;
        while (true) {
            j = this.b0;
            if (i >= length) {
                break;
            }
            mc1 mc1VarP = this.k0[i].p();
            mc1VarP.getClass();
            String str = mc1VarP.m;
            boolean zJ = nl2.j(str);
            boolean z = zJ || nl2.m(str);
            zArr[i] = z;
            this.o0 = z | this.o0;
            this.p0 = j != -9223372036854775807L && length == 1 && nl2.k(str);
            jr1 jr1Var = this.j0;
            if (jr1Var != null) {
                int i2 = jr1Var.R;
                if (zJ || this.l0[i].b) {
                    zk2 zk2Var = mc1VarP.k;
                    zk2 zk2Var2 = zk2Var == null ? new zk2(jr1Var) : zk2Var.d(jr1Var);
                    lc1 lc1VarA = mc1VarP.a();
                    lc1VarA.j = zk2Var2;
                    mc1VarP = new mc1(lc1VarA);
                }
                if (zJ && mc1VarP.g == -1 && mc1VarP.h == -1 && i2 != -1) {
                    lc1 lc1VarA2 = mc1VarP.a();
                    lc1VarA2.g = i2;
                    mc1VarP = new mc1(lc1VarA2);
                }
            }
            int iE = this.T.e(mc1VarP);
            lc1 lc1VarA3 = mc1VarP.a();
            lc1VarA3.I = iE;
            aj4VarArr[i] = new aj4(Integer.toString(i), new mc1(lc1VarA3));
            i++;
        }
        this.q0 = new r74(new bj4(aj4VarArr), zArr);
        if (this.p0 && this.s0 == -9223372036854775807L) {
            this.s0 = j;
            this.r0 = new oc3(this, this.r0);
        }
        this.X.l(this.s0, this.r0.e(), this.t0);
        this.n0 = true;
        id2 id2Var = this.i0;
        id2Var.getClass();
        id2Var.f(this);
    }

    public final void v(int i) {
        f();
        r74 r74Var = this.q0;
        boolean[] zArr = (boolean[]) r74Var.V;
        if (zArr[i]) {
            return;
        }
        mc1 mc1Var = ((bj4) r74Var.S).a(i).d[0];
        this.V.a(nl2.h(mc1Var.m), mc1Var, 0, null, this.z0);
        zArr[i] = true;
    }

    public final void w(int i) {
        f();
        boolean[] zArr = (boolean[]) this.q0.T;
        if (this.B0 && zArr[i] && !this.k0[i].q(false)) {
            this.A0 = 0L;
            this.B0 = false;
            this.w0 = true;
            this.z0 = 0L;
            this.C0 = 0;
            for (mo3 mo3Var : this.k0) {
                mo3Var.w(false);
            }
            id2 id2Var = this.i0;
            id2Var.getClass();
            id2Var.s(this);
        }
    }

    public final dj4 x(rc3 rc3Var) {
        int length = this.k0.length;
        for (int i = 0; i < length; i++) {
            if (rc3Var.equals(this.l0[i])) {
                return this.k0[i];
            }
        }
        if (this.m0) {
            qi5.g("Extractor added new track (id=" + rc3Var.a + ") after finishing tracks.");
            return new sv0();
        }
        uy0 uy0Var = this.T;
        uy0Var.getClass();
        qy0 qy0Var = this.W;
        qy0Var.getClass();
        mo3 mo3Var = new mo3(this.Y, uy0Var, qy0Var);
        mo3Var.f = this;
        int i2 = length + 1;
        rc3[] rc3VarArr = (rc3[]) Arrays.copyOf(this.l0, i2);
        rc3VarArr[length] = rc3Var;
        int i3 = lw4.a;
        this.l0 = rc3VarArr;
        mo3[] mo3VarArr = (mo3[]) Arrays.copyOf(this.k0, i2);
        mo3VarArr[length] = mo3Var;
        this.k0 = mo3VarArr;
        return mo3Var;
    }

    public final void y() {
        pc3 pc3Var = new pc3(this, this.R, this.S, this.d0, this, this.e0);
        if (this.n0) {
            r26.g(s());
            long j = this.s0;
            if (j != -9223372036854775807L && this.A0 > j) {
                this.D0 = true;
                this.A0 = -9223372036854775807L;
                return;
            }
            vq3 vq3Var = this.r0;
            vq3Var.getClass();
            long j2 = vq3Var.i(this.A0).a.b;
            long j3 = this.A0;
            pc3Var.X.a = j2;
            pc3Var.a0 = j3;
            pc3Var.Z = true;
            pc3Var.d0 = false;
            for (mo3 mo3Var : this.k0) {
                mo3Var.t = this.A0;
            }
            this.A0 = -9223372036854775807L;
        }
        this.C0 = k();
        this.c0.f(pc3Var, this, this.U.m(this.u0));
        this.V.j(new r52(pc3Var.R, pc3Var.b0), 1, -1, null, 0, null, pc3Var.a0, this.s0);
    }

    @Override // defpackage.w71
    public final dj4 z(int i, int i2) {
        return x(new rc3(i, false));
    }

    @Override // defpackage.zr3
    public final void t(long j) {
    }
}
