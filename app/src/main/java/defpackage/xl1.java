package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xl1 implements jd2, mm1 {
    public final tl1 R;
    public final sq0 S;
    public final m35 T;
    public final pj4 U;
    public final uy0 V;
    public final qy0 W;
    public final q52 X;
    public final fj2 Y;
    public final p9 Z;
    public final IdentityHashMap a0;
    public final yb4 b0;
    public final hl0 c0;
    public final boolean d0;
    public final int e0;
    public final c73 f0;
    public final b11 g0 = new b11(this, 7);
    public id2 h0;
    public int i0;
    public bj4 j0;
    public wm1[] k0;
    public wm1[] l0;
    public int m0;
    public of0 n0;

    public xl1(tl1 tl1Var, sq0 sq0Var, m35 m35Var, pj4 pj4Var, uy0 uy0Var, qy0 qy0Var, q52 q52Var, fj2 fj2Var, p9 p9Var, hl0 hl0Var, boolean z, int i, c73 c73Var) {
        this.R = tl1Var;
        this.S = sq0Var;
        this.T = m35Var;
        this.U = pj4Var;
        this.V = uy0Var;
        this.W = qy0Var;
        this.X = q52Var;
        this.Y = fj2Var;
        this.Z = p9Var;
        this.c0 = hl0Var;
        this.d0 = z;
        this.e0 = i;
        this.f0 = c73Var;
        hl0Var.getClass();
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        this.n0 = new of0(dj3Var, dj3Var);
        this.a0 = new IdentityHashMap();
        this.b0 = new yb4(0);
        this.k0 = new wm1[0];
        this.l0 = new wm1[0];
    }

    public static mc1 k(mc1 mc1Var, mc1 mc1Var2, boolean z) {
        zk2 zk2Var;
        int i;
        String str;
        String str2;
        st1 st1Var;
        int i2;
        int i3;
        String str3;
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        if (mc1Var2 != null) {
            str2 = mc1Var2.j;
            zk2Var = mc1Var2.k;
            i2 = mc1Var2.A;
            i = mc1Var2.e;
            i3 = mc1Var2.f;
            str = mc1Var2.d;
            str3 = mc1Var2.b;
            st1Var = mc1Var2.c;
        } else {
            String strR = lw4.r(1, mc1Var.j);
            zk2Var = mc1Var.k;
            if (z) {
                i2 = mc1Var.A;
                i = mc1Var.e;
                i3 = mc1Var.f;
                str = mc1Var.d;
                str3 = mc1Var.b;
                str2 = strR;
                st1Var = mc1Var.c;
            } else {
                i = 0;
                str = null;
                str2 = strR;
                st1Var = dj3Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String strD = nl2.d(str2);
        int i4 = z ? mc1Var.g : -1;
        int i5 = z ? mc1Var.h : -1;
        lc1 lc1Var = new lc1();
        lc1Var.a = mc1Var.a;
        lc1Var.b = str3;
        lc1Var.c = st1.m(st1Var);
        lc1Var.k = nl2.n(mc1Var.l);
        lc1Var.l = nl2.n(strD);
        lc1Var.i = str2;
        lc1Var.j = zk2Var;
        lc1Var.g = i4;
        lc1Var.h = i5;
        lc1Var.z = i2;
        lc1Var.e = i;
        lc1Var.f = i3;
        lc1Var.d = str;
        return new mc1(lc1Var);
    }

    @Override // defpackage.mm1
    public final void a() {
        for (wm1 wm1Var : this.k0) {
            a62 a62Var = wm1Var.a0;
            ArrayList arrayList = wm1Var.e0;
            if (!arrayList.isEmpty()) {
                wl1 wl1Var = (wl1) ft4.e(arrayList);
                int iB = wm1Var.U.b(wl1Var);
                if (iB == 1) {
                    wl1Var.B0 = true;
                } else if (iB == 0) {
                    wm1Var.i0.post(new mz0(wm1Var, wl1Var, 4));
                } else if (iB == 2 && !wm1Var.K0 && a62Var.d()) {
                    a62Var.b();
                }
            }
        }
        this.h0.s(this);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[LOOP:1: B:17:0x004a->B:22:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x005b A[EDGE_INSN: B:53:0x005b->B:24:0x005b BREAK  A[LOOP:1: B:17:0x004a->B:22:0x0057], SYNTHETIC] */
    @Override // defpackage.mm1
    public final boolean b(Uri uri, jf4 jf4Var, boolean z) {
        boolean z2;
        long j;
        int i;
        int iU;
        rq0 rq0Var;
        boolean zA;
        boolean z3;
        boolean z4;
        boolean z5 = true;
        for (wm1 wm1Var : this.k0) {
            ql1 ql1Var = wm1Var.U;
            Uri[] uriArr = ql1Var.e;
            if (lw4.j(uriArr, uri)) {
                if (!z) {
                    p52 p52VarO = ((im0) wm1Var.Z).o(m96.a(ql1Var.q), jf4Var);
                    if (p52VarO != null && p52VarO.a == 2) {
                        z2 = true;
                        j = p52VarO.b;
                    }
                    i = 0;
                    while (true) {
                        if (i < uriArr.length) {
                            i = -1;
                            break;
                        }
                        if (uriArr[i].equals(uri)) {
                            break;
                        }
                        i++;
                    }
                    if (i != -1 && (iU = ql1Var.q.u(i)) != -1) {
                        ql1Var.s |= uri.equals(ql1Var.o);
                        if (j == -9223372036854775807L) {
                            if (ql1Var.q.p(iU, j)) {
                                rq0Var = (rq0) ql1Var.g.U.get(uri);
                                if (rq0Var != null) {
                                    zA = rq0.a(rq0Var, j) ^ z2;
                                } else {
                                    zA = false;
                                }
                                z3 = zA ? z2 : false;
                            }
                        }
                    }
                    if (z3 || j == -9223372036854775807L) {
                        z4 = false;
                    } else {
                        z4 = z2;
                    }
                }
                z2 = true;
                j = -9223372036854775807L;
                i = 0;
                while (true) {
                    if (i < uriArr.length) {
                        i = -1;
                        break;
                    }
                    if (uriArr[i].equals(uri)) {
                        break;
                        break;
                    }
                    i++;
                }
                if (i != -1) {
                    ql1Var.s |= uri.equals(ql1Var.o);
                    if (j == -9223372036854775807L) {
                        if (ql1Var.q.p(iU, j)) {
                            rq0Var = (rq0) ql1Var.g.U.get(uri);
                            if (rq0Var != null) {
                                zA = rq0.a(rq0Var, j) ^ z2;
                            } else {
                                zA = false;
                            }
                            if (zA) {
                            }
                        }
                    }
                }
                if (z3) {
                    z4 = false;
                } else {
                    z4 = false;
                }
            } else {
                z4 = true;
            }
            z5 &= z4;
        }
        this.h0.s(this);
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x027f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0287  */
    /* JADX WARN: Code duplicated, block: B:124:0x028b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0291  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:195:0x028d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0199  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3, types: [int] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        Object[] objArr;
        int[] iArr;
        boolean z;
        ql1 ql1Var;
        int i;
        int i2;
        Object[] objArr2;
        int i3;
        int[] iArr2;
        wm1[] wm1VarArr;
        wm1 wm1Var;
        boolean z2;
        boolean z3;
        Object[] objArr3;
        int i4;
        int i5;
        Object[] objArr4;
        Object[] objArr5;
        int i6;
        ?? r30;
        int[] iArr3 = new int[p71VarArr.length];
        int[] iArr4 = new int[p71VarArr.length];
        int i7 = 0;
        while (true) {
            int length = p71VarArr.length;
            identityHashMap = this.a0;
            if (i7 >= length) {
                break;
            }
            no3 no3Var = no3VarArr[i7];
            iArr3[i7] = no3Var == null ? -1 : ((Integer) identityHashMap.get(no3Var)).intValue();
            iArr4[i7] = -1;
            p71 p71Var = p71VarArr[i7];
            if (p71Var != null) {
                aj4 aj4VarC = p71Var.c();
                int i8 = 0;
                while (true) {
                    wm1[] wm1VarArr2 = this.k0;
                    if (i8 >= wm1VarArr2.length) {
                        break;
                    }
                    wm1 wm1Var2 = wm1VarArr2[i8];
                    wm1Var2.f();
                    if (wm1Var2.z0.b(aj4VarC) != -1) {
                        iArr4[i7] = i8;
                        break;
                    }
                    i8++;
                }
            }
            i7++;
        }
        identityHashMap.clear();
        int length2 = p71VarArr.length;
        int length3 = p71VarArr.length;
        no3[] no3VarArr2 = new no3[length3];
        int length4 = p71VarArr.length;
        p71[] p71VarArr2 = new p71[length4];
        boolean z4 = false;
        wm1[] wm1VarArr3 = new wm1[this.k0.length];
        int i9 = length3;
        int i10 = 0;
        int i11 = 0;
        boolean z5 = false;
        Object[] objArr6 = new no3[length2];
        Object[] objArr7 = no3VarArr2;
        while (i10 < this.k0.length) {
            int i12 = length2;
            ?? r7 = z4;
            Object[] objArr8 = objArr6;
            while (true) {
                objArr = objArr8;
                if (r7 >= p71VarArr.length) {
                    break;
                }
                objArr7[r7] = iArr3[r7] == i10 ? no3VarArr[r7] : null;
                p71VarArr2[r7] = iArr4[r7] == i10 ? p71VarArr[r7] : null;
                objArr8 = objArr;
                r7++;
            }
            wm1 wm1Var3 = this.k0[i10];
            a62 a62Var = wm1Var3.a0;
            int i13 = i10;
            ql1 ql1Var2 = wm1Var3.U;
            Uri[] uriArr = ql1Var2.e;
            sq0 sq0Var = ql1Var2.g;
            ArrayList arrayList = wm1Var3.e0;
            wm1Var3.f();
            int i14 = wm1Var3.v0;
            Object[] objArr9 = objArr7;
            ?? r8 = z4;
            while (r8 < length4) {
                sm1 sm1Var = (sm1) objArr9[r8];
                if (sm1Var == null || (p71VarArr2[r8] != null && zArr[r8])) {
                    r30 = r8;
                } else {
                    r30 = r8;
                    wm1Var3.v0--;
                    if (sm1Var.T != -1) {
                        wm1 wm1Var4 = sm1Var.S;
                        int i15 = sm1Var.R;
                        wm1Var4.f();
                        wm1Var4.B0.getClass();
                        int i16 = wm1Var4.B0[i15];
                        r26.g(wm1Var4.E0[i16]);
                        wm1Var4.E0[i16] = z4;
                        sm1Var.T = -1;
                    }
                    objArr9[r30 == true ? 1 : 0] = null;
                }
                p71VarArr2 = p71VarArr2;
                r8 = r30 + 1;
            }
            p71[] p71VarArr3 = p71VarArr2;
            boolean z6 = true;
            if (z5) {
                iArr = iArr3;
                z = true;
            } else {
                if (wm1Var3.J0) {
                    if (i14 != 0) {
                        iArr = iArr3;
                    }
                    iArr = iArr3;
                    z = true;
                } else {
                    iArr = iArr3;
                    if (j != wm1Var3.G0) {
                        z = true;
                    }
                }
                z = z4;
            }
            p71 p71Var2 = ql1Var2.q;
            boolean z7 = z;
            p71 p71Var3 = p71Var2;
            ?? r9 = z4;
            while (r9 < length4) {
                ?? r31 = r9;
                p71 p71Var4 = p71VarArr3[r31 == true ? 1 : 0];
                if (p71Var4 == null) {
                    i6 = length4;
                } else {
                    i6 = length4;
                    boolean z8 = z7;
                    int iB = wm1Var3.z0.b(p71Var4.c());
                    if (iB == wm1Var3.C0) {
                        rq0 rq0Var = (rq0) sq0Var.U.get(uriArr[ql1Var2.q.m()]);
                        if (rq0Var != null) {
                            rq0Var.b0 = z4;
                        }
                        ql1Var2.q = p71Var4;
                        p71Var3 = p71Var4;
                    }
                    if (objArr9[r31 == true ? 1 : 0] == null) {
                        wm1Var3.v0++;
                        sm1 sm1Var2 = new sm1(wm1Var3, iB);
                        objArr9[r31 == true ? 1 : 0] = sm1Var2;
                        zArr2[r31 == true ? 1 : 0] = z6;
                        if (wm1Var3.B0 != null) {
                            sm1Var2.b();
                            if (z8) {
                                z7 = z8;
                            } else {
                                vm1 vm1Var = wm1Var3.m0[wm1Var3.B0[iB]];
                                z7 = (vm1Var.m() == 0 || vm1Var.y(j, z6)) ? false : true;
                            }
                        } else {
                            z7 = z8;
                        }
                    } else {
                        z7 = z8;
                    }
                }
                length4 = i6;
                z4 = false;
                z6 = true;
                r9 = (r31 == true ? 1 : 0) + 1;
            }
            int i17 = length4;
            boolean z9 = z7;
            if (wm1Var3.v0 == 0) {
                rq0 rq0Var2 = (rq0) sq0Var.U.get(uriArr[ql1Var2.q.m()]);
                if (rq0Var2 != null) {
                    rq0Var2.b0 = false;
                }
                ql1Var2.n = null;
                wm1Var3.x0 = null;
                wm1Var3.I0 = true;
                arrayList.clear();
                if (a62Var.d()) {
                    if (wm1Var3.t0) {
                        for (vm1 vm1Var2 : wm1Var3.m0) {
                            vm1Var2.g();
                        }
                    }
                    a62Var.b();
                } else {
                    wm1Var3.D();
                }
                ql1Var = ql1Var2;
                i4 = i9;
                i2 = i12;
                objArr3 = objArr;
                i3 = i13;
                z3 = z9;
                iArr2 = iArr4;
                wm1VarArr = wm1VarArr3;
                wm1Var = wm1Var3;
            } else {
                boolean z10 = true;
                if (arrayList.isEmpty() || lw4.a(p71Var3, p71Var2)) {
                    ql1Var = ql1Var2;
                    i = i9;
                    i2 = i12;
                    objArr2 = objArr;
                    i3 = i13;
                    iArr2 = iArr4;
                    wm1VarArr = wm1VarArr3;
                    wm1Var = wm1Var3;
                } else {
                    if (wm1Var3.J0) {
                        ql1Var = ql1Var2;
                        i = i9;
                        i2 = i12;
                        objArr4 = objArr;
                        i3 = i13;
                        iArr2 = iArr4;
                        wm1VarArr = wm1VarArr3;
                        wm1Var = wm1Var3;
                    } else {
                        long j2 = j < 0 ? -j : 0L;
                        wl1 wl1VarV = wm1Var3.v();
                        long j3 = j2;
                        na2[] na2VarArrA = ql1Var2.a(wl1VarV, j);
                        ql1Var = ql1Var2;
                        List list = wm1Var3.f0;
                        i = i9;
                        i2 = i12;
                        Object[] objArr10 = objArr;
                        i3 = i13;
                        iArr2 = iArr4;
                        wm1VarArr = wm1VarArr3;
                        wm1Var = wm1Var3;
                        p71 p71Var5 = p71Var3;
                        p71Var5.b(j, j3, -9223372036854775807L, list, na2VarArrA);
                        if (p71Var5.m() != ql1Var.h.a(wl1VarV.U)) {
                            z10 = true;
                            objArr4 = objArr10;
                        } else {
                            z10 = true;
                            objArr2 = objArr10;
                        }
                    }
                    wm1Var.I0 = z10;
                    z2 = z10;
                    z3 = z2;
                    objArr3 = objArr4;
                    if (z3) {
                        wm1Var.E(j, z2);
                        i4 = i;
                        i5 = 0;
                        while (i5 < i4) {
                            if (objArr9[i5] != null) {
                                zArr2[i5] = z10;
                            }
                            i5++;
                            z10 = true;
                        }
                    } else {
                        i4 = i;
                    }
                }
                z2 = z5;
                z3 = z9;
                objArr3 = objArr2;
                if (z3) {
                    wm1Var.E(j, z2);
                    i4 = i;
                    i5 = 0;
                    while (i5 < i4) {
                        if (objArr9[i5] != null) {
                            zArr2[i5] = z10;
                        }
                        i5++;
                        z10 = true;
                    }
                } else {
                    i4 = i;
                }
            }
            ArrayList arrayList2 = wm1Var.j0;
            arrayList2.clear();
            for (int i18 = 0; i18 < i4; i18++) {
                Object obj = objArr9[i18];
                if (obj != null) {
                    arrayList2.add((sm1) obj);
                }
            }
            wm1Var.J0 = true;
            int i19 = 0;
            boolean z11 = false;
            Object[] objArr11 = objArr3;
            while (i19 < p71VarArr.length) {
                Object obj2 = objArr9[i19];
                int i20 = i3;
                if (iArr2[i19] == i20) {
                    obj2.getClass();
                    objArr5 = objArr11;
                    objArr5[i19] = obj2;
                    identityHashMap.put(obj2, Integer.valueOf(i20));
                    z11 = true;
                } else {
                    objArr5 = objArr11;
                    if (iArr[i19] == i20) {
                        r26.g(obj2 == null);
                    }
                }
                i19++;
                objArr11 = objArr5;
                i3 = i20;
            }
            Object[] objArr12 = objArr11;
            int i21 = i3;
            int i22 = i11;
            if (z11) {
                wm1VarArr[i22] = wm1Var;
                i11 = i22 + 1;
                if (i22 == 0) {
                    ql1Var.l = true;
                    if (z3) {
                        ((SparseArray) this.b0.S).clear();
                        z5 = true;
                    } else {
                        wm1[] wm1VarArr4 = this.l0;
                        if (wm1VarArr4.length == 0 || wm1Var != wm1VarArr4[0]) {
                            ((SparseArray) this.b0.S).clear();
                            z5 = true;
                        }
                    }
                } else {
                    ql1Var.l = i21 < this.m0;
                }
            }
            i10 = i21 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            wm1VarArr3 = wm1VarArr;
            objArr7 = objArr9;
            p71VarArr2 = p71VarArr3;
            length2 = i2;
            z4 = false;
            i9 = i4;
            objArr6 = objArr12;
            length4 = i17;
        }
        boolean z12 = z4;
        System.arraycopy(objArr6, z12 ? 1 : 0, no3VarArr, z12 ? 1 : 0, length2);
        wm1[] wm1VarArr5 = (wm1[]) lw4.S(i11, wm1VarArr3);
        this.l0 = wm1VarArr5;
        dj3 dj3VarN = st1.n(wm1VarArr5);
        AbstractList abstractListH = ui5.h(new y61(6), dj3VarN);
        this.c0.getClass();
        this.n0 = new of0(dj3VarN, abstractListH);
        return j;
    }

    @Override // defpackage.zr3
    public final long d() {
        return this.n0.d();
    }

    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        for (wm1 wm1Var : this.l0) {
            if (wm1Var.r0 == 2) {
                ql1 ql1Var = wm1Var.U;
                sq0 sq0Var = ql1Var.g;
                int iD = ql1Var.q.d();
                Uri[] uriArr = ql1Var.e;
                dm1 dm1VarA = (iD >= uriArr.length || iD == -1) ? null : sq0Var.a(uriArr[ql1Var.q.m()], true);
                if (dm1VarA == null) {
                    break;
                }
                st1 st1Var = dm1VarA.r;
                if (st1Var.isEmpty() || !dm1VarA.c) {
                    break;
                    break;
                }
                long j2 = dm1VarA.h - sq0Var.e0;
                long j3 = j - j2;
                int iC = lw4.c(st1Var, Long.valueOf(j3), true);
                long j4 = ((am1) st1Var.get(iC)).V;
                return wq3Var.a(j3, j4, iC != st1Var.size() - 1 ? ((am1) st1Var.get(iC + 1)).V : j4) + j2;
            }
        }
        return j;
    }

    public final wm1 f(String str, int i, Uri[] uriArr, mc1[] mc1VarArr, mc1 mc1Var, List list, Map map, long j) {
        return new wm1(str, i, this.g0, new ql1(this.R, this.S, uriArr, mc1VarArr, this.T, this.U, this.b0, list, this.f0), map, this.Z, j, mc1Var, this.V, this.W, this.X, this.Y, this.e0);
    }

    @Override // defpackage.jd2
    public final void g() throws IOException {
        for (wm1 wm1Var : this.k0) {
            wm1Var.B();
            if (wm1Var.K0 && !wm1Var.u0) {
                throw nx2.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    @Override // defpackage.zr3
    public final boolean h() {
        return this.n0.h();
    }

    @Override // defpackage.jd2
    public final long i(long j) {
        wm1[] wm1VarArr = this.l0;
        if (wm1VarArr.length > 0) {
            boolean zE = wm1VarArr[0].E(j, false);
            int i = 1;
            while (true) {
                wm1[] wm1VarArr2 = this.l0;
                if (i >= wm1VarArr2.length) {
                    break;
                }
                wm1VarArr2[i].E(j, zE);
                i++;
            }
            if (zE) {
                ((SparseArray) this.b0.S).clear();
            }
        }
        return j;
    }

    @Override // defpackage.jd2
    public final void j(long j) throws Throwable {
        for (wm1 wm1Var : this.l0) {
            if (wm1Var.t0 && !wm1Var.x()) {
                int length = wm1Var.m0.length;
                for (int i = 0; i < length; i++) {
                    wm1Var.m0[i].f(j, wm1Var.E0[i]);
                }
            }
        }
    }

    @Override // defpackage.jd2
    public final long m() {
        return -9223372036854775807L;
    }

    @Override // defpackage.jd2
    public final void n(id2 id2Var, long j) {
        tl1 tl1Var;
        boolean z;
        List list;
        List list2;
        int i;
        boolean z2;
        int i2;
        boolean z3;
        Uri[] uriArr;
        this.h0 = id2Var;
        sq0 sq0Var = this.S;
        sq0Var.getClass();
        sq0Var.V.add(this);
        hm1 hm1Var = sq0Var.a0;
        hm1Var.getClass();
        List list3 = hm1Var.g;
        List list4 = hm1Var.e;
        Map map = Collections.EMPTY_MAP;
        boolean zIsEmpty = list4.isEmpty();
        List list5 = hm1Var.h;
        int i3 = 0;
        this.i0 = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        tl1 tl1Var2 = this.R;
        boolean z4 = this.d0;
        if (zIsEmpty) {
            tl1Var = tl1Var2;
            z = z4;
            list = list3;
            list2 = list5;
        } else {
            mc1 mc1Var = hm1Var.j;
            int size = list4.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                list2 = list5;
                if (i4 >= list4.size()) {
                    break;
                }
                mc1 mc1Var2 = ((gm1) list4.get(i4)).b;
                int i6 = mc1Var2.t;
                String str = mc1Var2.j;
                if (i6 > 0 || lw4.r(2, str) != null) {
                    iArr[i4] = 2;
                    i5++;
                } else if (lw4.r(1, str) != null) {
                    iArr[i4] = 1;
                    i3++;
                } else {
                    iArr[i4] = -1;
                }
                i4++;
                list5 = list2;
            }
            if (i5 > 0) {
                z3 = false;
                i2 = i5;
                z2 = true;
            } else if (i3 < size) {
                z2 = false;
                i2 = size - i3;
                z3 = true;
            } else {
                z2 = false;
                i2 = size;
                z3 = false;
            }
            Uri[] uriArr2 = new Uri[i2];
            mc1[] mc1VarArr = new mc1[i2];
            int[] iArr2 = new int[i2];
            int i7 = 0;
            int i8 = 0;
            while (i7 < list4.size()) {
                if (z2) {
                    uriArr = uriArr2;
                    if (iArr[i7] == 2) {
                    }
                    i7++;
                    uriArr2 = uriArr;
                } else {
                    uriArr = uriArr2;
                }
                if (!z3 || iArr[i7] != 1) {
                    gm1 gm1Var = (gm1) list4.get(i7);
                    uriArr[i8] = gm1Var.a;
                    mc1VarArr[i8] = gm1Var.b;
                    iArr2[i8] = i7;
                    i8++;
                }
                i7++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = mc1VarArr[0].j;
            int iQ = lw4.q(2, str2);
            int iQ2 = lw4.q(1, str2);
            boolean z5 = (iQ2 == 1 || (iQ2 == 0 && list3.isEmpty())) && iQ <= 1 && iQ2 + iQ > 0;
            tl1Var = tl1Var2;
            list = list3;
            z = z4;
            wm1 wm1VarF = f("main", (z2 || iQ2 <= 0) ? 0 : 1, uriArr3, mc1VarArr, hm1Var.j, hm1Var.k, map, j);
            arrayList.add(wm1VarF);
            arrayList2.add(iArr2);
            if (z && z5) {
                ArrayList arrayList3 = new ArrayList();
                if (iQ > 0) {
                    mc1[] mc1VarArr2 = new mc1[i2];
                    int i9 = 0;
                    while (i9 < i2) {
                        mc1 mc1Var3 = mc1VarArr[i9];
                        String strR = lw4.r(2, mc1Var3.j);
                        String strD = nl2.d(strR);
                        lc1 lc1Var = new lc1();
                        lc1Var.a = mc1Var3.a;
                        lc1Var.b = mc1Var3.b;
                        lc1Var.c = st1.m(mc1Var3.c);
                        lc1Var.k = nl2.n(mc1Var3.l);
                        lc1Var.l = nl2.n(strD);
                        lc1Var.i = strR;
                        lc1Var.j = mc1Var3.k;
                        lc1Var.g = mc1Var3.g;
                        lc1Var.h = mc1Var3.h;
                        lc1Var.r = mc1Var3.s;
                        lc1Var.s = mc1Var3.t;
                        lc1Var.t = mc1Var3.u;
                        lc1Var.e = mc1Var3.e;
                        lc1Var.f = mc1Var3.f;
                        mc1VarArr2[i9] = new mc1(lc1Var);
                        i9++;
                        mc1VarArr = mc1VarArr;
                    }
                    mc1[] mc1VarArr3 = mc1VarArr;
                    arrayList3.add(new aj4("main", mc1VarArr2));
                    if (iQ2 > 0 && (mc1Var != null || list.isEmpty())) {
                        arrayList3.add(new aj4("main:audio", k(mc1VarArr3[0], mc1Var, false)));
                    }
                    List list6 = hm1Var.k;
                    if (list6 != null) {
                        for (int i10 = 0; i10 < list6.size(); i10++) {
                            arrayList3.add(new aj4(cd2.l(i10, "main:cc:"), ((pq0) tl1Var).b((mc1) list6.get(i10))));
                        }
                    }
                } else {
                    mc1[] mc1VarArr4 = new mc1[i2];
                    for (int i11 = 0; i11 < i2; i11++) {
                        mc1VarArr4[i11] = k(mc1VarArr[i11], mc1Var, true);
                    }
                    arrayList3.add(new aj4("main", mc1VarArr4));
                }
                lc1 lc1Var2 = new lc1();
                lc1Var2.a = "ID3";
                lc1Var2.l = nl2.n("application/id3");
                aj4 aj4Var = new aj4("main:id3", new mc1(lc1Var2));
                arrayList3.add(aj4Var);
                wm1VarF.C((aj4[]) arrayList3.toArray(new aj4[0]), arrayList3.indexOf(aj4Var));
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayList arrayList6 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        int i12 = 0;
        while (i12 < list.size()) {
            List list7 = list;
            String str3 = ((fm1) list7.get(i12)).c;
            if (hashSet.add(str3)) {
                arrayList4.clear();
                arrayList5.clear();
                arrayList6.clear();
                boolean z6 = true;
                for (int i13 = 0; i13 < list7.size(); i13++) {
                    String str4 = ((fm1) list7.get(i13)).c;
                    int i14 = lw4.a;
                    if (str3.equals(str4)) {
                        fm1 fm1Var = (fm1) list7.get(i13);
                        arrayList6.add(Integer.valueOf(i13));
                        Uri uri = fm1Var.a;
                        mc1 mc1Var4 = fm1Var.b;
                        arrayList4.add(uri);
                        arrayList5.add(mc1Var4);
                        z6 &= lw4.q(1, mc1Var4.j) == 1;
                    }
                }
                String strConcat = "audio:".concat(str3);
                int i15 = lw4.a;
                list = list7;
                i = i12;
                wm1 wm1VarF2 = f(strConcat, 1, (Uri[]) arrayList4.toArray(new Uri[0]), (mc1[]) arrayList5.toArray(new mc1[0]), null, Collections.EMPTY_LIST, map, j);
                arrayList2.add(ex2.i(arrayList6));
                arrayList.add(wm1VarF2);
                if (z && z6) {
                    wm1VarF2.C(new aj4[]{new aj4(strConcat, (mc1[]) arrayList5.toArray(new mc1[0]))}, new int[0]);
                }
            } else {
                i = i12;
                list = list7;
            }
            i12 = i + 1;
        }
        this.m0 = arrayList.size();
        for (int i16 = 0; i16 < list2.size(); i16++) {
            fm1 fm1Var2 = (fm1) list2.get(i16);
            StringBuilder sbL = sc0.l(i16, "subtitle:", ":");
            sbL.append(fm1Var2.c);
            String string = sbL.toString();
            mc1 mc1Var5 = fm1Var2.b;
            wm1 wm1VarF3 = f(string, 3, new Uri[]{fm1Var2.a}, new mc1[]{mc1Var5}, null, Collections.EMPTY_LIST, map, j);
            arrayList2.add(new int[]{i16});
            arrayList.add(wm1VarF3);
            wm1VarF3.C(new aj4[]{new aj4(string, ((pq0) tl1Var).b(mc1Var5))}, new int[0]);
        }
        this.k0 = (wm1[]) arrayList.toArray(new wm1[0]);
        this.i0 = this.k0.length;
        for (int i17 = 0; i17 < this.m0; i17++) {
            this.k0[i17].U.l = true;
        }
        for (wm1 wm1Var : this.k0) {
            if (!wm1Var.u0) {
                d62 d62Var = new d62();
                d62Var.a = wm1Var.G0;
                wm1Var.p(new e62(d62Var));
            }
        }
        this.l0 = this.k0;
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        bj4 bj4Var = this.j0;
        bj4Var.getClass();
        return bj4Var;
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        if (this.j0 != null) {
            return this.n0.p(e62Var);
        }
        for (wm1 wm1Var : this.k0) {
            if (!wm1Var.u0) {
                d62 d62Var = new d62();
                d62Var.a = wm1Var.G0;
                wm1Var.p(new e62(d62Var));
            }
        }
        return false;
    }

    @Override // defpackage.zr3
    public final long q() {
        return this.n0.q();
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        this.n0.t(j);
    }
}
