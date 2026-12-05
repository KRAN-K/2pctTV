package defpackage;

import android.net.Uri;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ql1 {
    public final tl1 a;
    public final bn0 b;
    public final bn0 c;
    public final yb4 d;
    public final Uri[] e;
    public final mc1[] f;
    public final sq0 g;
    public final aj4 h;
    public final List i;
    public final c73 k;
    public boolean l;
    public rt n;
    public Uri o;
    public boolean p;
    public p71 q;
    public boolean s;
    public final ze1 j = new ze1(0);
    public byte[] m = lw4.f;
    public long r = -9223372036854775807L;

    public ql1(tl1 tl1Var, sq0 sq0Var, Uri[] uriArr, mc1[] mc1VarArr, m35 m35Var, pj4 pj4Var, yb4 yb4Var, List list, c73 c73Var) {
        this.a = tl1Var;
        this.g = sq0Var;
        this.e = uriArr;
        this.f = mc1VarArr;
        this.d = yb4Var;
        this.i = list;
        this.k = c73Var;
        bn0 bn0VarI = ((an0) m35Var.S).I();
        this.b = bn0VarI;
        if (pj4Var != null) {
            bn0VarI.f(pj4Var);
        }
        this.c = ((an0) m35Var.S).I();
        this.h = new aj4("", mc1VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((mc1VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        aj4 aj4Var = this.h;
        int[] iArrI = ex2.i(arrayList);
        ol1 ol1Var = new ol1(aj4Var, iArrI);
        ol1Var.g = ol1Var.e(aj4Var.d[iArrI[0]]);
        this.q = ol1Var;
    }

    public final na2[] a(wl1 wl1Var, long j) {
        List listUnmodifiableList;
        ql1 ql1Var = this;
        wl1 wl1Var2 = wl1Var;
        int iA = wl1Var2 == null ? -1 : ql1Var.h.a(wl1Var2.U);
        int length = ql1Var.q.length();
        na2[] na2VarArr = new na2[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int iJ = ql1Var.q.j(i);
            Uri uri = ql1Var.e[iJ];
            sq0 sq0Var = ql1Var.g;
            if (sq0Var.c(uri)) {
                dm1 dm1VarA = sq0Var.a(uri, z);
                dm1VarA.getClass();
                long j2 = dm1VarA.h - sq0Var.e0;
                Pair pairC = ql1Var.c(wl1Var2, iJ != iA ? true : z, dm1VarA, j2, j);
                long jLongValue = ((Long) pairC.first).longValue();
                int iIntValue = ((Integer) pairC.second).intValue();
                long j3 = dm1VarA.k;
                st1 st1Var = dm1VarA.s;
                st1 st1Var2 = dm1VarA.r;
                int i2 = (int) (jLongValue - j3);
                if (i2 < 0 || st1Var2.size() < i2) {
                    qt1 qt1Var = st1.S;
                    listUnmodifiableList = dj3.V;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < st1Var2.size()) {
                        if (iIntValue != -1) {
                            am1 am1Var = (am1) st1Var2.get(i2);
                            if (iIntValue == 0) {
                                arrayList.add(am1Var);
                            } else if (iIntValue < am1Var.d0.size()) {
                                st1 st1Var3 = am1Var.d0;
                                arrayList.addAll(st1Var3.subList(iIntValue, st1Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(st1Var2.subList(i2, st1Var2.size()));
                        iIntValue = 0;
                    }
                    if (dm1VarA.n != -9223372036854775807L) {
                        if (iIntValue == -1) {
                            iIntValue = 0;
                        }
                        if (iIntValue < st1Var.size()) {
                            arrayList.addAll(st1Var.subList(iIntValue, st1Var.size()));
                        }
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList);
                }
                na2VarArr[i] = new nl1(j2, listUnmodifiableList);
            } else {
                na2VarArr[i] = na2.y;
            }
            i++;
            ql1Var = this;
            wl1Var2 = wl1Var;
            z = false;
        }
        return na2VarArr;
    }

    public final int b(wl1 wl1Var) {
        int i = wl1Var.f0;
        if (i == -1) {
            return 1;
        }
        dm1 dm1VarA = this.g.a(this.e[this.h.a(wl1Var.U)], false);
        dm1VarA.getClass();
        st1 st1Var = dm1VarA.r;
        int i2 = (int) (wl1Var.a0 - dm1VarA.k);
        if (i2 < 0) {
            return 1;
        }
        st1 st1Var2 = i2 < st1Var.size() ? ((am1) st1Var.get(i2)).d0 : dm1VarA.s;
        if (i >= st1Var2.size()) {
            return 2;
        }
        yl1 yl1Var = (yl1) st1Var2.get(i);
        if (yl1Var.d0) {
            return 0;
        }
        return lw4.a(Uri.parse(wb6.f(dm1VarA.a, yl1Var.R)), wl1Var.S.a) ? 1 : 2;
    }

    public final Pair c(wl1 wl1Var, boolean z, dm1 dm1Var, long j, long j2) {
        boolean z2 = true;
        int i = -1;
        if (wl1Var != null) {
            long jA = wl1Var.a0;
            int i2 = wl1Var.f0;
            if (!z) {
                if (!wl1Var.y0) {
                    return new Pair(Long.valueOf(jA), Integer.valueOf(i2));
                }
                if (i2 == -1) {
                    jA = wl1Var.a();
                }
                return new Pair(Long.valueOf(jA), Integer.valueOf(i2 != -1 ? i2 + 1 : -1));
            }
        }
        long j3 = dm1Var.u;
        st1 st1Var = dm1Var.s;
        long j4 = dm1Var.k;
        st1 st1Var2 = dm1Var.r;
        long j5 = j3 + j;
        if (wl1Var != null && !this.p) {
            j2 = wl1Var.X;
        }
        if (!dm1Var.o && j2 >= j5) {
            return new Pair(Long.valueOf(j4 + ((long) st1Var2.size())), -1);
        }
        long j6 = j2 - j;
        Long lValueOf = Long.valueOf(j6);
        if (this.g.d0 && wl1Var != null) {
            z2 = false;
        }
        int iC = lw4.c(st1Var2, lValueOf, z2);
        long j7 = ((long) iC) + j4;
        if (iC >= 0) {
            am1 am1Var = (am1) st1Var2.get(iC);
            st1 st1Var3 = j6 < am1Var.V + am1Var.T ? am1Var.d0 : st1Var;
            for (int i3 = 0; i3 < st1Var3.size(); i3++) {
                yl1 yl1Var = (yl1) st1Var3.get(i3);
                if (j6 < yl1Var.V + yl1Var.T) {
                    if (!yl1Var.c0) {
                        break;
                    }
                    j7 += st1Var3 == st1Var ? 1L : 0L;
                    i = i3;
                    break;
                }
            }
        }
        return new Pair(Long.valueOf(j7), Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ml1 d(Uri uri, int i, boolean z) {
        if (uri == null) {
            return null;
        }
        ze1 ze1Var = this.j;
        byte[] bArr = (byte[]) ((ye1) ze1Var.S).remove(uri);
        if (bArr != null) {
            return null;
        }
        in0 in0Var = new in0(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        mc1 mc1Var = this.f[i];
        int iO = this.q.o();
        Object objR = this.q.r();
        byte[] bArr2 = this.m;
        ml1 ml1Var = new ml1(this.c, in0Var, 3, mc1Var, iO, objR, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = lw4.f;
        }
        ml1Var.a0 = bArr2;
        return ml1Var;
    }
}
