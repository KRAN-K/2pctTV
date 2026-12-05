package defpackage;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dn implements u71 {
    public final jx2 a;
    public final m2 b;
    public final boolean c;
    public final gl0 d;
    public int e;
    public w71 f;
    public en g;
    public long h;
    public r90[] i;
    public long j;
    public r90 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public dn(int i, gl0 gl0Var) {
        this.d = gl0Var;
        this.c = (i & 1) == 0;
        this.a = new jx2(12);
        this.b = new m2();
        this.f = new gl0(21);
        this.i = new r90[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x036c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:67:0x0110  */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        boolean z;
        ArrayList arrayList;
        r90 r90Var;
        r90 r90Var2;
        if (this.j != -1) {
            long position = v71Var.getPosition();
            long j = this.j;
            if (j < position || j > 262144 + position) {
                za1Var.a = j;
                z = true;
            } else {
                v71Var.s((int) (j - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        if (z) {
            return 1;
        }
        int i = this.e;
        r90 r90Var3 = null;
        m2 m2Var = this.b;
        int i2 = 2;
        jx2 jx2Var = this.a;
        switch (i) {
            case 0:
                if (!f(v71Var)) {
                    throw nx2.a(null, "AVI Header List not found");
                }
                v71Var.s(12);
                this.e = 1;
                return 0;
            case 1:
                v71Var.readFully(jx2Var.a, 0, 12);
                jx2Var.G(0);
                m2Var.getClass();
                m2Var.a = jx2Var.i();
                m2Var.b = jx2Var.i();
                m2Var.c = 0;
                if (m2Var.a != 1414744396) {
                    throw nx2.a(null, "LIST expected, found: " + m2Var.a);
                }
                int i3 = jx2Var.i();
                m2Var.c = i3;
                if (i3 == 1819436136) {
                    this.l = m2Var.b;
                    this.e = 2;
                    return 0;
                }
                throw nx2.a(null, "hdrl expected, found: " + m2Var.c);
            case 2:
                int i4 = this.l - 4;
                jx2 jx2Var2 = new jx2(i4);
                v71Var.readFully(jx2Var2.a, 0, i4);
                b42 b42VarB = b42.b(1819436136, jx2Var2);
                int i5 = b42VarB.b;
                if (i5 != 1819436136) {
                    throw nx2.a(null, "Unexpected header list type " + i5);
                }
                en enVar = (en) b42VarB.a(en.class);
                if (enVar == null) {
                    throw nx2.a(null, "AviHeader not found");
                }
                this.g = enVar;
                this.h = ((long) enVar.c) * ((long) enVar.a);
                ArrayList arrayList2 = new ArrayList();
                qt1 qt1VarListIterator = b42VarB.a.listIterator(0);
                int i6 = 0;
                while (qt1VarListIterator.hasNext()) {
                    bn bnVar = (bn) qt1VarListIterator.next();
                    if (bnVar.getType() == 1819440243) {
                        b42 b42Var = (b42) bnVar;
                        int i7 = i6 + 1;
                        fn fnVar = (fn) b42Var.a(fn.class);
                        s04 s04Var = (s04) b42Var.a(s04.class);
                        if (fnVar == null) {
                            qi5.g("Missing Stream Header");
                        } else {
                            if (s04Var == null) {
                                qi5.g("Missing Stream Format");
                            } else {
                                long j2 = fnVar.d;
                                long j3 = ((long) fnVar.b) * 1000000;
                                arrayList = arrayList2;
                                long j4 = fnVar.c;
                                int i8 = lw4.a;
                                long jY = lw4.Y(j2, j3, j4, RoundingMode.FLOOR);
                                mc1 mc1Var = s04Var.a;
                                lc1 lc1VarA = mc1Var.a();
                                lc1VarA.a = Integer.toString(i6);
                                int i9 = fnVar.e;
                                if (i9 != 0) {
                                    lc1VarA.m = i9;
                                }
                                f14 f14Var = (f14) b42Var.a(f14.class);
                                if (f14Var != null) {
                                    lc1VarA.b = f14Var.a;
                                }
                                int iH = nl2.h(mc1Var.m);
                                if (iH == 1 || iH == i2) {
                                    dj4 dj4VarZ = this.f.z(i6, iH);
                                    dj4VarZ.d(new mc1(lc1VarA));
                                    r90Var = new r90(i6, iH, jY, fnVar.d, dj4VarZ);
                                    this.h = jY;
                                } else {
                                    r90Var = null;
                                }
                            }
                            arrayList2 = arrayList;
                            if (r90Var != null) {
                                arrayList2.add(r90Var);
                            }
                            i6 = i7;
                        }
                        arrayList = arrayList2;
                        r90Var = null;
                        arrayList2 = arrayList;
                        if (r90Var != null) {
                            arrayList2.add(r90Var);
                        }
                        i6 = i7;
                    }
                    i2 = 2;
                }
                this.i = (r90[]) arrayList2.toArray(new r90[0]);
                this.f.r();
                this.e = 3;
                return 0;
            case 3:
                if (this.m != -1) {
                    long position2 = v71Var.getPosition();
                    long j5 = this.m;
                    if (position2 != j5) {
                        this.j = j5;
                        return 0;
                    }
                }
                v71Var.d(0, jx2Var.a, 12);
                v71Var.q();
                jx2Var.G(0);
                m2Var.getClass();
                m2Var.a = jx2Var.i();
                m2Var.b = jx2Var.i();
                m2Var.c = 0;
                int i10 = jx2Var.i();
                int i11 = m2Var.a;
                if (i11 == 1179011410) {
                    v71Var.s(12);
                    return 0;
                }
                if (i11 != 1414744396 || i10 != 1769369453) {
                    this.j = v71Var.getPosition() + ((long) m2Var.b) + 8;
                    return 0;
                }
                long position3 = v71Var.getPosition();
                this.m = position3;
                this.n = position3 + ((long) m2Var.b) + 8;
                if (!this.p) {
                    en enVar2 = this.g;
                    enVar2.getClass();
                    if ((enVar2.b & 16) == 16) {
                        this.e = 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.A(new cn(this.h));
                    this.p = true;
                }
                this.j = v71Var.getPosition() + 12;
                this.e = 6;
                return 0;
            case 4:
                v71Var.readFully(jx2Var.a, 0, 8);
                jx2Var.G(0);
                int i12 = jx2Var.i();
                int i13 = jx2Var.i();
                if (i12 != 829973609) {
                    this.j = v71Var.getPosition() + ((long) i13);
                    return 0;
                }
                this.e = 5;
                this.o = i13;
                return 0;
            case 5:
                jx2 jx2Var3 = new jx2(this.o);
                v71Var.readFully(jx2Var3.a, 0, this.o);
                long j6 = 0;
                if (jx2Var3.a() >= 16) {
                    int i14 = jx2Var3.b;
                    jx2Var3.H(8);
                    long jI = jx2Var3.i();
                    long j7 = this.m;
                    j6 = jI <= j7 ? j7 + 8 : 0L;
                    jx2Var3.G(i14);
                }
                while (jx2Var3.a() >= 16) {
                    int i15 = jx2Var3.i();
                    int i16 = jx2Var3.i();
                    long jI2 = ((long) jx2Var3.i()) + j6;
                    jx2Var3.i();
                    r90[] r90VarArr = this.i;
                    int length = r90VarArr.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 < length) {
                            r90Var2 = r90VarArr[i17];
                            if (r90Var2.b != i15 && r90Var2.c != i15) {
                                i17++;
                            }
                        } else {
                            r90Var2 = null;
                        }
                    }
                    if (r90Var2 != null) {
                        if ((i16 & 16) == 16) {
                            if (r90Var2.j == r90Var2.l.length) {
                                long[] jArr = r90Var2.k;
                                r90Var2.k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = r90Var2.l;
                                r90Var2.l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = r90Var2.k;
                            int i18 = r90Var2.j;
                            jArr2[i18] = jI2;
                            r90Var2.l[i18] = r90Var2.i;
                            r90Var2.j = i18 + 1;
                        }
                        r90Var2.i++;
                    }
                }
                for (r90 r90Var4 : this.i) {
                    r90Var4.k = Arrays.copyOf(r90Var4.k, r90Var4.j);
                    r90Var4.l = Arrays.copyOf(r90Var4.l, r90Var4.j);
                }
                this.p = true;
                this.f.A(new cn(this, this.h, 0));
                this.e = 6;
                this.j = this.m;
                return 0;
            case 6:
                if (v71Var.getPosition() >= this.n) {
                    return -1;
                }
                r90 r90Var5 = this.k;
                if (r90Var5 != null) {
                    int i19 = r90Var5.g;
                    int iC = i19 - r90Var5.a.c(v71Var, i19, false);
                    r90Var5.g = iC;
                    boolean z2 = iC == 0;
                    if (z2) {
                        if (r90Var5.f > 0) {
                            dj4 dj4Var = r90Var5.a;
                            int i20 = r90Var5.h;
                            dj4Var.a((r90Var5.d * ((long) i20)) / ((long) r90Var5.e), Arrays.binarySearch(r90Var5.l, i20) >= 0 ? 1 : 0, r90Var5.f, 0, null);
                        }
                        r90Var5.h++;
                    }
                    if (z2) {
                        this.k = null;
                    }
                    return 0;
                }
                if ((v71Var.getPosition() & 1) == 1) {
                    v71Var.s(1);
                }
                v71Var.d(0, jx2Var.a, 12);
                jx2Var.G(0);
                int i21 = jx2Var.i();
                if (i21 == 1414744396) {
                    jx2Var.G(8);
                    v71Var.s(jx2Var.i() == 1769369453 ? 12 : 8);
                    v71Var.q();
                    return 0;
                }
                int i22 = jx2Var.i();
                if (i21 == 1263424842) {
                    this.j = v71Var.getPosition() + ((long) i22) + 8;
                    return 0;
                }
                v71Var.s(8);
                v71Var.q();
                for (r90 r90Var6 : this.i) {
                    if (r90Var6.b == i21 || r90Var6.c == i21) {
                        r90Var3 = r90Var6;
                        if (r90Var3 == null) {
                            this.j = v71Var.getPosition() + ((long) i22);
                            return 0;
                        }
                        r90Var3.f = i22;
                        r90Var3.g = i22;
                        this.k = r90Var3;
                        return 0;
                    }
                }
                if (r90Var3 == null) {
                    this.j = v71Var.getPosition() + ((long) i22);
                    return 0;
                }
                r90Var3.f = i22;
                r90Var3.g = i22;
                this.k = r90Var3;
                return 0;
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        jx2 jx2Var = this.a;
        v71Var.d(0, jx2Var.a, 12);
        jx2Var.G(0);
        if (jx2Var.i() == 1179011410) {
            jx2Var.H(4);
            if (jx2Var.i() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (r90 r90Var : this.i) {
            if (r90Var.j == 0) {
                r90Var.h = 0;
            } else {
                r90Var.h = r90Var.l[lw4.e(r90Var.k, j, true)];
            }
        }
        if (j != 0) {
            this.e = 6;
        } else if (this.i.length == 0) {
            this.e = 0;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.e = 0;
        if (this.c) {
            w71Var = new ah2(w71Var, this.d);
        }
        this.f = w71Var;
        this.j = -1L;
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
