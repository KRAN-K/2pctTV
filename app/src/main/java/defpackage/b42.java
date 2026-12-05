package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b42 implements bn {
    public final st1 a;
    public final int b;

    public b42(int i, dj3 dj3Var) {
        this.b = i;
        this.a = dj3Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static b42 b(int i, jx2 jx2Var) {
        String str;
        bn s04Var;
        String str2;
        int i2;
        int i3 = 4;
        cu3.c(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = jx2Var.c;
        int i5 = 0;
        int i6 = -2;
        int i7 = 0;
        while (jx2Var.a() > 8) {
            int i8 = jx2Var.i();
            int i9 = jx2Var.b + jx2Var.i();
            jx2Var.F(i9);
            if (i8 != 1414744396) {
                fn fnVar = null;
                switch (i8) {
                    case 1718776947:
                        if (i6 != 2) {
                            if (i6 == 1) {
                                int iN = jx2Var.n();
                                if (iN == 1) {
                                    str = "audio/raw";
                                } else if (iN == 85) {
                                    str = "audio/mpeg";
                                } else if (iN == 255) {
                                    str = "audio/mp4a-latm";
                                } else if (iN != 8192) {
                                    str = iN != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str = "audio/ac3";
                                }
                                if (str != null) {
                                    int iN2 = jx2Var.n();
                                    int i10 = jx2Var.i();
                                    jx2Var.H(6);
                                    int iY = lw4.y(jx2Var.n());
                                    int iN3 = jx2Var.a() > 0 ? jx2Var.n() : i5;
                                    byte[] bArr = new byte[iN3];
                                    jx2Var.e(i5, bArr, iN3);
                                    lc1 lc1Var = new lc1();
                                    lc1Var.l = nl2.n(str);
                                    lc1Var.z = iN2;
                                    lc1Var.A = i10;
                                    if ("audio/raw".equals(str) && iY != 0) {
                                        lc1Var.B = iY;
                                    }
                                    if ("audio/mp4a-latm".equals(str) && iN3 > 0) {
                                        lc1Var.o = st1.q(bArr);
                                    }
                                    s04Var = new s04(new mc1(lc1Var));
                                } else {
                                    cd2.w(iN, "Ignoring track with unsupported format tag ");
                                }
                            } else {
                                qi5.g("Ignoring strf box for unsupported track type: " + lw4.F(i6));
                            }
                            s04Var = fnVar;
                            break;
                        } else {
                            jx2Var.H(i3);
                            int i11 = jx2Var.i();
                            int i12 = jx2Var.i();
                            jx2Var.H(i3);
                            int i13 = jx2Var.i();
                            switch (i13) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                lc1 lc1Var2 = new lc1();
                                lc1Var2.r = i11;
                                lc1Var2.s = i12;
                                lc1Var2.l = nl2.n(str2);
                                s04Var = new s04(new mc1(lc1Var2));
                            } else {
                                cd2.w(i13, "Ignoring track with unsupported compression ");
                                s04Var = fnVar;
                            }
                        }
                        break;
                    case 1751742049:
                        int i14 = jx2Var.i();
                        jx2Var.H(8);
                        int i15 = jx2Var.i();
                        int i16 = jx2Var.i();
                        jx2Var.H(i3);
                        jx2Var.i();
                        jx2Var.H(12);
                        s04Var = new en(i14, i15, i16);
                        break;
                    case 1752331379:
                        int i17 = jx2Var.i();
                        jx2Var.H(12);
                        jx2Var.i();
                        int i18 = jx2Var.i();
                        int i19 = jx2Var.i();
                        jx2Var.H(i3);
                        int i20 = jx2Var.i();
                        int i21 = jx2Var.i();
                        jx2Var.H(8);
                        fnVar = new fn(i17, i18, i19, i20, i21);
                        s04Var = fnVar;
                        break;
                    case 1852994675:
                        s04Var = new f14(jx2Var.s(jx2Var.a(), v80.c));
                        break;
                    default:
                        s04Var = fnVar;
                        break;
                }
            } else {
                s04Var = b(jx2Var.i(), jx2Var);
            }
            if (s04Var != null) {
                if (s04Var.getType() == 1752331379) {
                    int i22 = ((fn) s04Var).a;
                    if (i22 == 1935960438) {
                        i6 = 2;
                    } else if (i22 != 1935963489) {
                        if (i22 != 1937012852) {
                            qi5.g("Found unsupported streamType fourCC: " + Integer.toHexString(i22));
                            i2 = -1;
                        } else {
                            i2 = 3;
                        }
                        i6 = i2;
                    } else {
                        i6 = 1;
                    }
                }
                int i23 = i7 + 1;
                if (objArrCopyOf.length < i23) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, lt1.d(objArrCopyOf.length, i23));
                }
                objArrCopyOf[i7] = s04Var;
                i7 = i23;
            }
            jx2Var.G(i9);
            jx2Var.F(i4);
            i3 = 4;
            i5 = 0;
        }
        return new b42(i, st1.k(i7, objArrCopyOf));
    }

    public final bn a(Class cls) {
        qt1 qt1VarListIterator = this.a.listIterator(0);
        while (qt1VarListIterator.hasNext()) {
            bn bnVar = (bn) qt1VarListIterator.next();
            if (bnVar.getClass() == cls) {
                return bnVar;
            }
        }
        return null;
    }

    @Override // defpackage.bn
    public final int getType() {
        return this.b;
    }
}
