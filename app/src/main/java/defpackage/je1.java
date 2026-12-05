package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.google.mlkit.common.MlKitException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class je1 implements u71 {
    public static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final mc1 K;
    public ie1 A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public w71 F;
    public dj4[] G;
    public dj4[] H;
    public boolean I;
    public final o34 a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final jx2 i;
    public final xb4 j;
    public final dj4 o;
    public dj3 p;
    public int q;
    public int r;
    public long s;
    public int t;
    public jx2 u;
    public long v;
    public int w;
    public long x;
    public long y;
    public long z;
    public final rt0 k = new rt0(8);
    public final jx2 l = new jx2(16);
    public final jx2 e = new jx2(jj5.a);
    public final jx2 f = new jx2(5);
    public final jx2 g = new jx2();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        lc1 lc1Var = new lc1();
        lc1Var.l = nl2.n("application/x-emsg");
        K = new mc1(lc1Var);
    }

    public je1(o34 o34Var, int i, xb4 xb4Var, List list, z63 z63Var) {
        this.a = o34Var;
        this.b = i;
        this.j = xb4Var;
        this.c = Collections.unmodifiableList(list);
        this.o = z63Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new jx2(bArr);
        qt1 qt1Var = st1.S;
        this.p = dj3.V;
        this.y = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.F = w71.i;
        this.G = new dj4[0];
        this.H = new dj4[0];
    }

    public static ly0 a(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            yh yhVar = (yh) list.get(i);
            if (yhVar.S == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = yhVar.T.a;
                ne1 ne1VarE = f46.e(bArr);
                UUID uuid = ne1VarE == null ? null : (UUID) ne1VarE.T;
                if (uuid == null) {
                    qi5.g("Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new ky0(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new ly0(null, false, (ky0[]) arrayList.toArray(new ky0[0]));
    }

    public static void c(jx2 jx2Var, int i, zi4 zi4Var) throws nx2 {
        jx2Var.G(i + 8);
        int iG = jx2Var.g();
        if ((iG & 1) != 0) {
            throw nx2.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iG & 2) != 0;
        int iY = jx2Var.y();
        if (iY == 0) {
            Arrays.fill(zi4Var.l, 0, zi4Var.e, false);
            return;
        }
        int i2 = zi4Var.e;
        jx2 jx2Var2 = zi4Var.n;
        if (iY != i2) {
            StringBuilder sbL = sc0.l(iY, "Senc sample count ", " is different from fragment sample count");
            sbL.append(zi4Var.e);
            throw nx2.a(null, sbL.toString());
        }
        Arrays.fill(zi4Var.l, 0, iY, z);
        jx2Var2.D(jx2Var.a());
        zi4Var.k = true;
        zi4Var.o = true;
        jx2Var.e(0, jx2Var2.a, jx2Var2.c);
        jx2Var2.G(0);
        zi4Var.o = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        ArrayDeque arrayDeque;
        xb4 xb4Var;
        ie1 ie1Var;
        char c;
        int i;
        int i2;
        jx2 jx2Var;
        int iC;
        boolean z;
        String strP;
        String strP2;
        long j;
        long jA;
        long jY;
        long jW;
        long jZ;
        long jZ2;
        while (true) {
            int i3 = this.q;
            ArrayDeque arrayDeque2 = this.m;
            SparseArray sparseArray = this.d;
            char c2 = 2;
            if (i3 != 0) {
                arrayDeque = this.n;
                xb4Var = this.j;
                if (i3 != 1) {
                    long j2 = Long.MAX_VALUE;
                    if (i3 != 2) {
                        ie1Var = this.A;
                        if (ie1Var != null) {
                            c = 2;
                            i = 8;
                            break;
                        }
                        int size = sparseArray.size();
                        long j3 = Long.MAX_VALUE;
                        ie1 ie1Var2 = null;
                        int i4 = 0;
                        while (i4 < size) {
                            char c3 = c2;
                            ie1 ie1Var3 = (ie1) sparseArray.valueAt(i4);
                            boolean z2 = ie1Var3.l;
                            zi4 zi4Var = ie1Var3.b;
                            if ((z2 || ie1Var3.f != ie1Var3.d.b) && (!z2 || ie1Var3.h != zi4Var.d)) {
                                long j4 = !z2 ? ie1Var3.d.c[ie1Var3.f] : zi4Var.f[ie1Var3.h];
                                if (j4 < j3) {
                                    ie1Var2 = ie1Var3;
                                    j3 = j4;
                                }
                            }
                            i4++;
                            c2 = c3;
                        }
                        c = c2;
                        i = 8;
                        if (ie1Var2 != null) {
                            int position = (int) ((!ie1Var2.l ? ie1Var2.d.c[ie1Var2.f] : ie1Var2.b.f[ie1Var2.h]) - v71Var.getPosition());
                            if (position < 0) {
                                qi5.g("Ignoring negative offset to sample data.");
                                position = 0;
                            }
                            v71Var.s(position);
                            this.A = ie1Var2;
                            ie1Var = ie1Var2;
                            break;
                        }
                        int position2 = (int) (this.v - v71Var.getPosition());
                        if (position2 < 0) {
                            throw nx2.a(null, "Offset to end of mdat was negative.");
                        }
                        v71Var.s(position2);
                        this.q = 0;
                        this.t = 0;
                    } else {
                        int size2 = sparseArray.size();
                        ie1 ie1Var4 = null;
                        for (int i5 = 0; i5 < size2; i5++) {
                            zi4 zi4Var2 = ((ie1) sparseArray.valueAt(i5)).b;
                            if (zi4Var2.o) {
                                long j5 = zi4Var2.c;
                                if (j5 < j2) {
                                    ie1Var4 = (ie1) sparseArray.valueAt(i5);
                                    j2 = j5;
                                }
                            }
                        }
                        if (ie1Var4 == null) {
                            this.q = 3;
                        } else {
                            int position3 = (int) (j2 - v71Var.getPosition());
                            if (position3 < 0) {
                                throw nx2.a(null, "Offset to encryption data was negative.");
                            }
                            v71Var.s(position3);
                            zi4 zi4Var3 = ie1Var4.b;
                            jx2 jx2Var2 = zi4Var3.n;
                            v71Var.readFully(jx2Var2.a, 0, jx2Var2.c);
                            jx2Var2.G(0);
                            zi4Var3.o = false;
                        }
                    }
                } else {
                    int i6 = ((int) this.s) - this.t;
                    jx2 jx2Var3 = this.u;
                    if (jx2Var3 != null) {
                        v71Var.readFully(jx2Var3.a, 8, i6);
                        int i7 = this.r;
                        yh yhVar = new yh(i7, jx2Var3);
                        long position4 = v71Var.getPosition();
                        if (!arrayDeque2.isEmpty()) {
                            ((xh) arrayDeque2.peek()).U.add(yhVar);
                        } else if (i7 == 1936286840) {
                            jx2Var3.G(8);
                            int iT = zh.t(jx2Var3.g());
                            jx2Var3.H(4);
                            long jW2 = jx2Var3.w();
                            if (iT == 0) {
                                jZ = jx2Var3.w();
                                jZ2 = jx2Var3.w();
                            } else {
                                jZ = jx2Var3.z();
                                jZ2 = jx2Var3.z();
                            }
                            long j6 = jZ2 + position4;
                            long j7 = jZ;
                            int i8 = lw4.a;
                            long jY2 = lw4.Y(j7, 1000000L, jW2, RoundingMode.FLOOR);
                            jx2Var3.H(2);
                            int iA = jx2Var3.A();
                            int[] iArr = new int[iA];
                            long[] jArr = new long[iA];
                            long[] jArr2 = new long[iA];
                            long[] jArr3 = new long[iA];
                            long jY3 = jY2;
                            int i9 = 0;
                            while (i9 < iA) {
                                int iG = jx2Var3.g();
                                if ((iG & Integer.MIN_VALUE) != 0) {
                                    throw nx2.a(null, "Unhandled indirect reference");
                                }
                                long jW3 = jx2Var3.w();
                                iArr[i9] = iG & Integer.MAX_VALUE;
                                jArr[i9] = j6;
                                jArr3[i9] = jY3;
                                j7 += jW3;
                                jY3 = lw4.Y(j7, 1000000L, jW2, RoundingMode.FLOOR);
                                jArr2[i9] = jY3 - jArr3[i9];
                                jx2Var3.H(4);
                                j6 += (long) iArr[i9];
                                i9++;
                                jY2 = jY2;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jY2), new q90(iArr, jArr, jArr2, jArr3));
                            this.z = ((Long) pairCreate.first).longValue();
                            this.F.A((vq3) pairCreate.second);
                            this.I = true;
                        } else if (i7 == 1701671783 && this.G.length != 0) {
                            jx2Var3.G(8);
                            int iT2 = zh.t(jx2Var3.g());
                            long j8 = -9223372036854775807L;
                            if (iT2 == 0) {
                                strP = jx2Var3.p();
                                strP.getClass();
                                strP2 = jx2Var3.p();
                                strP2.getClass();
                                long jW4 = jx2Var3.w();
                                long jW5 = jx2Var3.w();
                                RoundingMode roundingMode = RoundingMode.FLOOR;
                                long jY4 = lw4.Y(jW5, 1000000L, jW4, roundingMode);
                                long j9 = this.z;
                                long j10 = j9 != -9223372036854775807L ? j9 + jY4 : -9223372036854775807L;
                                j = jY4;
                                jA = j10;
                                jY = lw4.Y(jx2Var3.w(), 1000L, jW4, roundingMode);
                                jW = jx2Var3.w();
                            } else if (iT2 != 1) {
                                cd2.w(iT2, "Skipping unsupported emsg version: ");
                            } else {
                                long jW6 = jx2Var3.w();
                                long jZ3 = jx2Var3.z();
                                RoundingMode roundingMode2 = RoundingMode.FLOOR;
                                jA = lw4.Y(jZ3, 1000000L, jW6, roundingMode2);
                                long jY5 = lw4.Y(jx2Var3.w(), 1000L, jW6, roundingMode2);
                                long jW7 = jx2Var3.w();
                                strP = jx2Var3.p();
                                strP.getClass();
                                strP2 = jx2Var3.p();
                                strP2.getClass();
                                jY = jY5;
                                jW = jW7;
                                j = -9223372036854775807L;
                            }
                            String str = strP;
                            String str2 = strP2;
                            byte[] bArr = new byte[jx2Var3.a()];
                            jx2Var3.e(0, bArr, jx2Var3.a());
                            jx2 jx2Var4 = new jx2(this.k.q(new n51(str, str2, jY, jW, bArr)));
                            int iA2 = jx2Var4.a();
                            dj4[] dj4VarArr = this.G;
                            int length = dj4VarArr.length;
                            int i10 = 0;
                            while (i10 < length) {
                                dj4 dj4Var = dj4VarArr[i10];
                                jx2Var4.G(0);
                                dj4Var.b(jx2Var4, iA2, 0);
                                i10++;
                                j8 = j8;
                            }
                            if (jA == j8) {
                                arrayDeque.addLast(new he1(iA2, j, true));
                                this.w += iA2;
                            } else if (!arrayDeque.isEmpty()) {
                                arrayDeque.addLast(new he1(iA2, jA, false));
                                this.w += iA2;
                            } else if (xb4Var == null || xb4Var.e()) {
                                if (xb4Var != null) {
                                    jA = xb4Var.a(jA);
                                }
                                long j11 = jA;
                                for (dj4 dj4Var2 : this.G) {
                                    dj4Var2.a(j11, 1, iA2, 0, null);
                                }
                            } else {
                                arrayDeque.addLast(new he1(iA2, jA, false));
                                this.w += iA2;
                            }
                        }
                    } else {
                        v71Var.s(i6);
                    }
                    e(v71Var.getPosition());
                }
            } else {
                int i11 = this.t;
                jx2 jx2Var5 = this.l;
                if (i11 == 0) {
                    if (!v71Var.b(jx2Var5.a, 0, 8, true)) {
                        return -1;
                    }
                    this.t = 8;
                    jx2Var5.G(0);
                    this.s = jx2Var5.w();
                    this.r = jx2Var5.g();
                }
                long j12 = this.s;
                if (j12 == 1) {
                    v71Var.readFully(jx2Var5.a, 8, 8);
                    this.t += 8;
                    this.s = jx2Var5.z();
                } else if (j12 == 0) {
                    long length2 = v71Var.getLength();
                    if (length2 == -1 && !arrayDeque2.isEmpty()) {
                        length2 = ((xh) arrayDeque2.peek()).T;
                    }
                    if (length2 != -1) {
                        this.s = (length2 - v71Var.getPosition()) + ((long) this.t);
                    }
                }
                if (this.s < this.t) {
                    throw nx2.c("Atom size less than header length (unsupported).");
                }
                long position5 = v71Var.getPosition() - ((long) this.t);
                int i12 = this.r;
                if ((i12 == 1836019558 || i12 == 1835295092) && !this.I) {
                    this.F.A(new cn(this.y, position5));
                    this.I = true;
                }
                if (this.r == 1836019558) {
                    int size3 = sparseArray.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        zi4 zi4Var4 = ((ie1) sparseArray.valueAt(i13)).b;
                        zi4Var4.getClass();
                        zi4Var4.c = position5;
                        zi4Var4.b = position5;
                    }
                }
                int i14 = this.r;
                if (i14 == 1835295092) {
                    this.A = null;
                    this.v = position5 + this.s;
                    this.q = 2;
                } else if (i14 == 1836019574 || i14 == 1953653099 || i14 == 1835297121 || i14 == 1835626086 || i14 == 1937007212 || i14 == 1836019558 || i14 == 1953653094 || i14 == 1836475768 || i14 == 1701082227) {
                    long position6 = (v71Var.getPosition() + this.s) - 8;
                    arrayDeque2.push(new xh(this.r, position6));
                    if (this.s == this.t) {
                        e(position6);
                    } else {
                        this.q = 0;
                        this.t = 0;
                    }
                } else if (i14 == 1751411826 || i14 == 1835296868 || i14 == 1836476516 || i14 == 1936286840 || i14 == 1937011556 || i14 == 1937011827 || i14 == 1668576371 || i14 == 1937011555 || i14 == 1937011578 || i14 == 1937013298 || i14 == 1937007471 || i14 == 1668232756 || i14 == 1937011571 || i14 == 1952867444 || i14 == 1952868452 || i14 == 1953196132 || i14 == 1953654136 || i14 == 1953658222 || i14 == 1886614376 || i14 == 1935763834 || i14 == 1935763823 || i14 == 1936027235 || i14 == 1970628964 || i14 == 1935828848 || i14 == 1936158820 || i14 == 1701606260 || i14 == 1835362404 || i14 == 1701671783) {
                    if (this.t != 8) {
                        throw nx2.c("Leaf atom defines extended atom size (unsupported).");
                    }
                    if (this.s > 2147483647L) {
                        throw nx2.c("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    jx2 jx2Var6 = new jx2((int) this.s);
                    System.arraycopy(jx2Var5.a, 0, jx2Var6.a, 0, 8);
                    this.u = jx2Var6;
                    this.q = 1;
                } else {
                    if (this.s > 2147483647L) {
                        throw nx2.c("Skipping atom with length > 2147483647 (unsupported).");
                    }
                    this.u = null;
                    this.q = 1;
                }
            }
        }
        zi4 zi4Var5 = ie1Var.b;
        if (this.q == 3) {
            int i15 = !ie1Var.l ? ie1Var.d.d[ie1Var.f] : zi4Var5.h[ie1Var.f];
            this.B = i15;
            if (ie1Var.f < ie1Var.i) {
                v71Var.s(i15);
                yi4 yi4VarA = ie1Var.a();
                if (yi4VarA != null) {
                    jx2 jx2Var7 = zi4Var5.n;
                    int i16 = yi4VarA.d;
                    if (i16 != 0) {
                        jx2Var7.H(i16);
                    }
                    int i17 = ie1Var.f;
                    if (zi4Var5.k && zi4Var5.l[i17]) {
                        jx2Var7.H(jx2Var7.A() * 6);
                    }
                }
                if (!ie1Var.b()) {
                    this.A = null;
                }
                this.q = 3;
                return 0;
            }
            if (ie1Var.d.a.g == 1) {
                this.B = i15 - 8;
                v71Var.s(i);
            }
            if ("audio/ac4".equals(ie1Var.d.a.f.m)) {
                this.C = ie1Var.c(this.B, 7);
                int i18 = this.B;
                jx2 jx2Var8 = this.i;
                xx.c(i18, jx2Var8);
                ie1Var.a.b(jx2Var8, 7, 0);
                this.C += 7;
            } else {
                this.C = ie1Var.c(this.B, 0);
            }
            this.B += this.C;
            this.q = 4;
            this.D = 0;
        }
        ej4 ej4Var = ie1Var.d;
        xi4 xi4Var = ej4Var.a;
        dj4 dj4Var3 = ie1Var.a;
        long jA2 = ie1Var.l ? zi4Var5.i[ie1Var.f] : ej4Var.f[ie1Var.f];
        if (xb4Var != null) {
            jA2 = xb4Var.a(jA2);
        }
        int i19 = xi4Var.j;
        mc1 mc1Var = xi4Var.f;
        if (i19 == 0) {
            while (true) {
                int i20 = this.C;
                int i21 = this.B;
                if (i20 >= i21) {
                    break;
                }
                this.C += dj4Var3.c(v71Var, i21 - i20, false);
            }
        } else {
            jx2 jx2Var9 = this.f;
            byte[] bArr2 = jx2Var9.a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[c] = 0;
            int i22 = i19 + 1;
            int i23 = 4 - i19;
            while (this.C < this.B) {
                int i24 = this.D;
                if (i24 == 0) {
                    v71Var.readFully(bArr2, i23, i22);
                    jx2Var9.G(0);
                    int iG2 = jx2Var9.g();
                    i2 = i23;
                    if (iG2 < 1) {
                        throw nx2.a(null, "Invalid NAL length");
                    }
                    this.D = iG2 - 1;
                    jx2 jx2Var10 = this.e;
                    jx2Var10.G(0);
                    dj4Var3.b(jx2Var10, 4, 0);
                    dj4Var3.b(jx2Var9, 1, 0);
                    if (this.H.length > 0) {
                        String str3 = mc1Var.m;
                        byte b = bArr2[4];
                        if ("video/avc".equals(str3)) {
                            jx2Var = jx2Var9;
                            if ((b & 31) != 6) {
                            }
                            z = true;
                            this.E = z;
                            this.C += 5;
                            this.B += i2;
                        } else {
                            jx2Var = jx2Var9;
                        }
                        if ("video/hevc".equals(str3) && ((b & 126) >> 1) == 39) {
                            z = true;
                        }
                        this.E = z;
                        this.C += 5;
                        this.B += i2;
                    } else {
                        jx2Var = jx2Var9;
                    }
                    z = false;
                    this.E = z;
                    this.C += 5;
                    this.B += i2;
                } else {
                    i2 = i23;
                    jx2Var = jx2Var9;
                    if (this.E) {
                        jx2 jx2Var11 = this.g;
                        jx2Var11.D(i24);
                        v71Var.readFully(jx2Var11.a, 0, this.D);
                        dj4Var3.b(jx2Var11, this.D, 0);
                        iC = this.D;
                        int iJ = jj5.j(jx2Var11.c, jx2Var11.a);
                        jx2Var11.G("video/hevc".equals(mc1Var.m) ? 1 : 0);
                        jx2Var11.F(iJ);
                        j66.a(jA2, jx2Var11, this.H);
                    } else {
                        iC = dj4Var3.c(v71Var, i24, false);
                    }
                    this.C += iC;
                    this.D -= iC;
                }
                i23 = i2;
                i22 = i22;
                jx2Var9 = jx2Var;
            }
        }
        int i25 = ie1Var.l ? zi4Var5.j[ie1Var.f] ? 1 : 0 : ie1Var.d.g[ie1Var.f];
        if (ie1Var.a() != null) {
            i25 |= 1073741824;
        }
        int i26 = i25;
        yi4 yi4VarA2 = ie1Var.a();
        long j13 = jA2;
        dj4Var3.a(j13, i26, this.B, 0, yi4VarA2 != null ? yi4VarA2.c : null);
        while (!arrayDeque.isEmpty()) {
            he1 he1Var = (he1) arrayDeque.removeFirst();
            this.w -= he1Var.c;
            long jA3 = he1Var.a;
            if (he1Var.b) {
                jA3 += j13;
            }
            if (xb4Var != null) {
                jA3 = xb4Var.a(jA3);
            }
            long j14 = jA3;
            for (dj4 dj4Var4 : this.G) {
                dj4Var4.a(j14, 1, he1Var.c, this.w, null);
            }
        }
        if (!ie1Var.b()) {
            this.A = null;
        }
        this.q = 3;
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:257:0x05a6  */
    public final void e(long j) throws nx2 {
        xr0 xr0Var;
        xr0 xr0Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        int i2;
        int i3;
        boolean z;
        while (true) {
            ArrayDeque arrayDeque = this.m;
            if (arrayDeque.isEmpty() || ((xh) arrayDeque.peek()).T != j) {
                break;
            }
            xh xhVar = (xh) arrayDeque.pop();
            int i4 = xhVar.S;
            ArrayList arrayList4 = xhVar.V;
            ArrayList arrayList5 = xhVar.U;
            int i5 = this.b;
            int i6 = 12;
            SparseArray sparseArray = this.d;
            if (i4 == 1836019574) {
                ly0 ly0VarA = a(arrayList5);
                xh xhVarX = xhVar.x(1836475768);
                xhVarX.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList6 = xhVarX.U;
                int size = arrayList6.size();
                int i7 = 0;
                long jW = -9223372036854775807L;
                while (i7 < size) {
                    yh yhVar = (yh) arrayList6.get(i7);
                    int i8 = yhVar.S;
                    jx2 jx2Var = yhVar.T;
                    if (i8 == 1953654136) {
                        jx2Var.G(i6);
                        arrayList = arrayList6;
                        Pair pairCreate = Pair.create(Integer.valueOf(jx2Var.g()), new xr0(jx2Var.g() - 1, jx2Var.g(), jx2Var.g(), jx2Var.g()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (xr0) pairCreate.second);
                    } else {
                        arrayList = arrayList6;
                        if (i8 == 1835362404) {
                            jx2Var.G(8);
                            jW = zh.t(jx2Var.g()) == 0 ? jx2Var.w() : jx2Var.z();
                        }
                    }
                    i7++;
                    arrayList6 = arrayList;
                    i6 = 12;
                }
                int i9 = 1;
                ArrayList arrayListF = fi.f(xhVar, new ug1(), jW, ly0VarA, (i5 & 16) != 0, false, new l7(this, 23));
                int size2 = arrayListF.size();
                if (sparseArray.size() == 0) {
                    int i10 = 0;
                    while (i10 < size2) {
                        ej4 ej4Var = (ej4) arrayListF.get(i10);
                        xi4 xi4Var = ej4Var.a;
                        w71 w71Var = this.F;
                        int i11 = xi4Var.b;
                        int i12 = xi4Var.a;
                        dj4 dj4VarZ = w71Var.z(i10, i11);
                        if (sparseArray2.size() == i9) {
                            xr0Var = (xr0) sparseArray2.valueAt(0);
                        } else {
                            xr0Var = (xr0) sparseArray2.get(i12);
                            xr0Var.getClass();
                        }
                        sparseArray.put(i12, new ie1(dj4VarZ, ej4Var, xr0Var));
                        this.y = Math.max(this.y, xi4Var.e);
                        i10++;
                        i9 = 1;
                    }
                    this.F.r();
                } else {
                    r26.g(sparseArray.size() == size2);
                    for (int i13 = 0; i13 < size2; i13++) {
                        ej4 ej4Var2 = (ej4) arrayListF.get(i13);
                        xi4 xi4Var2 = ej4Var2.a;
                        ie1 ie1Var = (ie1) sparseArray.get(xi4Var2.a);
                        int i14 = xi4Var2.a;
                        if (sparseArray2.size() == 1) {
                            xr0Var2 = (xr0) sparseArray2.valueAt(0);
                        } else {
                            xr0Var2 = (xr0) sparseArray2.get(i14);
                            xr0Var2.getClass();
                        }
                        ie1Var.d = ej4Var2;
                        ie1Var.e = xr0Var2;
                        ie1Var.a.d(ej4Var2.a.f);
                        ie1Var.d();
                    }
                }
            } else if (i4 == 1836019558) {
                int size3 = arrayList4.size();
                int i15 = 0;
                while (i15 < size3) {
                    xh xhVar2 = (xh) arrayList4.get(i15);
                    if (xhVar2.S == 1953653094) {
                        yh yhVarY = xhVar2.y(1952868452);
                        ArrayList arrayList7 = xhVar2.U;
                        yhVarY.getClass();
                        jx2 jx2Var2 = yhVarY.T;
                        jx2Var2.G(8);
                        int iG = jx2Var2.g();
                        ie1 ie1Var2 = (ie1) sparseArray.get(jx2Var2.g());
                        if (ie1Var2 == null) {
                            size3 = size3;
                            ie1Var2 = null;
                        } else {
                            zi4 zi4Var = ie1Var2.b;
                            if ((iG & 1) != 0) {
                                long jZ = jx2Var2.z();
                                zi4Var.b = jZ;
                                zi4Var.c = jZ;
                            }
                            xr0 xr0Var3 = ie1Var2.e;
                            zi4Var.a = new xr0((iG & 2) != 0 ? jx2Var2.g() - 1 : xr0Var3.a, (iG & 8) != 0 ? jx2Var2.g() : xr0Var3.b, (iG & 16) != 0 ? jx2Var2.g() : xr0Var3.c, (iG & 32) != 0 ? jx2Var2.g() : xr0Var3.d);
                        }
                        if (ie1Var2 != null) {
                            zi4 zi4Var2 = ie1Var2.b;
                            long j2 = zi4Var2.p;
                            boolean z2 = zi4Var2.q;
                            ie1Var2.d();
                            ie1Var2.l = true;
                            yh yhVarY2 = xhVar2.y(1952867444);
                            if (yhVarY2 == null || (i5 & 2) != 0) {
                                zi4Var2.p = j2;
                                zi4Var2.q = z2;
                            } else {
                                jx2 jx2Var3 = yhVarY2.T;
                                jx2Var3.G(8);
                                zi4Var2.p = zh.t(jx2Var3.g()) == 1 ? jx2Var3.z() : jx2Var3.w();
                                zi4Var2.q = true;
                            }
                            int size4 = arrayList7.size();
                            int i16 = 0;
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                i2 = 1953658222;
                                if (i16 >= size4) {
                                    break;
                                }
                                yh yhVar2 = (yh) arrayList7.get(i16);
                                int i19 = i16;
                                if (yhVar2.S == 1953658222) {
                                    jx2 jx2Var4 = yhVar2.T;
                                    jx2Var4.G(12);
                                    int iY = jx2Var4.y();
                                    if (iY > 0) {
                                        i18 += iY;
                                        i17++;
                                    }
                                }
                                i16 = i19 + 1;
                            }
                            ie1Var2.h = 0;
                            ie1Var2.g = 0;
                            ie1Var2.f = 0;
                            zi4Var2.d = i17;
                            zi4Var2.e = i18;
                            if (zi4Var2.g.length < i17) {
                                zi4Var2.f = new long[i17];
                                zi4Var2.g = new int[i17];
                            }
                            if (zi4Var2.h.length < i18) {
                                int i20 = (i18 * 125) / 100;
                                zi4Var2.h = new int[i20];
                                zi4Var2.i = new long[i20];
                                zi4Var2.j = new boolean[i20];
                                zi4Var2.l = new boolean[i20];
                            }
                            int i21 = 0;
                            int i22 = 0;
                            int i23 = 0;
                            while (true) {
                                long j3 = 0;
                                if (i21 >= size4) {
                                    arrayList2 = arrayList4;
                                    arrayList3 = arrayList5;
                                    i = i15;
                                    xi4 xi4Var3 = ie1Var2.d.a;
                                    xr0 xr0Var4 = zi4Var2.a;
                                    xr0Var4.getClass();
                                    yi4 yi4Var = xi4Var3.k[xr0Var4.a];
                                    yh yhVarY3 = xhVar2.y(1935763834);
                                    if (yhVarY3 != null) {
                                        yi4Var.getClass();
                                        jx2 jx2Var5 = yhVarY3.T;
                                        int i24 = yi4Var.d;
                                        jx2Var5.G(8);
                                        if ((jx2Var5.g() & 1) == 1) {
                                            jx2Var5.H(8);
                                        }
                                        int iU = jx2Var5.u();
                                        int iY2 = jx2Var5.y();
                                        if (iY2 > zi4Var2.e) {
                                            StringBuilder sbL = sc0.l(iY2, "Saiz sample count ", " is greater than fragment sample count");
                                            sbL.append(zi4Var2.e);
                                            throw nx2.a(null, sbL.toString());
                                        }
                                        if (iU == 0) {
                                            boolean[] zArr = zi4Var2.l;
                                            i3 = 0;
                                            for (int i25 = 0; i25 < iY2; i25++) {
                                                int iU2 = jx2Var5.u();
                                                i3 += iU2;
                                                zArr[i25] = iU2 > i24;
                                            }
                                            z = false;
                                        } else {
                                            boolean z3 = iU > i24;
                                            i3 = iU * iY2;
                                            z = false;
                                            Arrays.fill(zi4Var2.l, 0, iY2, z3);
                                        }
                                        Arrays.fill(zi4Var2.l, iY2, zi4Var2.e, z);
                                        if (i3 > 0) {
                                            zi4Var2.n.D(i3);
                                            zi4Var2.k = true;
                                            zi4Var2.o = true;
                                        }
                                    }
                                    yh yhVarY4 = xhVar2.y(1935763823);
                                    if (yhVarY4 != null) {
                                        jx2 jx2Var6 = yhVarY4.T;
                                        jx2Var6.G(8);
                                        int iG2 = jx2Var6.g();
                                        if ((iG2 & 1) == 1) {
                                            jx2Var6.H(8);
                                        }
                                        int iY3 = jx2Var6.y();
                                        if (iY3 != 1) {
                                            throw nx2.a(null, "Unexpected saio entry count: " + iY3);
                                        }
                                        zi4Var2.c += zh.t(iG2) == 0 ? jx2Var6.w() : jx2Var6.z();
                                    }
                                    byte[] bArr = null;
                                    yh yhVarY5 = xhVar2.y(1936027235);
                                    if (yhVarY5 != null) {
                                        c(yhVarY5.T, 0, zi4Var2);
                                    }
                                    String str = yi4Var != null ? yi4Var.b : null;
                                    jx2 jx2Var7 = null;
                                    jx2 jx2Var8 = null;
                                    for (int i26 = 0; i26 < arrayList7.size(); i26++) {
                                        yh yhVar3 = (yh) arrayList7.get(i26);
                                        jx2 jx2Var9 = yhVar3.T;
                                        int i27 = yhVar3.S;
                                        if (i27 == 1935828848) {
                                            jx2Var9.G(12);
                                            if (jx2Var9.g() == 1936025959) {
                                                jx2Var8 = jx2Var9;
                                            }
                                        } else if (i27 == 1936158820) {
                                            jx2Var9.G(12);
                                            if (jx2Var9.g() == 1936025959) {
                                                jx2Var7 = jx2Var9;
                                            }
                                        }
                                    }
                                    if (jx2Var8 != null && jx2Var7 != null) {
                                        jx2Var8.G(8);
                                        int iT = zh.t(jx2Var8.g());
                                        jx2Var8.H(4);
                                        if (iT == 1) {
                                            jx2Var8.H(4);
                                        }
                                        if (jx2Var8.g() != 1) {
                                            throw nx2.c("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        jx2Var7.G(8);
                                        int iT2 = zh.t(jx2Var7.g());
                                        jx2Var7.H(4);
                                        if (iT2 == 1) {
                                            if (jx2Var7.w() == 0) {
                                                throw nx2.c("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (iT2 >= 2) {
                                            jx2Var7.H(4);
                                        }
                                        if (jx2Var7.w() != 1) {
                                            throw nx2.c("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        jx2Var7.H(1);
                                        int iU3 = jx2Var7.u();
                                        int i28 = (iU3 & 240) >> 4;
                                        int i29 = iU3 & 15;
                                        boolean z4 = jx2Var7.u() == 1;
                                        if (z4) {
                                            int iU4 = jx2Var7.u();
                                            byte[] bArr2 = new byte[16];
                                            jx2Var7.e(0, bArr2, 16);
                                            if (iU4 == 0) {
                                                int iU5 = jx2Var7.u();
                                                bArr = new byte[iU5];
                                                jx2Var7.e(0, bArr, iU5);
                                            }
                                            zi4Var2.k = true;
                                            zi4Var2.m = new yi4(z4, str, iU4, bArr2, i28, i29, bArr);
                                        }
                                    }
                                    int size5 = arrayList7.size();
                                    for (int i30 = 0; i30 < size5; i30++) {
                                        yh yhVar4 = (yh) arrayList7.get(i30);
                                        if (yhVar4.S == 1970628964) {
                                            jx2 jx2Var10 = yhVar4.T;
                                            jx2Var10.G(8);
                                            byte[] bArr3 = this.h;
                                            jx2Var10.e(0, bArr3, 16);
                                            if (Arrays.equals(bArr3, J)) {
                                                c(jx2Var10, 16, zi4Var2);
                                            }
                                        }
                                    }
                                    break;
                                }
                                yh yhVar5 = (yh) arrayList7.get(i21);
                                int i31 = size4;
                                if (yhVar5.S == i2) {
                                    int i32 = i22 + 1;
                                    jx2 jx2Var11 = yhVar5.T;
                                    jx2Var11.G(8);
                                    int iG3 = jx2Var11.g();
                                    xi4 xi4Var4 = ie1Var2.d.a;
                                    xr0 xr0Var5 = zi4Var2.a;
                                    int i33 = lw4.a;
                                    zi4Var2.g[i22] = jx2Var11.y();
                                    long[] jArr = zi4Var2.f;
                                    long j4 = zi4Var2.b;
                                    jArr[i22] = j4;
                                    if ((iG3 & 1) != 0) {
                                        jArr[i22] = j4 + ((long) jx2Var11.g());
                                    }
                                    boolean z5 = (iG3 & 4) != 0;
                                    int iG4 = xr0Var5.d;
                                    if (z5) {
                                        iG4 = jx2Var11.g();
                                    }
                                    boolean z6 = z5;
                                    boolean z7 = (iG3 & 256) != 0;
                                    boolean z8 = (iG3 & 512) != 0;
                                    boolean z9 = (iG3 & 1024) != 0;
                                    boolean z10 = (iG3 & 2048) != 0;
                                    boolean z11 = z9;
                                    long[] jArr2 = xi4Var4.h;
                                    int i34 = iG4;
                                    long[] jArr3 = xi4Var4.i;
                                    if (jArr2 != null && jArr2.length == 1 && jArr3 != null) {
                                        long j5 = jArr2[0];
                                        if (j5 == 0 || lw4.Y(j5 + jArr3[0], 1000000L, xi4Var4.d, RoundingMode.FLOOR) >= xi4Var4.e) {
                                            j3 = jArr3[0];
                                        }
                                    }
                                    int[] iArr = zi4Var2.h;
                                    long[] jArr4 = zi4Var2.i;
                                    boolean[] zArr2 = zi4Var2.j;
                                    boolean z12 = xi4Var4.b == 2 && (i5 & 1) != 0;
                                    int i35 = zi4Var2.g[i22] + i23;
                                    long j6 = xi4Var4.c;
                                    long j7 = zi4Var2.p;
                                    while (i23 < i35) {
                                        int iG5 = z7 ? jx2Var11.g() : xr0Var5.b;
                                        boolean z13 = z12;
                                        if (iG5 < 0) {
                                            throw nx2.a(null, "Unexpected negative value: " + iG5);
                                        }
                                        int iG6 = z8 ? jx2Var11.g() : xr0Var5.c;
                                        if (iG6 < 0) {
                                            throw nx2.a(null, "Unexpected negative value: " + iG6);
                                        }
                                        int iG7 = z11 ? jx2Var11.g() : (i23 == 0 && z6) ? i34 : xr0Var5.d;
                                        long jY = lw4.Y((((long) (z10 ? jx2Var11.g() : 0)) + j7) - j3, 1000000L, j6, RoundingMode.FLOOR);
                                        jArr4[i23] = jY;
                                        if (!zi4Var2.q) {
                                            jArr4[i23] = jY + ie1Var2.d.h;
                                        }
                                        iArr[i23] = iG6;
                                        zArr2[i23] = ((iG7 >> 16) & 1) == 0 && (!z13 || i23 == 0);
                                        j7 += (long) iG5;
                                        i23++;
                                        z12 = z13;
                                        i35 = i35;
                                        xr0Var5 = xr0Var5;
                                    }
                                    zi4Var2.p = j7;
                                    i22 = i32;
                                    i23 = i35;
                                }
                                i21++;
                                size4 = i31;
                                arrayList4 = arrayList4;
                                arrayList5 = arrayList5;
                                i15 = i15;
                                i2 = 1953658222;
                            }
                        } else {
                            arrayList2 = arrayList4;
                            arrayList3 = arrayList5;
                            i = i15;
                        }
                    } else {
                        size3 = size3;
                        arrayList2 = arrayList4;
                        arrayList3 = arrayList5;
                        i = i15;
                    }
                    i15 = i + 1;
                    size3 = size3;
                    arrayList4 = arrayList2;
                    arrayList5 = arrayList3;
                }
                ly0 ly0VarA2 = a(arrayList5);
                if (ly0VarA2 != null) {
                    int size6 = sparseArray.size();
                    for (int i36 = 0; i36 < size6; i36++) {
                        ie1 ie1Var3 = (ie1) sparseArray.valueAt(i36);
                        xi4 xi4Var5 = ie1Var3.d.a;
                        xr0 xr0Var6 = ie1Var3.b.a;
                        int i37 = lw4.a;
                        yi4 yi4Var2 = xi4Var5.k[xr0Var6.a];
                        ly0 ly0VarD = ly0VarA2.d(yi4Var2 != null ? yi4Var2.b : null);
                        lc1 lc1VarA = ie1Var3.d.a.f.a();
                        lc1VarA.p = ly0VarD;
                        ie1Var3.a.d(new mc1(lc1VarA));
                    }
                }
                if (this.x != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i38 = 0; i38 < size7; i38++) {
                        ie1 ie1Var4 = (ie1) sparseArray.valueAt(i38);
                        long j8 = this.x;
                        int i39 = ie1Var4.f;
                        while (true) {
                            zi4 zi4Var3 = ie1Var4.b;
                            if (i39 >= zi4Var3.e || zi4Var3.i[i39] > j8) {
                                break;
                            }
                            if (zi4Var3.j[i39]) {
                                ie1Var4.i = i39;
                            }
                            i39++;
                        }
                    }
                    this.x = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((xh) arrayDeque.peek()).V.add(xhVar);
            }
        }
        this.q = 0;
        this.t = 0;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        dj3 dj3VarQ;
        fx3 fx3VarB = bk5.b(v71Var, true, false);
        if (fx3VarB != null) {
            dj3VarQ = st1.q(fx3VarB);
        } else {
            qt1 qt1Var = st1.S;
            dj3VarQ = dj3.V;
        }
        this.p = dj3VarQ;
        return fx3VarB == null;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((ie1) sparseArray.valueAt(i)).d();
        }
        this.n.clear();
        this.w = 0;
        this.x = j2;
        this.m.clear();
        this.q = 0;
        this.t = 0;
    }

    @Override // defpackage.u71
    public final List h() {
        return this.p;
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            w71Var = new ah2(w71Var, this.a);
        }
        this.F = w71Var;
        int i3 = 0;
        this.q = 0;
        this.t = 0;
        dj4[] dj4VarArr = new dj4[2];
        this.G = dj4VarArr;
        dj4 dj4Var = this.o;
        if (dj4Var != null) {
            dj4VarArr[0] = dj4Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            dj4VarArr[i] = w71Var.z(100, 5);
            i4 = MlKitException.NOT_ENOUGH_SPACE;
            i++;
        }
        dj4[] dj4VarArr2 = (dj4[]) lw4.S(i, this.G);
        this.G = dj4VarArr2;
        for (dj4 dj4Var2 : dj4VarArr2) {
            dj4Var2.d(K);
        }
        List list = this.c;
        this.H = new dj4[list.size()];
        while (i3 < this.H.length) {
            dj4 dj4VarZ = this.F.z(i4, 3);
            dj4VarZ.d((mc1) list.get(i3));
            this.H[i3] = dj4VarZ;
            i3++;
            i4++;
        }
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
