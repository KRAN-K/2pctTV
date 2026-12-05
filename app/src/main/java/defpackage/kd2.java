package defpackage;

import android.media.Spatializer;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kd2 {
    public final Object a;
    public final Object b;
    public final no3[] c;
    public boolean d;
    public boolean e;
    public ld2 f;
    public boolean g;
    public final boolean[] h;
    public final ms[] i;
    public final d82 j;
    public final oj2 k;
    public kd2 l;
    public bj4 m;
    public kj4 n;
    public long o;

    public kd2(ms[] msVarArr, long j, d82 d82Var, po0 po0Var, oj2 oj2Var, ld2 ld2Var, kj4 kj4Var) {
        this.i = msVarArr;
        this.o = j;
        this.j = d82Var;
        this.k = oj2Var;
        aj2 aj2Var = ld2Var.a;
        this.b = aj2Var.a;
        this.f = ld2Var;
        this.m = bj4.d;
        this.n = kj4Var;
        this.c = new no3[msVarArr.length];
        this.h = new boolean[msVarArr.length];
        long j2 = ld2Var.b;
        long j3 = ld2Var.d;
        oj2Var.getClass();
        Object obj = aj2Var.a;
        int i = p73.j;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        aj2 aj2VarA = aj2Var.a(pair.second);
        nj2 nj2Var = (nj2) ((HashMap) oj2Var.e).get(obj2);
        nj2Var.getClass();
        ((HashSet) oj2Var.h).add(nj2Var);
        mj2 mj2Var = (mj2) ((HashMap) oj2Var.f).get(nj2Var);
        if (mj2Var != null) {
            mj2Var.a.enable(mj2Var.b);
        }
        nj2Var.c.add(aj2VarA);
        jd2 jd2VarCreatePeriod = nj2Var.a.createPeriod(aj2VarA, po0Var, j2);
        ((IdentityHashMap) oj2Var.d).put(jd2VarCreatePeriod, nj2Var);
        oj2Var.d();
        this.a = j3 != -9223372036854775807L ? new tb0(jd2VarCreatePeriod, true, 0L, j3) : jd2VarCreatePeriod;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, jd2] */
    public final long a(kj4 kj4Var, long j, boolean z, boolean[] zArr) {
        ms[] msVarArr;
        no3[] no3VarArr;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= kj4Var.S) {
                break;
            }
            if (z || !kj4Var.E(this.n, i)) {
                z2 = false;
            }
            this.h[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            msVarArr = this.i;
            int length = msVarArr.length;
            no3VarArr = this.c;
            if (i2 >= length) {
                break;
            }
            if (msVarArr[i2].S == -2) {
                no3VarArr[i2] = null;
            }
            i2++;
        }
        b();
        this.n = kj4Var;
        c();
        long jC = this.a.c((p71[]) kj4Var.U, this.h, this.c, zArr, j);
        for (int i3 = 0; i3 < msVarArr.length; i3++) {
            if (msVarArr[i3].S == -2 && this.n.F(i3)) {
                no3VarArr[i3] = new l21();
            }
        }
        this.e = false;
        for (int i4 = 0; i4 < no3VarArr.length; i4++) {
            if (no3VarArr[i4] != null) {
                r26.g(kj4Var.F(i4));
                if (msVarArr[i4].S != -2) {
                    this.e = true;
                }
            } else {
                r26.g(((p71[]) kj4Var.U)[i4] == null);
            }
        }
        return jC;
    }

    public final void b() {
        if (this.l != null) {
            return;
        }
        int i = 0;
        while (true) {
            kj4 kj4Var = this.n;
            if (i >= kj4Var.S) {
                return;
            }
            boolean zF = kj4Var.F(i);
            p71 p71Var = ((p71[]) this.n.U)[i];
            if (zF && p71Var != null) {
                p71Var.l();
            }
            i++;
        }
    }

    public final void c() {
        if (this.l != null) {
            return;
        }
        int i = 0;
        while (true) {
            kj4 kj4Var = this.n;
            if (i >= kj4Var.S) {
                return;
            }
            boolean zF = kj4Var.F(i);
            p71 p71Var = ((p71[]) this.n.U)[i];
            if (zF && p71Var != null) {
                p71Var.i();
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, zr3] */
    public final long d() {
        if (!this.d) {
            return this.f.b;
        }
        long jQ = this.e ? this.a.q() : Long.MIN_VALUE;
        return jQ == Long.MIN_VALUE ? this.f.e : jQ;
    }

    public final long e() {
        return this.f.b + this.o;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, zr3] */
    public final boolean f() {
        if (this.d) {
            return !this.e || this.a.q() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, jd2] */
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
    public final void g() {
        b();
        ?? r0 = this.a;
        try {
            boolean z = r0 instanceof tb0;
            oj2 oj2Var = this.k;
            if (z) {
                oj2Var.h(((tb0) r0).R);
            } else {
                oj2Var.h(r0);
            }
        } catch (RuntimeException e) {
            qi5.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v31, types: [android.util.Pair] */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r15v19, types: [o71] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r5v4, types: [o71[]] */
    /* JADX WARN: Type inference failed for: r6v65 */
    /* JADX WARN: Type inference failed for: r6v66, types: [os0] */
    /* JADX WARN: Type inference failed for: r6v68 */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Type inference failed for: r6v77 */
    /* JADX WARN: Type inference failed for: r7v100 */
    /* JADX WARN: Type inference failed for: r7v44, types: [o71] */
    /* JADX WARN: Type inference failed for: r7v62, types: [o71] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.util.Pair] */
    /* JADX WARN: Type inference failed for: r7v93 */
    public final kj4 h(float f, qb4 qb4Var) {
        final qs0 qs0Var;
        aj4 aj4Var;
        Pair pairI;
        final ?? r0;
        Object obj;
        boolean z;
        dj3 dj3VarQ;
        p71 k8Var;
        int i;
        int[] iArr;
        aj4 aj4Var2;
        int i2;
        hj4 hj4Var;
        int[] iArr2;
        Object o71Var;
        aj4 aj4Var3;
        int[] iArr3;
        qa1 qa1Var;
        int[] iArr4;
        d82 d82Var = this.j;
        ms[] msVarArr = this.i;
        bj4 bj4Var = this.m;
        d82Var.getClass();
        int i3 = 1;
        int[] iArr5 = new int[msVarArr.length + 1];
        int length = msVarArr.length + 1;
        aj4[][] aj4VarArr = new aj4[length][];
        int[][][] iArr6 = new int[msVarArr.length + 1][][];
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = bj4Var.a;
            aj4VarArr[i4] = new aj4[i5];
            iArr6[i4] = new int[i5][];
        }
        int length2 = msVarArr.length;
        final int[] iArr7 = new int[length2];
        for (int i6 = 0; i6 < length2; i6++) {
            iArr7[i6] = msVarArr[i6].C();
        }
        int i7 = 0;
        while (i7 < bj4Var.a) {
            aj4 aj4VarA = bj4Var.a(i7);
            int i8 = aj4VarA.c == 5 ? i3 : 0;
            int length3 = msVarArr.length;
            int i9 = i3;
            int i10 = 0;
            int i11 = 0;
            while (i11 < msVarArr.length) {
                ms msVar = msVarArr[i11];
                d82 d82Var2 = d82Var;
                bj4 bj4Var2 = bj4Var;
                int iMax = 0;
                for (int i12 = 0; i12 < aj4VarA.a; i12++) {
                    iMax = Math.max(iMax, msVar.B(aj4VarA.d[i12]) & 7);
                }
                int i13 = iArr5[i11] == 0 ? i9 : 0;
                if (iMax > i10 || (iMax == i10 && i8 != 0 && i9 == 0 && i13 != 0)) {
                    i10 = iMax;
                    i9 = i13;
                    length3 = i11;
                }
                i11++;
                d82Var = d82Var2;
                bj4Var = bj4Var2;
            }
            d82 d82Var3 = d82Var;
            bj4 bj4Var3 = bj4Var;
            if (length3 == msVarArr.length) {
                iArr4 = new int[aj4VarA.a];
            } else {
                ms msVar2 = msVarArr[length3];
                int[] iArr8 = new int[aj4VarA.a];
                for (int i14 = 0; i14 < aj4VarA.a; i14++) {
                    iArr8[i14] = msVar2.B(aj4VarA.d[i14]);
                }
                iArr4 = iArr8;
            }
            int i15 = iArr5[length3];
            aj4VarArr[length3][i15] = aj4VarA;
            iArr6[length3][i15] = iArr4;
            iArr5[length3] = i15 + 1;
            i7++;
            i3 = i9;
            d82Var = d82Var3;
            bj4Var = bj4Var3;
        }
        d82 d82Var4 = d82Var;
        int i16 = i3;
        bj4[] bj4VarArr = new bj4[msVarArr.length];
        String[] strArr = new String[msVarArr.length];
        int[] iArr9 = new int[msVarArr.length];
        for (int i17 = 0; i17 < msVarArr.length; i17++) {
            int i18 = iArr5[i17];
            bj4VarArr[i17] = new bj4((aj4[]) lw4.S(i18, aj4VarArr[i17]));
            iArr6[i17] = (int[][]) lw4.S(i18, iArr6[i17]);
            strArr[i17] = msVarArr[i17].g();
            iArr9[i17] = msVarArr[i17].S;
        }
        c82 c82Var = new c82(iArr9, bj4VarArr, iArr7, iArr6, new bj4((aj4[]) lw4.S(iArr5[msVarArr.length], aj4VarArr[msVarArr.length])));
        final ws0 ws0Var = (ws0) d82Var4;
        synchronized (ws0Var.c) {
            try {
                qs0Var = ws0Var.g;
                if (qs0Var.m0 && lw4.a >= 32 && (qa1Var = ws0Var.h) != null) {
                    Looper looperMyLooper = Looper.myLooper();
                    r26.h(looperMyLooper);
                    if (((rs0) qa1Var.e) == null && ((Handler) qa1Var.d) == null) {
                        qa1Var.e = new rs0(ws0Var);
                        Handler handler = new Handler(looperMyLooper);
                        qa1Var.d = handler;
                        ((Spatializer) qa1Var.b).addOnSpatializerStateChangedListener(new kp0(handler, 0), (rs0) qa1Var.e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i19 = c82Var.a;
        ?? r5 = new o71[i19];
        hj4 hj4Var2 = qs0Var.s;
        int i20 = 2;
        if (hj4Var2.a == 2) {
            aj4Var = null;
            pairI = null;
        } else {
            aj4Var = null;
            pairI = ws0.i(2, c82Var, iArr6, new p00(qs0Var, iArr7, 10), new ts(6));
        }
        int i21 = 4;
        ?? I = ((qs0Var.x || pairI == null) && hj4Var2.a != 2) ? ws0.i(4, c82Var, iArr6, new l7(qs0Var, 11), new ts(4)) : aj4Var;
        if (I != 0) {
            r5[((Integer) ((Pair) I).second).intValue()] = (o71) ((Pair) I).first;
        } else if (pairI != null) {
            r5[((Integer) pairI.second).intValue()] = (o71) pairI.first;
        }
        int i22 = 0;
        while (true) {
            if (i22 >= c82Var.a) {
                r0 = 0;
                break;
            }
            if (2 == iArr9[i22] && bj4VarArr[i22].a > 0) {
                r0 = i16;
                break;
            }
            i22++;
        }
        Pair pairI2 = ws0.i(i16, c82Var, iArr6, new ts0() { // from class: ks0
            @Override // defpackage.ts0
            public final dj3 i(int i23, aj4 aj4Var4, int[] iArr10) {
                ws0 ws0Var2 = ws0Var;
                ws0Var2.getClass();
                ls0 ls0Var = new ls0(ws0Var2);
                int i24 = iArr7[i23];
                pt1 pt1VarL = st1.l();
                for (int i25 = 0; i25 < aj4Var4.a; i25++) {
                    pt1VarL.a(new ms0(i23, aj4Var4, i25, qs0Var, iArr10[i25], r0, ls0Var, i24));
                }
                return pt1VarL.f();
            }
        }, new ts(5));
        if (pairI2 != null) {
            r5[((Integer) pairI2.second).intValue()] = (o71) pairI2.first;
        }
        if (pairI2 == null) {
            obj = aj4Var;
        } else {
            o71 o71Var2 = (o71) pairI2.first;
            obj = o71Var2.a.d[o71Var2.b[0]].d;
        }
        int i23 = 3;
        ?? I2 = hj4Var2.a == 2 ? aj4Var : ws0.i(3, c82Var, iArr6, new p00(qs0Var, obj, 11), new ts(7));
        if (I2 != 0) {
            r5[((Integer) ((Pair) I2).second).intValue()] = (o71) ((Pair) I2).first;
        }
        int i24 = 0;
        while (i24 < i19) {
            int i25 = iArr9[i24];
            if (i25 == i20 || i25 == 1 || i25 == i23 || i25 == i21) {
                i2 = i24;
                hj4Var = hj4Var2;
                iArr2 = iArr9;
            } else {
                bj4 bj4Var4 = bj4VarArr[i24];
                int[][] iArr10 = iArr6[i24];
                if (hj4Var2.a == i20) {
                    i2 = i24;
                    hj4Var = hj4Var2;
                    iArr2 = iArr9;
                } else {
                    aj4 aj4Var4 = aj4Var;
                    ?? r21 = aj4Var4;
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < bj4Var4.a) {
                        aj4 aj4VarA2 = bj4Var4.a(i26);
                        int[] iArr11 = iArr10[i26];
                        hj4 hj4Var3 = hj4Var2;
                        bj4 bj4Var5 = bj4Var4;
                        ?? r6 = r21;
                        int i28 = i24;
                        int i29 = 0;
                        while (i29 < aj4VarA2.a) {
                            int i30 = i29;
                            if (ms.m(iArr11[i29], qs0Var.n0)) {
                                aj4Var3 = aj4VarA2;
                                os0 os0Var = new os0(aj4VarA2.d[i30], iArr11[i30]);
                                if (r6 != 0) {
                                    iArr3 = iArr9;
                                    if (zd0.a.c(os0Var.S, r6.S).c(os0Var.R, r6.R).e() > 0) {
                                    }
                                } else {
                                    iArr3 = iArr9;
                                }
                                r6 = os0Var;
                                i27 = i30;
                                aj4Var4 = aj4Var3;
                            } else {
                                aj4Var3 = aj4VarA2;
                                iArr3 = iArr9;
                            }
                            i29 = i30 + 1;
                            aj4VarA2 = aj4Var3;
                            iArr9 = iArr3;
                            r6 = r6;
                        }
                        i26++;
                        i24 = i28;
                        bj4Var4 = bj4Var5;
                        r21 = r6;
                        hj4Var2 = hj4Var3;
                    }
                    i2 = i24;
                    hj4Var = hj4Var2;
                    iArr2 = iArr9;
                    if (aj4Var4 != null) {
                        o71Var = new o71(0, aj4Var4, new int[]{i27});
                    }
                    r5[i2] = o71Var;
                }
                o71Var = aj4Var;
                r5[i2] = o71Var;
            }
            i24 = i2 + 1;
            hj4Var2 = hj4Var;
            iArr9 = iArr2;
            i20 = 2;
            i23 = 3;
            i21 = 4;
        }
        int i31 = c82Var.a;
        bj4[] bj4VarArr2 = c82Var.c;
        HashMap map = new HashMap();
        for (int i32 = 0; i32 < i31; i32++) {
            ws0.c(bj4VarArr2[i32], qs0Var, map);
        }
        ws0.c(c82Var.f, qs0Var, map);
        for (int i33 = 0; i33 < i31; i33++) {
            fj4 fj4Var = (fj4) map.get(Integer.valueOf(c82Var.b[i33]));
            if (fj4Var != null) {
                aj4 aj4Var5 = fj4Var.a;
                st1 st1Var = fj4Var.b;
                r5[i33] = (st1Var.isEmpty() || bj4VarArr2[i33].b(aj4Var5) == -1) ? aj4Var : new o71(0, aj4Var5, ex2.i(st1Var));
            }
        }
        int i34 = c82Var.a;
        for (int i35 = 0; i35 < i34; i35++) {
            bj4 bj4Var6 = c82Var.c[i35];
            Map map2 = (Map) qs0Var.p0.get(i35);
            if (map2 != null && map2.containsKey(bj4Var6)) {
                Map map3 = (Map) qs0Var.p0.get(i35);
                if (map3 != null && map3.get(bj4Var6) != null) {
                    throw new ClassCastException();
                }
                r5[i35] = aj4Var;
            }
        }
        for (int i36 = 0; i36 < i19; i36++) {
            int i37 = c82Var.b[i36];
            if (qs0Var.q0.get(i36) || qs0Var.B.contains(Integer.valueOf(i37))) {
                r5[i36] = aj4Var;
            }
        }
        mv5 mv5Var = ws0Var.e;
        ir irVar = ws0Var.b;
        r26.h(irVar);
        mv5Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i38 = 0;
        while (i38 < r5.length) {
            ?? r7 = r5[i38];
            if (r7 == 0 || r7.b.length <= 1) {
                aj4Var2 = aj4Var;
                arrayList.add(aj4Var2);
            } else {
                pt1 pt1VarL = st1.l();
                pt1VarL.a(new j8(0L, 0L));
                arrayList.add(pt1VarL);
                aj4Var2 = aj4Var;
            }
            i38++;
            aj4Var = aj4Var2;
        }
        int length4 = r5.length;
        long[][] jArr = new long[length4][];
        for (int i39 = 0; i39 < r5.length; i39++) {
            ?? r15 = r5[i39];
            if (r15 == 0) {
                jArr[i39] = new long[0];
            } else {
                int[] iArr12 = r15.b;
                jArr[i39] = new long[iArr12.length];
                int i40 = 0;
                while (i40 < iArr12.length) {
                    int i41 = i40;
                    long j = r15.a.d[iArr12[i40]].i;
                    long[] jArr2 = jArr[i39];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i41] = j;
                    i40 = i41 + 1;
                }
                Arrays.sort(jArr[i39]);
            }
        }
        int[] iArr13 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i42 = 0; i42 < length4; i42++) {
            long[] jArr4 = jArr[i42];
            jArr3[i42] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        k8.v(arrayList, jArr3);
        cu3.c(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(ep2.S);
        tn2 tn2Var = new tn2();
        un2 un2Var = new un2(treeMap);
        un2Var.W = tn2Var;
        int i43 = 0;
        while (i43 < length4) {
            long[] jArr5 = jArr[i43];
            ir irVar2 = irVar;
            if (jArr5.length <= 1) {
                i = length4;
                iArr = iArr13;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                int i44 = 0;
                while (true) {
                    long[] jArr6 = jArr[i43];
                    i = length4;
                    double dLog = 0.0d;
                    if (i44 >= jArr6.length) {
                        break;
                    }
                    int[] iArr14 = iArr13;
                    long j2 = jArr6[i44];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i44] = dLog;
                    i44++;
                    length4 = i;
                    iArr13 = iArr14;
                }
                iArr = iArr13;
                int i45 = length5 - 1;
                double d = dArr[i45] - dArr[0];
                int i46 = 0;
                while (i46 < i45) {
                    double d2 = dArr[i46];
                    i46++;
                    int i47 = i45;
                    un2Var.g(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i46]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i43));
                    i45 = i47;
                    d = d;
                }
            }
            i43++;
            length4 = i;
            iArr13 = iArr;
            irVar = irVar2;
        }
        ir irVar3 = irVar;
        int[] iArr15 = iArr13;
        u1 u1Var = un2Var.S;
        if (u1Var == null) {
            u1Var = new u1(0, un2Var);
            un2Var.S = u1Var;
        }
        st1 st1VarM = st1.m(u1Var);
        for (int i48 = 0; i48 < st1VarM.size(); i48++) {
            int iIntValue = ((Integer) st1VarM.get(i48)).intValue();
            int i49 = iArr15[iIntValue] + 1;
            iArr15[iIntValue] = i49;
            jArr3[iIntValue] = jArr[iIntValue][i49];
            k8.v(arrayList, jArr3);
        }
        for (int i50 = 0; i50 < r5.length; i50++) {
            if (arrayList.get(i50) != null) {
                jArr3[i50] = jArr3[i50] * 2;
            }
        }
        k8.v(arrayList, jArr3);
        pt1 pt1VarL2 = st1.l();
        for (int i51 = 0; i51 < arrayList.size(); i51++) {
            pt1 pt1Var = (pt1) arrayList.get(i51);
            pt1VarL2.a(pt1Var == null ? dj3.V : pt1Var.f());
        }
        dj3 dj3VarF = pt1VarL2.f();
        p71[] p71VarArr = new p71[r5.length];
        for (int i52 = 0; i52 < r5.length; i52++) {
            ?? r8 = r5[i52];
            if (r8 != 0) {
                int[] iArr16 = r8.b;
                if (iArr16.length != 0) {
                    if (iArr16.length == 1) {
                        k8Var = new va1(r8.a, new int[]{iArr16[0]});
                    } else {
                        long j3 = 25000;
                        k8Var = new k8(r8.a, iArr16, irVar3, ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS, j3, j3, (st1) dj3VarF.get(i52));
                    }
                    p71VarArr[i52] = k8Var;
                }
            }
        }
        uj3[] uj3VarArr = new uj3[i19];
        for (int i53 = 0; i53 < i19; i53++) {
            uj3VarArr[i53] = (qs0Var.q0.get(i53) || qs0Var.B.contains(Integer.valueOf(c82Var.b[i53])) || (c82Var.b[i53] != -2 && p71VarArr[i53] == null)) ? null : uj3.c;
        }
        if (qs0Var.s.a != 0) {
            int i54 = 0;
            int i55 = -1;
            int i56 = 0;
            while (true) {
                if (i56 >= c82Var.a) {
                    if (i54 != 1) {
                        break;
                    }
                    int i57 = qs0Var.s.b ? 1 : 2;
                    uj3 uj3Var = uj3VarArr[i55];
                    uj3VarArr[i55] = new uj3(i57, uj3Var != null && uj3Var.b);
                    break;
                }
                int i58 = c82Var.b[i56];
                p71 p71Var = p71VarArr[i56];
                if (i58 != 1 && p71Var != null) {
                    break;
                }
                if (i58 == 1 && p71Var != null && p71Var.length() == 1) {
                    if (ws0.h(qs0Var, iArr6[i56][c82Var.c[i56].b(p71Var.c())][p71Var.j(0)], p71Var.n())) {
                        i54++;
                        i55 = i56;
                    }
                }
                i56++;
            }
        }
        Pair pairCreate = Pair.create(uj3VarArr, p71VarArr);
        p71[] p71VarArr2 = (p71[]) pairCreate.second;
        List[] listArr = new List[p71VarArr2.length];
        for (int i59 = 0; i59 < p71VarArr2.length; i59++) {
            p71 p71Var2 = p71VarArr2[i59];
            if (p71Var2 != null) {
                dj3VarQ = st1.q(p71Var2);
            } else {
                qt1 qt1Var = st1.S;
                dj3VarQ = dj3.V;
            }
            listArr[i59] = dj3VarQ;
        }
        pt1 pt1Var2 = new pt1(4);
        int i60 = 0;
        while (true) {
            int i61 = c82Var.a;
            bj4[] bj4VarArr3 = c82Var.c;
            if (i60 >= i61) {
                break;
            }
            bj4 bj4Var7 = bj4VarArr3[i60];
            List list = listArr[i60];
            int i62 = 0;
            while (i62 < bj4Var7.a) {
                aj4 aj4VarA3 = bj4Var7.a(i62);
                int i63 = bj4VarArr3[i60].a(i62).a;
                int[] iArr17 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i64 < i63) {
                    List[] listArr2 = listArr;
                    if ((c82Var.e[i60][i62][i64] & 7) == 4) {
                        iArr17[i65] = i64;
                        i65++;
                    }
                    i64++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] iArrCopyOf = Arrays.copyOf(iArr17, i65);
                int iMin = 16;
                bj4 bj4Var8 = bj4Var7;
                String str = null;
                int i66 = 0;
                boolean z2 = false;
                int i67 = 0;
                while (i66 < iArrCopyOf.length) {
                    String str2 = bj4VarArr3[i60].a(i62).d[iArrCopyOf[i66]].m;
                    int i68 = i67 + 1;
                    if (i67 == 0) {
                        str = str2;
                    } else {
                        z2 = (!lw4.a(str, str2)) | z2;
                    }
                    iMin = Math.min(iMin, c82Var.e[i60][i62][i66] & 24);
                    i66++;
                    i67 = i68;
                }
                if (z2) {
                    iMin = Math.min(iMin, c82Var.d[i60]);
                }
                boolean z3 = iMin != 0;
                int i69 = aj4VarA3.a;
                int[] iArr18 = new int[i69];
                boolean[] zArr = new boolean[i69];
                for (int i70 = 0; i70 < aj4VarA3.a; i70++) {
                    iArr18[i70] = c82Var.e[i60][i62][i70] & 7;
                    int i71 = 0;
                    while (true) {
                        if (i71 >= list.size()) {
                            z = false;
                            break;
                        }
                        p71 p71Var3 = (p71) list.get(i71);
                        if (p71Var3.c().equals(aj4VarA3) && p71Var3.u(i70) != -1) {
                            z = true;
                            break;
                        }
                        i71++;
                    }
                    zArr[i70] = z;
                }
                pt1Var2.a(new lj4(aj4VarA3, z3, iArr18, zArr));
                i62++;
                listArr = listArr3;
                bj4Var7 = bj4Var8;
            }
            i60++;
        }
        bj4 bj4Var9 = c82Var.f;
        for (int i72 = 0; i72 < bj4Var9.a; i72++) {
            aj4 aj4VarA4 = bj4Var9.a(i72);
            int[] iArr19 = new int[aj4VarA4.a];
            Arrays.fill(iArr19, 0);
            pt1Var2.a(new lj4(aj4VarA4, false, iArr19, new boolean[aj4VarA4.a]));
        }
        kj4 kj4Var = new kj4((uj3[]) pairCreate.first, (p71[]) pairCreate.second, new mj4(pt1Var2.f()), c82Var);
        for (int i73 = 0; i73 < kj4Var.S; i73++) {
            if (kj4Var.F(i73)) {
                r26.g(((p71[]) kj4Var.U)[i73] != null || this.i[i73].S == -2);
            } else {
                r26.g(((p71[]) kj4Var.U)[i73] == null);
            }
        }
        for (p71 p71Var4 : (p71[]) kj4Var.U) {
            if (p71Var4 != null) {
                p71Var4.q(f);
            }
        }
        return kj4Var;
    }

    public final void i() {
        Object obj = this.a;
        if (obj instanceof tb0) {
            long j = this.f.d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            tb0 tb0Var = (tb0) obj;
            tb0Var.V = 0L;
            tb0Var.W = j;
        }
    }
}
