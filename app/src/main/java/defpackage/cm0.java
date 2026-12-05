package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cm0 implements jd2, yr3, t90 {
    public static final Pattern o0 = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern p0 = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final int R;
    public final ne1 S;
    public final pj4 T;
    public final uy0 U;
    public final q52 V;
    public final r74 W;
    public final long X;
    public final b62 Y;
    public final p9 Z;
    public final bj4 a0;
    public final bm0[] b0;
    public final hl0 c0;
    public final a73 d0;
    public final fj2 f0;
    public final qy0 g0;
    public id2 h0;
    public of0 k0;
    public xl0 l0;
    public int m0;
    public List n0;
    public u90[] i0 = new u90[0];
    public o51[] j0 = new o51[0];
    public final IdentityHashMap e0 = new IdentityHashMap();

    public cm0(int i, xl0 xl0Var, r74 r74Var, int i2, ne1 ne1Var, pj4 pj4Var, uy0 uy0Var, qy0 qy0Var, q52 q52Var, fj2 fj2Var, long j, b62 b62Var, p9 p9Var, hl0 hl0Var, gm0 gm0Var, c73 c73Var) {
        int i3;
        int i4;
        int[][] iArr;
        boolean[] zArr;
        mc1[] mc1VarArrL;
        vt0 vt0VarA;
        Integer num;
        this.R = i;
        this.l0 = xl0Var;
        this.W = r74Var;
        this.m0 = i2;
        this.S = ne1Var;
        this.T = pj4Var;
        this.U = uy0Var;
        this.g0 = qy0Var;
        this.V = q52Var;
        this.f0 = fj2Var;
        this.X = j;
        this.Y = b62Var;
        this.Z = p9Var;
        this.c0 = hl0Var;
        this.d0 = new a73(xl0Var, gm0Var, p9Var);
        int i5 = 0;
        hl0Var.getClass();
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        this.k0 = new of0(dj3Var, dj3Var);
        ay2 ay2VarB = xl0Var.b(i2);
        List list = ay2VarB.d;
        this.n0 = list;
        List list2 = ay2VarB.c;
        int size = list2.size();
        HashMap map = new HashMap(mj5.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            map.put(Long.valueOf(((g8) list2.get(i6)).a), Integer.valueOf(i6));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        for (int i7 = 0; i7 < size; i7++) {
            g8 g8Var = (g8) list2.get(i7);
            List list3 = g8Var.e;
            List list4 = g8Var.f;
            vt0 vt0VarA2 = a("http://dashif.org/guidelines/trickmode", list3);
            vt0VarA2 = vt0VarA2 == null ? a("http://dashif.org/guidelines/trickmode", list4) : vt0VarA2;
            int iIntValue = (vt0VarA2 == null || (num = (Integer) map.get(Long.valueOf(Long.parseLong(vt0VarA2.b)))) == null) ? i7 : num.intValue();
            if (iIntValue == i7 && (vt0VarA = a("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = vt0VarA.b;
                int i8 = lw4.a;
                for (String str2 : str.split(",", -1)) {
                    Integer num2 = (Integer) map.get(Long.valueOf(Long.parseLong(str2)));
                    if (num2 != null) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i7) {
                List list5 = (List) sparseArray.get(i7);
                List list6 = (List) sparseArray.get(iIntValue);
                list6.addAll(list5);
                sparseArray.put(i7, list6);
                arrayList.remove(list5);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i9 = 0; i9 < size2; i9++) {
            int[] iArrI = ex2.i((Collection) arrayList.get(i9));
            iArr2[i9] = iArrI;
            Arrays.sort(iArrI);
        }
        boolean[] zArr2 = new boolean[size2];
        mc1[][] mc1VarArr = new mc1[size2][];
        int i10 = 0;
        int i11 = 0;
        while (i10 < size2) {
            int[] iArr3 = iArr2[i10];
            int length = iArr3.length;
            int i12 = i5;
            while (true) {
                if (i12 >= length) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((g8) list2.get(iArr3[i12])).c;
                iArr = iArr2;
                while (i5 < list7.size()) {
                    if (!((bk3) list7.get(i5)).U.isEmpty()) {
                        zArr2[i10] = true;
                        i11++;
                        break;
                    }
                    i5++;
                }
                i12++;
                iArr2 = iArr;
                i5 = 0;
            }
            int[] iArr4 = iArr[i10];
            int length2 = iArr4.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length2) {
                    zArr = zArr2;
                    mc1VarArrL = new mc1[0];
                    break;
                }
                int i14 = iArr4[i13];
                g8 g8Var2 = (g8) list2.get(i14);
                List list8 = ((g8) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    vt0 vt0Var = (vt0) list8.get(i15);
                    int i16 = length2;
                    zArr = zArr2;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(vt0Var.a)) {
                        lc1 lc1Var = new lc1();
                        lc1Var.l = nl2.n("application/cea-608");
                        lc1Var.a = cd2.t(new StringBuilder(), g8Var2.a, ":cea608");
                        mc1VarArrL = l(vt0Var, o0, new mc1(lc1Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(vt0Var.a)) {
                        lc1 lc1Var2 = new lc1();
                        lc1Var2.l = nl2.n("application/cea-708");
                        lc1Var2.a = cd2.t(new StringBuilder(), g8Var2.a, ":cea708");
                        mc1VarArrL = l(vt0Var, p0, new mc1(lc1Var2));
                        break;
                    }
                    i15++;
                    length2 = i16;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            mc1VarArr[i10] = mc1VarArrL;
            if (mc1VarArrL.length != 0) {
                i11++;
            }
            i10++;
            zArr2 = zArr;
            iArr2 = iArr;
            i5 = 0;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        int size3 = list.size() + i11 + size2;
        aj4[] aj4VarArr = new aj4[size3];
        bm0[] bm0VarArr = new bm0[size3];
        int i17 = 0;
        int i18 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            int length3 = iArr7.length;
            int i19 = 0;
            while (i19 < length3) {
                arrayList3.addAll(((g8) list2.get(iArr7[i19])).c);
                i19++;
                size2 = size2;
            }
            int i20 = size2;
            int size4 = arrayList3.size();
            mc1[] mc1VarArr2 = new mc1[size4];
            int i21 = 0;
            while (i21 < size4) {
                int i22 = size4;
                mc1 mc1Var = ((bk3) arrayList3.get(i21)).R;
                mc1[][] mc1VarArr3 = mc1VarArr;
                lc1 lc1VarA = mc1Var.a();
                lc1VarA.I = uy0Var.e(mc1Var);
                mc1VarArr2[i21] = new mc1(lc1VarA);
                i21++;
                size4 = i22;
                mc1VarArr = mc1VarArr3;
            }
            mc1[][] mc1VarArr4 = mc1VarArr;
            g8 g8Var3 = (g8) list2.get(iArr7[0]);
            int i23 = i18;
            long j2 = g8Var3.a;
            String string = j2 != -1 ? Long.toString(j2) : cd2.l(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            if (mc1VarArr4[i17].length != 0) {
                i4 = i3 + 1;
            } else {
                i4 = i3;
                i3 = -1;
            }
            k(ne1Var, mc1VarArr2);
            List list9 = list2;
            aj4VarArr[i23] = new aj4(string, mc1VarArr2);
            int i25 = g8Var3.b;
            qt1 qt1Var2 = st1.S;
            dj3 dj3Var2 = dj3.V;
            bm0 bm0Var = new bm0(i25, 0, iArr7, i23, i24, i3, -1, dj3Var2);
            int i26 = i23;
            bm0VarArr[i26] = bm0Var;
            int i27 = -1;
            if (i24 != -1) {
                String strP = t00.p(string, ":emsg");
                lc1 lc1Var3 = new lc1();
                lc1Var3.a = strP;
                lc1Var3.l = nl2.n("application/x-emsg");
                aj4VarArr[i24] = new aj4(strP, new mc1(lc1Var3));
                bm0 bm0Var2 = new bm0(5, 1, iArr7, i26, -1, -1, -1, dj3Var2);
                i26 = i26;
                bm0VarArr[i24] = bm0Var2;
                i27 = -1;
            }
            if (i3 != i27) {
                String strP2 = t00.p(string, ":cc");
                bm0VarArr[i3] = new bm0(3, 1, iArr7, i26, -1, -1, -1, st1.n(mc1VarArr4[i17]));
                k(ne1Var, mc1VarArr4[i17]);
                aj4VarArr[i3] = new aj4(strP2, mc1VarArr4[i17]);
            }
            i17++;
            size2 = i20;
            i18 = i4;
            mc1VarArr = mc1VarArr4;
            list2 = list9;
        }
        int i28 = 0;
        while (i28 < list.size()) {
            q51 q51Var = (q51) list.get(i28);
            lc1 lc1Var4 = new lc1();
            lc1Var4.a = q51Var.a();
            lc1Var4.l = nl2.n("application/x-emsg");
            aj4VarArr[i18] = new aj4(q51Var.a() + ":" + i28, new mc1(lc1Var4));
            qt1 qt1Var3 = st1.S;
            bm0VarArr[i18] = new bm0(5, 2, new int[0], -1, -1, -1, i28, dj3.V);
            i28++;
            i18++;
        }
        Pair pairCreate = Pair.create(new bj4(aj4VarArr), bm0VarArr);
        this.a0 = (bj4) pairCreate.first;
        this.b0 = (bm0[]) pairCreate.second;
    }

    public static vt0 a(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            vt0 vt0Var = (vt0) list.get(i);
            if (str.equals(vt0Var.a)) {
                return vt0Var;
            }
        }
        return null;
    }

    public static void k(ne1 ne1Var, mc1[] mc1VarArr) {
        for (int i = 0; i < mc1VarArr.length; i++) {
            mc1 mc1Var = mc1VarArr[i];
            pq0 pq0Var = (pq0) ne1Var.U;
            if (pq0Var.c && pq0Var.b.c(mc1Var)) {
                lc1 lc1VarA = mc1Var.a();
                String str = mc1Var.j;
                lc1VarA.l = nl2.n("application/x-media3-cues");
                lc1VarA.F = pq0Var.b.m(mc1Var);
                StringBuilder sb = new StringBuilder();
                sb.append(mc1Var.m);
                sb.append(str != null ? " ".concat(str) : "");
                lc1VarA.i = sb.toString();
                lc1VarA.q = Long.MAX_VALUE;
                mc1Var = new mc1(lc1VarA);
            }
            mc1VarArr[i] = mc1Var;
        }
    }

    public static mc1[] l(vt0 vt0Var, Pattern pattern, mc1 mc1Var) {
        String str = vt0Var.b;
        if (str == null) {
            return new mc1[]{mc1Var};
        }
        int i = lw4.a;
        String[] strArrSplit = str.split(";", -1);
        mc1[] mc1VarArr = new mc1[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            Matcher matcher = pattern.matcher(strArrSplit[i2]);
            if (!matcher.matches()) {
                return new mc1[]{mc1Var};
            }
            int i3 = Integer.parseInt(matcher.group(1));
            lc1 lc1VarA = mc1Var.a();
            lc1VarA.a = mc1Var.a + ":" + i3;
            lc1VarA.E = i3;
            lc1VarA.d = matcher.group(2);
            mc1VarArr[i2] = new mc1(lc1VarA);
        }
        return mc1VarArr;
    }

    public final int b(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            bm0[] bm0VarArr = this.b0;
            int i3 = bm0VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && bm0VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0250  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) throws Throwable {
        int i;
        boolean z;
        int[] iArr;
        int i2;
        int[] iArr2;
        boolean z2;
        ?? r6;
        aj4 aj4VarA;
        st1 st1Var;
        int i3;
        z63 z63Var;
        boolean z3;
        int[] iArr3 = new int[p71VarArr.length];
        int i4 = 0;
        while (true) {
            i = -1;
            if (i4 >= p71VarArr.length) {
                break;
            }
            p71 p71Var = p71VarArr[i4];
            if (p71Var != null) {
                iArr3[i4] = this.a0.b(p71Var.c());
            } else {
                iArr3[i4] = -1;
            }
            i4++;
        }
        for (int i5 = 0; i5 < p71VarArr.length; i5++) {
            if (p71VarArr[i5] == null || !zArr[i5]) {
                no3 no3Var = no3VarArr[i5];
                if (no3Var instanceof u90) {
                    ((u90) no3Var).y(this);
                } else if (no3Var instanceof s90) {
                    s90 s90Var = (s90) no3Var;
                    u90 u90Var = s90Var.V;
                    boolean[] zArr3 = u90Var.U;
                    int i6 = s90Var.T;
                    r26.g(zArr3[i6]);
                    u90Var.U[i6] = false;
                }
                no3VarArr[i5] = null;
            }
        }
        int i7 = 0;
        while (true) {
            z = true;
            if (i7 >= p71VarArr.length) {
                break;
            }
            no3 no3Var2 = no3VarArr[i7];
            if ((no3Var2 instanceof l21) || (no3Var2 instanceof s90)) {
                int iB = b(iArr3, i7);
                if (iB == -1) {
                    z3 = no3VarArr[i7] instanceof l21;
                } else {
                    no3 no3Var3 = no3VarArr[i7];
                    z3 = (no3Var3 instanceof s90) && ((s90) no3Var3).R == no3VarArr[iB];
                }
                if (!z3) {
                    no3 no3Var4 = no3VarArr[i7];
                    if (no3Var4 instanceof s90) {
                        s90 s90Var2 = (s90) no3Var4;
                        u90 u90Var2 = s90Var2.V;
                        boolean[] zArr4 = u90Var2.U;
                        int i8 = s90Var2.T;
                        r26.g(zArr4[i8]);
                        u90Var2.U[i8] = false;
                    }
                    no3VarArr[i7] = null;
                }
            }
            i7++;
        }
        int i9 = 0;
        while (i9 < p71VarArr.length) {
            p71 p71Var2 = p71VarArr[i9];
            if (p71Var2 == null) {
                i2 = i9;
                iArr2 = iArr3;
                z2 = z;
            } else {
                no3 no3Var5 = no3VarArr[i9];
                if (no3Var5 == null) {
                    zArr2[i9] = z;
                    bm0 bm0Var = this.b0[iArr3[i9]];
                    int i10 = bm0Var.c;
                    if (i10 == 0) {
                        int i11 = bm0Var.f;
                        boolean z4 = i11 != i ? z : false;
                        if (z4) {
                            aj4VarA = this.a0.a(i11);
                            r6 = z;
                        } else {
                            r6 = 0;
                            aj4VarA = null;
                        }
                        int i12 = bm0Var.g;
                        if (i12 != i) {
                            st1Var = this.b0[i12].h;
                        } else {
                            qt1 qt1Var = st1.S;
                            st1Var = dj3.V;
                        }
                        int size = st1Var.size() + r6;
                        boolean z5 = z;
                        mc1[] mc1VarArr = new mc1[size];
                        int[] iArr4 = new int[size];
                        if (z4) {
                            mc1VarArr[0] = aj4VarA.d[0];
                            iArr4[0] = 5;
                            i3 = z5 ? 1 : 0;
                        } else {
                            i3 = 0;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i13 = 0; i13 < st1Var.size(); i13++) {
                            mc1 mc1Var = (mc1) st1Var.get(i13);
                            mc1VarArr[i3] = mc1Var;
                            iArr4[i3] = 3;
                            arrayList.add(mc1Var);
                            i3 += z5 ? 1 : 0;
                        }
                        if (this.l0.d && z4) {
                            a73 a73Var = this.d0;
                            z63Var = new z63(a73Var, a73Var.R);
                        } else {
                            z63Var = null;
                        }
                        ne1 ne1Var = this.S;
                        b62 b62Var = this.Y;
                        xl0 xl0Var = this.l0;
                        r74 r74Var = this.W;
                        int i14 = this.m0;
                        int[] iArr5 = bm0Var.a;
                        int i15 = bm0Var.b;
                        long j2 = this.X;
                        i2 = i9;
                        pj4 pj4Var = this.T;
                        bn0 bn0VarI = ((an0) ne1Var.T).I();
                        if (pj4Var != null) {
                            bn0VarI.f(pj4Var);
                        }
                        z63 z63Var2 = z63Var;
                        iArr2 = iArr3;
                        z2 = true;
                        u90 u90Var3 = new u90(bm0Var.b, iArr4, mc1VarArr, new wp0((pq0) ne1Var.U, b62Var, xl0Var, r74Var, i14, iArr5, p71Var2, i15, bn0VarI, j2, ne1Var.S, z4, arrayList, z63Var), this, this.Z, j, this.U, this.g0, this.V, this.f0);
                        synchronized (this) {
                            this.e0.put(u90Var3, z63Var2);
                        }
                        no3VarArr[i2] = u90Var3;
                    } else {
                        i2 = i9;
                        iArr2 = iArr3;
                        z2 = z;
                        if (i10 == 2) {
                            no3VarArr[i2] = new o51((q51) this.n0.get(bm0Var.d), p71Var2.c().d[0], this.l0.d);
                        }
                    }
                } else {
                    i2 = i9;
                    iArr2 = iArr3;
                    z2 = z;
                    if (no3Var5 instanceof u90) {
                        ((u90) no3Var5).V.j = p71Var2;
                    }
                }
            }
            i9 = i2 + 1;
            z = z2;
            iArr3 = iArr2;
            i = -1;
        }
        int[] iArr6 = iArr3;
        boolean z6 = z;
        int i16 = 0;
        while (i16 < p71VarArr.length) {
            if (no3VarArr[i16] != null || p71VarArr[i16] == null) {
                iArr = iArr6;
            } else {
                bm0 bm0Var2 = this.b0[iArr6[i16]];
                if (bm0Var2.c == z6) {
                    iArr = iArr6;
                    int iB2 = b(iArr, i16);
                    if (iB2 == -1) {
                        no3VarArr[i16] = new l21();
                    } else {
                        u90 u90Var4 = (u90) no3VarArr[iB2];
                        int i17 = bm0Var2.b;
                        boolean[] zArr5 = u90Var4.U;
                        mo3[] mo3VarArr = u90Var4.e0;
                        int i18 = 0;
                        while (true) {
                            if (i18 >= mo3VarArr.length) {
                                throw new IllegalStateException();
                            }
                            if (u90Var4.S[i18] == i17) {
                                r26.g(zArr5[i18] ^ z6);
                                zArr5[i18] = z6;
                                mo3VarArr[i18].y(j, z6);
                                no3VarArr[i16] = new s90(u90Var4, u90Var4, mo3VarArr[i18], i18);
                                break;
                            }
                            i18++;
                        }
                    }
                } else {
                    iArr = iArr6;
                }
            }
            i16++;
            iArr6 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (no3 no3Var6 : no3VarArr) {
            if (no3Var6 instanceof u90) {
                arrayList2.add((u90) no3Var6);
            } else if (no3Var6 instanceof o51) {
                arrayList3.add((o51) no3Var6);
            }
        }
        u90[] u90VarArr = new u90[arrayList2.size()];
        this.i0 = u90VarArr;
        arrayList2.toArray(u90VarArr);
        o51[] o51VarArr = new o51[arrayList3.size()];
        this.j0 = o51VarArr;
        arrayList3.toArray(o51VarArr);
        hl0 hl0Var = this.c0;
        AbstractList abstractListH = ui5.h(new i2(11), arrayList2);
        hl0Var.getClass();
        this.k0 = new of0(arrayList2, abstractListH);
        return j;
    }

    @Override // defpackage.zr3
    public final long d() {
        return this.k0.d();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        long jF;
        int i = 0;
        for (u90 u90Var : this.i0) {
            if (u90Var.R == 2) {
                up0[] up0VarArr = u90Var.V.i;
                int length = up0VarArr.length;
                while (i < length) {
                    up0 up0Var = up0VarArr[i];
                    km0 km0Var = up0Var.d;
                    long j2 = up0Var.f;
                    km0 km0Var2 = up0Var.d;
                    if (km0Var != null) {
                        long jD = up0Var.d();
                        if (jD != 0) {
                            r26.h(km0Var2);
                            long jP = km0Var2.p(j, up0Var.e) + j2;
                            long jF2 = up0Var.f(jP);
                            if (jF2 >= j) {
                                jF = jF2;
                            } else {
                                if (jD != -1) {
                                    r26.h(km0Var2);
                                    if (jP >= ((km0Var2.v() + j2) + jD) - 1) {
                                        jF = jF2;
                                    }
                                }
                                jF = up0Var.f(jP + 1);
                            }
                            return wq3Var.a(j, jF2, jF);
                        }
                    }
                    i++;
                    j = j;
                }
                break;
            }
        }
        return j;
    }

    @Override // defpackage.jd2
    public final void g() {
        this.Y.a();
    }

    @Override // defpackage.zr3
    public final boolean h() {
        return this.k0.h();
    }

    @Override // defpackage.jd2
    public final long i(long j) throws Throwable {
        int i;
        ds dsVar;
        u90[] u90VarArr = this.i0;
        int length = u90VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            u90 u90Var = u90VarArr[i2];
            mo3[] mo3VarArr = u90Var.e0;
            mo3 mo3Var = u90Var.d0;
            a62 a62Var = u90Var.Z;
            ArrayList arrayList = u90Var.b0;
            u90Var.k0 = j;
            if (u90Var.v()) {
                u90Var.j0 = j;
                i = i2;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 < arrayList.size()) {
                        dsVar = (ds) arrayList.get(i3);
                        long j2 = dsVar.X;
                        i = i2;
                        if (j2 == j && dsVar.b0 == -9223372036854775807L) {
                            break;
                        }
                        if (j2 <= j) {
                            i3++;
                            i2 = i;
                        }
                    } else {
                        i = i2;
                    }
                    dsVar = null;
                    break;
                }
                if (dsVar != null ? mo3Var.x(dsVar.c(0)) : mo3Var.y(j, j < u90Var.d())) {
                    u90Var.l0 = u90Var.x(mo3Var.m(), 0);
                    for (mo3 mo3Var2 : mo3VarArr) {
                        mo3Var2.y(j, true);
                    }
                } else {
                    u90Var.j0 = j;
                    u90Var.n0 = false;
                    arrayList.clear();
                    u90Var.l0 = 0;
                    if (a62Var.d()) {
                        mo3Var.g();
                        for (mo3 mo3Var3 : mo3VarArr) {
                            mo3Var3.g();
                        }
                        a62Var.b();
                    } else {
                        a62Var.c = null;
                        mo3Var.w(false);
                        for (mo3 mo3Var4 : u90Var.e0) {
                            mo3Var4.w(false);
                        }
                    }
                    i2 = i + 1;
                }
            }
            i2 = i + 1;
        }
        for (o51 o51Var : this.j0) {
            int iB = lw4.b(o51Var.T, j, true);
            o51Var.X = iB;
            o51Var.Y = (o51Var.U && iB == o51Var.T.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // defpackage.jd2
    public final void j(long j) throws Throwable {
        long j2;
        for (u90 u90Var : this.i0) {
            if (!u90Var.v()) {
                mo3 mo3Var = u90Var.d0;
                int i = mo3Var.q;
                mo3Var.f(j, true);
                mo3 mo3Var2 = u90Var.d0;
                int i2 = mo3Var2.q;
                if (i2 > i) {
                    synchronized (mo3Var2) {
                        j2 = mo3Var2.p == 0 ? Long.MIN_VALUE : mo3Var2.n[mo3Var2.r];
                    }
                    int i3 = 0;
                    while (true) {
                        mo3[] mo3VarArr = u90Var.e0;
                        if (i3 >= mo3VarArr.length) {
                            break;
                        }
                        mo3VarArr[i3].f(j2, u90Var.U[i3]);
                        i3++;
                    }
                }
                int iMin = Math.min(u90Var.x(i2, 0), u90Var.l0);
                if (iMin > 0) {
                    lw4.V(u90Var.b0, 0, iMin);
                    u90Var.l0 -= iMin;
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
        this.h0 = id2Var;
        id2Var.f(this);
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        return this.a0;
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        return this.k0.p(e62Var);
    }

    @Override // defpackage.zr3
    public final long q() {
        return this.k0.q();
    }

    @Override // defpackage.yr3
    public final void s(zr3 zr3Var) {
        this.h0.s(this);
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        this.k0.t(j);
    }
}
