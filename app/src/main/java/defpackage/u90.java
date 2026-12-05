package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u90 implements no3, zr3, u52, y52 {
    public final int R;
    public final int[] S;
    public final mc1[] T;
    public final boolean[] U;
    public final wp0 V;
    public final cm0 W;
    public final fj2 X;
    public final q52 Y;
    public final a62 Z = new a62("ChunkSampleStream");
    public final ka a0 = new ka();
    public final ArrayList b0;
    public final List c0;
    public final mo3 d0;
    public final mo3[] e0;
    public final sp5 f0;
    public o90 g0;
    public mc1 h0;
    public t90 i0;
    public long j0;
    public long k0;
    public int l0;
    public ds m0;
    public boolean n0;

    public u90(int i, int[] iArr, mc1[] mc1VarArr, wp0 wp0Var, cm0 cm0Var, p9 p9Var, long j, uy0 uy0Var, qy0 qy0Var, q52 q52Var, fj2 fj2Var) {
        this.R = i;
        this.S = iArr;
        this.T = mc1VarArr;
        this.V = wp0Var;
        this.W = cm0Var;
        this.X = fj2Var;
        this.Y = q52Var;
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.c0 = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.e0 = new mo3[length];
        this.U = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        mo3[] mo3VarArr = new mo3[i2];
        uy0Var.getClass();
        qy0Var.getClass();
        mo3 mo3Var = new mo3(p9Var, uy0Var, qy0Var);
        this.d0 = mo3Var;
        int i3 = 0;
        iArr2[0] = i;
        mo3VarArr[0] = mo3Var;
        while (i3 < length) {
            mo3 mo3Var2 = new mo3(p9Var, null, null);
            this.e0[i3] = mo3Var2;
            int i4 = i3 + 1;
            mo3VarArr[i4] = mo3Var2;
            iArr2[i4] = this.S[i3];
            i3 = i4;
        }
        this.f0 = new sp5(iArr2, mo3VarArr);
        this.j0 = j;
        this.k0 = j;
    }

    @Override // defpackage.no3
    public final void a() throws IOException {
        a62 a62Var = this.Z;
        a62Var.a();
        this.d0.s();
        if (a62Var.d()) {
            return;
        }
        wp0 wp0Var = this.V;
        rt rtVar = wp0Var.m;
        if (rtVar != null) {
            throw rtVar;
        }
        wp0Var.a.a();
    }

    @Override // defpackage.y52
    public final void b() {
        mo3 mo3Var = this.d0;
        mo3Var.w(true);
        ny0 ny0Var = mo3Var.h;
        if (ny0Var != null) {
            ny0Var.d(mo3Var.e);
            mo3Var.h = null;
            mo3Var.g = null;
        }
        for (mo3 mo3Var2 : this.e0) {
            mo3Var2.w(true);
            ny0 ny0Var2 = mo3Var2.h;
            if (ny0Var2 != null) {
                ny0Var2.d(mo3Var2.e);
                mo3Var2.h = null;
                mo3Var2.g = null;
            }
        }
        for (up0 up0Var : this.V.i) {
            p90 p90Var = up0Var.a;
            if (p90Var != null) {
                ((cy) p90Var).R.release();
            }
        }
        t90 t90Var = this.i0;
        if (t90Var != null) {
            cm0 cm0Var = (cm0) t90Var;
            synchronized (cm0Var) {
                z63 z63Var = (z63) cm0Var.e0.remove(this);
                if (z63Var != null) {
                    mo3 mo3Var3 = z63Var.a;
                    mo3Var3.w(true);
                    ny0 ny0Var3 = mo3Var3.h;
                    if (ny0Var3 != null) {
                        ny0Var3.d(mo3Var3.e);
                        mo3Var3.h = null;
                        mo3Var3.g = null;
                    }
                }
            }
        }
    }

    @Override // defpackage.zr3
    public final long d() {
        if (v()) {
            return this.j0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return s().Y;
    }

    @Override // defpackage.no3
    public final boolean f() {
        return !v() && this.d0.q(this.n0);
    }

    @Override // defpackage.zr3
    public final boolean h() {
        return this.Z.d();
    }

    @Override // defpackage.no3
    public final int k(long j) throws Throwable {
        if (v()) {
            return 0;
        }
        boolean z = this.n0;
        mo3 mo3Var = this.d0;
        int iO = mo3Var.o(j, z);
        ds dsVar = this.m0;
        if (dsVar != null) {
            iO = Math.min(iO, dsVar.c(0) - mo3Var.m());
        }
        mo3Var.z(iO);
        w();
        return iO;
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        if (v()) {
            return -3;
        }
        ds dsVar = this.m0;
        mo3 mo3Var = this.d0;
        if (dsVar != null && dsVar.c(0) <= mo3Var.m()) {
            return -3;
        }
        w();
        return mo3Var.v(rt0Var, io0Var, i, this.n0);
    }

    @Override // defpackage.u52
    public final void onLoadCanceled(x52 x52Var, long j, long j2, boolean z) {
        o90 o90Var = (o90) x52Var;
        this.g0 = null;
        this.m0 = null;
        long j3 = o90Var.R;
        k04 k04Var = o90Var.Z;
        r52 r52Var = new r52(j3, k04Var.T, k04Var.U, j2, k04Var.S);
        this.Y.getClass();
        this.X.c(r52Var, o90Var.T, this.R, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
        if (z) {
            return;
        }
        if (v()) {
            this.d0.w(false);
            for (mo3 mo3Var : this.e0) {
                mo3Var.w(false);
            }
        } else if (o90Var instanceof ds) {
            ArrayList arrayList = this.b0;
            r(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.j0 = this.k0;
            }
        }
        this.W.s(this);
    }

    @Override // defpackage.u52
    public final void onLoadCompleted(x52 x52Var, long j, long j2) {
        o90 o90Var = (o90) x52Var;
        this.g0 = null;
        wp0 wp0Var = this.V;
        up0[] up0VarArr = wp0Var.i;
        if (o90Var instanceof ku1) {
            int iE = wp0Var.j.e(((ku1) o90Var).U);
            up0 up0Var = up0VarArr[iE];
            if (up0Var.d == null) {
                p90 p90Var = up0Var.a;
                r26.h(p90Var);
                vq3 vq3Var = ((cy) p90Var).Y;
                q90 q90Var = vq3Var instanceof q90 ? (q90) vq3Var : null;
                if (q90Var != null) {
                    bk3 bk3Var = up0Var.b;
                    up0VarArr[iE] = new up0(up0Var.e, bk3Var, up0Var.c, up0Var.a, up0Var.f, new c90(q90Var, bk3Var.T, 1));
                }
            }
        }
        z63 z63Var = wp0Var.h;
        if (z63Var != null) {
            long j3 = z63Var.d;
            if (j3 == -9223372036854775807L || o90Var.Y > j3) {
                z63Var.d = o90Var.Y;
            }
            z63Var.e.X = true;
        }
        long j4 = o90Var.R;
        k04 k04Var = o90Var.Z;
        r52 r52Var = new r52(j4, k04Var.T, k04Var.U, j2, k04Var.S);
        this.Y.getClass();
        this.X.e(r52Var, o90Var.T, this.R, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
        this.W.s(this);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023c  */
    /* JADX WARN: Code duplicated, block: B:101:0x023e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0248  */
    /* JADX WARN: Code duplicated, block: B:106:0x024f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0254  */
    /* JADX WARN: Code duplicated, block: B:110:0x0259  */
    /* JADX WARN: Code duplicated, block: B:112:0x0261  */
    /* JADX WARN: Code duplicated, block: B:113:0x0269  */
    /* JADX WARN: Code duplicated, block: B:116:0x028c  */
    /* JADX WARN: Code duplicated, block: B:120:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x0112  */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014b  */
    /* JADX WARN: Code duplicated, block: B:63:0x015c A[LOOP:1: B:61:0x0156->B:63:0x015c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0186 A[LOOP:2: B:65:0x0180->B:67:0x0186, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01af  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0209  */
    /* JADX WARN: Code duplicated, block: B:91:0x0217  */
    /* JADX WARN: Code duplicated, block: B:96:0x0232 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0234  */
    /* JADX WARN: Code duplicated, block: B:98:0x0236  */
    @Override // defpackage.u52
    public final v52 onLoadError(x52 x52Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        boolean z2;
        et etVar;
        et etVarQ0;
        p71 p71Var;
        st1 st1Var;
        boolean z3;
        long jElapsedRealtime;
        ArrayList arrayList;
        int length;
        r52 r52Var;
        int i2;
        int i3;
        HashSet hashSet;
        int i4;
        o52 o52Var;
        HashSet hashSet2;
        ArrayList arrayListV;
        q52 q52Var;
        int i5;
        p52 p52VarO;
        long j3;
        int i6;
        boolean z4;
        long jElapsedRealtime2;
        String str;
        HashMap map;
        long jMax;
        int i7;
        boolean zP;
        Integer numValueOf;
        HashMap map2;
        v52 v52Var;
        q52 q52Var2;
        boolean zA;
        long j4;
        boolean z5;
        o90 o90Var = (o90) x52Var;
        k04 k04Var = o90Var.Z;
        mc1 mc1Var = o90Var.U;
        long j5 = o90Var.X;
        long j6 = k04Var.S;
        boolean z6 = o90Var instanceof ds;
        ArrayList arrayList2 = this.b0;
        int size = arrayList2.size() - 1;
        if (j6 != 0 && z6 && u(size)) {
            z = false;
            z2 = false;
        } else {
            z = true;
            z2 = false;
        }
        boolean z7 = z2;
        long j7 = o90Var.R;
        k04 k04Var2 = o90Var.Z;
        r52 r52Var2 = new r52(j7, k04Var2.T, k04Var2.U, j2, j6);
        lw4.e0(j5);
        lw4.e0(o90Var.Y);
        jf4 jf4Var = new jf4(iOException, i, 7);
        wp0 wp0Var = this.V;
        up0[] up0VarArr = wp0Var.i;
        r74 r74Var = wp0Var.b;
        q52 q52Var3 = this.Y;
        if (z) {
            z63 z63Var = wp0Var.h;
            if (z63Var != null) {
                long j8 = z63Var.d;
                boolean z8 = j8 != -9223372036854775807L && j8 < j5;
                a73 a73Var = z63Var.e;
                if (a73Var.W.d) {
                    if (!a73Var.Y) {
                        if (z8) {
                            if (a73Var.X) {
                                a73Var.Y = true;
                                a73Var.X = false;
                                jm0 jm0Var = a73Var.S.R;
                                jm0Var.n0.removeCallbacks(jm0Var.g0);
                                jm0Var.r();
                            }
                        } else if (wp0Var.k.d && (o90Var instanceof ma2) && (iOException instanceof rp1) && ((rp1) iOException).V == 404) {
                            up0 up0Var = up0VarArr[wp0Var.j.e(mc1Var)];
                            long jD = up0Var.d();
                            if (jD == -1 || jD == 0) {
                                up0 up0Var2 = up0VarArr[wp0Var.j.e(mc1Var)];
                                bk3 bk3Var = up0Var2.b;
                                etVar = up0Var2.c;
                                etVarQ0 = r74Var.q0(bk3Var.S);
                                if (etVarQ0 != null) {
                                }
                                p71Var = wp0Var.j;
                                st1Var = up0Var2.b.S;
                                z3 = z;
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                arrayList = arrayList2;
                                length = p71Var.length();
                                r52Var = r52Var2;
                                i3 = 0;
                                for (i2 = 0; i2 < length; i2++) {
                                    if (p71Var.a(i2, jElapsedRealtime)) {
                                        i3++;
                                    }
                                }
                                hashSet = new HashSet();
                                for (i4 = 0; i4 < st1Var.size(); i4++) {
                                    hashSet.add(Integer.valueOf(((et) st1Var.get(i4)).c));
                                }
                                int size2 = hashSet.size();
                                hashSet2 = new HashSet();
                                arrayListV = r74Var.v(st1Var);
                                q52Var = q52Var3;
                                for (i5 = 0; i5 < arrayListV.size(); i5++) {
                                    hashSet2.add(Integer.valueOf(((et) arrayListV.get(i5)).c));
                                }
                                o52Var = new o52(size2, size2 - hashSet2.size(), length, i3);
                                if (o52Var.a(2)) {
                                    j3 = p52VarO.b;
                                    i6 = p52VarO.a;
                                    if (!o52Var.a(i6)) {
                                        z4 = true;
                                    } else if (i6 == 2) {
                                        p71 p71Var2 = wp0Var.j;
                                        zP = p71Var2.p(p71Var2.e(mc1Var), j3);
                                    } else {
                                        z4 = true;
                                        if (i6 == 1) {
                                            jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                            str = etVar.b;
                                            map = (HashMap) r74Var.S;
                                            if (map.containsKey(str)) {
                                                Long l = (Long) map.get(str);
                                                int i8 = lw4.a;
                                                jMax = Math.max(jElapsedRealtime2, l.longValue());
                                            } else {
                                                jMax = jElapsedRealtime2;
                                            }
                                            map.put(str, Long.valueOf(jMax));
                                            i7 = etVar.c;
                                            if (i7 != Integer.MIN_VALUE) {
                                                numValueOf = Integer.valueOf(i7);
                                                map2 = (HashMap) r74Var.T;
                                                if (map2.containsKey(numValueOf)) {
                                                    Long l2 = (Long) map2.get(numValueOf);
                                                    int i9 = lw4.a;
                                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, l2.longValue());
                                                }
                                                map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                            }
                                            zP = true;
                                        }
                                    }
                                    zP = false;
                                } else {
                                    j3 = p52VarO.b;
                                    i6 = p52VarO.a;
                                    if (!o52Var.a(i6)) {
                                        z4 = true;
                                    } else if (i6 == 2) {
                                        p71 p71Var3 = wp0Var.j;
                                        zP = p71Var3.p(p71Var3.e(mc1Var), j3);
                                    } else {
                                        z4 = true;
                                        if (i6 == 1) {
                                            jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                            str = etVar.b;
                                            map = (HashMap) r74Var.S;
                                            if (map.containsKey(str)) {
                                                Long l3 = (Long) map.get(str);
                                                int i10 = lw4.a;
                                                jMax = Math.max(jElapsedRealtime2, l3.longValue());
                                            } else {
                                                jMax = jElapsedRealtime2;
                                            }
                                            map.put(str, Long.valueOf(jMax));
                                            i7 = etVar.c;
                                            if (i7 != Integer.MIN_VALUE) {
                                                numValueOf = Integer.valueOf(i7);
                                                map2 = (HashMap) r74Var.T;
                                                if (map2.containsKey(numValueOf)) {
                                                    Long l4 = (Long) map2.get(numValueOf);
                                                    int i11 = lw4.a;
                                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, l4.longValue());
                                                }
                                                map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                            }
                                            zP = true;
                                        }
                                    }
                                    zP = false;
                                }
                            } else {
                                km0 km0Var = up0Var.d;
                                r26.h(km0Var);
                                if (((ma2) o90Var).a() > ((km0Var.v() + up0Var.f) + jD) - 1) {
                                    wp0Var.n = true;
                                } else {
                                    up0 up0Var3 = up0VarArr[wp0Var.j.e(mc1Var)];
                                    bk3 bk3Var2 = up0Var3.b;
                                    etVar = up0Var3.c;
                                    etVarQ0 = r74Var.q0(bk3Var2.S);
                                    if (etVarQ0 != null) {
                                    }
                                    p71Var = wp0Var.j;
                                    st1Var = up0Var3.b.S;
                                    z3 = z;
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                    arrayList = arrayList2;
                                    length = p71Var.length();
                                    r52Var = r52Var2;
                                    i3 = 0;
                                    while (i2 < length) {
                                        if (p71Var.a(i2, jElapsedRealtime)) {
                                            i3++;
                                        }
                                    }
                                    hashSet = new HashSet();
                                    while (i4 < st1Var.size()) {
                                        hashSet.add(Integer.valueOf(((et) st1Var.get(i4)).c));
                                    }
                                    int size3 = hashSet.size();
                                    hashSet2 = new HashSet();
                                    arrayListV = r74Var.v(st1Var);
                                    q52Var = q52Var3;
                                    while (i5 < arrayListV.size()) {
                                        hashSet2.add(Integer.valueOf(((et) arrayListV.get(i5)).c));
                                    }
                                    o52Var = new o52(size3, size3 - hashSet2.size(), length, i3);
                                    if (o52Var.a(2)) {
                                        j3 = p52VarO.b;
                                        i6 = p52VarO.a;
                                        if (!o52Var.a(i6)) {
                                            z4 = true;
                                        } else if (i6 == 2) {
                                            p71 p71Var4 = wp0Var.j;
                                            zP = p71Var4.p(p71Var4.e(mc1Var), j3);
                                        } else {
                                            z4 = true;
                                            if (i6 == 1) {
                                                jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                                str = etVar.b;
                                                map = (HashMap) r74Var.S;
                                                if (map.containsKey(str)) {
                                                    Long l5 = (Long) map.get(str);
                                                    int i12 = lw4.a;
                                                    jMax = Math.max(jElapsedRealtime2, l5.longValue());
                                                } else {
                                                    jMax = jElapsedRealtime2;
                                                }
                                                map.put(str, Long.valueOf(jMax));
                                                i7 = etVar.c;
                                                if (i7 != Integer.MIN_VALUE) {
                                                    numValueOf = Integer.valueOf(i7);
                                                    map2 = (HashMap) r74Var.T;
                                                    if (map2.containsKey(numValueOf)) {
                                                        Long l6 = (Long) map2.get(numValueOf);
                                                        int i13 = lw4.a;
                                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l6.longValue());
                                                    }
                                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                                }
                                                zP = true;
                                            }
                                        }
                                        zP = false;
                                    } else {
                                        j3 = p52VarO.b;
                                        i6 = p52VarO.a;
                                        if (!o52Var.a(i6)) {
                                            z4 = true;
                                        } else if (i6 == 2) {
                                            p71 p71Var5 = wp0Var.j;
                                            zP = p71Var5.p(p71Var5.e(mc1Var), j3);
                                        } else {
                                            z4 = true;
                                            if (i6 == 1) {
                                                jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                                str = etVar.b;
                                                map = (HashMap) r74Var.S;
                                                if (map.containsKey(str)) {
                                                    Long l7 = (Long) map.get(str);
                                                    int i14 = lw4.a;
                                                    jMax = Math.max(jElapsedRealtime2, l7.longValue());
                                                } else {
                                                    jMax = jElapsedRealtime2;
                                                }
                                                map.put(str, Long.valueOf(jMax));
                                                i7 = etVar.c;
                                                if (i7 != Integer.MIN_VALUE) {
                                                    numValueOf = Integer.valueOf(i7);
                                                    map2 = (HashMap) r74Var.T;
                                                    if (map2.containsKey(numValueOf)) {
                                                        Long l8 = (Long) map2.get(numValueOf);
                                                        int i15 = lw4.a;
                                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l8.longValue());
                                                    }
                                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                                }
                                                zP = true;
                                            }
                                        }
                                        zP = false;
                                    }
                                }
                            }
                        } else {
                            up0 up0Var4 = up0VarArr[wp0Var.j.e(mc1Var)];
                            bk3 bk3Var3 = up0Var4.b;
                            etVar = up0Var4.c;
                            etVarQ0 = r74Var.q0(bk3Var3.S);
                            if (etVarQ0 != null || etVar.equals(etVarQ0)) {
                                p71Var = wp0Var.j;
                                st1Var = up0Var4.b.S;
                                z3 = z;
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                arrayList = arrayList2;
                                length = p71Var.length();
                                r52Var = r52Var2;
                                i3 = 0;
                                while (i2 < length) {
                                    if (p71Var.a(i2, jElapsedRealtime)) {
                                        i3++;
                                    }
                                }
                                hashSet = new HashSet();
                                while (i4 < st1Var.size()) {
                                    hashSet.add(Integer.valueOf(((et) st1Var.get(i4)).c));
                                }
                                int size4 = hashSet.size();
                                hashSet2 = new HashSet();
                                arrayListV = r74Var.v(st1Var);
                                q52Var = q52Var3;
                                while (i5 < arrayListV.size()) {
                                    hashSet2.add(Integer.valueOf(((et) arrayListV.get(i5)).c));
                                }
                                o52Var = new o52(size4, size4 - hashSet2.size(), length, i3);
                                if ((o52Var.a(2) || o52Var.a(1)) && (p52VarO = ((im0) q52Var).o(o52Var, jf4Var)) != null) {
                                    j3 = p52VarO.b;
                                    i6 = p52VarO.a;
                                    if (!o52Var.a(i6)) {
                                        z4 = true;
                                    } else if (i6 == 2) {
                                        p71 p71Var6 = wp0Var.j;
                                        zP = p71Var6.p(p71Var6.e(mc1Var), j3);
                                    } else {
                                        z4 = true;
                                        if (i6 == 1) {
                                            jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                            str = etVar.b;
                                            map = (HashMap) r74Var.S;
                                            if (map.containsKey(str)) {
                                                Long l9 = (Long) map.get(str);
                                                int i16 = lw4.a;
                                                jMax = Math.max(jElapsedRealtime2, l9.longValue());
                                            } else {
                                                jMax = jElapsedRealtime2;
                                            }
                                            map.put(str, Long.valueOf(jMax));
                                            i7 = etVar.c;
                                            if (i7 != Integer.MIN_VALUE) {
                                                numValueOf = Integer.valueOf(i7);
                                                map2 = (HashMap) r74Var.T;
                                                if (map2.containsKey(numValueOf)) {
                                                    Long l10 = (Long) map2.get(numValueOf);
                                                    int i17 = lw4.a;
                                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, l10.longValue());
                                                }
                                                map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                            }
                                            zP = true;
                                        }
                                    }
                                    zP = false;
                                } else {
                                    z4 = true;
                                    zP = false;
                                }
                            }
                        }
                    }
                    arrayList = arrayList2;
                    z3 = z;
                    r52Var = r52Var2;
                    q52Var = q52Var3;
                    z4 = true;
                    zP = true;
                } else if (wp0Var.k.d) {
                    up0 up0Var5 = up0VarArr[wp0Var.j.e(mc1Var)];
                    bk3 bk3Var4 = up0Var5.b;
                    etVar = up0Var5.c;
                    etVarQ0 = r74Var.q0(bk3Var4.S);
                    if (etVarQ0 != null) {
                    }
                    p71Var = wp0Var.j;
                    st1Var = up0Var5.b.S;
                    z3 = z;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    arrayList = arrayList2;
                    length = p71Var.length();
                    r52Var = r52Var2;
                    i3 = 0;
                    while (i2 < length) {
                        if (p71Var.a(i2, jElapsedRealtime)) {
                            i3++;
                        }
                    }
                    hashSet = new HashSet();
                    while (i4 < st1Var.size()) {
                        hashSet.add(Integer.valueOf(((et) st1Var.get(i4)).c));
                    }
                    int size5 = hashSet.size();
                    hashSet2 = new HashSet();
                    arrayListV = r74Var.v(st1Var);
                    q52Var = q52Var3;
                    while (i5 < arrayListV.size()) {
                        hashSet2.add(Integer.valueOf(((et) arrayListV.get(i5)).c));
                    }
                    o52Var = new o52(size5, size5 - hashSet2.size(), length, i3);
                    if (o52Var.a(2)) {
                        j3 = p52VarO.b;
                        i6 = p52VarO.a;
                        if (!o52Var.a(i6)) {
                            z4 = true;
                        } else if (i6 == 2) {
                            p71 p71Var7 = wp0Var.j;
                            zP = p71Var7.p(p71Var7.e(mc1Var), j3);
                        } else {
                            z4 = true;
                            if (i6 == 1) {
                                jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                str = etVar.b;
                                map = (HashMap) r74Var.S;
                                if (map.containsKey(str)) {
                                    Long l11 = (Long) map.get(str);
                                    int i18 = lw4.a;
                                    jMax = Math.max(jElapsedRealtime2, l11.longValue());
                                } else {
                                    jMax = jElapsedRealtime2;
                                }
                                map.put(str, Long.valueOf(jMax));
                                i7 = etVar.c;
                                if (i7 != Integer.MIN_VALUE) {
                                    numValueOf = Integer.valueOf(i7);
                                    map2 = (HashMap) r74Var.T;
                                    if (map2.containsKey(numValueOf)) {
                                        Long l12 = (Long) map2.get(numValueOf);
                                        int i19 = lw4.a;
                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l12.longValue());
                                    }
                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                }
                                zP = true;
                            }
                        }
                        zP = false;
                    } else {
                        j3 = p52VarO.b;
                        i6 = p52VarO.a;
                        if (!o52Var.a(i6)) {
                            z4 = true;
                        } else if (i6 == 2) {
                            p71 p71Var8 = wp0Var.j;
                            zP = p71Var8.p(p71Var8.e(mc1Var), j3);
                        } else {
                            z4 = true;
                            if (i6 == 1) {
                                jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                str = etVar.b;
                                map = (HashMap) r74Var.S;
                                if (map.containsKey(str)) {
                                    Long l13 = (Long) map.get(str);
                                    int i110 = lw4.a;
                                    jMax = Math.max(jElapsedRealtime2, l13.longValue());
                                } else {
                                    jMax = jElapsedRealtime2;
                                }
                                map.put(str, Long.valueOf(jMax));
                                i7 = etVar.c;
                                if (i7 != Integer.MIN_VALUE) {
                                    numValueOf = Integer.valueOf(i7);
                                    map2 = (HashMap) r74Var.T;
                                    if (map2.containsKey(numValueOf)) {
                                        Long l14 = (Long) map2.get(numValueOf);
                                        int i111 = lw4.a;
                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l14.longValue());
                                    }
                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                }
                                zP = true;
                            }
                        }
                        zP = false;
                    }
                } else {
                    up0 up0Var6 = up0VarArr[wp0Var.j.e(mc1Var)];
                    bk3 bk3Var5 = up0Var6.b;
                    etVar = up0Var6.c;
                    etVarQ0 = r74Var.q0(bk3Var5.S);
                    if (etVarQ0 != null) {
                    }
                    p71Var = wp0Var.j;
                    st1Var = up0Var6.b.S;
                    z3 = z;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    arrayList = arrayList2;
                    length = p71Var.length();
                    r52Var = r52Var2;
                    i3 = 0;
                    while (i2 < length) {
                        if (p71Var.a(i2, jElapsedRealtime)) {
                            i3++;
                        }
                    }
                    hashSet = new HashSet();
                    while (i4 < st1Var.size()) {
                        hashSet.add(Integer.valueOf(((et) st1Var.get(i4)).c));
                    }
                    int size6 = hashSet.size();
                    hashSet2 = new HashSet();
                    arrayListV = r74Var.v(st1Var);
                    q52Var = q52Var3;
                    while (i5 < arrayListV.size()) {
                        hashSet2.add(Integer.valueOf(((et) arrayListV.get(i5)).c));
                    }
                    o52Var = new o52(size6, size6 - hashSet2.size(), length, i3);
                    if (o52Var.a(2)) {
                        j3 = p52VarO.b;
                        i6 = p52VarO.a;
                        if (!o52Var.a(i6)) {
                            z4 = true;
                        } else if (i6 == 2) {
                            p71 p71Var9 = wp0Var.j;
                            zP = p71Var9.p(p71Var9.e(mc1Var), j3);
                        } else {
                            z4 = true;
                            if (i6 == 1) {
                                jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                str = etVar.b;
                                map = (HashMap) r74Var.S;
                                if (map.containsKey(str)) {
                                    Long l15 = (Long) map.get(str);
                                    int i112 = lw4.a;
                                    jMax = Math.max(jElapsedRealtime2, l15.longValue());
                                } else {
                                    jMax = jElapsedRealtime2;
                                }
                                map.put(str, Long.valueOf(jMax));
                                i7 = etVar.c;
                                if (i7 != Integer.MIN_VALUE) {
                                    numValueOf = Integer.valueOf(i7);
                                    map2 = (HashMap) r74Var.T;
                                    if (map2.containsKey(numValueOf)) {
                                        Long l16 = (Long) map2.get(numValueOf);
                                        int i113 = lw4.a;
                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l16.longValue());
                                    }
                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                }
                                zP = true;
                            }
                        }
                        zP = false;
                    } else {
                        j3 = p52VarO.b;
                        i6 = p52VarO.a;
                        if (!o52Var.a(i6)) {
                            z4 = true;
                        } else if (i6 == 2) {
                            p71 p71Var10 = wp0Var.j;
                            zP = p71Var10.p(p71Var10.e(mc1Var), j3);
                        } else {
                            z4 = true;
                            if (i6 == 1) {
                                jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                                str = etVar.b;
                                map = (HashMap) r74Var.S;
                                if (map.containsKey(str)) {
                                    Long l17 = (Long) map.get(str);
                                    int i114 = lw4.a;
                                    jMax = Math.max(jElapsedRealtime2, l17.longValue());
                                } else {
                                    jMax = jElapsedRealtime2;
                                }
                                map.put(str, Long.valueOf(jMax));
                                i7 = etVar.c;
                                if (i7 != Integer.MIN_VALUE) {
                                    numValueOf = Integer.valueOf(i7);
                                    map2 = (HashMap) r74Var.T;
                                    if (map2.containsKey(numValueOf)) {
                                        Long l18 = (Long) map2.get(numValueOf);
                                        int i115 = lw4.a;
                                        jElapsedRealtime2 = Math.max(jElapsedRealtime2, l18.longValue());
                                    }
                                    map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                                }
                                zP = true;
                            }
                        }
                        zP = false;
                    }
                }
            } else if (wp0Var.k.d) {
                up0 up0Var7 = up0VarArr[wp0Var.j.e(mc1Var)];
                bk3 bk3Var6 = up0Var7.b;
                etVar = up0Var7.c;
                etVarQ0 = r74Var.q0(bk3Var6.S);
                if (etVarQ0 != null) {
                }
                p71Var = wp0Var.j;
                st1Var = up0Var7.b.S;
                z3 = z;
                jElapsedRealtime = SystemClock.elapsedRealtime();
                arrayList = arrayList2;
                length = p71Var.length();
                r52Var = r52Var2;
                i3 = 0;
                while (i2 < length) {
                    if (p71Var.a(i2, jElapsedRealtime)) {
                        i3++;
                    }
                }
                hashSet = new HashSet();
                while (i4 < st1Var.size()) {
                    hashSet.add(Integer.valueOf(((et) st1Var.get(i4)).c));
                }
                int size7 = hashSet.size();
                hashSet2 = new HashSet();
                arrayListV = r74Var.v(st1Var);
                q52Var = q52Var3;
                while (i5 < arrayListV.size()) {
                    hashSet2.add(Integer.valueOf(((et) arrayListV.get(i5)).c));
                }
                o52Var = new o52(size7, size7 - hashSet2.size(), length, i3);
                if (o52Var.a(2)) {
                    j3 = p52VarO.b;
                    i6 = p52VarO.a;
                    if (!o52Var.a(i6)) {
                        z4 = true;
                    } else if (i6 == 2) {
                        p71 p71Var11 = wp0Var.j;
                        zP = p71Var11.p(p71Var11.e(mc1Var), j3);
                    } else {
                        z4 = true;
                        if (i6 == 1) {
                            jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                            str = etVar.b;
                            map = (HashMap) r74Var.S;
                            if (map.containsKey(str)) {
                                Long l19 = (Long) map.get(str);
                                int i116 = lw4.a;
                                jMax = Math.max(jElapsedRealtime2, l19.longValue());
                            } else {
                                jMax = jElapsedRealtime2;
                            }
                            map.put(str, Long.valueOf(jMax));
                            i7 = etVar.c;
                            if (i7 != Integer.MIN_VALUE) {
                                numValueOf = Integer.valueOf(i7);
                                map2 = (HashMap) r74Var.T;
                                if (map2.containsKey(numValueOf)) {
                                    Long l110 = (Long) map2.get(numValueOf);
                                    int i117 = lw4.a;
                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, l110.longValue());
                                }
                                map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                            }
                            zP = true;
                        }
                    }
                    zP = false;
                } else {
                    j3 = p52VarO.b;
                    i6 = p52VarO.a;
                    if (!o52Var.a(i6)) {
                        z4 = true;
                    } else if (i6 == 2) {
                        p71 p71Var12 = wp0Var.j;
                        zP = p71Var12.p(p71Var12.e(mc1Var), j3);
                    } else {
                        z4 = true;
                        if (i6 == 1) {
                            jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                            str = etVar.b;
                            map = (HashMap) r74Var.S;
                            if (map.containsKey(str)) {
                                Long l111 = (Long) map.get(str);
                                int i118 = lw4.a;
                                jMax = Math.max(jElapsedRealtime2, l111.longValue());
                            } else {
                                jMax = jElapsedRealtime2;
                            }
                            map.put(str, Long.valueOf(jMax));
                            i7 = etVar.c;
                            if (i7 != Integer.MIN_VALUE) {
                                numValueOf = Integer.valueOf(i7);
                                map2 = (HashMap) r74Var.T;
                                if (map2.containsKey(numValueOf)) {
                                    Long l112 = (Long) map2.get(numValueOf);
                                    int i119 = lw4.a;
                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, l112.longValue());
                                }
                                map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                            }
                            zP = true;
                        }
                    }
                    zP = false;
                }
            } else {
                up0 up0Var8 = up0VarArr[wp0Var.j.e(mc1Var)];
                bk3 bk3Var7 = up0Var8.b;
                etVar = up0Var8.c;
                etVarQ0 = r74Var.q0(bk3Var7.S);
                if (etVarQ0 != null) {
                }
                p71Var = wp0Var.j;
                st1Var = up0Var8.b.S;
                z3 = z;
                jElapsedRealtime = SystemClock.elapsedRealtime();
                arrayList = arrayList2;
                length = p71Var.length();
                r52Var = r52Var2;
                i3 = 0;
                while (i2 < length) {
                    if (p71Var.a(i2, jElapsedRealtime)) {
                        i3++;
                    }
                }
                hashSet = new HashSet();
                while (i4 < st1Var.size()) {
                    hashSet.add(Integer.valueOf(((et) st1Var.get(i4)).c));
                }
                int size8 = hashSet.size();
                hashSet2 = new HashSet();
                arrayListV = r74Var.v(st1Var);
                q52Var = q52Var3;
                while (i5 < arrayListV.size()) {
                    hashSet2.add(Integer.valueOf(((et) arrayListV.get(i5)).c));
                }
                o52Var = new o52(size8, size8 - hashSet2.size(), length, i3);
                if (o52Var.a(2)) {
                    j3 = p52VarO.b;
                    i6 = p52VarO.a;
                    if (!o52Var.a(i6)) {
                        z4 = true;
                    } else if (i6 == 2) {
                        p71 p71Var13 = wp0Var.j;
                        zP = p71Var13.p(p71Var13.e(mc1Var), j3);
                    } else {
                        z4 = true;
                        if (i6 == 1) {
                            jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                            str = etVar.b;
                            map = (HashMap) r74Var.S;
                            if (map.containsKey(str)) {
                                Long l113 = (Long) map.get(str);
                                int i1110 = lw4.a;
                                jMax = Math.max(jElapsedRealtime2, l113.longValue());
                            } else {
                                jMax = jElapsedRealtime2;
                            }
                            map.put(str, Long.valueOf(jMax));
                            i7 = etVar.c;
                            if (i7 != Integer.MIN_VALUE) {
                                numValueOf = Integer.valueOf(i7);
                                map2 = (HashMap) r74Var.T;
                                if (map2.containsKey(numValueOf)) {
                                    Long l114 = (Long) map2.get(numValueOf);
                                    int i1111 = lw4.a;
                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, l114.longValue());
                                }
                                map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                            }
                            zP = true;
                        }
                    }
                    zP = false;
                } else {
                    j3 = p52VarO.b;
                    i6 = p52VarO.a;
                    if (!o52Var.a(i6)) {
                        z4 = true;
                    } else if (i6 == 2) {
                        p71 p71Var14 = wp0Var.j;
                        zP = p71Var14.p(p71Var14.e(mc1Var), j3);
                    } else {
                        z4 = true;
                        if (i6 == 1) {
                            jElapsedRealtime2 = SystemClock.elapsedRealtime() + j3;
                            str = etVar.b;
                            map = (HashMap) r74Var.S;
                            if (map.containsKey(str)) {
                                Long l115 = (Long) map.get(str);
                                int i1112 = lw4.a;
                                jMax = Math.max(jElapsedRealtime2, l115.longValue());
                            } else {
                                jMax = jElapsedRealtime2;
                            }
                            map.put(str, Long.valueOf(jMax));
                            i7 = etVar.c;
                            if (i7 != Integer.MIN_VALUE) {
                                numValueOf = Integer.valueOf(i7);
                                map2 = (HashMap) r74Var.T;
                                if (map2.containsKey(numValueOf)) {
                                    Long l116 = (Long) map2.get(numValueOf);
                                    int i1113 = lw4.a;
                                    jElapsedRealtime2 = Math.max(jElapsedRealtime2, l116.longValue());
                                }
                                map2.put(numValueOf, Long.valueOf(jElapsedRealtime2));
                            }
                            zP = true;
                        }
                    }
                    zP = false;
                }
            }
            if (!zP) {
                v52Var = null;
            } else if (z3) {
                if (z6) {
                    if (r(size) == o90Var) {
                        z5 = z4;
                    } else {
                        z5 = false;
                    }
                    r26.g(z5);
                    if (arrayList.isEmpty()) {
                        this.j0 = this.k0;
                    }
                }
                v52Var = a62.e;
            } else {
                qi5.g("Ignoring attempt to cancel non-cancelable load.");
                v52Var = null;
            }
            q52Var2 = q52Var;
            if (v52Var == null) {
                j4 = q52Var2.j(jf4Var);
                if (j4 != -9223372036854775807L) {
                    v52Var = new v52(0, j4);
                } else {
                    v52Var = a62.f;
                }
            }
            v52 v52Var2 = v52Var;
            zA = v52Var2.a();
            this.X.g(r52Var, o90Var.T, this.R, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y, iOException, !zA);
            if (!zA) {
                this.g0 = null;
                q52Var2.getClass();
                this.W.s(this);
            }
            return v52Var2;
        }
        arrayList = arrayList2;
        z3 = z;
        r52Var = r52Var2;
        q52Var = q52Var3;
        zP = z7;
        z4 = true;
        if (!zP) {
            v52Var = null;
        } else if (z3) {
            if (z6) {
                if (r(size) == o90Var) {
                    z5 = z4;
                } else {
                    z5 = false;
                }
                r26.g(z5);
                if (arrayList.isEmpty()) {
                    this.j0 = this.k0;
                }
            }
            v52Var = a62.e;
        } else {
            qi5.g("Ignoring attempt to cancel non-cancelable load.");
            v52Var = null;
        }
        q52Var2 = q52Var;
        if (v52Var == null) {
            j4 = q52Var2.j(jf4Var);
            if (j4 != -9223372036854775807L) {
                v52Var = new v52(0, j4);
            } else {
                v52Var = a62.f;
            }
        }
        v52 v52Var3 = v52Var;
        zA = v52Var3.a();
        this.X.g(r52Var, o90Var.T, this.R, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y, iOException, !zA);
        if (!zA) {
            this.g0 = null;
            q52Var2.getClass();
            this.W.s(this);
        }
        return v52Var3;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:179:0x0400  */
    /* JADX WARN: Code duplicated, block: B:181:0x0408 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x040c  */
    /* JADX WARN: Code duplicated, block: B:185:0x0414  */
    /* JADX WARN: Code duplicated, block: B:187:0x0419  */
    /* JADX WARN: Code duplicated, block: B:189:0x0421  */
    /* JADX WARN: Code duplicated, block: B:191:0x042b A[LOOP:0: B:190:0x0429->B:191:0x042b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x0448 A[LOOP:1: B:194:0x0445->B:196:0x0448, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:198:0x045c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0460  */
    /* JADX WARN: Code duplicated, block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:189:0x0421, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        long j;
        List list;
        ka kaVar;
        long j2;
        boolean z;
        long j3;
        boolean z2;
        List list2;
        ma2 ma2Var;
        long j4;
        long jMax;
        a62 a62Var;
        long j5;
        ka kaVar2;
        boolean z3;
        long j6;
        long jI;
        int i;
        Object ti0Var;
        long jI2;
        boolean z4;
        boolean z5;
        o90 o90Var;
        boolean z6;
        sp5 sp5Var;
        ds dsVar;
        mo3[] mo3VarArr;
        int[] iArr;
        int i2;
        long j7;
        long j8;
        int i3;
        if (this.n0) {
            return false;
        }
        a62 a62Var2 = this.Z;
        if (a62Var2.d() || a62Var2.c()) {
            return false;
        }
        boolean zV = v();
        if (zV) {
            list = Collections.EMPTY_LIST;
            j = this.j0;
        } else {
            j = s().Y;
            list = this.c0;
        }
        List list3 = list;
        wp0 wp0Var = this.V;
        up0[] up0VarArr = wp0Var.i;
        rt rtVar = wp0Var.m;
        ka kaVar3 = this.a0;
        if (rtVar == null) {
            kaVar = kaVar3;
            long j9 = e62Var.a;
            j2 = -9223372036854775807L;
            long j10 = j - j9;
            z = zV;
            long jQ = lw4.Q(wp0Var.k.b(wp0Var.l).b) + lw4.Q(wp0Var.k.a) + j;
            z63 z63Var = wp0Var.h;
            if (z63Var != null) {
                a73 a73Var = z63Var.e;
                xl0 xl0Var = a73Var.W;
                gm0 gm0Var = a73Var.S;
                if (!xl0Var.d) {
                    j3 = j9;
                    z4 = false;
                } else if (a73Var.Y) {
                    j3 = j9;
                    z4 = true;
                } else {
                    j3 = j9;
                    Map.Entry entryCeilingEntry = a73Var.V.ceilingEntry(Long.valueOf(xl0Var.h));
                    if (entryCeilingEntry == null || ((Long) entryCeilingEntry.getValue()).longValue() >= jQ) {
                        z4 = false;
                    } else {
                        long jLongValue = ((Long) entryCeilingEntry.getKey()).longValue();
                        jm0 jm0Var = gm0Var.R;
                        long j11 = jm0Var.x0;
                        if (j11 == -9223372036854775807L || j11 < jLongValue) {
                            jm0Var.x0 = jLongValue;
                        }
                        z4 = true;
                    }
                    if (z4 && a73Var.X) {
                        a73Var.Y = true;
                        a73Var.X = false;
                        jm0 jm0Var2 = gm0Var.R;
                        jm0Var2.n0.removeCallbacks(jm0Var2.g0);
                        jm0Var2.r();
                    }
                }
                if (z4) {
                }
                z5 = kaVar2.R;
                o90Var = (o90) kaVar2.S;
                kaVar2.S = null;
                kaVar2.R = false;
                if (z5) {
                    this.j0 = j5;
                    this.n0 = true;
                    return true;
                }
                if (o90Var == null) {
                    return false;
                }
                this.g0 = o90Var;
                z6 = o90Var instanceof ds;
                sp5Var = this.f0;
                if (z6) {
                    dsVar = (ds) o90Var;
                    if (z) {
                        j7 = dsVar.X;
                        j8 = this.j0;
                        if (j7 != j8) {
                            this.d0.t = j8;
                            for (mo3 mo3Var : this.e0) {
                                mo3Var.t = this.j0;
                            }
                        }
                        this.j0 = -9223372036854775807L;
                    }
                    dsVar.d0 = sp5Var;
                    mo3VarArr = (mo3[]) sp5Var.S;
                    iArr = new int[mo3VarArr.length];
                    for (i2 = 0; i2 < mo3VarArr.length; i2++) {
                        mo3 mo3Var2 = mo3VarArr[i2];
                        iArr[i2] = mo3Var2.q + mo3Var2.p;
                    }
                    dsVar.e0 = iArr;
                    this.b0.add(dsVar);
                } else if (o90Var instanceof ku1) {
                    ((ku1) o90Var).b0 = sp5Var;
                }
                a62Var.f(o90Var, this, this.Y.m(o90Var.T));
                this.X.j(new r52(o90Var.R, o90Var.S), o90Var.T, this.R, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
                return true;
            }
            j3 = j9;
            long jQ2 = lw4.Q(lw4.x(wp0Var.f));
            xl0 xl0Var2 = wp0Var.k;
            long j12 = xl0Var2.a;
            long jQ3 = j12 == -9223372036854775807L ? -9223372036854775807L : jQ2 - lw4.Q(j12 + xl0Var2.b(wp0Var.l).b);
            if (list3.isEmpty()) {
                list2 = list3;
                z2 = true;
                ma2Var = null;
            } else {
                z2 = true;
                int size = list3.size() - 1;
                list2 = list3;
                ma2Var = (ma2) list2.get(size);
            }
            int length = wp0Var.j.length();
            na2[] na2VarArr = new na2[length];
            int i4 = 0;
            while (i4 < length) {
                up0 up0Var = up0VarArr[i4];
                long j13 = jQ3;
                km0 km0Var = up0Var.d;
                im0 im0Var = na2.y;
                if (km0Var == null) {
                    na2VarArr[i4] = im0Var;
                    length = length;
                } else {
                    long jB = up0Var.b(jQ2);
                    long jC = up0Var.c(jQ2);
                    if (ma2Var != null) {
                        jI2 = ma2Var.a();
                    } else {
                        km0 km0Var2 = up0Var.d;
                        r26.h(km0Var2);
                        jI2 = lw4.i(km0Var2.p(j, up0Var.e) + up0Var.f, jB, jC);
                    }
                    if (jI2 < jB) {
                        na2VarArr[i4] = im0Var;
                    } else {
                        na2VarArr[i4] = new vp0(wp0Var.b(i4), jI2, jC);
                    }
                }
                i4++;
                length = length;
                jQ3 = j13;
            }
            long j14 = jQ3;
            if (!wp0Var.k.d || up0VarArr[0].d() == 0) {
                j4 = 0;
                jMax = -9223372036854775807L;
            } else {
                long jE = up0VarArr[0].e(up0VarArr[0].c(jQ2));
                xl0 xl0Var3 = wp0Var.k;
                long j15 = xl0Var3.a;
                long jMin = Math.min(j15 == -9223372036854775807L ? -9223372036854775807L : jQ2 - lw4.Q(j15 + xl0Var3.b(wp0Var.l).b), jE) - j3;
                j4 = 0;
                jMax = Math.max(0L, jMin);
            }
            a62Var = a62Var2;
            long j16 = j4;
            long j17 = j3;
            j5 = -9223372036854775807L;
            kaVar2 = kaVar;
            wp0Var.j.b(j17, j10, jMax, list2, na2VarArr);
            int iD = wp0Var.j.d();
            SystemClock.elapsedRealtime();
            up0 up0VarB = wp0Var.b(iD);
            long j18 = up0VarB.e;
            long j19 = up0VarB.f;
            km0 km0Var3 = up0VarB.d;
            et etVar = up0VarB.c;
            p90 p90Var = up0VarB.a;
            bk3 bk3Var = up0VarB.b;
            if (p90Var != null) {
                sf3 sf3Var = ((cy) p90Var).Z == null ? bk3Var.X : null;
                sf3 sf3VarE = km0Var3 == null ? bk3Var.e() : null;
                if (sf3Var != null || sf3VarE != null) {
                    bn0 bn0Var = wp0Var.e;
                    mc1 mc1VarN = wp0Var.j.n();
                    int iO = wp0Var.j.o();
                    Object objR = wp0Var.j.r();
                    if (sf3Var != null) {
                        sf3 sf3VarA = sf3Var.a(sf3VarE, etVar.a);
                        if (sf3VarA != null) {
                            sf3Var = sf3VarA;
                        }
                    } else {
                        sf3VarE.getClass();
                        sf3Var = sf3VarE;
                    }
                    kaVar2.S = new ku1(bn0Var, m86.b(bk3Var, etVar.a, sf3Var, 0), mc1VarN, iO, objR, up0VarB.a);
                }
                z5 = kaVar2.R;
                o90Var = (o90) kaVar2.S;
                kaVar2.S = null;
                kaVar2.R = false;
                if (z5) {
                    this.j0 = j5;
                    this.n0 = true;
                    return true;
                }
                if (o90Var == null) {
                    return false;
                }
                this.g0 = o90Var;
                z6 = o90Var instanceof ds;
                sp5Var = this.f0;
                if (z6) {
                    dsVar = (ds) o90Var;
                    if (z) {
                        j7 = dsVar.X;
                        j8 = this.j0;
                        if (j7 != j8) {
                            this.d0.t = j8;
                            while (i3 < r5) {
                                mo3Var.t = this.j0;
                            }
                        }
                        this.j0 = -9223372036854775807L;
                    }
                    dsVar.d0 = sp5Var;
                    mo3VarArr = (mo3[]) sp5Var.S;
                    iArr = new int[mo3VarArr.length];
                    while (i2 < mo3VarArr.length) {
                        mo3 mo3Var3 = mo3VarArr[i2];
                        iArr[i2] = mo3Var3.q + mo3Var3.p;
                    }
                    dsVar.e0 = iArr;
                    this.b0.add(dsVar);
                } else if (o90Var instanceof ku1) {
                    ((ku1) o90Var).b0 = sp5Var;
                }
                a62Var.f(o90Var, this, this.Y.m(o90Var.T));
                this.X.j(new r52(o90Var.R, o90Var.S), o90Var.T, this.R, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
                return true;
            }
            list2 = list2;
            xl0 xl0Var4 = wp0Var.k;
            boolean z7 = (xl0Var4.d && wp0Var.l == xl0Var4.m.size() + (-1)) ? z2 : false;
            boolean z8 = (z7 && j18 == -9223372036854775807L) ? false : z2;
            if (up0VarB.d() == j16) {
                kaVar2.R = z8;
            } else {
                boolean z9 = z8;
                long jB2 = up0VarB.b(jQ2);
                long jC2 = up0VarB.c(jQ2);
                if (z7) {
                    long jE2 = up0VarB.e(jC2);
                    z3 = z9 & ((jE2 - up0VarB.f(jC2)) + jE2 >= j18 ? z2 : false);
                } else {
                    z3 = z9;
                }
                if (ma2Var != null) {
                    jI = ma2Var.a();
                    j6 = jC2;
                } else {
                    r26.h(km0Var3);
                    j6 = jC2;
                    jI = lw4.i(km0Var3.p(j, j18) + j19, jB2, j6);
                }
                long j20 = jI;
                if (j20 < jB2) {
                    wp0Var.m = new rt();
                } else if (j20 <= j6) {
                    long j21 = j;
                    if (wp0Var.n && j20 >= j6) {
                        kaVar2.R = z3;
                    } else if (!z3 || up0VarB.f(j20) < j18) {
                        int iMin = (int) Math.min(wp0Var.g, (j6 - j20) + 1);
                        int i5 = (j18 > (-9223372036854775807L) ? 1 : (j18 == (-9223372036854775807L) ? 0 : -1));
                        if (i5 != 0) {
                            while (iMin > 1 && up0VarB.f((((long) iMin) + j20) - 1) >= j18) {
                                iMin--;
                            }
                        }
                        long j22 = list2.isEmpty() ? j21 : -9223372036854775807L;
                        bn0 bn0Var2 = wp0Var.e;
                        int i6 = wp0Var.d;
                        mc1 mc1VarN2 = wp0Var.j.n();
                        int iO2 = wp0Var.j.o();
                        Object objR2 = wp0Var.j.r();
                        long jF = up0VarB.f(j20);
                        r26.h(km0Var3);
                        sf3 sf3VarI = km0Var3.i(j20 - j19);
                        if (p90Var == null) {
                            ti0Var = new dw3(bn0Var2, m86.b(bk3Var, etVar.a, sf3VarI, up0VarB.g(j20, j14) ? 0 : 8), mc1VarN2, iO2, objR2, jF, up0VarB.e(j20), j20, i6, mc1VarN2);
                        } else {
                            int i7 = 1;
                            int i8 = 1;
                            while (true) {
                                if (i7 >= iMin) {
                                    i = i5;
                                    break;
                                }
                                int i9 = iMin;
                                i = i5;
                                r26.h(km0Var3);
                                sf3 sf3VarA2 = sf3VarI.a(km0Var3.i((j20 + ((long) i7)) - j19), etVar.a);
                                if (sf3VarA2 == null) {
                                    break;
                                }
                                i8++;
                                i7++;
                                i5 = i;
                                sf3VarI = sf3VarA2;
                                iMin = i9;
                            }
                            long j23 = (j20 + ((long) i8)) - 1;
                            long jE3 = up0VarB.e(j23);
                            long j24 = (i == 0 || j18 > jE3) ? -9223372036854775807L : j18;
                            in0 in0VarB = m86.b(bk3Var, etVar.a, sf3VarI, up0VarB.g(j23, j14) ? 0 : 8);
                            long j25 = -bk3Var.T;
                            if (nl2.k(mc1VarN2.m)) {
                                j25 += jF;
                            }
                            ti0Var = new ti0(bn0Var2, in0VarB, mc1VarN2, iO2, objR2, jF, jE3, j22, j24, j20, i8, j25, up0VarB.a);
                        }
                        kaVar2.S = ti0Var;
                    } else {
                        kaVar2.R = z2;
                    }
                } else {
                    kaVar2.R = z3;
                }
            }
            z5 = kaVar2.R;
            o90Var = (o90) kaVar2.S;
            kaVar2.S = null;
            kaVar2.R = false;
            if (z5) {
                this.j0 = j5;
                this.n0 = true;
                return true;
            }
            if (o90Var == null) {
                return false;
            }
            this.g0 = o90Var;
            z6 = o90Var instanceof ds;
            sp5Var = this.f0;
            if (z6) {
                dsVar = (ds) o90Var;
                if (z) {
                    j7 = dsVar.X;
                    j8 = this.j0;
                    if (j7 != j8) {
                        this.d0.t = j8;
                        while (i3 < r5) {
                            mo3Var.t = this.j0;
                        }
                    }
                    this.j0 = -9223372036854775807L;
                }
                dsVar.d0 = sp5Var;
                mo3VarArr = (mo3[]) sp5Var.S;
                iArr = new int[mo3VarArr.length];
                while (i2 < mo3VarArr.length) {
                    mo3 mo3Var4 = mo3VarArr[i2];
                    iArr[i2] = mo3Var4.q + mo3Var4.p;
                }
                dsVar.e0 = iArr;
                this.b0.add(dsVar);
            } else if (o90Var instanceof ku1) {
                ((ku1) o90Var).b0 = sp5Var;
            }
            a62Var.f(o90Var, this, this.Y.m(o90Var.T));
            this.X.j(new r52(o90Var.R, o90Var.S), o90Var.T, this.R, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
            return true;
        }
        z = zV;
        kaVar = kaVar3;
        j2 = -9223372036854775807L;
        a62Var = a62Var2;
        kaVar2 = kaVar;
        j5 = j2;
        z5 = kaVar2.R;
        o90Var = (o90) kaVar2.S;
        kaVar2.S = null;
        kaVar2.R = false;
        if (z5) {
            this.j0 = j5;
            this.n0 = true;
            return true;
        }
        if (o90Var == null) {
            return false;
        }
        this.g0 = o90Var;
        z6 = o90Var instanceof ds;
        sp5Var = this.f0;
        if (z6) {
            dsVar = (ds) o90Var;
            if (z) {
                j7 = dsVar.X;
                j8 = this.j0;
                if (j7 != j8) {
                    this.d0.t = j8;
                    while (i3 < r5) {
                        mo3Var.t = this.j0;
                    }
                }
                this.j0 = -9223372036854775807L;
            }
            dsVar.d0 = sp5Var;
            mo3VarArr = (mo3[]) sp5Var.S;
            iArr = new int[mo3VarArr.length];
            while (i2 < mo3VarArr.length) {
                mo3 mo3Var5 = mo3VarArr[i2];
                iArr[i2] = mo3Var5.q + mo3Var5.p;
            }
            dsVar.e0 = iArr;
            this.b0.add(dsVar);
        } else if (o90Var instanceof ku1) {
            ((ku1) o90Var).b0 = sp5Var;
        }
        a62Var.f(o90Var, this, this.Y.m(o90Var.T));
        this.X.j(new r52(o90Var.R, o90Var.S), o90Var.T, this.R, o90Var.U, o90Var.V, o90Var.W, o90Var.X, o90Var.Y);
        return true;
    }

    @Override // defpackage.zr3
    public final long q() {
        long j;
        ArrayList arrayList = this.b0;
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (v()) {
            return this.j0;
        }
        long jMax = this.k0;
        ds dsVarS = s();
        if (!dsVarS.b()) {
            dsVarS = arrayList.size() > 1 ? (ds) t00.h(2, arrayList) : null;
        }
        if (dsVarS != null) {
            jMax = Math.max(jMax, dsVarS.Y);
        }
        mo3 mo3Var = this.d0;
        synchronized (mo3Var) {
            j = mo3Var.v;
        }
        return Math.max(jMax, j);
    }

    public final ds r(int i) {
        ArrayList arrayList = this.b0;
        ds dsVar = (ds) arrayList.get(i);
        lw4.V(arrayList, i, arrayList.size());
        this.l0 = Math.max(this.l0, arrayList.size());
        int i2 = 0;
        this.d0.i(dsVar.c(0));
        while (true) {
            mo3[] mo3VarArr = this.e0;
            if (i2 >= mo3VarArr.length) {
                return dsVar;
            }
            mo3 mo3Var = mo3VarArr[i2];
            i2++;
            mo3Var.i(dsVar.c(i2));
        }
    }

    public final ds s() {
        return (ds) t00.h(1, this.b0);
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        a62 a62Var = this.Z;
        if (a62Var.c() || v()) {
            return;
        }
        boolean zD = a62Var.d();
        List list = this.c0;
        wp0 wp0Var = this.V;
        ArrayList arrayList = this.b0;
        if (zD) {
            o90 o90Var = this.g0;
            o90Var.getClass();
            boolean z = o90Var instanceof ds;
            if (z && u(arrayList.size() - 1)) {
                return;
            }
            if (wp0Var.m == null ? wp0Var.j.f(j, o90Var, list) : false) {
                a62Var.b();
                if (z) {
                    this.m0 = (ds) o90Var;
                    return;
                }
                return;
            }
            return;
        }
        int size = (wp0Var.m != null || wp0Var.j.length() < 2) ? list.size() : wp0Var.j.k(j, list);
        if (size < arrayList.size()) {
            r26.g(!a62Var.d());
            int size2 = arrayList.size();
            while (true) {
                if (size >= size2) {
                    size = -1;
                    break;
                } else if (!u(size)) {
                    break;
                } else {
                    size++;
                }
            }
            if (size == -1) {
                return;
            }
            long j2 = s().Y;
            ds dsVarR = r(size);
            if (arrayList.isEmpty()) {
                this.j0 = this.k0;
            }
            this.n0 = false;
            long j3 = dsVarR.X;
            fj2 fj2Var = this.X;
            fj2Var.getClass();
            fj2Var.l(new xc2(1, this.R, null, 3, null, lw4.e0(j3), lw4.e0(j2)));
        }
    }

    public final boolean u(int i) {
        int iM;
        ds dsVar = (ds) this.b0.get(i);
        if (this.d0.m() > dsVar.c(0)) {
            return true;
        }
        int i2 = 0;
        do {
            mo3[] mo3VarArr = this.e0;
            if (i2 >= mo3VarArr.length) {
                return false;
            }
            iM = mo3VarArr[i2].m();
            i2++;
        } while (iM <= dsVar.c(i2));
        return true;
    }

    public final boolean v() {
        return this.j0 != -9223372036854775807L;
    }

    public final void w() {
        int iX = x(this.d0.m(), this.l0 - 1);
        while (true) {
            int i = this.l0;
            if (i > iX) {
                return;
            }
            this.l0 = i + 1;
            ds dsVar = (ds) this.b0.get(i);
            mc1 mc1Var = dsVar.U;
            if (!mc1Var.equals(this.h0)) {
                this.X.a(this.R, mc1Var, dsVar.V, dsVar.W, dsVar.X);
            }
            this.h0 = mc1Var;
        }
    }

    public final int x(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.b0;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((ds) arrayList.get(i2)).c(0) <= i);
        return i2 - 1;
    }

    public final void y(cm0 cm0Var) {
        this.i0 = cm0Var;
        mo3 mo3Var = this.d0;
        mo3Var.g();
        ny0 ny0Var = mo3Var.h;
        if (ny0Var != null) {
            ny0Var.d(mo3Var.e);
            mo3Var.h = null;
            mo3Var.g = null;
        }
        for (mo3 mo3Var2 : this.e0) {
            mo3Var2.g();
            ny0 ny0Var2 = mo3Var2.h;
            if (ny0Var2 != null) {
                ny0Var2.d(mo3Var2.e);
                mo3Var2.h = null;
                mo3Var2.g = null;
            }
        }
        this.Z.e(this);
    }
}
