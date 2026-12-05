package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gn2 implements u71, vq3 {
    public wm2 A;
    public final o34 a;
    public final int b;
    public final jx2 c;
    public final jx2 d;
    public final jx2 e;
    public final jx2 f;
    public final ArrayDeque g;
    public final br3 h;
    public final ArrayList i;
    public dj3 j;
    public int k;
    public int l;
    public long m;
    public int n;
    public jx2 o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public w71 u;
    public fn2[] v;
    public long[][] w;
    public int x;
    public long y;
    public int z;

    public gn2(o34 o34Var, int i) {
        this.a = o34Var;
        this.b = i;
        qt1 qt1Var = st1.S;
        this.j = dj3.V;
        this.k = (i & 4) != 0 ? 3 : 0;
        this.h = new br3();
        this.i = new ArrayList();
        this.f = new jx2(16);
        this.g = new ArrayDeque();
        this.c = new jx2(jj5.a);
        this.d = new jx2(4);
        this.e = new jx2();
        this.p = -1;
        this.u = w71.i;
        this.v = new fn2[0];
    }

    /* JADX WARN: Code duplicated, block: B:343:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x015b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        int i;
        int i2;
        char c;
        int i3;
        ArrayList arrayList;
        List listF;
        int i4;
        List listF2;
        boolean z;
        xh xhVar;
        while (true) {
            int i5 = this.k;
            ArrayDeque arrayDeque = this.g;
            jx2 jx2Var = this.e;
            int i6 = 4;
            if (i5 == 0) {
                int i7 = this.n;
                jx2 jx2Var2 = this.f;
                if (i7 == 0) {
                    if (!v71Var.b(jx2Var2.a, 0, 8, true)) {
                        if (this.z != 2 || (this.b & 2) == 0) {
                            return -1;
                        }
                        dj4 dj4VarZ = this.u.z(0, 4);
                        wm2 wm2Var = this.A;
                        zk2 zk2Var = wm2Var == null ? null : new zk2(wm2Var);
                        lc1 lc1Var = new lc1();
                        lc1Var.j = zk2Var;
                        cd2.x(lc1Var, dj4VarZ);
                        this.u.r();
                        this.u.A(new cn(-9223372036854775807L));
                        return -1;
                    }
                    this.n = 8;
                    jx2Var2.G(0);
                    this.m = jx2Var2.w();
                    this.l = jx2Var2.g();
                }
                long j = this.m;
                if (j == 1) {
                    v71Var.readFully(jx2Var2.a, 8, 8);
                    this.n += 8;
                    this.m = jx2Var2.z();
                } else if (j == 0) {
                    long length = v71Var.getLength();
                    if (length == -1 && (xhVar = (xh) arrayDeque.peek()) != null) {
                        length = xhVar.T;
                    }
                    if (length != -1) {
                        this.m = (length - v71Var.getPosition()) + ((long) this.n);
                    }
                }
                long j2 = this.m;
                int i8 = this.n;
                if (j2 < i8) {
                    throw nx2.c("Atom size less than header length (unsupported).");
                }
                int i9 = this.l;
                if (i9 == 1836019574 || i9 == 1953653099 || i9 == 1835297121 || i9 == 1835626086 || i9 == 1937007212 || i9 == 1701082227 || i9 == 1835365473) {
                    long position = v71Var.getPosition();
                    long j3 = this.m;
                    long j4 = this.n;
                    long j5 = (position + j3) - j4;
                    if (j3 != j4 && this.l == 1835365473) {
                        jx2Var.D(8);
                        v71Var.d(0, jx2Var.a, 8);
                        byte[] bArr = fi.a;
                        int i10 = jx2Var.b;
                        jx2Var.H(4);
                        if (jx2Var.g() != 1751411826) {
                            i10 += 4;
                        }
                        jx2Var.G(i10);
                        v71Var.s(jx2Var.b);
                        v71Var.q();
                    }
                    arrayDeque.push(new xh(this.l, j5));
                    if (this.m == this.n) {
                        m(j5);
                    } else {
                        this.k = 0;
                        this.n = 0;
                    }
                } else if (i9 == 1835296868 || i9 == 1836476516 || i9 == 1751411826 || i9 == 1937011556 || i9 == 1937011827 || i9 == 1937011571 || i9 == 1668576371 || i9 == 1701606260 || i9 == 1937011555 || i9 == 1937011578 || i9 == 1937013298 || i9 == 1937007471 || i9 == 1668232756 || i9 == 1953196132 || i9 == 1718909296 || i9 == 1969517665 || i9 == 1801812339 || i9 == 1768715124) {
                    r26.g(i8 == 8);
                    r26.g(this.m <= 2147483647L);
                    jx2 jx2Var3 = new jx2((int) this.m);
                    System.arraycopy(jx2Var2.a, 0, jx2Var3.a, 0, 8);
                    this.o = jx2Var3;
                    this.k = 1;
                } else {
                    long position2 = v71Var.getPosition();
                    long j6 = this.n;
                    long j7 = position2 - j6;
                    if (this.l == 1836086884) {
                        this.A = new wm2(0L, j7, -9223372036854775807L, j7 + j6, this.m - j6);
                    }
                    this.o = null;
                    this.k = 1;
                }
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        long position3 = v71Var.getPosition();
                        if (this.p == -1) {
                            int i11 = 0;
                            int i12 = -1;
                            int i13 = -1;
                            boolean z2 = true;
                            boolean z3 = true;
                            long j8 = Long.MAX_VALUE;
                            long j9 = Long.MAX_VALUE;
                            long j10 = Long.MAX_VALUE;
                            while (true) {
                                fn2[] fn2VarArr = this.v;
                                if (i11 >= fn2VarArr.length) {
                                    break;
                                }
                                fn2 fn2Var = fn2VarArr[i11];
                                int i14 = fn2Var.e;
                                ej4 ej4Var = fn2Var.b;
                                if (i14 != ej4Var.b) {
                                    long j11 = ej4Var.c[i14];
                                    long[][] jArr = this.w;
                                    int i15 = lw4.a;
                                    long j12 = jArr[i11][i14];
                                    long j13 = j11 - position3;
                                    boolean z4 = j13 < 0 || j13 >= 262144;
                                    if ((!z4 && z3) || (z4 == z3 && j13 < j10)) {
                                        z3 = z4;
                                        i13 = i11;
                                        j10 = j13;
                                        j9 = j12;
                                    }
                                    if (j12 < j8) {
                                        z2 = z4;
                                        i12 = i11;
                                        j8 = j12;
                                    }
                                }
                                i11++;
                            }
                            if (j8 == Long.MAX_VALUE || !z2 || j9 < j8 + 10485760) {
                                i12 = i13;
                            }
                            this.p = i12;
                            if (i12 == -1) {
                                return -1;
                            }
                        }
                        fn2 fn2Var2 = this.v[this.p];
                        dj4 dj4Var = fn2Var2.c;
                        xi4 xi4Var = fn2Var2.a;
                        ej4 ej4Var2 = fn2Var2.b;
                        int i16 = fn2Var2.e;
                        long j14 = ej4Var2.c[i16];
                        int i17 = ej4Var2.d[i16];
                        wk4 wk4Var = fn2Var2.d;
                        int i18 = 0;
                        long j15 = (j14 - position3) + ((long) this.q);
                        if (j15 < 0 || j15 >= 262144) {
                            za1Var.a = j14;
                            return 1;
                        }
                        if (xi4Var.g == 1) {
                            j15 += 8;
                            i17 -= 8;
                        }
                        v71Var.s((int) j15);
                        int i19 = xi4Var.j;
                        if (i19 == 0) {
                            if ("audio/ac4".equals(xi4Var.f.m)) {
                                if (this.r == 0) {
                                    xx.c(i17, jx2Var);
                                    dj4Var.b(jx2Var, 7, 0);
                                    this.r += 7;
                                }
                                i17 += 7;
                            } else if (wk4Var != null) {
                                wk4Var.c(v71Var);
                            }
                            while (true) {
                                int i20 = this.r;
                                if (i20 >= i17) {
                                    break;
                                }
                                int iC = dj4Var.c(v71Var, i17 - i20, false);
                                this.q += iC;
                                this.r += iC;
                                this.s -= iC;
                            }
                        } else {
                            jx2 jx2Var4 = this.d;
                            byte[] bArr2 = jx2Var4.a;
                            bArr2[0] = 0;
                            bArr2[1] = 0;
                            bArr2[2] = 0;
                            int i21 = 4 - i19;
                            while (this.r < i17) {
                                int i22 = this.s;
                                if (i22 == 0) {
                                    v71Var.readFully(bArr2, i21, i19);
                                    this.q += i19;
                                    int i23 = i18;
                                    jx2Var4.G(i23);
                                    int iG = jx2Var4.g();
                                    if (iG < 0) {
                                        throw nx2.a(null, "Invalid NAL length");
                                    }
                                    this.s = iG;
                                    jx2 jx2Var5 = this.c;
                                    jx2Var5.G(i23);
                                    dj4Var.b(jx2Var5, 4, i23);
                                    this.r += 4;
                                    i17 += i21;
                                    i18 = i23;
                                } else {
                                    int iC2 = dj4Var.c(v71Var, i22, i18);
                                    this.q += iC2;
                                    this.r += iC2;
                                    this.s -= iC2;
                                    i18 = 0;
                                }
                            }
                        }
                        int i24 = i17;
                        long j16 = ej4Var2.f[i16];
                        int i25 = ej4Var2.g[i16];
                        if (wk4Var != null) {
                            wk4Var.b(dj4Var, j16, i25, i24, 0, null);
                            if (i16 + 1 == ej4Var2.b) {
                                wk4Var.a(dj4Var, null);
                            }
                        } else {
                            dj4Var.a(j16, i25, i24, 0, null);
                        }
                        fn2Var2.e++;
                        this.p = -1;
                        this.q = 0;
                        this.r = 0;
                        this.s = 0;
                        return 0;
                    }
                    if (i5 != 3) {
                        throw new IllegalStateException();
                    }
                    br3 br3Var = this.h;
                    ArrayList arrayList2 = br3Var.a;
                    int i26 = br3Var.b;
                    if (i26 != 0) {
                        if (i26 != 1) {
                            short s = 2817;
                            short s2 = 2192;
                            if (i26 == 2) {
                                long length2 = v71Var.getLength();
                                int i27 = br3Var.c - 20;
                                jx2 jx2Var6 = new jx2(i27);
                                v71Var.readFully(jx2Var6.a, 0, i27);
                                int i28 = 0;
                                while (i28 < i27 / 12) {
                                    jx2Var6.H(2);
                                    short sK = jx2Var6.k();
                                    if (sK != s2 && sK != 2816 && sK != s) {
                                        if (sK != 2819 && sK != 2820) {
                                            jx2Var6.H(8);
                                        }
                                        i28++;
                                        i27 = i27;
                                        s = 2817;
                                        s2 = 2192;
                                    }
                                    arrayList2.add(new ar3(jx2Var6.i(), (length2 - ((long) br3Var.c)) - ((long) jx2Var6.i())));
                                    i28++;
                                    i27 = i27;
                                    s = 2817;
                                    s2 = 2192;
                                }
                                if (arrayList2.isEmpty()) {
                                    za1Var.a = 0L;
                                } else {
                                    br3Var.b = 3;
                                    za1Var.a = ((ar3) arrayList2.get(0)).a;
                                }
                            } else {
                                if (i26 != 3) {
                                    throw new IllegalStateException();
                                }
                                long position4 = v71Var.getPosition();
                                int length3 = (int) ((v71Var.getLength() - v71Var.getPosition()) - ((long) br3Var.c));
                                jx2 jx2Var7 = new jx2(length3);
                                v71Var.readFully(jx2Var7.a, 0, length3);
                                int i29 = 0;
                                while (i29 < arrayList2.size()) {
                                    ar3 ar3Var = (ar3) arrayList2.get(i29);
                                    jx2Var7.G((int) (ar3Var.a - position4));
                                    jx2Var7.H(i6);
                                    int i30 = jx2Var7.i();
                                    Charset charset = v80.c;
                                    String strS = jx2Var7.s(i30, charset);
                                    switch (strS.hashCode()) {
                                        case -1711564334:
                                            if (strS.equals("SlowMotion_Data")) {
                                                i2 = 0;
                                            }
                                            switch (i2) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw nx2.a(null, "Invalid SEF name");
                                            }
                                            i3 = ar3Var.b - (i30 + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listF = br3.e.F(jx2Var7.s(i3, charset));
                                                for (i4 = 0; i4 < listF.size(); i4++) {
                                                    listF2 = br3.d.F((CharSequence) listF.get(i4));
                                                    if (listF2.size() == 3) {
                                                        throw nx2.a(null, null);
                                                    }
                                                    try {
                                                        arrayList.add(new zw3(1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1))));
                                                    } catch (NumberFormatException e) {
                                                        throw nx2.a(e, null);
                                                    }
                                                }
                                                this.i.add(new ax3(arrayList));
                                            } else if (c != 2816 && c != 2817 && c != 2819 && c != 2820) {
                                                throw new IllegalStateException();
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                        case -1332107749:
                                            if (strS.equals("Super_SlowMotion_Edit_Data")) {
                                                i2 = 1;
                                            }
                                            switch (i2) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw nx2.a(null, "Invalid SEF name");
                                            }
                                            i3 = ar3Var.b - (i30 + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listF = br3.e.F(jx2Var7.s(i3, charset));
                                                while (i4 < listF.size()) {
                                                    listF2 = br3.d.F((CharSequence) listF.get(i4));
                                                    if (listF2.size() == 3) {
                                                        throw nx2.a(null, null);
                                                    }
                                                    arrayList.add(new zw3(1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1))));
                                                }
                                                this.i.add(new ax3(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                        case -1251387154:
                                            if (strS.equals("Super_SlowMotion_Data")) {
                                                i2 = 2;
                                            }
                                            switch (i2) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw nx2.a(null, "Invalid SEF name");
                                            }
                                            i3 = ar3Var.b - (i30 + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listF = br3.e.F(jx2Var7.s(i3, charset));
                                                while (i4 < listF.size()) {
                                                    listF2 = br3.d.F((CharSequence) listF.get(i4));
                                                    if (listF2.size() == 3) {
                                                        throw nx2.a(null, null);
                                                    }
                                                    arrayList.add(new zw3(1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1))));
                                                }
                                                this.i.add(new ax3(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                        case -830665521:
                                            if (strS.equals("Super_SlowMotion_Deflickering_On")) {
                                                i2 = 3;
                                            }
                                            switch (i2) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw nx2.a(null, "Invalid SEF name");
                                            }
                                            i3 = ar3Var.b - (i30 + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listF = br3.e.F(jx2Var7.s(i3, charset));
                                                while (i4 < listF.size()) {
                                                    listF2 = br3.d.F((CharSequence) listF.get(i4));
                                                    if (listF2.size() == 3) {
                                                        throw nx2.a(null, null);
                                                    }
                                                    arrayList.add(new zw3(1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1))));
                                                }
                                                this.i.add(new ax3(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                        case 1760745220:
                                            if (strS.equals("Super_SlowMotion_BGM")) {
                                                i2 = i6;
                                            }
                                            switch (i2) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw nx2.a(null, "Invalid SEF name");
                                            }
                                            i3 = ar3Var.b - (i30 + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listF = br3.e.F(jx2Var7.s(i3, charset));
                                                while (i4 < listF.size()) {
                                                    listF2 = br3.d.F((CharSequence) listF.get(i4));
                                                    if (listF2.size() == 3) {
                                                        throw nx2.a(null, null);
                                                    }
                                                    arrayList.add(new zw3(1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1))));
                                                }
                                                this.i.add(new ax3(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i29++;
                                            i6 = 4;
                                            break;
                                    }
                                    i2 = -1;
                                    switch (i2) {
                                        case 0:
                                            c = 2192;
                                            break;
                                        case 1:
                                            c = 2819;
                                            break;
                                        case 2:
                                            c = 2816;
                                            break;
                                        case 3:
                                            c = 2820;
                                            break;
                                        case 4:
                                            c = 2817;
                                            break;
                                        default:
                                            throw nx2.a(null, "Invalid SEF name");
                                    }
                                    i3 = ar3Var.b - (i30 + 8);
                                    if (c != 2192) {
                                        arrayList = new ArrayList();
                                        listF = br3.e.F(jx2Var7.s(i3, charset));
                                        while (i4 < listF.size()) {
                                            listF2 = br3.d.F((CharSequence) listF.get(i4));
                                            if (listF2.size() == 3) {
                                                throw nx2.a(null, null);
                                            }
                                            arrayList.add(new zw3(1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(0)), Long.parseLong((String) listF2.get(1))));
                                        }
                                        this.i.add(new ax3(arrayList));
                                    } else if (c != 2816) {
                                        continue;
                                    }
                                    i29++;
                                    i6 = 4;
                                }
                                za1Var.a = 0L;
                            }
                        } else {
                            jx2 jx2Var8 = new jx2(8);
                            v71Var.readFully(jx2Var8.a, 0, 8);
                            br3Var.c = jx2Var8.i() + 8;
                            if (jx2Var8.g() != 1397048916) {
                                za1Var.a = 0L;
                            } else {
                                za1Var.a = v71Var.getPosition() - ((long) (br3Var.c - 12));
                                br3Var.b = 2;
                            }
                        }
                        i = 1;
                    } else {
                        long length4 = v71Var.getLength();
                        za1Var.a = (length4 == -1 || length4 < 8) ? 0L : length4 - 8;
                        i = 1;
                        br3Var.b = 1;
                    }
                    if (za1Var.a != 0) {
                        return i;
                    }
                    this.k = 0;
                    this.n = 0;
                    return i;
                }
                long j17 = this.m - ((long) this.n);
                long position5 = v71Var.getPosition() + j17;
                jx2 jx2Var9 = this.o;
                if (jx2Var9 != null) {
                    v71Var.readFully(jx2Var9.a, this.n, (int) j17);
                    if (this.l == 1718909296) {
                        this.t = true;
                        jx2Var9.G(8);
                        int iG2 = jx2Var9.g();
                        int i31 = iG2 != 1751476579 ? iG2 != 1903435808 ? 0 : 1 : 2;
                        if (i31 == 0) {
                            jx2Var9.H(4);
                            do {
                                if (jx2Var9.a() <= 0) {
                                    i31 = 0;
                                    break;
                                }
                                int iG3 = jx2Var9.g();
                                i31 = iG3 != 1751476579 ? iG3 != 1903435808 ? 0 : 1 : 2;
                            } while (i31 == 0);
                        }
                        this.z = i31;
                    } else if (!arrayDeque.isEmpty()) {
                        ((xh) arrayDeque.peek()).U.add(new yh(this.l, jx2Var9));
                    }
                } else {
                    if (!this.t && this.l == 1835295092) {
                        this.z = 1;
                    }
                    if (j17 < 262144) {
                        v71Var.s((int) j17);
                    } else {
                        za1Var.a = v71Var.getPosition() + j17;
                        z = true;
                    }
                    m(position5);
                    if (z && this.k != 2) {
                        return 1;
                    }
                }
                z = false;
                m(position5);
                if (z) {
                    continue;
                }
            }
        }
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        dj3 dj3VarQ;
        fx3 fx3VarB = bk5.b(v71Var, false, (this.b & 2) != 0);
        if (fx3VarB != null) {
            dj3VarQ = st1.q(fx3VarB);
        } else {
            qt1 qt1Var = st1.S;
            dj3VarQ = dj3.V;
        }
        this.j = dj3VarQ;
        return fx3VarB == null;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        this.g.clear();
        this.n = 0;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        if (j == 0) {
            if (this.k != 3) {
                this.k = 0;
                this.n = 0;
                return;
            } else {
                br3 br3Var = this.h;
                br3Var.a.clear();
                br3Var.b = 0;
                this.i.clear();
                return;
            }
        }
        for (fn2 fn2Var : this.v) {
            ej4 ej4Var = fn2Var.b;
            int iE = lw4.e(ej4Var.f, j2, false);
            while (true) {
                if (iE < 0) {
                    iE = -1;
                    break;
                } else if ((ej4Var.g[iE] & 1) != 0) {
                    break;
                } else {
                    iE--;
                }
            }
            if (iE == -1) {
                iE = ej4Var.a(j2);
            }
            fn2Var.e = iE;
            wk4 wk4Var = fn2Var.d;
            if (wk4Var != null) {
                wk4Var.b = false;
                wk4Var.c = 0;
            }
        }
    }

    @Override // defpackage.u71
    public final List h() {
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092 A[LOOP:2: B:37:0x0087->B:41:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc A[LOOP:3: B:51:0x00b2->B:55:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e4 A[EDGE_INSN: B:73:0x00e4->B:65:0x00e4 BREAK  A[LOOP:1: B:32:0x006b->B:64:0x00e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ba A[EDGE_INSN: B:81:0x00ba->B:54:0x00ba BREAK  A[LOOP:3: B:51:0x00b2->B:55:0x00bc], SYNTHETIC] */
    @Override // defpackage.vq3
    public final uq3 i(long j) {
        long j2;
        long j3;
        long j4;
        int i;
        long jMin;
        fn2[] fn2VarArr;
        int i2;
        ej4 ej4Var;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int iE;
        int iA;
        int iE2;
        int iA2;
        fn2[] fn2VarArr2 = this.v;
        int length = fn2VarArr2.length;
        xq3 xq3Var = xq3.c;
        if (length == 0) {
            return new uq3(xq3Var, xq3Var);
        }
        int i3 = this.x;
        boolean z = false;
        int i4 = -1;
        long jMin2 = -1;
        if (i3 != -1) {
            ej4 ej4Var2 = fn2VarArr2[i3].b;
            long[] jArr3 = ej4Var2.f;
            int iE3 = lw4.e(jArr3, j, false);
            while (true) {
                if (iE3 < 0) {
                    iE3 = -1;
                    break;
                }
                if ((ej4Var2.g[iE3] & 1) != 0) {
                    break;
                }
                iE3--;
            }
            if (iE3 == -1) {
                iE3 = ej4Var2.a(j);
            }
            long[] jArr4 = ej4Var2.c;
            if (iE3 == -1) {
                return new uq3(xq3Var, xq3Var);
            }
            j3 = jArr3[iE3];
            j2 = jArr4[iE3];
            if (j3 < j && iE3 < ej4Var2.b - 1 && (iA2 = ej4Var2.a(j)) != -1 && iA2 != iE3) {
                j4 = jArr3[iA2];
                jMin2 = jArr4[iA2];
            }
            i = 0;
            jMin = j2;
            while (true) {
                fn2VarArr = this.v;
                if (i < fn2VarArr.length) {
                    break;
                }
                if (i != this.x) {
                    ej4Var = fn2VarArr[i].b;
                    jArr = ej4Var.c;
                    iArr = ej4Var.g;
                    jArr2 = ej4Var.f;
                    iE = lw4.e(jArr2, j3, z);
                    while (true) {
                        if (iE >= 0) {
                            iA = i4;
                            break;
                        }
                        if ((iArr[iE] & 1) != 0) {
                            iA = iE;
                            break;
                        }
                        iE--;
                    }
                    if (iA == i4) {
                        iA = ej4Var.a(j3);
                    }
                    if (iA == i4) {
                        jMin = Math.min(jArr[iA], jMin);
                    }
                    if (j4 != -9223372036854775807L) {
                        z = false;
                        iE2 = lw4.e(jArr2, j4, false);
                        while (true) {
                            if (iE2 >= 0) {
                                iE2 = -1;
                                break;
                            }
                            if ((iArr[iE2] & 1) != 0) {
                                break;
                            }
                            iE2--;
                        }
                        i2 = -1;
                        if (iE2 == -1) {
                            iE2 = ej4Var.a(j4);
                        }
                        if (iE2 == -1) {
                            jMin2 = jMin2;
                        } else {
                            jMin2 = Math.min(jArr[iE2], jMin2);
                        }
                    } else {
                        jMin2 = jMin2;
                        z = false;
                        i2 = -1;
                    }
                } else {
                    i2 = i4;
                }
                i++;
                i4 = i2;
            }
            xq3 xq3Var2 = new xq3(j3, jMin);
            return j4 == -9223372036854775807L ? new uq3(xq3Var2, xq3Var2) : new uq3(xq3Var2, new xq3(j4, jMin2));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        j4 = -9223372036854775807L;
        i = 0;
        jMin = j2;
        while (true) {
            fn2VarArr = this.v;
            if (i < fn2VarArr.length) {
                break;
                break;
            }
            if (i != this.x) {
                ej4Var = fn2VarArr[i].b;
                jArr = ej4Var.c;
                iArr = ej4Var.g;
                jArr2 = ej4Var.f;
                iE = lw4.e(jArr2, j3, z);
                while (true) {
                    if (iE >= 0) {
                        iA = i4;
                        break;
                    }
                    if ((iArr[iE] & 1) != 0) {
                        iA = iE;
                        break;
                    }
                    iE--;
                }
                if (iA == i4) {
                    iA = ej4Var.a(j3);
                }
                if (iA == i4) {
                    jMin = Math.min(jArr[iA], jMin);
                }
                if (j4 != -9223372036854775807L) {
                    z = false;
                    iE2 = lw4.e(jArr2, j4, false);
                    while (true) {
                        if (iE2 >= 0) {
                            iE2 = -1;
                            break;
                        }
                        if ((iArr[iE2] & 1) != 0) {
                            break;
                            break;
                        }
                        iE2--;
                    }
                    i2 = -1;
                    if (iE2 == -1) {
                        iE2 = ej4Var.a(j4);
                    }
                    if (iE2 == -1) {
                        jMin2 = jMin2;
                    } else {
                        jMin2 = Math.min(jArr[iE2], jMin2);
                    }
                } else {
                    jMin2 = jMin2;
                    z = false;
                    i2 = -1;
                }
            } else {
                i2 = i4;
            }
            i++;
            i4 = i2;
        }
        xq3 xq3Var3 = new xq3(j3, jMin);
        if (j4 == -9223372036854775807L) {
        }
    }

    @Override // defpackage.vq3
    public final long k() {
        return this.y;
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        if ((this.b & 16) == 0) {
            w71Var = new ah2(w71Var, this.a);
        }
        this.u = w71Var;
    }

    /* JADX WARN: Code duplicated, block: B:216:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:277:0x059b  */
    public final void m(long j) {
        ArrayDeque arrayDeque;
        boolean z;
        int i;
        zk2 zk2Var;
        ug1 ug1Var;
        zk2 zk2Var2;
        long j2;
        int i2;
        int i3;
        int i4;
        int i5;
        ug1 ug1Var2;
        la2 la2Var;
        ArrayDeque arrayDeque2;
        boolean z2;
        zk2 zk2Var3;
        zk2 zk2VarE;
        zk2 zk2Var4;
        int iV;
        zk2 zk2Var5;
        boolean z3;
        or1 or1VarF;
        ba4 ba4Var;
        while (true) {
            ArrayDeque arrayDeque3 = this.g;
            if (arrayDeque3.isEmpty() || ((xh) arrayDeque3.peek()).T != j) {
                break;
            }
            xh xhVar = (xh) arrayDeque3.pop();
            if (xhVar.S == 1836019574) {
                ArrayList arrayList = new ArrayList();
                boolean z4 = this.z == 1;
                ug1 ug1Var3 = new ug1();
                yh yhVarY = xhVar.y(1969517665);
                int i6 = 1751411826;
                int i7 = 8;
                int i8 = 4;
                int i9 = 16;
                int i10 = 1768715124;
                int i11 = 1835365473;
                if (yhVarY != null) {
                    byte[] bArr = fi.a;
                    jx2 jx2Var = yhVarY.T;
                    jx2Var.G(8);
                    boolean z5 = true;
                    zk2Var = new zk2(new yk2[0]);
                    while (jx2Var.a() >= i7) {
                        int i12 = jx2Var.b;
                        int iG = jx2Var.g();
                        int iG2 = jx2Var.g();
                        if (iG2 == i11) {
                            jx2Var.G(i12);
                            int i13 = i12 + iG;
                            jx2Var.H(i7);
                            int i14 = jx2Var.b;
                            jx2Var.H(i8);
                            if (jx2Var.g() != i6) {
                                i14 += 4;
                            }
                            jx2Var.G(i14);
                            while (true) {
                                int i15 = jx2Var.b;
                                if (i15 < i13) {
                                    int iG3 = jx2Var.g();
                                    if (jx2Var.g() == i10) {
                                        jx2Var.G(i15);
                                        int i16 = i15 + iG3;
                                        jx2Var.H(i7);
                                        ArrayList arrayList2 = new ArrayList();
                                        while (true) {
                                            int i17 = jx2Var.b;
                                            if (i17 >= i16) {
                                                break;
                                            }
                                            int iG4 = jx2Var.g() + i17;
                                            int iG5 = jx2Var.g();
                                            int i18 = (iG5 >> 24) & 255;
                                            ArrayDeque arrayDeque4 = arrayDeque3;
                                            if (i18 == 169 || i18 == 253) {
                                                z3 = z4;
                                                int i19 = iG5 & 16777215;
                                                if (i19 == 6516084) {
                                                    int iG6 = jx2Var.g();
                                                    if (jx2Var.g() == 1684108385) {
                                                        jx2Var.H(8);
                                                        String strQ = jx2Var.q(iG6 - 16);
                                                        or1VarF = new rd0("und", strQ, strQ);
                                                    } else {
                                                        qi5.g("Failed to parse comment attribute: " + zh.b(iG5));
                                                        or1VarF = null;
                                                    }
                                                } else if (i19 == 7233901 || i19 == 7631467) {
                                                    or1VarF = m06.f(iG5, jx2Var, "TIT2");
                                                } else if (i19 == 6516589 || i19 == 7828084) {
                                                    or1VarF = m06.f(iG5, jx2Var, "TCOM");
                                                } else if (i19 == 6578553) {
                                                    or1VarF = m06.f(iG5, jx2Var, "TDRC");
                                                } else if (i19 == 4280916) {
                                                    or1VarF = m06.f(iG5, jx2Var, "TPE1");
                                                } else if (i19 == 7630703) {
                                                    or1VarF = m06.f(iG5, jx2Var, "TSSE");
                                                } else if (i19 == 6384738) {
                                                    or1VarF = m06.f(iG5, jx2Var, "TALB");
                                                } else if (i19 == 7108978) {
                                                    or1VarF = m06.f(iG5, jx2Var, "USLT");
                                                } else if (i19 == 6776174) {
                                                    or1VarF = m06.f(iG5, jx2Var, "TCON");
                                                } else if (i19 == 6779504) {
                                                    or1VarF = m06.f(iG5, jx2Var, "TIT1");
                                                } else {
                                                    qi5.c("Skipped unknown metadata entry: " + zh.b(iG5));
                                                    jx2Var.G(iG4);
                                                    or1VarF = null;
                                                }
                                                jx2Var.G(iG4);
                                            } else {
                                                if (iG5 == 1735291493) {
                                                    try {
                                                        String strA = pr1.a(m06.b(jx2Var) - 1);
                                                        if (strA != null) {
                                                            ba4Var = new ba4("TCON", null, st1.q(strA));
                                                        } else {
                                                            qi5.g("Failed to parse standard genre code");
                                                            ba4Var = null;
                                                        }
                                                        jx2Var.G(iG4);
                                                        or1VarF = ba4Var;
                                                    } catch (Throwable th) {
                                                        jx2Var.G(iG4);
                                                        throw th;
                                                    }
                                                } else {
                                                    if (iG5 == 1684632427) {
                                                        or1VarF = m06.a(iG5, jx2Var, "TPOS");
                                                    } else if (iG5 == 1953655662) {
                                                        or1VarF = m06.a(iG5, jx2Var, "TRCK");
                                                    } else if (iG5 == 1953329263) {
                                                        or1VarF = m06.c(iG5, "TBPM", jx2Var, z5, false);
                                                    } else if (iG5 == 1668311404) {
                                                        or1VarF = m06.c(iG5, "TCMP", jx2Var, true, true);
                                                    } else if (iG5 == 1668249202) {
                                                        int iG7 = jx2Var.g();
                                                        if (jx2Var.g() == 1684108385) {
                                                            int iG8 = jx2Var.g() & 16777215;
                                                            String str = iG8 == 13 ? "image/jpeg" : iG8 == 14 ? "image/png" : null;
                                                            if (str == null) {
                                                                cd2.w(iG8, "Unrecognized cover art flags: ");
                                                                or1VarF = null;
                                                            } else {
                                                                jx2Var.H(4);
                                                                int i20 = iG7 - 16;
                                                                byte[] bArr2 = new byte[i20];
                                                                jx2Var.e(0, bArr2, i20);
                                                                or1VarF = new tc(str, null, 3, bArr2);
                                                            }
                                                        } else {
                                                            qi5.g("Failed to parse cover art attribute");
                                                            or1VarF = null;
                                                        }
                                                    } else if (iG5 == 1631670868) {
                                                        or1VarF = m06.f(iG5, jx2Var, "TPE2");
                                                    } else if (iG5 == 1936682605) {
                                                        or1VarF = m06.f(iG5, jx2Var, "TSOT");
                                                    } else if (iG5 == 1936679276) {
                                                        or1VarF = m06.f(iG5, jx2Var, "TSOA");
                                                    } else if (iG5 == 1936679282) {
                                                        or1VarF = m06.f(iG5, jx2Var, "TSOP");
                                                    } else if (iG5 == 1936679265) {
                                                        or1VarF = m06.f(iG5, jx2Var, "TSO2");
                                                    } else if (iG5 == 1936679791) {
                                                        or1VarF = m06.f(iG5, jx2Var, "TSOC");
                                                    } else if (iG5 == 1920233063) {
                                                        or1VarF = m06.c(iG5, "ITUNESADVISORY", jx2Var, false, false);
                                                    } else if (iG5 == 1885823344) {
                                                        or1 or1VarC = m06.c(iG5, "ITUNESGAPLESS", jx2Var, false, true);
                                                        jx2Var.G(iG4);
                                                        or1VarF = or1VarC;
                                                    } else if (iG5 == 1936683886) {
                                                        or1VarF = m06.f(iG5, jx2Var, "TVSHOWSORT");
                                                    } else if (iG5 == 1953919848) {
                                                        or1VarF = m06.f(iG5, jx2Var, "TVSHOW");
                                                    } else if (iG5 == 757935405) {
                                                        String strQ2 = null;
                                                        String strQ3 = null;
                                                        int i21 = -1;
                                                        int i22 = -1;
                                                        while (true) {
                                                            int i23 = jx2Var.b;
                                                            if (i23 >= iG4) {
                                                                break;
                                                            }
                                                            int iG9 = jx2Var.g();
                                                            int iG10 = jx2Var.g();
                                                            boolean z6 = z4;
                                                            jx2Var.H(4);
                                                            if (iG10 == 1835360622) {
                                                                strQ3 = jx2Var.q(iG9 - 12);
                                                            } else if (iG10 == 1851878757) {
                                                                strQ2 = jx2Var.q(iG9 - 12);
                                                            } else {
                                                                if (iG10 == 1684108385) {
                                                                    i22 = iG9;
                                                                    i21 = i23;
                                                                }
                                                                jx2Var.H(iG9 - 12);
                                                            }
                                                            z4 = z6;
                                                        }
                                                        z3 = z4;
                                                        if (strQ3 == null || strQ2 == null || i21 == -1) {
                                                            or1VarF = null;
                                                        } else {
                                                            jx2Var.G(i21);
                                                            jx2Var.H(i9);
                                                            or1VarF = new tv1(strQ3, strQ2, jx2Var.q(i22 - 16));
                                                        }
                                                        jx2Var.G(iG4);
                                                    } else {
                                                        z3 = z4;
                                                        qi5.c("Skipped unknown metadata entry: " + zh.b(iG5));
                                                        jx2Var.G(iG4);
                                                        or1VarF = null;
                                                    }
                                                    jx2Var.G(iG4);
                                                }
                                                z3 = z4;
                                            }
                                            if (or1VarF != null) {
                                                arrayList2.add(or1VarF);
                                            }
                                            arrayDeque3 = arrayDeque4;
                                            z4 = z3;
                                            i9 = 16;
                                            z5 = true;
                                        }
                                        arrayDeque2 = arrayDeque3;
                                        z2 = z4;
                                        if (!arrayList2.isEmpty()) {
                                            zk2Var5 = new zk2(arrayList2);
                                            break;
                                        }
                                        break;
                                    }
                                    jx2Var.G(i15 + iG3);
                                    i7 = 8;
                                    i10 = 1768715124;
                                    i9 = 16;
                                    z5 = true;
                                } else {
                                    arrayDeque2 = arrayDeque3;
                                    z2 = z4;
                                }
                                zk2Var5 = null;
                                break;
                            }
                            zk2VarE = zk2Var.e(zk2Var5);
                        } else {
                            arrayDeque2 = arrayDeque3;
                            z2 = z4;
                            if (iG2 == 1936553057) {
                                jx2Var.G(i12);
                                int i24 = i12 + iG;
                                jx2Var.H(12);
                                while (true) {
                                    int i25 = jx2Var.b;
                                    if (i25 < i24) {
                                        int iG11 = jx2Var.g();
                                        if (jx2Var.g() == 1935766900) {
                                            if (iG11 >= 16) {
                                                jx2Var.H(4);
                                                int i26 = -1;
                                                int i27 = 0;
                                                for (int i28 = 0; i28 < 2; i28++) {
                                                    int iU = jx2Var.u();
                                                    int iU2 = jx2Var.u();
                                                    if (iU == 0) {
                                                        i26 = iU2;
                                                    } else if (iU == 1) {
                                                        i27 = iU2;
                                                    }
                                                }
                                                if (i26 == 12) {
                                                    iV = 240;
                                                } else if (i26 == 13) {
                                                    iV = 120;
                                                } else if (i26 == 21 && jx2Var.a() >= 8 && jx2Var.b + 8 <= i24) {
                                                    int iG12 = jx2Var.g();
                                                    int iG13 = jx2Var.g();
                                                    if (iG12 < 12 || iG13 != 1936877170) {
                                                        iV = -2147483647;
                                                    } else {
                                                        iV = jx2Var.v();
                                                    }
                                                } else {
                                                    iV = -2147483647;
                                                }
                                                if (iV != -2147483647) {
                                                    zk2Var4 = new zk2(new bx3(iV, i27));
                                                    break;
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        jx2Var.G(i25 + iG11);
                                    }
                                    zk2Var4 = null;
                                    break;
                                }
                                zk2VarE = zk2Var.e(zk2Var4);
                            } else {
                                if (iG2 == -1451722374) {
                                    short sR = jx2Var.r();
                                    jx2Var.H(2);
                                    String strS = jx2Var.s(sR, v80.c);
                                    int iMax = Math.max(strS.lastIndexOf(43), strS.lastIndexOf(45));
                                    try {
                                        zk2Var3 = new zk2(new hn2(Float.parseFloat(strS.substring(0, iMax)), Float.parseFloat(strS.substring(iMax, strS.length() - 1))));
                                    } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                        zk2Var3 = null;
                                    }
                                    zk2VarE = zk2Var.e(zk2Var3);
                                }
                                jx2Var.G(i12 + iG);
                                arrayDeque3 = arrayDeque2;
                                z4 = z2;
                                i6 = 1751411826;
                                i7 = 8;
                                i8 = 4;
                                i11 = 1835365473;
                                i10 = 1768715124;
                                i9 = 16;
                                z5 = true;
                            }
                        }
                        zk2Var = zk2VarE;
                        jx2Var.G(i12 + iG);
                        arrayDeque3 = arrayDeque2;
                        z4 = z2;
                        i6 = 1751411826;
                        i7 = 8;
                        i8 = 4;
                        i11 = 1835365473;
                        i10 = 1768715124;
                        i9 = 16;
                        z5 = true;
                    }
                    arrayDeque = arrayDeque3;
                    z = z4;
                    ug1Var3.b(zk2Var);
                    i = 1835365473;
                } else {
                    arrayDeque = arrayDeque3;
                    z = z4;
                    i = 1835365473;
                    zk2Var = null;
                }
                xh xhVarX = xhVar.x(i);
                if (xhVarX != null) {
                    byte[] bArr3 = fi.a;
                    yh yhVarY2 = xhVarX.y(1751411826);
                    yh yhVarY3 = xhVarX.y(1801812339);
                    yh yhVarY4 = xhVarX.y(1768715124);
                    if (yhVarY2 == null || yhVarY3 == null || yhVarY4 == null) {
                        ug1Var = ug1Var3;
                        zk2Var2 = null;
                    } else {
                        jx2 jx2Var2 = yhVarY2.T;
                        jx2Var2.G(16);
                        if (jx2Var2.g() != 1835299937) {
                            ug1Var = ug1Var3;
                        } else {
                            jx2 jx2Var3 = yhVarY3.T;
                            jx2Var3.G(12);
                            int iG14 = jx2Var3.g();
                            String[] strArr = new String[iG14];
                            for (int i29 = 0; i29 < iG14; i29++) {
                                int iG15 = jx2Var3.g();
                                jx2Var3.H(4);
                                strArr[i29] = jx2Var3.s(iG15 - 8, v80.c);
                            }
                            jx2 jx2Var4 = yhVarY4.T;
                            jx2Var4.G(8);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i30 = 8; jx2Var4.a() > i30; i30 = 8) {
                                int i31 = jx2Var4.b;
                                int iG16 = jx2Var4.g();
                                int iG17 = jx2Var4.g() - 1;
                                if (iG17 < 0 || iG17 >= iG14) {
                                    ug1Var2 = ug1Var3;
                                    cd2.w(iG17, "Skipped metadata with unknown key index: ");
                                } else {
                                    String str2 = strArr[iG17];
                                    int i32 = i31 + iG16;
                                    while (true) {
                                        int i33 = jx2Var4.b;
                                        if (i33 >= i32) {
                                            ug1Var2 = ug1Var3;
                                            la2Var = null;
                                            break;
                                        }
                                        int iG18 = jx2Var4.g();
                                        ug1Var2 = ug1Var3;
                                        if (jx2Var4.g() == 1684108385) {
                                            int iG19 = jx2Var4.g();
                                            int iG20 = jx2Var4.g();
                                            int i34 = iG18 - 16;
                                            byte[] bArr4 = new byte[i34];
                                            jx2Var4.e(0, bArr4, i34);
                                            la2Var = new la2(str2, bArr4, iG20, iG19);
                                            break;
                                        }
                                        jx2Var4.G(i33 + iG18);
                                        ug1Var3 = ug1Var2;
                                    }
                                    if (la2Var != null) {
                                        arrayList3.add(la2Var);
                                    }
                                }
                                jx2Var4.G(i31 + iG16);
                                ug1Var3 = ug1Var2;
                            }
                            ug1Var = ug1Var3;
                            if (!arrayList3.isEmpty()) {
                                zk2Var2 = new zk2(arrayList3);
                            }
                        }
                        zk2Var2 = null;
                    }
                } else {
                    ug1Var = ug1Var3;
                    zk2Var2 = null;
                }
                yh yhVarY5 = xhVar.y(1836476516);
                yhVarY5.getClass();
                zk2 zk2Var6 = new zk2(fi.c(yhVarY5.T));
                int i35 = this.b;
                ug1 ug1Var4 = ug1Var;
                ArrayList arrayListF = fi.f(xhVar, ug1Var4, -9223372036854775807L, null, (i35 & 1) != 0, z, new ki2(19));
                int i36 = 0;
                int size = -1;
                int i37 = 0;
                long j3 = -9223372036854775807L;
                while (true) {
                    j2 = 0;
                    if (i36 >= arrayListF.size()) {
                        break;
                    }
                    ej4 ej4Var = (ej4) arrayListF.get(i36);
                    int i38 = ej4Var.b;
                    int i39 = ej4Var.e;
                    if (i38 == 0) {
                        i2 = i35;
                    } else {
                        xi4 xi4Var = ej4Var.a;
                        long j4 = xi4Var.e;
                        i2 = i35;
                        mc1 mc1Var = xi4Var.f;
                        int i40 = xi4Var.b;
                        if (j4 == -9223372036854775807L) {
                            j4 = ej4Var.h;
                        }
                        long jMax = Math.max(j3, j4);
                        int i41 = i37 + 1;
                        fn2 fn2Var = new fn2(xi4Var, ej4Var, this.u.z(i37, i40));
                        int i42 = "audio/true-hd".equals(mc1Var.m) ? i39 * 16 : i39 + 30;
                        lc1 lc1VarA = mc1Var.a();
                        lc1VarA.m = i42;
                        if (i40 == 2) {
                            if ((i2 & 8) != 0) {
                                lc1VarA.f = mc1Var.f | (size == -1 ? 1 : 2);
                            }
                            if (j4 > 0 && (i5 = ej4Var.b) > 0) {
                                lc1VarA.t = i5 / (j4 / 1000000.0f);
                            }
                        }
                        if (i40 == 1 && (i3 = ug1Var4.a) != -1 && (i4 = ug1Var4.b) != -1) {
                            lc1VarA.C = i3;
                            lc1VarA.D = i4;
                        }
                        ArrayList arrayList4 = this.i;
                        zk2[] zk2VarArr = {arrayList4.isEmpty() ? null : new zk2(arrayList4), zk2Var, zk2Var6};
                        zk2 zk2Var7 = new zk2(new yk2[0]);
                        if (zk2Var2 != null) {
                            int i43 = 0;
                            while (true) {
                                yk2[] yk2VarArr = zk2Var2.R;
                                if (i43 >= yk2VarArr.length) {
                                    break;
                                }
                                yk2 yk2Var = yk2VarArr[i43];
                                if (yk2Var instanceof la2) {
                                    la2 la2Var2 = (la2) yk2Var;
                                    if (!la2Var2.R.equals("com.android.capture.fps")) {
                                        zk2Var7 = zk2Var7.d(la2Var2);
                                    } else if (i40 == 2) {
                                        zk2Var7 = zk2Var7.d(la2Var2);
                                    }
                                }
                                i43++;
                            }
                        }
                        for (int i44 = 0; i44 < 3; i44++) {
                            zk2Var7 = zk2Var7.e(zk2VarArr[i44]);
                        }
                        if (zk2Var7.R.length > 0) {
                            lc1VarA.j = zk2Var7;
                        }
                        cd2.x(lc1VarA, fn2Var.c);
                        if (i40 == 2 && size == -1) {
                            size = arrayList.size();
                        }
                        arrayList.add(fn2Var);
                        j3 = jMax;
                        i37 = i41;
                    }
                    i36++;
                    i35 = i2;
                    arrayListF = arrayListF;
                }
                this.x = size;
                this.y = j3;
                fn2[] fn2VarArr = (fn2[]) arrayList.toArray(new fn2[0]);
                this.v = fn2VarArr;
                long[][] jArr = new long[fn2VarArr.length][];
                int[] iArr = new int[fn2VarArr.length];
                long[] jArr2 = new long[fn2VarArr.length];
                boolean[] zArr = new boolean[fn2VarArr.length];
                for (int i45 = 0; i45 < fn2VarArr.length; i45++) {
                    jArr[i45] = new long[fn2VarArr[i45].b.b];
                    jArr2[i45] = fn2VarArr[i45].b.f[0];
                }
                int i46 = 0;
                while (i46 < fn2VarArr.length) {
                    long j5 = Long.MAX_VALUE;
                    int i47 = -1;
                    for (int i48 = 0; i48 < fn2VarArr.length; i48++) {
                        if (!zArr[i48]) {
                            long j6 = jArr2[i48];
                            if (j6 <= j5) {
                                i47 = i48;
                                j5 = j6;
                            }
                        }
                    }
                    int i49 = iArr[i47];
                    long[] jArr3 = jArr[i47];
                    jArr3[i49] = j2;
                    ej4 ej4Var2 = fn2VarArr[i47].b;
                    j2 += (long) ej4Var2.d[i49];
                    int i50 = i49 + 1;
                    iArr[i47] = i50;
                    if (i50 < jArr3.length) {
                        jArr2[i47] = ej4Var2.f[i50];
                    } else {
                        zArr[i47] = true;
                        i46++;
                    }
                }
                this.w = jArr;
                this.u.r();
                this.u.A(this);
                arrayDeque.clear();
                this.k = 2;
            } else if (!arrayDeque3.isEmpty()) {
                ((xh) arrayDeque3.peek()).V.add(xhVar);
            }
        }
        if (this.k != 2) {
            this.k = 0;
            this.n = 0;
        }
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
