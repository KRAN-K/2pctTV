package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k25 extends h14 {
    public kj4 n;
    public int o;
    public boolean p;
    public kn2 q;
    public l25 r;

    @Override // defpackage.h14
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        kn2 kn2Var = this.q;
        this.o = kn2Var != null ? kn2Var.e : 0;
    }

    @Override // defpackage.h14
    public final long b(jx2 jx2Var) {
        byte b = jx2Var.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        kj4 kj4Var = this.n;
        r26.h(kj4Var);
        int i = kj4Var.S;
        kn2 kn2Var = (kn2) kj4Var.T;
        int i2 = !((st3[]) kj4Var.W)[(b >> 1) & (255 >>> (8 - i))].a ? kn2Var.e : kn2Var.f;
        long j = this.p ? (this.o + i2) / 4 : 0;
        byte[] bArr = jx2Var.a;
        int length = bArr.length;
        int i3 = jx2Var.c + 4;
        if (length < i3) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i3);
            jx2Var.E(bArrCopyOf.length, bArrCopyOf);
        } else {
            jx2Var.F(i3);
        }
        byte[] bArr2 = jx2Var.a;
        int i4 = jx2Var.c;
        bArr2[i4 - 4] = (byte) (j & 255);
        bArr2[i4 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i4 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i4 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i2;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x03ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:168:0x03b0  */
    /* JADX WARN: Type inference failed for: r1v59, types: [byte[], java.io.Serializable] */
    @Override // defpackage.h14
    public final boolean c(jx2 jx2Var, long j, v06 v06Var) throws nx2 {
        kj4 kj4Var;
        if (this.n != null) {
            ((mc1) v06Var.S).getClass();
            return false;
        }
        kn2 kn2Var = this.q;
        int i = 4;
        if (kn2Var != null) {
            l25 l25Var = this.r;
            if (l25Var == null) {
                this.r = xc6.c(jx2Var, true, true);
            } else {
                int i2 = jx2Var.c;
                byte[] bArr = new byte[i2];
                System.arraycopy(jx2Var.a, 0, bArr, 0, i2);
                int i3 = kn2Var.a;
                int i4 = 5;
                xc6.f(5, jx2Var, false);
                int iU = jx2Var.u() + 1;
                j70 j70Var = new j70(jx2Var.a);
                int i5 = 8;
                j70Var.t(jx2Var.b * 8);
                int i6 = 0;
                while (true) {
                    int i7 = 16;
                    if (i6 < iU) {
                        int i8 = i5;
                        if (j70Var.i(24) != 5653314) {
                            throw nx2.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((j70Var.d * 8) + j70Var.e));
                        }
                        int i9 = j70Var.i(16);
                        int i10 = j70Var.i(24);
                        if (j70Var.h()) {
                            j70Var.t(i4);
                            int i11 = 0;
                            while (i11 < i10) {
                                int i12 = 0;
                                for (int i13 = i10 - i11; i13 > 0; i13 >>>= 1) {
                                    i12++;
                                }
                                i11 += j70Var.i(i12);
                            }
                        } else {
                            boolean zH = j70Var.h();
                            for (int i14 = 0; i14 < i10; i14++) {
                                if (!zH) {
                                    j70Var.t(i4);
                                } else if (j70Var.h()) {
                                    j70Var.t(i4);
                                }
                            }
                        }
                        int i15 = j70Var.i(4);
                        if (i15 > 2) {
                            throw nx2.a(null, "lookup type greater than 2 not decodable: " + i15);
                        }
                        if (i15 == 1 || i15 == 2) {
                            j70Var.t(32);
                            j70Var.t(32);
                            int i16 = j70Var.i(4) + 1;
                            j70Var.t(1);
                            j70Var.t((int) ((i15 == 1 ? i9 != 0 ? (long) Math.floor(Math.pow(i10, 1.0d / ((double) i9))) : 0L : ((long) i10) * ((long) i9)) * ((long) i16)));
                        }
                        i6++;
                        i5 = i8;
                        i4 = 5;
                    } else {
                        int i17 = i5;
                        int i18 = 6;
                        int i19 = j70Var.i(6) + 1;
                        for (int i20 = 0; i20 < i19; i20++) {
                            if (j70Var.i(16) != 0) {
                                throw nx2.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i21 = 1;
                        int i22 = j70Var.i(6) + 1;
                        int i23 = 0;
                        while (true) {
                            int i24 = 3;
                            if (i23 >= i22) {
                                int i25 = j70Var.i(i18) + 1;
                                int i26 = 0;
                                while (i26 < i25) {
                                    if (j70Var.i(16) > 2) {
                                        throw nx2.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    j70Var.t(24);
                                    j70Var.t(24);
                                    j70Var.t(24);
                                    int i27 = j70Var.i(i18) + 1;
                                    int i28 = 8;
                                    j70Var.t(8);
                                    int[] iArr = new int[i27];
                                    for (int i29 = 0; i29 < i27; i29++) {
                                        iArr[i29] = ((j70Var.h() ? j70Var.i(5) : 0) * 8) + j70Var.i(3);
                                    }
                                    int i30 = 0;
                                    while (i30 < i27) {
                                        int i31 = 0;
                                        while (i31 < i28) {
                                            if ((iArr[i30] & (1 << i31)) != 0) {
                                                j70Var.t(i28);
                                            }
                                            i31++;
                                            i28 = 8;
                                        }
                                        i30++;
                                        i28 = 8;
                                    }
                                    i26++;
                                    i18 = 6;
                                }
                                int i32 = j70Var.i(i18) + 1;
                                for (int i33 = 0; i33 < i32; i33++) {
                                    int i34 = j70Var.i(16);
                                    if (i34 != 0) {
                                        qi5.d("VorbisUtil", "mapping type other than 0 not supported: " + i34);
                                    } else {
                                        int i35 = j70Var.h() ? j70Var.i(4) + 1 : 1;
                                        if (j70Var.h()) {
                                            int i36 = j70Var.i(8) + 1;
                                            for (int i37 = 0; i37 < i36; i37++) {
                                                int i38 = i3 - 1;
                                                int i39 = 0;
                                                for (int i40 = i38; i40 > 0; i40 >>>= 1) {
                                                    i39++;
                                                }
                                                j70Var.t(i39);
                                                int i41 = 0;
                                                while (i38 > 0) {
                                                    i41++;
                                                    i38 >>>= 1;
                                                }
                                                j70Var.t(i41);
                                            }
                                        }
                                        if (j70Var.i(2) != 0) {
                                            throw nx2.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (i35 > 1) {
                                            for (int i42 = 0; i42 < i3; i42++) {
                                                j70Var.t(4);
                                            }
                                        }
                                        for (int i43 = 0; i43 < i35; i43++) {
                                            j70Var.t(8);
                                            j70Var.t(8);
                                            j70Var.t(8);
                                        }
                                    }
                                }
                                int i44 = j70Var.i(6);
                                int i45 = i44 + 1;
                                st3[] st3VarArr = new st3[i45];
                                for (int i46 = 0; i46 < i45; i46++) {
                                    boolean zH2 = j70Var.h();
                                    j70Var.i(16);
                                    j70Var.i(16);
                                    j70Var.i(8);
                                    st3VarArr[i46] = new st3(zH2);
                                }
                                if (!j70Var.h()) {
                                    throw nx2.a(null, "framing bit after modes not set as expected");
                                }
                                int i47 = 0;
                                while (i44 > 0) {
                                    i47++;
                                    i44 >>>= 1;
                                }
                                kj4Var = new kj4(kn2Var, l25Var, bArr, st3VarArr, i47);
                                break;
                            }
                            int i48 = j70Var.i(i7);
                            if (i48 == 0) {
                                int i49 = i17;
                                j70Var.t(i49);
                                j70Var.t(16);
                                j70Var.t(16);
                                j70Var.t(6);
                                j70Var.t(i49);
                                int i50 = j70Var.i(4) + 1;
                                int i51 = 0;
                                while (i51 < i50) {
                                    j70Var.t(i49);
                                    i51++;
                                    i49 = 8;
                                }
                            } else {
                                if (i48 != i21) {
                                    throw nx2.a(null, "floor type greater than 1 not decodable: " + i48);
                                }
                                int i52 = j70Var.i(5);
                                int[] iArr2 = new int[i52];
                                int i53 = -1;
                                for (int i54 = 0; i54 < i52; i54++) {
                                    int i55 = j70Var.i(i);
                                    iArr2[i54] = i55;
                                    if (i55 > i53) {
                                        i53 = i55;
                                    }
                                }
                                int i56 = i53 + 1;
                                int[] iArr3 = new int[i56];
                                int i57 = 0;
                                while (i57 < i56) {
                                    iArr3[i57] = j70Var.i(i24) + 1;
                                    int i58 = j70Var.i(2);
                                    int i59 = i17;
                                    if (i58 > 0) {
                                        j70Var.t(i59);
                                    }
                                    int[] iArr4 = iArr3;
                                    int i60 = 0;
                                    for (int i61 = 1; i60 < (i61 << i58); i61 = 1) {
                                        j70Var.t(i59);
                                        i60++;
                                        i59 = 8;
                                    }
                                    i57++;
                                    iArr3 = iArr4;
                                    i17 = 8;
                                    i24 = 3;
                                }
                                int[] iArr5 = iArr3;
                                j70Var.t(2);
                                int i62 = j70Var.i(4);
                                int i63 = 0;
                                int i64 = 0;
                                for (int i65 = 0; i65 < i52; i65++) {
                                    i63 += iArr5[iArr2[i65]];
                                    while (i64 < i63) {
                                        j70Var.t(i62);
                                        i64++;
                                    }
                                }
                            }
                            i23++;
                            i17 = 8;
                            i18 = 6;
                            i = 4;
                            i7 = 16;
                            i21 = 1;
                        }
                    }
                }
            }
            this.n = kj4Var;
            if (kj4Var == null) {
                return true;
            }
            kn2 kn2Var2 = (kn2) kj4Var.T;
            ArrayList arrayList = new ArrayList();
            arrayList.add((byte[]) kn2Var2.g);
            arrayList.add((byte[]) kj4Var.V);
            zk2 zk2VarB = xc6.b(st1.n(((l25) kj4Var.U).R));
            lc1 lc1Var = new lc1();
            lc1Var.l = nl2.n("audio/vorbis");
            lc1Var.g = kn2Var2.d;
            lc1Var.h = kn2Var2.c;
            lc1Var.z = kn2Var2.a;
            lc1Var.A = kn2Var2.b;
            lc1Var.o = arrayList;
            lc1Var.j = zk2VarB;
            v06Var.S = new mc1(lc1Var);
            return true;
        }
        xc6.f(1, jx2Var, false);
        jx2Var.m();
        int iU2 = jx2Var.u();
        int iM = jx2Var.m();
        int i66 = jx2Var.i();
        if (i66 <= 0) {
            i66 = -1;
        }
        int i67 = jx2Var.i();
        int i68 = i67 > 0 ? i67 : -1;
        jx2Var.i();
        int iU3 = jx2Var.u();
        int iPow = (int) Math.pow(2.0d, iU3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iU3 & 240) >> 4);
        jx2Var.u();
        ?? CopyOf = Arrays.copyOf(jx2Var.a, jx2Var.c);
        kn2 kn2Var3 = new kn2();
        kn2Var3.a = iU2;
        kn2Var3.b = iM;
        kn2Var3.c = i66;
        kn2Var3.d = i68;
        kn2Var3.e = iPow;
        kn2Var3.f = iPow2;
        kn2Var3.g = CopyOf;
        this.q = kn2Var3;
        kj4Var = null;
        this.n = kj4Var;
        if (kj4Var == null) {
            return true;
        }
        kn2 kn2Var4 = (kn2) kj4Var.T;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((byte[]) kn2Var4.g);
        arrayList2.add((byte[]) kj4Var.V);
        zk2 zk2VarB2 = xc6.b(st1.n(((l25) kj4Var.U).R));
        lc1 lc1Var2 = new lc1();
        lc1Var2.l = nl2.n("audio/vorbis");
        lc1Var2.g = kn2Var4.d;
        lc1Var2.h = kn2Var4.c;
        lc1Var2.z = kn2Var4.a;
        lc1Var2.A = kn2Var4.b;
        lc1Var2.o = arrayList2;
        lc1Var2.j = zk2VarB2;
        v06Var.S = new mc1(lc1Var2);
        return true;
    }

    @Override // defpackage.h14
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }
}
