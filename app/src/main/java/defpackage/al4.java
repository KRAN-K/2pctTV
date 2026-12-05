package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class al4 implements u71 {
    public final int a;
    public final int b;
    public final List c;
    public final jx2 d;
    public final SparseIntArray e;
    public final jf4 f;
    public final o34 g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final ce3 k;
    public xa1 l;
    public w71 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public dl4 r;
    public int s;
    public int t;

    public al4(int i, int i2, o34 o34Var, xb4 xb4Var, jf4 jf4Var) {
        this.f = jf4Var;
        this.a = i;
        this.b = i2;
        this.g = o34Var;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(xb4Var);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(xb4Var);
        }
        this.d = new jx2(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new ce3(1);
        this.m = w71.i;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (dl4) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new tq3(new sp5(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.util.SparseArray] */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.util.SparseBooleanArray] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [dl4] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        v71 v71Var2;
        ?? r1;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        long length = v71Var.getLength();
        int i5 = this.a;
        boolean z2 = i5 == 2;
        if (this.o) {
            long j = -9223372036854775807L;
            ce3 ce3Var = this.k;
            if (length != -1 && !z2 && !ce3Var.d) {
                int i6 = this.t;
                xb4 xb4Var = ce3Var.b;
                jx2 jx2Var = ce3Var.c;
                if (i6 <= 0) {
                    ce3Var.a(v71Var);
                    return 0;
                }
                if (ce3Var.f) {
                    if (ce3Var.h == -9223372036854775807L) {
                        ce3Var.a(v71Var);
                        return 0;
                    }
                    if (ce3Var.e) {
                        long j2 = ce3Var.g;
                        if (j2 == -9223372036854775807L) {
                            ce3Var.a(v71Var);
                            return 0;
                        }
                        ce3Var.i = xb4Var.c(ce3Var.h) - xb4Var.b(j2);
                        ce3Var.a(v71Var);
                        return 0;
                    }
                    int iMin = (int) Math.min(112800, v71Var.getLength());
                    long j3 = 0;
                    if (v71Var.getPosition() != j3) {
                        za1Var.a = j3;
                        return 1;
                    }
                    jx2Var.D(iMin);
                    v71Var.q();
                    v71Var.d(0, jx2Var.a, iMin);
                    int i7 = jx2Var.c;
                    for (int i8 = jx2Var.b; i8 < i7; i8++) {
                        if (jx2Var.a[i8] == 71) {
                            long jC = v96.c(jx2Var, i8, i6);
                            if (jC != -9223372036854775807L) {
                                j = jC;
                                break;
                            }
                        }
                    }
                    ce3Var.g = j;
                    ce3Var.e = true;
                    return 0;
                }
                long length2 = v71Var.getLength();
                int iMin2 = (int) Math.min(112800, length2);
                long j4 = length2 - ((long) iMin2);
                if (v71Var.getPosition() != j4) {
                    za1Var.a = j4;
                    return 1;
                }
                jx2Var.D(iMin2);
                v71Var.q();
                v71Var.d(0, jx2Var.a, iMin2);
                int i9 = jx2Var.b;
                int i10 = jx2Var.c;
                for (int i11 = i10 - 188; i11 >= i9; i11--) {
                    byte[] bArr = jx2Var.a;
                    int i12 = 0;
                    for (int i13 = -4; i13 <= 4; i13++) {
                        int i14 = (i13 * 188) + i11;
                        if (i14 >= i9 && i14 < i10 && bArr[i14] == 71) {
                            i12++;
                            if (i12 == 5) {
                                long jC2 = v96.c(jx2Var, i11, i6);
                                if (jC2 == -9223372036854775807L) {
                                    break;
                                }
                                j = jC2;
                                break;
                            }
                        } else {
                            i12 = 0;
                        }
                    }
                }
                ce3Var.h = j;
                ce3Var.f = true;
                return 0;
            }
            if (this.p) {
                i = 1;
                z = false;
                i2 = i5;
            } else {
                this.p = true;
                long j5 = ce3Var.i;
                if (j5 != -9223372036854775807L) {
                    i = 1;
                    z = false;
                    i2 = i5;
                    xa1 xa1Var = new xa1(new jv5(19), new ne1(this.t, ce3Var.b), j5, 1 + j5, 0L, length, 188L, 940);
                    this.l = xa1Var;
                    this.m.A(xa1Var.a);
                } else {
                    i = 1;
                    z = false;
                    i2 = i5;
                    this.m.A(new cn(j5));
                }
            }
            if (this.q) {
                this.q = z;
                g(0L, 0L);
                if (v71Var.getPosition() != 0) {
                    za1Var.a = 0L;
                    return i;
                }
            }
            xa1 xa1Var2 = this.l;
            if (xa1Var2 != null && xa1Var2.c != null) {
                return xa1Var2.b(v71Var, za1Var);
            }
            v71Var2 = v71Var;
            r1 = z;
        } else {
            v71Var2 = v71Var;
            r1 = 0;
            i = 1;
            i2 = i5;
        }
        jx2 jx2Var2 = this.d;
        byte[] bArr2 = jx2Var2.a;
        if (9400 - jx2Var2.b < 188) {
            int iA = jx2Var2.a();
            if (iA > 0) {
                System.arraycopy(bArr2, jx2Var2.b, bArr2, r1, iA);
            }
            jx2Var2.E(iA, bArr2);
        }
        while (true) {
            int iA2 = jx2Var2.a();
            ?? r7 = this.h;
            if (iA2 >= 188) {
                int i15 = jx2Var2.b;
                int i16 = jx2Var2.c;
                byte[] bArr3 = jx2Var2.a;
                int i17 = i15;
                while (i17 < i16 && bArr3[i17] != 71) {
                    i17++;
                }
                jx2Var2.G(i17);
                int i18 = i17 + 188;
                if (i18 > i16) {
                    int i19 = (i17 - i15) + this.s;
                    this.s = i19;
                    i3 = i2;
                    i4 = 2;
                    if (i3 == 2 && i19 > 376) {
                        throw nx2.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                } else {
                    i3 = i2;
                    i4 = 2;
                    this.s = r1;
                }
                int i20 = jx2Var2.c;
                if (i18 > i20) {
                    return r1;
                }
                int iG = jx2Var2.g();
                if ((8388608 & iG) != 0) {
                    jx2Var2.G(i18);
                    return r1;
                }
                ?? r9 = (4194304 & iG) != 0 ? 1 : r1;
                int i21 = (2096896 & iG) >> 8;
                ?? r11 = (iG & 32) != 0 ? 1 : r1;
                ?? r8 = (iG & 16) != 0 ? (dl4) r7.get(i21) : 0;
                if (r8 == 0) {
                    jx2Var2.G(i18);
                    return r1;
                }
                if (i3 != i4) {
                    int i22 = iG & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i23 = sparseIntArray.get(i21, i22 - 1);
                    sparseIntArray.put(i21, i22);
                    if (i23 == i22) {
                        jx2Var2.G(i18);
                        return r1;
                    }
                    if (i22 != ((i23 + 1) & 15)) {
                        r8.d();
                    }
                }
                if (r11 != 0) {
                    int iU = jx2Var2.u();
                    r9 = (r9 == true ? 1 : 0) | ((jx2Var2.u() & 64) != 0 ? i4 : r1);
                    jx2Var2.H(iU - 1);
                }
                boolean z3 = this.o;
                if (i3 == i4 || z3 || !this.j.get(i21, r1)) {
                    jx2Var2.F(i18);
                    r8.a(r9, jx2Var2);
                    jx2Var2.F(i20);
                }
                if (i3 != i4 && !z3 && this.o && length != -1) {
                    this.q = true;
                }
                jx2Var2.G(i18);
                return r1;
            }
            int i24 = jx2Var2.c;
            int i25 = v71Var2.read(bArr2, i24, 9400 - i24);
            if (i25 == -1) {
                for (?? r4 = r1; r4 < r7.size(); r4++) {
                    dl4 dl4Var = (dl4) r7.valueAt(r4);
                    if (dl4Var instanceof fy2) {
                        fy2 fy2Var = (fy2) dl4Var;
                        if (fy2Var.c == 3 && fy2Var.j == -1 && (!z2 || !(fy2Var.a instanceof jj1))) {
                            fy2Var.a(i, new jx2());
                        }
                    }
                    i = 1;
                }
                return -1;
            }
            jx2Var2.F(i24 + i25);
            i = 1;
        }
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        byte[] bArr = this.d.a;
        mq0 mq0Var = (mq0) v71Var;
        mq0Var.j(bArr, 0, 940, false);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    mq0Var.s(i);
                    return true;
                }
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        xa1 xa1Var;
        long j3;
        SparseArray sparseArray = this.h;
        List list = this.c;
        r26.g(this.a != 2);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            xb4 xb4Var = (xb4) list.get(i);
            synchronized (xb4Var) {
                j3 = xb4Var.b;
            }
            boolean z = j3 == -9223372036854775807L;
            if (!z) {
                long jD = xb4Var.d();
                z = (jD == -9223372036854775807L || jD == 0 || jD == j2) ? false : true;
            }
            if (z) {
                xb4Var.f(j2);
            }
        }
        if (j2 != 0 && (xa1Var = this.l) != null) {
            xa1Var.d(j2);
        }
        this.d.D(0);
        this.e.clear();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((dl4) sparseArray.valueAt(i2)).d();
        }
        this.s = 0;
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        if ((this.b & 1) == 0) {
            w71Var = new ah2(w71Var, this.g);
        }
        this.m = w71Var;
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
