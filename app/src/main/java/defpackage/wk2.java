package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wk2 implements jd2, id2 {
    public final jd2[] R;
    public final IdentityHashMap S;
    public final hl0 T;
    public final ArrayList U = new ArrayList();
    public final HashMap V = new HashMap();
    public id2 W;
    public bj4 X;
    public jd2[] Y;
    public of0 Z;

    public wk2(hl0 hl0Var, long[] jArr, jd2... jd2VarArr) {
        this.T = hl0Var;
        this.R = jd2VarArr;
        hl0Var.getClass();
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        this.Z = new of0(dj3Var, dj3Var);
        this.S = new IdentityHashMap();
        this.Y = new jd2[0];
        for (int i = 0; i < jd2VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.R[i] = new ib4(jd2VarArr[i], j);
            }
        }
    }

    @Override // defpackage.jd2
    public final long c(p71[] p71VarArr, boolean[] zArr, no3[] no3VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr = new int[p71VarArr.length];
        int[] iArr2 = new int[p71VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = p71VarArr.length;
            identityHashMap = this.S;
            if (i2 >= length) {
                break;
            }
            no3 no3Var = no3VarArr[i2];
            Integer num = no3Var == null ? null : (Integer) identityHashMap.get(no3Var);
            iArr[i2] = num == null ? -1 : num.intValue();
            p71 p71Var = p71VarArr[i2];
            if (p71Var != null) {
                String str = p71Var.c().b;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = p71VarArr.length;
        no3[] no3VarArr2 = new no3[length2];
        no3[] no3VarArr3 = new no3[p71VarArr.length];
        p71[] p71VarArr2 = new p71[p71VarArr.length];
        jd2[] jd2VarArr = this.R;
        ArrayList arrayList = new ArrayList(jd2VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < jd2VarArr.length) {
            int i4 = i;
            while (i4 < p71VarArr.length) {
                no3VarArr3[i4] = iArr[i4] == i3 ? no3VarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    p71 p71Var2 = p71VarArr[i4];
                    p71Var2.getClass();
                    aj4 aj4Var = (aj4) this.V.get(p71Var2.c());
                    aj4Var.getClass();
                    p71VarArr2[i4] = new vk2(p71Var2, aj4Var);
                } else {
                    p71VarArr2[i4] = null;
                }
                i4++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            jd2[] jd2VarArr2 = jd2VarArr;
            int i5 = i3;
            long jC = jd2VarArr2[i3].c(p71VarArr2, zArr, no3VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jC;
            } else if (jC != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < p71VarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    no3 no3Var2 = no3VarArr3[i6];
                    no3Var2.getClass();
                    no3VarArr2[i6] = no3VarArr3[i6];
                    identityHashMap.put(no3Var2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr3[i6] == i5) {
                    r26.g(no3VarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(jd2VarArr2[i5]);
            }
            i3 = i5 + 1;
            jd2VarArr = jd2VarArr2;
            iArr = iArr3;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(no3VarArr2, i7, no3VarArr, i7, length2);
        this.Y = (jd2[]) arrayList.toArray(new jd2[i7]);
        AbstractList abstractListH = ui5.h(new ki2(17), arrayList);
        this.T.getClass();
        this.Z = new of0(arrayList, abstractListH);
        return j2;
    }

    @Override // defpackage.zr3
    public final long d() {
        return this.Z.d();
    }

    @Override // defpackage.jd2
    public final long e(long j, wq3 wq3Var) {
        jd2[] jd2VarArr = this.Y;
        return (jd2VarArr.length > 0 ? jd2VarArr[0] : this.R[0]).e(j, wq3Var);
    }

    @Override // defpackage.id2
    public final void f(jd2 jd2Var) {
        ArrayList arrayList = this.U;
        arrayList.remove(jd2Var);
        if (arrayList.isEmpty()) {
            jd2[] jd2VarArr = this.R;
            int i = 0;
            for (jd2 jd2Var2 : jd2VarArr) {
                i += jd2Var2.o().a;
            }
            aj4[] aj4VarArr = new aj4[i];
            int i2 = 0;
            for (int i3 = 0; i3 < jd2VarArr.length; i3++) {
                bj4 bj4VarO = jd2VarArr[i3].o();
                int i4 = bj4VarO.a;
                int i5 = 0;
                while (i5 < i4) {
                    aj4 aj4VarA = bj4VarO.a(i5);
                    int i6 = aj4VarA.a;
                    mc1[] mc1VarArr = new mc1[i6];
                    for (int i7 = 0; i7 < i6; i7++) {
                        mc1 mc1Var = aj4VarA.d[i7];
                        lc1 lc1VarA = mc1Var.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str = mc1Var.a;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        lc1VarA.a = sb.toString();
                        mc1VarArr[i7] = new mc1(lc1VarA);
                    }
                    aj4 aj4Var = new aj4(i3 + ":" + aj4VarA.b, mc1VarArr);
                    this.V.put(aj4Var, aj4VarA);
                    aj4VarArr[i2] = aj4Var;
                    i5++;
                    i2++;
                }
            }
            this.X = new bj4(aj4VarArr);
            id2 id2Var = this.W;
            id2Var.getClass();
            id2Var.f(this);
        }
    }

    @Override // defpackage.jd2
    public final void g() {
        for (jd2 jd2Var : this.R) {
            jd2Var.g();
        }
    }

    @Override // defpackage.zr3
    public final boolean h() {
        return this.Z.h();
    }

    @Override // defpackage.jd2
    public final long i(long j) {
        long jI = this.Y[0].i(j);
        int i = 1;
        while (true) {
            jd2[] jd2VarArr = this.Y;
            if (i >= jd2VarArr.length) {
                return jI;
            }
            if (jd2VarArr[i].i(jI) != jI) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // defpackage.jd2
    public final void j(long j) {
        for (jd2 jd2Var : this.Y) {
            jd2Var.j(j);
        }
    }

    @Override // defpackage.jd2
    public final long m() {
        long j = -9223372036854775807L;
        for (jd2 jd2Var : this.Y) {
            long jM = jd2Var.m();
            if (jM == -9223372036854775807L) {
                if (j != -9223372036854775807L && jd2Var.i(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (jd2 jd2Var2 : this.Y) {
                    if (jd2Var2 == jd2Var) {
                        break;
                    }
                    if (jd2Var2.i(jM) != jM) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jM;
            } else if (jM != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // defpackage.jd2
    public final void n(id2 id2Var, long j) {
        this.W = id2Var;
        ArrayList arrayList = this.U;
        jd2[] jd2VarArr = this.R;
        Collections.addAll(arrayList, jd2VarArr);
        for (jd2 jd2Var : jd2VarArr) {
            jd2Var.n(this, j);
        }
    }

    @Override // defpackage.jd2
    public final bj4 o() {
        bj4 bj4Var = this.X;
        bj4Var.getClass();
        return bj4Var;
    }

    @Override // defpackage.zr3
    public final boolean p(e62 e62Var) {
        ArrayList arrayList = this.U;
        if (arrayList.isEmpty()) {
            return this.Z.p(e62Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((jd2) arrayList.get(i)).p(e62Var);
        }
        return false;
    }

    @Override // defpackage.zr3
    public final long q() {
        return this.Z.q();
    }

    @Override // defpackage.yr3
    public final void s(zr3 zr3Var) {
        id2 id2Var = this.W;
        id2Var.getClass();
        id2Var.s(this);
    }

    @Override // defpackage.zr3
    public final void t(long j) {
        this.Z.t(j);
    }
}
