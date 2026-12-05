package defpackage;

import android.util.SparseArray;
import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class mo3 implements dj4 {
    public mc1 A;
    public mc1 B;
    public long C;
    public boolean E;
    public long F;
    public boolean G;
    public final jo3 a;
    public final uy0 d;
    public final qy0 e;
    public Object f;
    public mc1 g;
    public ny0 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean w;
    public boolean z;
    public final h30 b = new h30();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public cj4[] o = new cj4[1000];
    public final ne1 c = new ne1(new ki2(28));
    public long t = Long.MIN_VALUE;
    public long u = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public boolean y = true;
    public boolean x = true;
    public boolean D = true;

    public mo3(p9 p9Var, uy0 uy0Var, qy0 qy0Var) {
        this.d = uy0Var;
        this.e = qy0Var;
        this.a = new jo3(p9Var);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0177 A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:87:0x0122, B:110:0x019d, B:112:0x01a6, B:89:0x013d, B:91:0x0146, B:93:0x014f, B:95:0x0163, B:99:0x016c, B:100:0x0171, B:102:0x0177, B:106:0x0185, B:108:0x018a, B:109:0x019a, B:92:0x014d), top: B:118:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0182  */
    /* JADX WARN: Code duplicated, block: B:105:0x0184  */
    /* JADX WARN: Code duplicated, block: B:108:0x018a A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:87:0x0122, B:110:0x019d, B:112:0x01a6, B:89:0x013d, B:91:0x0146, B:93:0x014f, B:95:0x0163, B:99:0x016c, B:100:0x0171, B:102:0x0177, B:106:0x0185, B:108:0x018a, B:109:0x019a, B:92:0x014d), top: B:118:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:87:0x0122, B:110:0x019d, B:112:0x01a6, B:89:0x013d, B:91:0x0146, B:93:0x014f, B:95:0x0163, B:99:0x016c, B:100:0x0171, B:102:0x0177, B:106:0x0185, B:108:0x018a, B:109:0x019a, B:92:0x014d), top: B:118:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0146 A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:87:0x0122, B:110:0x019d, B:112:0x01a6, B:89:0x013d, B:91:0x0146, B:93:0x014f, B:95:0x0163, B:99:0x016c, B:100:0x0171, B:102:0x0177, B:106:0x0185, B:108:0x018a, B:109:0x019a, B:92:0x014d), top: B:118:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:92:0x014d A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:87:0x0122, B:110:0x019d, B:112:0x01a6, B:89:0x013d, B:91:0x0146, B:93:0x014f, B:95:0x0163, B:99:0x016c, B:100:0x0171, B:102:0x0177, B:106:0x0185, B:108:0x018a, B:109:0x019a, B:92:0x014d), top: B:118:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0163 A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:87:0x0122, B:110:0x019d, B:112:0x01a6, B:89:0x013d, B:91:0x0146, B:93:0x014f, B:95:0x0163, B:99:0x016c, B:100:0x0171, B:102:0x0177, B:106:0x0185, B:108:0x018a, B:109:0x019a, B:92:0x014d), top: B:118:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0169  */
    /* JADX WARN: Code duplicated, block: B:98:0x016b  */
    @Override // defpackage.dj4
    public void a(long j, int i, int i2, int i3, cj4 cj4Var) {
        int i4;
        mc1 mc1Var;
        uy0 uy0Var;
        ty0 ty0VarC;
        ne1 ne1Var;
        int i5;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.z) {
            mc1 mc1Var2 = this.A;
            r26.h(mc1Var2);
            d(mc1Var2);
        }
        int i6 = i & 1;
        boolean z4 = i6 != 0;
        if (this.x) {
            if (!z4) {
                return;
            } else {
                this.x = false;
            }
        }
        long j2 = j + this.F;
        if (!this.D) {
            i4 = i;
        } else {
            if (j2 < this.t) {
                return;
            }
            if (i6 == 0) {
                if (!this.E) {
                    qi5.g("Overriding unexpected non-sync sample for format: " + this.B);
                    this.E = true;
                }
                i4 = i | 1;
            } else {
                i4 = i;
            }
        }
        if (this.G) {
            if (!z4) {
                return;
            }
            synchronized (this) {
                if (this.p == 0) {
                    z3 = j2 > this.u;
                } else {
                    synchronized (this) {
                        long jMax = Math.max(this.u, l(this.s));
                        if (jMax >= j2) {
                            z3 = false;
                        } else {
                            int i7 = this.p;
                            int iN = n(i7 - 1);
                            while (i7 > this.s && this.n[iN] >= j2) {
                                i7--;
                                iN--;
                                if (iN == -1) {
                                    iN = this.i - 1;
                                }
                            }
                            h(this.q + i7);
                            z3 = true;
                        }
                    }
                }
            }
            if (!z3) {
                return;
            } else {
                this.G = false;
            }
        }
        long j3 = (this.a.g - ((long) i2)) - ((long) i3);
        synchronized (this) {
            try {
                int i8 = this.p;
                if (i8 > 0) {
                    int iN2 = n(i8 - 1);
                    r26.c(this.k[iN2] + ((long) this.l[iN2]) <= j3);
                }
                this.w = (536870912 & i4) != 0;
                this.v = Math.max(this.v, j2);
                int iN3 = n(this.p);
                this.n[iN3] = j2;
                this.k[iN3] = j3;
                this.l[iN3] = i2;
                this.m[iN3] = i4;
                this.o[iN3] = cj4Var;
                this.j[iN3] = this.C;
                if (((SparseArray) this.c.T).size() == 0) {
                    mc1Var = this.B;
                    mc1Var.getClass();
                    uy0Var = this.d;
                    if (uy0Var != null) {
                        ty0VarC = uy0Var.c(this.e, mc1Var);
                    } else {
                        ty0VarC = ty0.h;
                    }
                    ne1Var = this.c;
                    i5 = this.q + this.p;
                    ko3 ko3Var = new ko3(mc1Var, ty0VarC);
                    sparseArray = (SparseArray) ne1Var.T;
                    if (ne1Var.S == -1) {
                        if (sparseArray.size() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r26.g(z2);
                        ne1Var.S = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i5 >= iKeyAt) {
                            z = true;
                        } else {
                            z = false;
                        }
                        r26.c(z);
                        if (iKeyAt == i5) {
                            ((ki2) ne1Var.U).accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i5, ko3Var);
                } else {
                    SparseArray sparseArray2 = (SparseArray) this.c.T;
                    if (!((ko3) sparseArray2.valueAt(sparseArray2.size() - 1)).a.equals(this.B)) {
                        mc1Var = this.B;
                        mc1Var.getClass();
                        uy0Var = this.d;
                        if (uy0Var != null) {
                            ty0VarC = uy0Var.c(this.e, mc1Var);
                        } else {
                            ty0VarC = ty0.h;
                        }
                        ne1Var = this.c;
                        i5 = this.q + this.p;
                        ko3 ko3Var2 = new ko3(mc1Var, ty0VarC);
                        sparseArray = (SparseArray) ne1Var.T;
                        if (ne1Var.S == -1) {
                            if (sparseArray.size() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r26.g(z2);
                            ne1Var.S = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i5 >= iKeyAt) {
                                z = true;
                            } else {
                                z = false;
                            }
                            r26.c(z);
                            if (iKeyAt == i5) {
                                ((ki2) ne1Var.U).accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i5, ko3Var2);
                    }
                }
                int i9 = this.p + 1;
                this.p = i9;
                int i10 = this.i;
                if (i9 == i10) {
                    int i11 = i10 + 1000;
                    long[] jArr = new long[i11];
                    long[] jArr2 = new long[i11];
                    long[] jArr3 = new long[i11];
                    int[] iArr = new int[i11];
                    int[] iArr2 = new int[i11];
                    cj4[] cj4VarArr = new cj4[i11];
                    int i12 = this.r;
                    int i13 = i10 - i12;
                    System.arraycopy(this.k, i12, jArr2, 0, i13);
                    System.arraycopy(this.n, this.r, jArr3, 0, i13);
                    System.arraycopy(this.m, this.r, iArr, 0, i13);
                    System.arraycopy(this.l, this.r, iArr2, 0, i13);
                    System.arraycopy(this.o, this.r, cj4VarArr, 0, i13);
                    System.arraycopy(this.j, this.r, jArr, 0, i13);
                    int i14 = this.r;
                    System.arraycopy(this.k, 0, jArr2, i13, i14);
                    System.arraycopy(this.n, 0, jArr3, i13, i14);
                    System.arraycopy(this.m, 0, iArr, i13, i14);
                    System.arraycopy(this.l, 0, iArr2, i13, i14);
                    System.arraycopy(this.o, 0, cj4VarArr, i13, i14);
                    System.arraycopy(this.j, 0, jArr, i13, i14);
                    this.k = jArr2;
                    this.n = jArr3;
                    this.m = iArr;
                    this.l = iArr2;
                    this.o = cj4VarArr;
                    this.j = jArr;
                    this.r = 0;
                    this.i = i11;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dj4
    public final void b(jx2 jx2Var, int i, int i2) {
        while (true) {
            jo3 jo3Var = this.a;
            if (i <= 0) {
                jo3Var.getClass();
                return;
            }
            int iC = jo3Var.c(i);
            bi biVar = jo3Var.f;
            o9 o9Var = (o9) biVar.T;
            jx2Var.e(((int) (jo3Var.g - biVar.R)) + o9Var.b, o9Var.a, iC);
            i -= iC;
            long j = jo3Var.g + ((long) iC);
            jo3Var.g = j;
            bi biVar2 = jo3Var.f;
            if (j == biVar2.S) {
                jo3Var.f = (bi) biVar2.U;
            }
        }
    }

    @Override // defpackage.dj4
    public final int c(um0 um0Var, int i, boolean z) throws EOFException {
        jo3 jo3Var = this.a;
        int iC = jo3Var.c(i);
        bi biVar = jo3Var.f;
        o9 o9Var = (o9) biVar.T;
        int i2 = um0Var.read(o9Var.a, ((int) (jo3Var.g - biVar.R)) + o9Var.b, iC);
        if (i2 == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = jo3Var.g + ((long) i2);
        jo3Var.g = j;
        bi biVar2 = jo3Var.f;
        if (j == biVar2.S) {
            jo3Var.f = (bi) biVar2.U;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005b A[Catch: all -> 0x0058, TryCatch #0 {all -> 0x0058, blocks: (B:4:0x000a, B:8:0x0017, B:13:0x0029, B:15:0x0042, B:19:0x005d, B:81:0x0113, B:73:0x0100, B:76:0x0108, B:18:0x005b), top: B:91:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object, lo3] */
    @Override // defpackage.dj4
    public final void d(mc1 mc1Var) {
        boolean z;
        ru0 ru0VarF;
        int iA;
        mc1 mc1VarK = k(mc1Var);
        boolean z2 = false;
        this.z = false;
        this.A = mc1Var;
        synchronized (this) {
            try {
                this.y = false;
                if (!lw4.a(mc1VarK, this.B)) {
                    if (((SparseArray) this.c.T).size() == 0) {
                        this.B = mc1VarK;
                    } else {
                        SparseArray sparseArray = (SparseArray) this.c.T;
                        if (((ko3) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(mc1VarK)) {
                            SparseArray sparseArray2 = (SparseArray) this.c.T;
                            this.B = ((ko3) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        } else {
                            this.B = mc1VarK;
                        }
                    }
                    boolean z3 = this.D;
                    mc1 mc1Var2 = this.B;
                    String str = mc1Var2.m;
                    String str2 = mc1Var2.j;
                    ArrayList arrayList = nl2.a;
                    if (str != null) {
                        switch (str) {
                            case "audio/eac3-joc":
                            case "audio/mpeg-L1":
                            case "audio/mpeg-L2":
                            case "audio/ac3":
                            case "audio/raw":
                            case "audio/eac3":
                            case "audio/flac":
                            case "audio/mpeg":
                            case "audio/g711-alaw":
                            case "audio/g711-mlaw":
                                z = true;
                                break;
                            case "audio/mp4a-latm":
                                if (str2 != null && (ru0VarF = nl2.f(str2)) != null && (iA = ru0VarF.a()) != 0 && iA != 16) {
                                    z = true;
                                    break;
                                } else {
                                    z = false;
                                    break;
                                }
                                break;
                            default:
                                z = false;
                                break;
                        }
                    } else {
                        z = false;
                    }
                    this.D = z3 & z;
                    this.E = false;
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ?? r7 = this.f;
        if (r7 == 0 || !z2) {
            return;
        }
        r7.a();
    }

    public final long e(int i) {
        this.u = Math.max(this.u, l(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.s = 0;
        }
        ne1 ne1Var = this.c;
        SparseArray sparseArray = (SparseArray) ne1Var.T;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((ki2) ne1Var.U).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = ne1Var.S;
            if (i8 > 0) {
                ne1Var.S = i8 - 1;
            }
            i6 = i7;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i9 = this.r;
        if (i9 == 0) {
            i9 = this.i;
        }
        int i10 = i9 - 1;
        return this.k[i10] + ((long) this.l[i10]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final void f(long j, boolean z) throws Throwable {
        Throwable th;
        jo3 jo3Var = this.a;
        synchronized (this) {
            try {
                try {
                    int i = this.p;
                    long jE = -1;
                    if (i != 0) {
                        long[] jArr = this.n;
                        int i2 = this.r;
                        if (j >= jArr[i2]) {
                            if (z) {
                                try {
                                    int i3 = this.s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int iJ = j(i2, i, j, false);
                            if (iJ != -1) {
                                jE = e(iJ);
                            }
                        }
                    }
                    jo3Var.b(jE);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public final void g() {
        long jE;
        jo3 jo3Var = this.a;
        synchronized (this) {
            int i = this.p;
            jE = i == 0 ? -1L : e(i);
        }
        jo3Var.b(jE);
    }

    public final long h(int i) {
        int i2 = this.q;
        int i3 = this.p;
        int i4 = (i2 + i3) - i;
        boolean z = false;
        r26.c(i4 >= 0 && i4 <= i3 - this.s);
        int i5 = this.p - i4;
        this.p = i5;
        this.v = Math.max(this.u, l(i5));
        if (i4 == 0 && this.w) {
            z = true;
        }
        this.w = z;
        ne1 ne1Var = this.c;
        SparseArray sparseArray = (SparseArray) ne1Var.T;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((ki2) ne1Var.U).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        ne1Var.S = sparseArray.size() > 0 ? Math.min(ne1Var.S, sparseArray.size() - 1) : -1;
        int i6 = this.p;
        if (i6 == 0) {
            return 0L;
        }
        int iN = n(i6 - 1);
        return this.k[iN] + ((long) this.l[iN]);
    }

    public final void i(int i) {
        long jH = h(i);
        jo3 jo3Var = this.a;
        int i2 = jo3Var.b;
        r26.c(jH <= jo3Var.g);
        jo3Var.g = jH;
        if (jH != 0) {
            bi biVar = jo3Var.d;
            if (jH != biVar.R) {
                while (jo3Var.g > biVar.S) {
                    biVar = (bi) biVar.U;
                }
                bi biVar2 = (bi) biVar.U;
                biVar2.getClass();
                jo3Var.a(biVar2);
                bi biVar3 = new bi(i2, biVar.S);
                biVar.U = biVar3;
                if (jo3Var.g == biVar.S) {
                    biVar = biVar3;
                }
                jo3Var.f = biVar;
                if (jo3Var.e == biVar2) {
                    jo3Var.e = biVar3;
                    return;
                }
                return;
            }
        }
        jo3Var.a(jo3Var.d);
        bi biVar4 = new bi(i2, jo3Var.g);
        jo3Var.d = biVar4;
        jo3Var.e = biVar4;
        jo3Var.f = biVar4;
    }

    public final int j(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public mc1 k(mc1 mc1Var) {
        if (this.F == 0 || mc1Var.r == Long.MAX_VALUE) {
            return mc1Var;
        }
        lc1 lc1VarA = mc1Var.a();
        lc1VarA.q = mc1Var.r + this.F;
        return new mc1(lc1VarA);
    }

    public final long l(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iN = n(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.n[iN]);
            if ((this.m[iN] & 1) != 0) {
                return jMax;
            }
            iN--;
            if (iN == -1) {
                iN = this.i - 1;
            }
        }
        return jMax;
    }

    public final int m() {
        return this.q + this.s;
    }

    public final int n(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int o(long j, boolean z) throws Throwable {
        try {
            try {
                int iN = n(this.s);
                int i = this.s;
                int i2 = this.p;
                if (!(i != i2) || j < this.n[iN]) {
                    return 0;
                }
                if (j > this.v && z) {
                    return i2 - i;
                }
                int iJ = j(iN, i2 - i, j, true);
                if (iJ == -1) {
                    return 0;
                }
                return iJ;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized mc1 p() {
        return this.y ? null : this.B;
    }

    public final synchronized boolean q(boolean z) {
        mc1 mc1Var;
        boolean z2 = false;
        if (this.s != this.p) {
            if (((ko3) this.c.t(m())).a != this.g) {
                return true;
            }
            return r(n(this.s));
        }
        if (z || this.w || ((mc1Var = this.B) != null && mc1Var != this.g)) {
            z2 = true;
        }
        return z2;
    }

    public final boolean r(int i) {
        ny0 ny0Var = this.h;
        if (ny0Var == null || ny0Var.getState() == 4) {
            return true;
        }
        return (this.m[i] & 1073741824) == 0 && this.h.c();
    }

    public final void s() throws my0 {
        ny0 ny0Var = this.h;
        if (ny0Var == null || ny0Var.getState() != 1) {
            return;
        }
        my0 error = this.h.getError();
        error.getClass();
        throw error;
    }

    public final void t(mc1 mc1Var, rt0 rt0Var) {
        mc1 mc1Var2;
        mc1 mc1Var3 = this.g;
        boolean z = mc1Var3 == null;
        ly0 ly0Var = mc1Var3 == null ? null : mc1Var3.q;
        this.g = mc1Var;
        ly0 ly0Var2 = mc1Var.q;
        uy0 uy0Var = this.d;
        if (uy0Var != null) {
            int iE = uy0Var.e(mc1Var);
            lc1 lc1VarA = mc1Var.a();
            lc1VarA.I = iE;
            mc1Var2 = new mc1(lc1VarA);
        } else {
            mc1Var2 = mc1Var;
        }
        rt0Var.T = mc1Var2;
        rt0Var.S = this.h;
        if (uy0Var == null) {
            return;
        }
        if (z || !lw4.a(ly0Var, ly0Var2)) {
            ny0 ny0Var = this.h;
            qy0 qy0Var = this.e;
            ny0 ny0VarB = uy0Var.b(qy0Var, mc1Var);
            this.h = ny0VarB;
            rt0Var.S = ny0VarB;
            if (ny0Var != null) {
                ny0Var.d(qy0Var);
            }
        }
    }

    public final synchronized long u() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.s != this.p ? this.j[n(this.s)] : this.C;
    }

    public final int v(rt0 rt0Var, io0 io0Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        h30 h30Var = this.b;
        synchronized (this) {
            try {
                io0Var.W = false;
                i2 = -3;
                if (this.s != this.p) {
                    mc1 mc1Var = ((ko3) this.c.t(m())).a;
                    if (z2 || mc1Var != this.g) {
                        t(mc1Var, rt0Var);
                        i2 = -5;
                    } else {
                        int iN = n(this.s);
                        if (r(iN)) {
                            io0Var.S = this.m[iN];
                            if (this.s == this.p - 1 && (z || this.w)) {
                                io0Var.a(536870912);
                            }
                            io0Var.X = this.n[iN];
                            h30Var.a = this.l[iN];
                            h30Var.b = this.k[iN];
                            h30Var.c = this.o[iN];
                            i2 = -4;
                        } else {
                            io0Var.W = true;
                        }
                    }
                } else if (z || this.w) {
                    io0Var.S = 4;
                    io0Var.X = Long.MIN_VALUE;
                    i2 = -4;
                } else {
                    mc1 mc1Var2 = this.B;
                    if (mc1Var2 != null && (z2 || mc1Var2 != this.g)) {
                        t(mc1Var2, rt0Var);
                        i2 = -5;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == -4 && !io0Var.c(4)) {
            boolean z3 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z3) {
                    jo3 jo3Var = this.a;
                    jo3.f(jo3Var.e, io0Var, this.b, jo3Var.c);
                } else {
                    jo3 jo3Var2 = this.a;
                    jo3Var2.e = jo3.f(jo3Var2.e, io0Var, this.b, jo3Var2.c);
                }
            }
            if (!z3) {
                this.s++;
            }
        }
        return i2;
    }

    public final void w(boolean z) {
        jo3 jo3Var = this.a;
        jo3Var.a(jo3Var.d);
        bi biVar = jo3Var.d;
        int i = jo3Var.b;
        r26.g(((o9) biVar.T) == null);
        biVar.R = 0L;
        biVar.S = i;
        bi biVar2 = jo3Var.d;
        jo3Var.e = biVar2;
        jo3Var.f = biVar2;
        jo3Var.g = 0L;
        ((po0) jo3Var.a).b();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = true;
        this.t = Long.MIN_VALUE;
        this.u = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = false;
        ne1 ne1Var = this.c;
        SparseArray sparseArray = (SparseArray) ne1Var.T;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((ki2) ne1Var.U).accept(sparseArray.valueAt(i2));
        }
        ne1Var.S = -1;
        sparseArray.clear();
        if (z) {
            this.A = null;
            this.B = null;
            this.y = true;
            this.D = true;
        }
    }

    public final synchronized boolean x(int i) {
        synchronized (this) {
            this.s = 0;
            jo3 jo3Var = this.a;
            jo3Var.e = jo3Var.d;
        }
        int i2 = this.q;
        if (i >= i2 && i <= this.p + i2) {
            this.t = Long.MIN_VALUE;
            this.s = i - i2;
            return true;
        }
        return false;
    }

    public final synchronized boolean y(long j, boolean z) throws Throwable {
        Throwable th;
        mo3 mo3Var;
        long j2;
        int iJ;
        try {
            synchronized (this) {
                try {
                    try {
                        this.s = 0;
                        jo3 jo3Var = this.a;
                        jo3Var.e = jo3Var.d;
                        int iN = n(0);
                        int i = this.s;
                        int i2 = this.p;
                        if (!(i != i2) || j < this.n[iN] || (j > this.v && !z)) {
                            return false;
                        }
                        if (this.D) {
                            iJ = i2 - i;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= iJ) {
                                    if (!z) {
                                        iJ = -1;
                                        break;
                                    }
                                    break;
                                }
                                try {
                                    if (this.n[iN] >= j) {
                                        iJ = i3;
                                        break;
                                    }
                                    iN++;
                                    if (iN == this.i) {
                                        iN = 0;
                                    }
                                    i3++;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            mo3Var = this;
                            j2 = j;
                        } else {
                            mo3Var = this;
                            j2 = j;
                            iJ = mo3Var.j(iN, i2 - i, j2, true);
                        }
                        if (iJ == -1) {
                            return false;
                        }
                        mo3Var.t = j2;
                        mo3Var.s += iJ;
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                }
                th = th;
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    public final synchronized void z(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.s + i <= this.p) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        } else {
            z = false;
        }
        r26.c(z);
        this.s += i;
    }
}
