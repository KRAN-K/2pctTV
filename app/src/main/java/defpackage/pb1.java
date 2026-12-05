package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pb1 implements u71 {
    public final jx2 a = new jx2(4);
    public final jx2 b = new jx2(9);
    public final jx2 c = new jx2(11);
    public final jx2 d = new jx2();
    public final zp3 e;
    public w71 f;
    public int g;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public jk o;
    public cz4 p;

    public pb1() {
        zp3 zp3Var = new zp3(new sv0(), 4);
        zp3Var.T = -9223372036854775807L;
        zp3Var.U = new long[0];
        zp3Var.V = new long[0];
        this.e = zp3Var;
        this.g = 1;
    }

    public final jx2 a(v71 v71Var) {
        int i = this.l;
        jx2 jx2Var = this.d;
        byte[] bArr = jx2Var.a;
        if (i > bArr.length) {
            jx2Var.E(0, new byte[Math.max(bArr.length * 2, i)]);
        } else {
            jx2Var.G(0);
        }
        jx2Var.F(this.l);
        v71Var.readFully(jx2Var.a, 0, this.l);
        return jx2Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0288  */
    /* JADX WARN: Code duplicated, block: B:104:0x028e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0382  */
    /* JADX WARN: Code duplicated, block: B:148:0x0386  */
    /* JADX WARN: Code duplicated, block: B:186:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x015f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0163  */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        long j;
        long j2;
        int i;
        int i2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        long j4;
        r26.h(this.f);
        while (true) {
            int i3 = this.g;
            if (i3 == 1) {
                jx2 jx2Var = this.b;
                if (!v71Var.b(jx2Var.a, 0, 9, true)) {
                    return -1;
                }
                jx2Var.G(0);
                jx2Var.H(4);
                int iU = jx2Var.u();
                boolean z4 = (iU & 4) != 0;
                boolean z5 = (iU & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new jk(this.f.z(8, 1), 4);
                }
                if (z5 && this.p == null) {
                    this.p = new cz4(this.f.z(9, 2));
                }
                this.f.r();
                this.j = jx2Var.g() - 5;
                this.g = 2;
            } else if (i3 == 2) {
                v71Var.s(this.j);
                this.j = 0;
                this.g = 3;
            } else if (i3 == 3) {
                jx2 jx2Var2 = this.c;
                if (!v71Var.b(jx2Var2.a, 0, 11, true)) {
                    return -1;
                }
                jx2Var2.G(0);
                this.k = jx2Var2.u();
                this.l = jx2Var2.x();
                this.m = jx2Var2.x();
                this.m = (((long) (jx2Var2.u() << 24)) | this.m) * 1000;
                jx2Var2.H(3);
                this.g = 4;
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException();
                }
                boolean z6 = this.h;
                zp3 zp3Var = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else {
                    if (zp3Var.T == -9223372036854775807L) {
                        j2 = 0;
                    } else {
                        j = this.m;
                    }
                    i = this.k;
                    if (i == 8 || this.o == null) {
                        i2 = 0;
                        if (i == 9 || this.p == null) {
                            j3 = -9223372036854775807L;
                            if (i == 18 || this.n) {
                                v71Var.s(this.l);
                                z = false;
                                z2 = false;
                            } else {
                                jx2 jx2VarA = a(v71Var);
                                zp3Var.getClass();
                                zp3Var.getClass();
                                if (jx2VarA.u() == 2 && "onMetaData".equals(zp3.g1(jx2VarA)) && jx2VarA.a() != 0 && jx2VarA.u() == 8) {
                                    HashMap mapF1 = zp3.f1(jx2VarA);
                                    Object obj = mapF1.get("duration");
                                    double d = 1000000.0d;
                                    if (obj instanceof Double) {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > 0.0d) {
                                            zp3Var.T = (long) (dDoubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = mapF1.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            zp3Var.U = new long[size];
                                            zp3Var.V = new long[size];
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj5 = list.get(i4);
                                                Object obj6 = list2.get(i4);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    zp3Var.U = new long[0];
                                                    zp3Var.V = new long[0];
                                                    break;
                                                }
                                                double d2 = d;
                                                zp3Var.U[i4] = (long) (((Double) obj6).doubleValue() * d2);
                                                zp3Var.V[i4] = ((Double) obj5).longValue();
                                                i4++;
                                                d = d2;
                                            }
                                        }
                                    }
                                }
                                long j5 = zp3Var.T;
                                if (j5 != -9223372036854775807L) {
                                    this.f.A(new bu1(zp3Var.V, zp3Var.U, j5));
                                    this.n = true;
                                }
                                z2 = false;
                            }
                        } else {
                            if (!this.n) {
                                this.f.A(new cn(-9223372036854775807L));
                                this.n = true;
                            }
                            cz4 cz4Var = this.p;
                            jx2 jx2VarA2 = a(v71Var);
                            cz4Var.getClass();
                            int iU2 = jx2VarA2.u();
                            int i5 = (iU2 >> 4) & 15;
                            int i6 = iU2 & 15;
                            if (i6 != 7) {
                                throw new y84(cd2.l(i6, "Video format not supported: "));
                            }
                            cz4Var.Y = i5;
                            if (i5 != 5) {
                                jx2 jx2Var3 = cz4Var.T;
                                dj4 dj4Var = (dj4) cz4Var.S;
                                jx2 jx2Var4 = cz4Var.U;
                                int iU3 = jx2VarA2.u();
                                byte[] bArr = jx2VarA2.a;
                                int i7 = jx2VarA2.b;
                                j3 = -9223372036854775807L;
                                int i8 = i7 + 1;
                                jx2VarA2.b = i8;
                                int i9 = ((bArr[i7] & 255) << 24) >> 8;
                                int i10 = i7 + 2;
                                jx2VarA2.b = i10;
                                int i11 = ((bArr[i8] & 255) << 8) | i9;
                                jx2VarA2.b = i7 + 3;
                                long j6 = (((long) ((bArr[i10] & 255) | i11)) * 1000) + j2;
                                boolean z7 = false;
                                if (iU3 == 0 && !cz4Var.W) {
                                    byte[] bArr2 = new byte[jx2VarA2.a()];
                                    jx2 jx2Var5 = new jx2(bArr2);
                                    jx2VarA2.e(0, bArr2, jx2VarA2.a());
                                    an anVarA = an.a(jx2Var5);
                                    cz4Var.V = anVarA.b;
                                    lc1 lc1Var = new lc1();
                                    lc1Var.l = nl2.n("video/avc");
                                    lc1Var.i = anVarA.l;
                                    lc1Var.r = anVarA.c;
                                    lc1Var.s = anVarA.d;
                                    lc1Var.v = anVarA.k;
                                    lc1Var.o = anVarA.a;
                                    cd2.x(lc1Var, dj4Var);
                                    cz4Var.W = true;
                                } else if (iU3 == 1 && cz4Var.W) {
                                    int i12 = cz4Var.Y == 1 ? 1 : 0;
                                    if (cz4Var.X || i12 != 0) {
                                        byte[] bArr3 = jx2Var4.a;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i13 = 4 - cz4Var.V;
                                        int i14 = 0;
                                        while (jx2VarA2.a() > 0) {
                                            jx2VarA2.e(i13, jx2Var4.a, cz4Var.V);
                                            jx2Var4.G(0);
                                            int iY = jx2Var4.y();
                                            jx2Var3.G(0);
                                            dj4Var.b(jx2Var3, 4, 0);
                                            dj4Var.b(jx2VarA2, iY, 0);
                                            i14 = i14 + 4 + iY;
                                        }
                                        ((dj4) cz4Var.S).a(j6, i12, i14, 0, null);
                                        cz4Var.X = true;
                                        z7 = true;
                                    }
                                }
                                if (z7) {
                                    z3 = true;
                                }
                                z2 = z3;
                            } else {
                                j3 = -9223372036854775807L;
                            }
                            z3 = false;
                            z2 = z3;
                        }
                        z = true;
                    } else {
                        if (!this.n) {
                            this.f.A(new cn(-9223372036854775807L));
                            this.n = true;
                        }
                        jk jkVar = this.o;
                        jx2 jx2VarA3 = a(v71Var);
                        dj4 dj4Var2 = (dj4) jkVar.S;
                        if (jkVar.T) {
                            jx2VarA3.H(1);
                        } else {
                            int iU4 = jx2VarA3.u();
                            int i15 = (iU4 >> 4) & 15;
                            jkVar.V = i15;
                            if (i15 == 2) {
                                int i16 = jk.W[(iU4 >> 2) & 3];
                                lc1 lc1Var2 = new lc1();
                                lc1Var2.l = nl2.n("audio/mpeg");
                                lc1Var2.z = 1;
                                lc1Var2.A = i16;
                                cd2.x(lc1Var2, dj4Var2);
                                jkVar.U = true;
                            } else if (i15 == 7 || i15 == 8) {
                                String str = i15 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                lc1 lc1Var3 = new lc1();
                                lc1Var3.l = nl2.n(str);
                                lc1Var3.z = 1;
                                lc1Var3.A = 8000;
                                cd2.x(lc1Var3, dj4Var2);
                                jkVar.U = true;
                            } else if (i15 != 10) {
                                throw new y84("Audio format not supported: " + jkVar.V);
                            }
                            jkVar.T = true;
                        }
                        dj4 dj4Var3 = (dj4) jkVar.S;
                        z2 = true;
                        if (jkVar.V == 2) {
                            int iA = jx2VarA3.a();
                            dj4Var3.b(jx2VarA3, iA, 0);
                            ((dj4) jkVar.S).a(j2, 1, iA, 0, null);
                            i2 = 0;
                        } else {
                            int iU5 = jx2VarA3.u();
                            if (iU5 != 0 || jkVar.U) {
                                i2 = 0;
                                if (jkVar.V != 10 || iU5 == 1) {
                                    int iA2 = jx2VarA3.a();
                                    dj4Var3.b(jx2VarA3, iA2, 0);
                                    ((dj4) jkVar.S).a(j2, 1, iA2, 0, null);
                                }
                            } else {
                                int iA3 = jx2VarA3.a();
                                byte[] bArr4 = new byte[iA3];
                                jx2VarA3.e(0, bArr4, iA3);
                                f fVarE = s55.e(bArr4);
                                lc1 lc1Var4 = new lc1();
                                i2 = 0;
                                lc1Var4.l = nl2.n("audio/mp4a-latm");
                                lc1Var4.i = fVarE.a;
                                lc1Var4.z = fVarE.c;
                                lc1Var4.A = fVarE.b;
                                lc1Var4.o = Collections.singletonList(bArr4);
                                cd2.x(lc1Var4, dj4Var3);
                                jkVar.U = true;
                            }
                            z2 = false;
                        }
                        z = true;
                        j3 = -9223372036854775807L;
                    }
                    if (!this.h && z2) {
                        this.h = true;
                        if (zp3Var.T == j3) {
                            j4 = -this.m;
                        } else {
                            j4 = 0;
                        }
                        this.i = j4;
                    }
                    this.j = 4;
                    this.g = 2;
                    if (z) {
                        return i2;
                    }
                }
                j2 = j;
                i = this.k;
                if (i == 8) {
                    i2 = 0;
                    if (i == 9) {
                        j3 = -9223372036854775807L;
                        if (i == 18) {
                        }
                        v71Var.s(this.l);
                        z = false;
                        z2 = false;
                    } else {
                        j3 = -9223372036854775807L;
                        if (i == 18) {
                        }
                        v71Var.s(this.l);
                        z = false;
                        z2 = false;
                    }
                } else {
                    i2 = 0;
                    if (i == 9) {
                        j3 = -9223372036854775807L;
                        if (i == 18) {
                        }
                        v71Var.s(this.l);
                        z = false;
                        z2 = false;
                    } else {
                        j3 = -9223372036854775807L;
                        if (i == 18) {
                        }
                        v71Var.s(this.l);
                        z = false;
                        z2 = false;
                    }
                }
                if (!this.h) {
                    this.h = true;
                    if (zp3Var.T == j3) {
                        j4 = -this.m;
                    } else {
                        j4 = 0;
                    }
                    this.i = j4;
                }
                this.j = 4;
                this.g = 2;
                if (z) {
                    return i2;
                }
            }
        }
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        jx2 jx2Var = this.a;
        mq0 mq0Var = (mq0) v71Var;
        mq0Var.j(jx2Var.a, 0, 3, false);
        jx2Var.G(0);
        if (jx2Var.x() == 4607062) {
            mq0Var.j(jx2Var.a, 0, 2, false);
            jx2Var.G(0);
            if ((jx2Var.A() & 250) == 0) {
                mq0Var.j(jx2Var.a, 0, 4, false);
                jx2Var.G(0);
                int iG = jx2Var.g();
                mq0Var.W = 0;
                mq0Var.a(iG, false);
                mq0Var.j(jx2Var.a, 0, 4, false);
                jx2Var.G(0);
                if (jx2Var.g() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.f = w71Var;
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
