package defpackage;

import android.util.Pair;
import androidx.media3.exoplayer.ima.ImaAdsLoader;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class fi {
    public static final byte[] a;

    static {
        int i = lw4.a;
        a = "OpusHead".getBytes(v80.c);
    }

    public static bi a(int i, jx2 jx2Var) {
        jx2Var.G(i + 12);
        jx2Var.H(1);
        b(jx2Var);
        jx2Var.H(2);
        int iU = jx2Var.u();
        if ((iU & 128) != 0) {
            jx2Var.H(2);
        }
        if ((iU & 64) != 0) {
            jx2Var.H(jx2Var.u());
        }
        if ((iU & 32) != 0) {
            jx2Var.H(2);
        }
        jx2Var.H(1);
        b(jx2Var);
        String strE = nl2.e(jx2Var.u());
        if ("audio/mpeg".equals(strE) || "audio/vnd.dts".equals(strE) || "audio/vnd.dts.hd".equals(strE)) {
            return new bi(strE, null, -1L, -1L);
        }
        jx2Var.H(4);
        long jW = jx2Var.w();
        long jW2 = jx2Var.w();
        jx2Var.H(1);
        int iB = b(jx2Var);
        long j = jW2;
        byte[] bArr = new byte[iB];
        jx2Var.e(0, bArr, iB);
        if (j <= 0) {
            j = -1;
        }
        return new bi(strE, bArr, j, jW > 0 ? jW : -1L);
    }

    public static int b(jx2 jx2Var) {
        int iU = jx2Var.u();
        int i = iU & 127;
        while ((iU & 128) == 128) {
            iU = jx2Var.u();
            i = (i << 7) | (iU & 127);
        }
        return i;
    }

    public static in2 c(jx2 jx2Var) {
        long jO;
        long jO2;
        jx2Var.G(8);
        if (zh.t(jx2Var.g()) == 0) {
            jO = jx2Var.w();
            jO2 = jx2Var.w();
        } else {
            jO = jx2Var.o();
            jO2 = jx2Var.o();
        }
        return new in2(jO, jO2, jx2Var.w());
    }

    public static Pair d(jx2 jx2Var, int i, int i2) throws nx2 {
        yi4 yi4Var;
        Pair pairCreate;
        int i3;
        int i4;
        int i5 = jx2Var.b;
        while (i5 - i < i2) {
            jx2Var.G(i5);
            int iG = jx2Var.g();
            sa6.a("childAtomSize must be positive", iG > 0);
            if (jx2Var.g() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer numValueOf = null;
                String strS = null;
                while (i6 - i5 < iG) {
                    jx2Var.G(i6);
                    int iG2 = jx2Var.g();
                    int iG3 = jx2Var.g();
                    if (iG3 == 1718775137) {
                        numValueOf = Integer.valueOf(jx2Var.g());
                    } else if (iG3 == 1935894637) {
                        jx2Var.H(4);
                        strS = jx2Var.s(4, v80.c);
                    } else if (iG3 == 1935894633) {
                        i8 = i6;
                        i7 = iG2;
                    }
                    i6 += iG2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strS) || "cbc1".equals(strS) || "cens".equals(strS) || "cbcs".equals(strS)) {
                    sa6.a("frma atom is mandatory", numValueOf != null);
                    sa6.a("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            yi4Var = null;
                            break;
                        }
                        jx2Var.G(i9);
                        int iG4 = jx2Var.g();
                        if (jx2Var.g() == 1952804451) {
                            int iT = zh.t(jx2Var.g());
                            jx2Var.H(1);
                            if (iT == 0) {
                                jx2Var.H(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int iU = jx2Var.u();
                                i3 = iU & 15;
                                i4 = (iU & 240) >> 4;
                            }
                            boolean z = jx2Var.u() == 1;
                            int iU2 = jx2Var.u();
                            byte[] bArr2 = new byte[16];
                            jx2Var.e(0, bArr2, 16);
                            if (z && iU2 == 0) {
                                int iU3 = jx2Var.u();
                                byte[] bArr3 = new byte[iU3];
                                jx2Var.e(0, bArr3, iU3);
                                bArr = bArr3;
                            }
                            yi4Var = new yi4(z, strS, iU2, bArr2, i4, i3, bArr);
                            break;
                        }
                        i9 += iG4;
                    }
                    sa6.a("tenc atom is mandatory", yi4Var != null);
                    int i10 = lw4.a;
                    pairCreate = Pair.create(numValueOf, yi4Var);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iG;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:153:0x026b A[PHI: r48
  0x026b: PHI (r48v8 int) = (r48v7 int), (r48v10 int) binds: [B:151:0x0266, B:146:0x025a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x0349  */
    /* JADX WARN: Code duplicated, block: B:304:0x0594  */
    /* JADX WARN: Code duplicated, block: B:494:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:496:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:498:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:499:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:504:0x0b59  */
    /* JADX WARN: Code duplicated, block: B:506:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:507:0x0b75  */
    /* JADX WARN: Code duplicated, block: B:509:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:510:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:512:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:513:0x0ba0  */
    /* JADX WARN: Code duplicated, block: B:515:0x0baa  */
    /* JADX WARN: Code duplicated, block: B:517:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:521:0x0bdc  */
    /* JADX WARN: Code duplicated, block: B:522:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:525:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:528:0x0bf5  */
    /* JADX WARN: Code duplicated, block: B:529:0x0bf8  */
    /* JADX WARN: Code duplicated, block: B:531:0x0bff  */
    /* JADX WARN: Code duplicated, block: B:535:0x0c0a  */
    /* JADX WARN: Code duplicated, block: B:536:0x0c0f  */
    /* JADX WARN: Code duplicated, block: B:539:0x0c1a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:543:0x0c22  */
    /* JADX WARN: Code duplicated, block: B:546:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:549:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:551:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:553:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:557:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:561:0x0c59  */
    /* JADX WARN: Code duplicated, block: B:562:0x0c5c  */
    /* JADX WARN: Code duplicated, block: B:564:0x0c6b  */
    /* JADX WARN: Code duplicated, block: B:698:0x0bbc A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:494:0x0b02, please report this as an issue */
    public static di e(jx2 jx2Var, int i, int i2, String str, ly0 ly0Var, boolean z) throws nx2 {
        int i3;
        int i4;
        int i5;
        ly0 ly0VarD;
        String str2;
        int i6;
        int i7;
        di diVar;
        int i8;
        int i9;
        int i10;
        byte[] bArrCopyOfRange;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean zH;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean zH2;
        int i19;
        int i20;
        int i21;
        boolean z2;
        int i22;
        int iG;
        rc0 rc0Var;
        int i23;
        int i24;
        int i25;
        int i26;
        rc0 rc0Var2;
        int i27;
        int i28;
        int iA;
        int iRound;
        int i29;
        int i30;
        int i31;
        int i32;
        ly0 ly0Var2;
        String str3;
        String str4;
        int i33;
        int i34;
        String str5;
        int i35;
        bi biVar;
        bi biVar2;
        String str6;
        List list;
        String str7;
        dj3 dj3VarQ;
        long j;
        jx2Var.G(12);
        int iG2 = jx2Var.g();
        di diVar2 = new di();
        diVar2.c = new yi4[iG2];
        diVar2.b = 0;
        int i36 = 0;
        while (i36 < iG2) {
            int i37 = jx2Var.b;
            int iG3 = jx2Var.g();
            String str8 = "childAtomSize must be positive";
            sa6.a("childAtomSize must be positive", iG3 > 0);
            int iG4 = jx2Var.g();
            if (iG4 == 1635148593 || iG4 == 1635148595 || iG4 == 1701733238 || iG4 == 1831958048 || iG4 == 1836070006 || iG4 == 1752589105 || iG4 == 1751479857 || iG4 == 1932670515 || iG4 == 1211250227 || iG4 == 1987063864 || iG4 == 1987063865 || iG4 == 1635135537 || iG4 == 1685479798 || iG4 == 1685479729 || iG4 == 1685481573 || iG4 == 1685481521) {
                iG2 = iG2;
                i3 = i36;
                String str9 = "childAtomSize must be positive";
                jx2Var.G(i37 + 16);
                jx2Var.H(16);
                int iA2 = jx2Var.A();
                int iA3 = jx2Var.A();
                jx2Var.H(50);
                int i38 = jx2Var.b;
                if (iG4 == 1701733238) {
                    i4 = i37;
                    i5 = iG3;
                    Pair pairD = d(jx2Var, i4, i5);
                    if (pairD != null) {
                        iG4 = ((Integer) pairD.first).intValue();
                        ly0VarD = ly0Var == null ? null : ly0Var.d(((yi4) pairD.second).b);
                        ((yi4[]) diVar2.c)[i3] = (yi4) pairD.second;
                    } else {
                        ly0VarD = ly0Var;
                    }
                    jx2Var.G(i38);
                } else {
                    i4 = i37;
                    i5 = iG3;
                    ly0VarD = ly0Var;
                }
                String str10 = "video/3gpp";
                if (iG4 == 1831958048) {
                    str2 = "video/mpeg";
                } else {
                    str2 = iG4 == 1211250227 ? "video/3gpp" : null;
                }
                int i39 = i38;
                String str11 = str2;
                List listQ = null;
                String str12 = null;
                ByteBuffer byteBufferOrder = null;
                boolean z3 = false;
                int i40 = -1;
                int i41 = 8;
                int i42 = 8;
                byte[] bArr = null;
                bi biVar3 = null;
                int i43 = -1;
                float fY = 1.0f;
                int i44 = -1;
                int iF = -1;
                int iG5 = -1;
                while (i39 - i4 < i5) {
                    jx2Var.G(i39);
                    int i45 = jx2Var.b;
                    int iG6 = jx2Var.g();
                    String str13 = str10;
                    if (iG6 == 0 && jx2Var.b - i4 == i5) {
                        break;
                    }
                    sa6.a(str9, iG6 > 0);
                    int iG7 = jx2Var.g();
                    int i46 = i4;
                    if (iG7 == 1635148611) {
                        sa6.a(null, str11 == null);
                        jx2Var.G(i45 + 8);
                        an anVarA = an.a(jx2Var);
                        ArrayList arrayList = anVarA.a;
                        diVar2.a = anVarA.b;
                        if (!z3) {
                            fY = anVarA.k;
                        }
                        String str14 = anVarA.l;
                        int i47 = anVarA.j;
                        int i48 = anVarA.g;
                        i40 = anVarA.h;
                        int i49 = anVarA.i;
                        i41 = anVarA.e;
                        listQ = arrayList;
                        str11 = "video/avc";
                        i42 = anVarA.f;
                        diVar2 = diVar2;
                        i8 = i5;
                        str9 = str9;
                        i44 = i47;
                        iG4 = iG4;
                        ly0VarD = ly0VarD;
                        i39 = i39;
                        iF = i48;
                        iG5 = i49;
                        str12 = str14;
                    } else if (iG7 == 1752589123) {
                        sa6.a(null, str11 == null);
                        jx2Var.G(i45 + 8);
                        yk1 yk1VarA = yk1.a(jx2Var);
                        List list2 = yk1VarA.a;
                        diVar2.a = yk1VarA.b;
                        if (!z3) {
                            fY = yk1VarA.h;
                        }
                        int i50 = yk1VarA.i;
                        str12 = yk1VarA.j;
                        int i51 = yk1VarA.e;
                        i40 = yk1VarA.f;
                        int i52 = yk1VarA.g;
                        i41 = yk1VarA.c;
                        listQ = list2;
                        str11 = "video/hevc";
                        i42 = yk1VarA.d;
                        i44 = i50;
                        i8 = i5;
                        iF = i51;
                        iG5 = i52;
                    } else {
                        if (iG7 == 1685480259 || iG7 == 1685485123) {
                            diVar2 = diVar2;
                            i8 = i5;
                            str9 = str9;
                            iG4 = iG4;
                            ly0VarD = ly0VarD;
                            i39 = i39;
                            i9 = iF;
                            i10 = iG5;
                            yz5 yz5VarA = yz5.a(jx2Var);
                            if (yz5VarA != null) {
                                str12 = yz5VarA.S;
                                str11 = "video/dolby-vision";
                            }
                        } else {
                            i8 = i5;
                            if (iG7 == 1987076931) {
                                sa6.a(null, str11 == null);
                                String str15 = iG4 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                jx2Var.G(i45 + 12);
                                jx2Var.H(2);
                                int iU = jx2Var.u();
                                i41 = iU >> 4;
                                boolean z4 = (iU & 1) != 0;
                                int iU2 = jx2Var.u();
                                int iU3 = jx2Var.u();
                                iF = rc0.f(iU2);
                                int i53 = z4 ? 1 : 2;
                                iG5 = rc0.g(iU3);
                                str11 = str15;
                                i40 = i53;
                                i42 = i41;
                            } else if (iG7 == 1635135811) {
                                int i54 = iG6 - 8;
                                byte[] bArr2 = new byte[i54];
                                jx2Var.e(0, bArr2, i54);
                                dj3 dj3VarQ2 = st1.q(bArr2);
                                jx2Var.G(i45 + 8);
                                byte[] bArr3 = jx2Var.a;
                                j70 j70Var = new j70(bArr3, bArr3.length);
                                j70Var.q(jx2Var.b * 8);
                                j70Var.u(1);
                                int i55 = j70Var.i(3);
                                j70Var.t(6);
                                boolean zH3 = j70Var.h();
                                boolean zH4 = j70Var.h();
                                int i56 = 10;
                                int i57 = -1;
                                if (i55 == 2 && zH3) {
                                    i13 = zH4 ? 12 : 10;
                                    if (zH4) {
                                        i56 = 12;
                                    }
                                } else {
                                    if (i55 <= 2) {
                                        i13 = zH3 ? 10 : 8;
                                        if (!zH3) {
                                            i56 = 8;
                                        }
                                    } else {
                                        i11 = -1;
                                        i12 = -1;
                                    }
                                    j70Var.t(13);
                                    j70Var.s();
                                    i14 = j70Var.i(4);
                                    if (i14 != 1) {
                                        qi5.f("Unsupported obu_type: " + i14);
                                        rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                    } else if (j70Var.h()) {
                                        qi5.f("Unsupported obu_extension_flag");
                                        rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                    } else {
                                        zH = j70Var.h();
                                        j70Var.s();
                                        if (zH || j70Var.i(8) <= 127) {
                                            i15 = j70Var.i(3);
                                            j70Var.s();
                                            if (j70Var.h()) {
                                                qi5.f("Unsupported reduced_still_picture_header");
                                                rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                            } else if (j70Var.h()) {
                                                qi5.f("Unsupported timing_info_present_flag");
                                                rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                            } else {
                                                if (j70Var.h()) {
                                                    qi5.f("Unsupported initial_display_delay_present_flag");
                                                    rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                                } else {
                                                    i16 = j70Var.i(5);
                                                    i17 = 0;
                                                    while (i17 <= i16) {
                                                        j70Var.t(12);
                                                        int i58 = i16;
                                                        if (j70Var.i(5) > 7) {
                                                            j70Var.s();
                                                        }
                                                        i17++;
                                                        i16 = i58;
                                                    }
                                                    int i59 = j70Var.i(4);
                                                    int i60 = j70Var.i(4);
                                                    j70Var.t(i59 + 1);
                                                    j70Var.t(i60 + 1);
                                                    if (j70Var.h()) {
                                                        i18 = 7;
                                                        j70Var.t(7);
                                                    } else {
                                                        i18 = 7;
                                                    }
                                                    j70Var.t(i18);
                                                    zH2 = j70Var.h();
                                                    if (zH2) {
                                                        j70Var.t(2);
                                                    }
                                                    if (j70Var.h()) {
                                                        i20 = 2;
                                                        i19 = 1;
                                                    } else {
                                                        i19 = 1;
                                                        i20 = j70Var.i(1);
                                                    }
                                                    if (i20 > 0 && !j70Var.h()) {
                                                        j70Var.t(i19);
                                                    }
                                                    if (zH2) {
                                                        i21 = 3;
                                                        j70Var.t(3);
                                                    } else {
                                                        i21 = 3;
                                                    }
                                                    j70Var.t(i21);
                                                    boolean zH5 = j70Var.h();
                                                    if (i15 == 2 && zH5) {
                                                        j70Var.s();
                                                    }
                                                    if (i15 == 1 && j70Var.h()) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (j70Var.h()) {
                                                        i23 = j70Var.i(8);
                                                        int i61 = j70Var.i(8);
                                                        int i62 = j70Var.i(8);
                                                        if (z2) {
                                                            i24 = 1;
                                                        } else {
                                                            i24 = 1;
                                                            if (i23 != 1 && i61 == 13 && i62 == 0) {
                                                                i25 = 1;
                                                            }
                                                            int iF2 = rc0.f(i23);
                                                            if (i25 == i24) {
                                                                i26 = 1;
                                                            } else {
                                                                i26 = 2;
                                                            }
                                                            i22 = iF2;
                                                            iG = rc0.g(i61);
                                                            i57 = i26;
                                                        }
                                                        i25 = j70Var.i(i24);
                                                        int iF3 = rc0.f(i23);
                                                        if (i25 == i24) {
                                                            i26 = 1;
                                                        } else {
                                                            i26 = 2;
                                                        }
                                                        i22 = iF3;
                                                        iG = rc0.g(i61);
                                                        i57 = i26;
                                                    } else {
                                                        i22 = -1;
                                                        iG = -1;
                                                    }
                                                    rc0Var = new rc0(i22, i57, iG, i11, i12, null);
                                                }
                                                int i63 = rc0Var.e;
                                                int i64 = rc0Var.f;
                                                int i65 = rc0Var.a;
                                                int i66 = rc0Var.b;
                                                iG5 = rc0Var.c;
                                                diVar2 = diVar2;
                                                i40 = i66;
                                                i41 = i63;
                                                str9 = str9;
                                                iG4 = iG4;
                                                ly0VarD = ly0VarD;
                                                i39 = i39;
                                                iF = i65;
                                                str11 = "video/av01";
                                                listQ = dj3VarQ2;
                                                i42 = i64;
                                            }
                                        } else {
                                            qi5.f("Excessive obu_size");
                                            rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                        }
                                    }
                                    rc0Var = rc0Var2;
                                    int i67 = rc0Var.e;
                                    int i68 = rc0Var.f;
                                    int i69 = rc0Var.a;
                                    int i610 = rc0Var.b;
                                    iG5 = rc0Var.c;
                                    diVar2 = diVar2;
                                    i40 = i610;
                                    i41 = i67;
                                    str9 = str9;
                                    iG4 = iG4;
                                    ly0VarD = ly0VarD;
                                    i39 = i39;
                                    iF = i69;
                                    str11 = "video/av01";
                                    listQ = dj3VarQ2;
                                    i42 = i68;
                                }
                                i11 = i13;
                                i12 = i56;
                                j70Var.t(13);
                                j70Var.s();
                                i14 = j70Var.i(4);
                                if (i14 != 1) {
                                    qi5.f("Unsupported obu_type: " + i14);
                                    rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                } else if (j70Var.h()) {
                                    qi5.f("Unsupported obu_extension_flag");
                                    rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                } else {
                                    zH = j70Var.h();
                                    j70Var.s();
                                    if (zH) {
                                        i15 = j70Var.i(3);
                                        j70Var.s();
                                        if (j70Var.h()) {
                                            qi5.f("Unsupported reduced_still_picture_header");
                                            rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                        } else if (j70Var.h()) {
                                            qi5.f("Unsupported timing_info_present_flag");
                                            rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                        } else if (j70Var.h()) {
                                            qi5.f("Unsupported initial_display_delay_present_flag");
                                            rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                        } else {
                                            i16 = j70Var.i(5);
                                            i17 = 0;
                                            while (i17 <= i16) {
                                                j70Var.t(12);
                                                int i510 = i16;
                                                if (j70Var.i(5) > 7) {
                                                    j70Var.s();
                                                }
                                                i17++;
                                                i16 = i510;
                                            }
                                            int i511 = j70Var.i(4);
                                            int i611 = j70Var.i(4);
                                            j70Var.t(i511 + 1);
                                            j70Var.t(i611 + 1);
                                            if (j70Var.h()) {
                                                i18 = 7;
                                                j70Var.t(7);
                                            } else {
                                                i18 = 7;
                                            }
                                            j70Var.t(i18);
                                            zH2 = j70Var.h();
                                            if (zH2) {
                                                j70Var.t(2);
                                            }
                                            if (j70Var.h()) {
                                                i20 = 2;
                                                i19 = 1;
                                            } else {
                                                i19 = 1;
                                                i20 = j70Var.i(1);
                                            }
                                            if (i20 > 0) {
                                                j70Var.t(i19);
                                            }
                                            if (zH2) {
                                                i21 = 3;
                                                j70Var.t(3);
                                            } else {
                                                i21 = 3;
                                            }
                                            j70Var.t(i21);
                                            boolean zH6 = j70Var.h();
                                            if (i15 == 2) {
                                                j70Var.s();
                                            }
                                            if (i15 == 1) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            if (j70Var.h()) {
                                                i23 = j70Var.i(8);
                                                int i612 = j70Var.i(8);
                                                int i613 = j70Var.i(8);
                                                if (z2) {
                                                    i24 = 1;
                                                    if (i23 != 1) {
                                                    }
                                                    int iF4 = rc0.f(i23);
                                                    if (i25 == i24) {
                                                        i26 = 1;
                                                    } else {
                                                        i26 = 2;
                                                    }
                                                    i22 = iF4;
                                                    iG = rc0.g(i612);
                                                    i57 = i26;
                                                } else {
                                                    i24 = 1;
                                                }
                                                i25 = j70Var.i(i24);
                                                int iF5 = rc0.f(i23);
                                                if (i25 == i24) {
                                                    i26 = 1;
                                                } else {
                                                    i26 = 2;
                                                }
                                                i22 = iF5;
                                                iG = rc0.g(i612);
                                                i57 = i26;
                                            } else {
                                                i22 = -1;
                                                iG = -1;
                                            }
                                            rc0Var = new rc0(i22, i57, iG, i11, i12, null);
                                        }
                                    } else {
                                        i15 = j70Var.i(3);
                                        j70Var.s();
                                        if (j70Var.h()) {
                                            qi5.f("Unsupported reduced_still_picture_header");
                                            rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                        } else if (j70Var.h()) {
                                            qi5.f("Unsupported timing_info_present_flag");
                                            rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                        } else if (j70Var.h()) {
                                            qi5.f("Unsupported initial_display_delay_present_flag");
                                            rc0Var2 = new rc0(-1, -1, -1, i11, i12, null);
                                        } else {
                                            i16 = j70Var.i(5);
                                            i17 = 0;
                                            while (i17 <= i16) {
                                                j70Var.t(12);
                                                int i512 = i16;
                                                if (j70Var.i(5) > 7) {
                                                    j70Var.s();
                                                }
                                                i17++;
                                                i16 = i512;
                                            }
                                            int i513 = j70Var.i(4);
                                            int i614 = j70Var.i(4);
                                            j70Var.t(i513 + 1);
                                            j70Var.t(i614 + 1);
                                            if (j70Var.h()) {
                                                i18 = 7;
                                                j70Var.t(7);
                                            } else {
                                                i18 = 7;
                                            }
                                            j70Var.t(i18);
                                            zH2 = j70Var.h();
                                            if (zH2) {
                                                j70Var.t(2);
                                            }
                                            if (j70Var.h()) {
                                                i20 = 2;
                                                i19 = 1;
                                            } else {
                                                i19 = 1;
                                                i20 = j70Var.i(1);
                                            }
                                            if (i20 > 0) {
                                                j70Var.t(i19);
                                            }
                                            if (zH2) {
                                                i21 = 3;
                                                j70Var.t(3);
                                            } else {
                                                i21 = 3;
                                            }
                                            j70Var.t(i21);
                                            boolean zH7 = j70Var.h();
                                            if (i15 == 2) {
                                                j70Var.s();
                                            }
                                            if (i15 == 1) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            if (j70Var.h()) {
                                                i23 = j70Var.i(8);
                                                int i615 = j70Var.i(8);
                                                int i616 = j70Var.i(8);
                                                if (z2) {
                                                    i24 = 1;
                                                    if (i23 != 1) {
                                                    }
                                                    int iF6 = rc0.f(i23);
                                                    if (i25 == i24) {
                                                        i26 = 1;
                                                    } else {
                                                        i26 = 2;
                                                    }
                                                    i22 = iF6;
                                                    iG = rc0.g(i615);
                                                    i57 = i26;
                                                } else {
                                                    i24 = 1;
                                                }
                                                i25 = j70Var.i(i24);
                                                int iF7 = rc0.f(i23);
                                                if (i25 == i24) {
                                                    i26 = 1;
                                                } else {
                                                    i26 = 2;
                                                }
                                                i22 = iF7;
                                                iG = rc0.g(i615);
                                                i57 = i26;
                                            } else {
                                                i22 = -1;
                                                iG = -1;
                                            }
                                            rc0Var = new rc0(i22, i57, iG, i11, i12, null);
                                        }
                                    }
                                    int i617 = rc0Var.e;
                                    int i618 = rc0Var.f;
                                    int i619 = rc0Var.a;
                                    int i6110 = rc0Var.b;
                                    iG5 = rc0Var.c;
                                    diVar2 = diVar2;
                                    i40 = i6110;
                                    i41 = i617;
                                    str9 = str9;
                                    iG4 = iG4;
                                    ly0VarD = ly0VarD;
                                    i39 = i39;
                                    iF = i619;
                                    str11 = "video/av01";
                                    listQ = dj3VarQ2;
                                    i42 = i618;
                                }
                                rc0Var = rc0Var2;
                                int i6111 = rc0Var.e;
                                int i6112 = rc0Var.f;
                                int i6113 = rc0Var.a;
                                int i6114 = rc0Var.b;
                                iG5 = rc0Var.c;
                                diVar2 = diVar2;
                                i40 = i6114;
                                i41 = i6111;
                                str9 = str9;
                                iG4 = iG4;
                                ly0VarD = ly0VarD;
                                i39 = i39;
                                iF = i6113;
                                str11 = "video/av01";
                                listQ = dj3VarQ2;
                                i42 = i6112;
                            } else if (iG7 == 1668050025) {
                                if (byteBufferOrder == null) {
                                    byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                }
                                ByteBuffer byteBuffer = byteBufferOrder;
                                byteBuffer.position(21);
                                byteBuffer.putShort(jx2Var.r());
                                byteBuffer.putShort(jx2Var.r());
                                byteBufferOrder = byteBuffer;
                            } else if (iG7 == 1835295606) {
                                if (byteBufferOrder == null) {
                                    byteBufferOrder = ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
                                }
                                ByteBuffer byteBuffer2 = byteBufferOrder;
                                short sR = jx2Var.r();
                                short sR2 = jx2Var.r();
                                short sR3 = jx2Var.r();
                                short sR4 = jx2Var.r();
                                short sR5 = jx2Var.r();
                                short sR6 = jx2Var.r();
                                short sR7 = jx2Var.r();
                                short sR8 = jx2Var.r();
                                long jW = jx2Var.w();
                                long jW2 = jx2Var.w();
                                byteBuffer2.position(1);
                                byteBuffer2.putShort(sR5);
                                byteBuffer2.putShort(sR6);
                                byteBuffer2.putShort(sR);
                                byteBuffer2.putShort(sR2);
                                byteBuffer2.putShort(sR3);
                                byteBuffer2.putShort(sR4);
                                byteBuffer2.putShort(sR7);
                                byteBuffer2.putShort(sR8);
                                byteBuffer2.putShort((short) (jW / ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS));
                                byteBuffer2.putShort((short) (jW2 / ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS));
                                byteBufferOrder = byteBuffer2;
                            } else {
                                diVar2 = diVar2;
                                str9 = str9;
                                iG4 = iG4;
                                ly0VarD = ly0VarD;
                                i39 = i39;
                                if (iG7 == 1681012275) {
                                    sa6.a(null, str11 == null);
                                    str11 = str13;
                                } else if (iG7 == 1702061171) {
                                    sa6.a(null, str11 == null);
                                    bi biVarA = a(i45, jx2Var);
                                    String str16 = (String) biVarA.T;
                                    byte[] bArr4 = (byte[]) biVarA.U;
                                    if (bArr4 != null) {
                                        listQ = st1.q(bArr4);
                                    }
                                    biVar3 = biVarA;
                                    str11 = str16;
                                } else if (iG7 == 1885434736) {
                                    jx2Var.G(i45 + 8);
                                    fY = jx2Var.y() / jx2Var.y();
                                    z3 = true;
                                } else if (iG7 == 1937126244) {
                                    int i70 = i45 + 8;
                                    while (true) {
                                        if (i70 - i45 >= iG6) {
                                            bArrCopyOfRange = null;
                                            break;
                                        }
                                        jx2Var.G(i70);
                                        int iG8 = jx2Var.g();
                                        if (jx2Var.g() == 1886547818) {
                                            bArrCopyOfRange = Arrays.copyOfRange(jx2Var.a, i70, iG8 + i70);
                                            break;
                                        }
                                        i70 += iG8;
                                    }
                                    bArr = bArrCopyOfRange;
                                } else if (iG7 == 1936995172) {
                                    int iU4 = jx2Var.u();
                                    jx2Var.H(3);
                                    if (iU4 == 0) {
                                        int iU5 = jx2Var.u();
                                        if (iU5 == 0) {
                                            i43 = 0;
                                        } else if (iU5 == 1) {
                                            i43 = 1;
                                        } else if (iU5 == 2) {
                                            i43 = 2;
                                        } else if (iU5 == 3) {
                                            i43 = 3;
                                        }
                                    }
                                } else {
                                    i9 = iF;
                                    if (iG7 == 1668246642) {
                                        i10 = iG5;
                                        if (i9 == -1 && i10 == -1) {
                                            int iG9 = jx2Var.g();
                                            if (iG9 == 1852009592 || iG9 == 1852009571) {
                                                int iA4 = jx2Var.A();
                                                int iA5 = jx2Var.A();
                                                jx2Var.H(2);
                                                boolean z5 = iG6 == 19 && (jx2Var.u() & 128) != 0;
                                                iF = rc0.f(iA4);
                                                int i71 = z5 ? 1 : 2;
                                                iG5 = rc0.g(iA5);
                                                i40 = i71;
                                            } else {
                                                qi5.g("Unsupported color type: " + zh.b(iG9));
                                            }
                                        }
                                    } else {
                                        i10 = iG5;
                                    }
                                }
                            }
                        }
                        iG5 = i10;
                        iF = i9;
                    }
                    i39 += iG6;
                    str10 = str13;
                    str9 = str9;
                    i4 = i46;
                    i5 = i8;
                    iG4 = iG4;
                    diVar2 = diVar2;
                    ly0VarD = ly0VarD;
                }
                di diVar3 = diVar2;
                i6 = i4;
                i7 = i5;
                ly0 ly0Var3 = ly0VarD;
                int i72 = iF;
                int i73 = iG5;
                if (str11 == null) {
                    diVar = diVar3;
                } else {
                    lc1 lc1Var = new lc1();
                    lc1Var.a = Integer.toString(i);
                    lc1Var.l = nl2.n(str11);
                    lc1Var.i = str12;
                    lc1Var.r = iA2;
                    lc1Var.s = iA3;
                    lc1Var.v = fY;
                    lc1Var.u = i2;
                    lc1Var.w = bArr;
                    lc1Var.x = i43;
                    lc1Var.o = listQ;
                    lc1Var.n = i44;
                    lc1Var.p = ly0Var3;
                    lc1Var.y = new rc0(i72, i40, i73, i41, i42, byteBufferOrder != null ? byteBufferOrder.array() : null);
                    bi biVar4 = biVar3;
                    if (biVar4 != null) {
                        lc1Var.g = ex2.h(biVar4.R);
                        lc1Var.h = ex2.h(biVar4.S);
                    }
                    mc1 mc1Var = new mc1(lc1Var);
                    diVar = diVar3;
                    diVar.d = mc1Var;
                }
            } else if (iG4 == 1836069985 || iG4 == 1701733217 || iG4 == 1633889587 || iG4 == 1700998451 || iG4 == 1633889588 || iG4 == 1835823201 || iG4 == 1685353315 || iG4 == 1685353317 || iG4 == 1685353320 || iG4 == 1685353324 || iG4 == 1685353336 || iG4 == 1935764850 || iG4 == 1935767394 || iG4 == 1819304813 || iG4 == 1936684916 || iG4 == 1953984371 || iG4 == 778924082 || iG4 == 778924083 || iG4 == 1835557169 || iG4 == 1835560241 || iG4 == 1634492771 || iG4 == 1634492791 || iG4 == 1970037111 || iG4 == 1332770163 || iG4 == 1716281667) {
                jx2Var.G(i37 + 16);
                if (z) {
                    int iA6 = jx2Var.A();
                    jx2Var.H(6);
                    i27 = iA6;
                } else {
                    jx2Var.H(8);
                    i27 = 0;
                }
                if (i27 == 0 || i27 == 1) {
                    i28 = 4;
                    iA = jx2Var.A();
                    jx2Var.H(6);
                    int iV = jx2Var.v();
                    jx2Var.G(jx2Var.b - 4);
                    int iG10 = jx2Var.g();
                    if (i27 == 1) {
                        jx2Var.H(16);
                    }
                    iRound = iV;
                    i29 = iG10;
                    i30 = -1;
                } else {
                    if (i27 == 2) {
                        jx2Var.H(16);
                        iRound = (int) Math.round(Double.longBitsToDouble(jx2Var.o()));
                        iA = jx2Var.y();
                        jx2Var.H(4);
                        int iY = jx2Var.y();
                        int iY2 = jx2Var.y();
                        boolean z6 = (iY2 & 1) != 0;
                        boolean z7 = (iY2 & 2) != 0;
                        if (z6) {
                            i28 = 4;
                            if (iY == 32) {
                                i30 = 4;
                            } else {
                                i30 = -1;
                            }
                        } else if (iY == 8) {
                            i28 = 4;
                            i30 = 3;
                        } else {
                            i28 = 4;
                            if (iY == 16) {
                                i30 = z7 ? 268435456 : 2;
                            } else if (iY == 24) {
                                i30 = z7 ? 1342177280 : 21;
                            } else if (iY == 32) {
                                i30 = z7 ? 1610612736 : 22;
                            } else {
                                i30 = -1;
                            }
                        }
                        jx2Var.H(8);
                        i29 = 0;
                    } else {
                        iG2 = iG2;
                        i3 = i36;
                        i32 = i37;
                        i31 = iG3;
                    }
                    diVar = diVar2;
                    i6 = i32;
                    i7 = i31;
                }
                int i74 = jx2Var.b;
                if (iG4 == 1701733217) {
                    Pair pairD2 = d(jx2Var, i37, iG3);
                    if (pairD2 != null) {
                        iG4 = ((Integer) pairD2.first).intValue();
                        ly0 ly0VarD2 = ly0Var == 0 ? null : ly0Var.d(((yi4) pairD2.second).b);
                        ((yi4[]) diVar2.c)[i36] = (yi4) pairD2.second;
                        ly0Var2 = ly0VarD2;
                    } else {
                        iG2 = iG2;
                        ly0Var2 = ly0Var;
                    }
                    jx2Var.G(i74);
                } else {
                    iG2 = iG2;
                    ly0Var2 = ly0Var;
                }
                String str17 = "audio/mhm1";
                int i75 = iRound;
                if (iG4 == 1633889587) {
                    str3 = "audio/ac3";
                } else if (iG4 == 1700998451) {
                    str3 = "audio/eac3";
                } else if (iG4 == 1633889588) {
                    str3 = "audio/ac4";
                } else if (iG4 == 1685353315) {
                    str3 = "audio/vnd.dts";
                } else if (iG4 == 1685353320 || iG4 == 1685353324) {
                    str3 = "audio/vnd.dts.hd";
                } else if (iG4 == 1685353317) {
                    str3 = "audio/vnd.dts.hd;profile=lbr";
                } else if (iG4 == 1685353336) {
                    str3 = "audio/vnd.dts.uhd;profile=p2";
                } else if (iG4 == 1935764850) {
                    str3 = "audio/3gpp";
                } else if (iG4 == 1935767394) {
                    str3 = "audio/amr-wb";
                } else if (iG4 == 1936684916) {
                    str3 = "audio/raw";
                    i30 = 2;
                } else if (iG4 == 1953984371) {
                    str3 = "audio/raw";
                    i30 = 268435456;
                } else if (iG4 == 1819304813) {
                    if (i30 == -1) {
                        str3 = "audio/raw";
                        i30 = 2;
                    } else {
                        str3 = "audio/raw";
                    }
                } else if (iG4 == 778924082 || iG4 == 778924083) {
                    str3 = "audio/mpeg";
                } else if (iG4 == 1835557169) {
                    str3 = "audio/mha1";
                } else if (iG4 == 1835560241) {
                    str3 = "audio/mhm1";
                } else if (iG4 == 1634492771) {
                    str3 = "audio/alac";
                } else if (iG4 == 1634492791) {
                    str3 = "audio/g711-alaw";
                } else if (iG4 == 1970037111) {
                    str3 = "audio/g711-mlaw";
                } else if (iG4 == 1332770163) {
                    str3 = "audio/opus";
                } else if (iG4 == 1716281667) {
                    str3 = "audio/flac";
                } else {
                    str3 = iG4 == 1835823201 ? "audio/true-hd" : null;
                }
                i3 = i36;
                i32 = i37;
                int i76 = i75;
                List listQ2 = null;
                String str18 = null;
                bi biVar5 = null;
                while (i74 - i32 < iG3) {
                    jx2Var.G(i74);
                    int iG11 = jx2Var.g();
                    int i77 = iG3;
                    sa6.a(str8, iG11 > 0);
                    int iG12 = jx2Var.g();
                    int i78 = i30;
                    if (iG12 == 1835557187) {
                        jx2Var.G(i74 + 8);
                        jx2Var.H(1);
                        int iU6 = jx2Var.u();
                        jx2Var.H(1);
                        str18 = Objects.equals(str3, str17) ? String.format("mhm1.%02X", Integer.valueOf(iU6)) : String.format("mha1.%02X", Integer.valueOf(iU6));
                        int iA7 = jx2Var.A();
                        byte[] bArr5 = new byte[iA7];
                        str4 = str17;
                        jx2Var.e(0, bArr5, iA7);
                        listQ2 = listQ2 == null ? st1.q(bArr5) : st1.r(bArr5, (byte[]) listQ2.get(0));
                    } else {
                        str4 = str17;
                        if (iG12 == 1835557200) {
                            jx2Var.G(i74 + 8);
                            int iU7 = jx2Var.u();
                            if (iU7 > 0) {
                                byte[] bArr6 = new byte[iU7];
                                jx2Var.e(0, bArr6, iU7);
                                listQ2 = listQ2 == null ? st1.q(bArr6) : st1.r((byte[]) listQ2.get(0), bArr6);
                            }
                        } else {
                            if (iG12 == 1702061171) {
                                i33 = 1702061171;
                            } else if (z && iG12 == 2002876005) {
                                i33 = 1702061171;
                            } else {
                                int[] iArr = kv.b;
                                if (iG12 == 1684103987) {
                                    jx2Var.G(i74 + 8);
                                    String string = Integer.toString(i);
                                    j70 j70Var2 = new j70();
                                    j70Var2.p(jx2Var);
                                    str3 = str3;
                                    int i79 = iArr[j70Var2.i(2)];
                                    j70Var2.t(8);
                                    int i80 = kv.d[j70Var2.i(3)];
                                    int i81 = j70Var2.i(1) != 0 ? i80 + 1 : i80;
                                    list = listQ2;
                                    int i82 = kv.e[j70Var2.i(5)] * 1000;
                                    j70Var2.c();
                                    jx2Var.G(j70Var2.f());
                                    lc1 lc1Var2 = new lc1();
                                    lc1Var2.a = string;
                                    lc1Var2.l = nl2.n("audio/ac3");
                                    lc1Var2.z = i81;
                                    lc1Var2.A = i79;
                                    lc1Var2.p = ly0Var2;
                                    lc1Var2.d = str;
                                    lc1Var2.g = i82;
                                    lc1Var2.h = i82;
                                    diVar2.d = new mc1(lc1Var2);
                                    str18 = str18;
                                    str5 = str8;
                                } else {
                                    list = listQ2;
                                    str3 = str3;
                                    if (iG12 == 1684366131) {
                                        jx2Var.G(i74 + 8);
                                        String string2 = Integer.toString(i);
                                        j70 j70Var3 = new j70();
                                        j70Var3.p(jx2Var);
                                        int i83 = j70Var3.i(13) * 1000;
                                        j70Var3.t(3);
                                        int i84 = iArr[j70Var3.i(2)];
                                        j70Var3.t(10);
                                        int i85 = kv.d[j70Var3.i(3)];
                                        if (j70Var3.i(1) != 0) {
                                            i85++;
                                        }
                                        j70Var3.t(3);
                                        int i86 = j70Var3.i(i28);
                                        j70Var3.t(1);
                                        if (i86 > 0) {
                                            j70Var3.t(6);
                                            if (j70Var3.i(1) != 0) {
                                                i85 += 2;
                                            }
                                            j70Var3.t(1);
                                        }
                                        int i87 = i85;
                                        str5 = str8;
                                        if (j70Var3.b() > 7) {
                                            j70Var3.t(7);
                                            if (j70Var3.i(1) != 0) {
                                                str7 = "audio/eac3-joc";
                                            } else {
                                                str7 = "audio/eac3";
                                            }
                                        } else {
                                            str7 = "audio/eac3";
                                        }
                                        j70Var3.c();
                                        jx2Var.G(j70Var3.f());
                                        lc1 lc1Var3 = new lc1();
                                        lc1Var3.a = string2;
                                        lc1Var3.l = nl2.n(str7);
                                        lc1Var3.z = i87;
                                        lc1Var3.A = i84;
                                        lc1Var3.p = ly0Var2;
                                        lc1Var3.d = str;
                                        lc1Var3.h = i83;
                                        diVar2.d = new mc1(lc1Var3);
                                    } else {
                                        str18 = str18;
                                        str5 = str8;
                                        if (iG12 == 1684103988) {
                                            jx2Var.G(i74 + 8);
                                            String string3 = Integer.toString(i);
                                            jx2Var.H(1);
                                            int i88 = ((jx2Var.u() & 32) >> 5) == 1 ? 48000 : 44100;
                                            lc1 lc1Var4 = new lc1();
                                            lc1Var4.a = string3;
                                            lc1Var4.l = nl2.n("audio/ac4");
                                            lc1Var4.z = 2;
                                            lc1Var4.A = i88;
                                            lc1Var4.p = ly0Var2;
                                            lc1Var4.d = str;
                                            diVar2.d = new mc1(lc1Var4);
                                        } else if (iG12 != 1684892784) {
                                            if (iG12 == 1684305011 || iG12 == 1969517683) {
                                                lc1 lc1Var5 = new lc1();
                                                lc1Var5.a = Integer.toString(i);
                                                lc1Var5.l = nl2.n(str3);
                                                lc1Var5.z = iA;
                                                lc1Var5.A = i76;
                                                lc1Var5.p = ly0Var2;
                                                lc1Var5.d = str;
                                                diVar2.d = new mc1(lc1Var5);
                                            } else if (iG12 == 1682927731) {
                                                int i89 = iG11 - 8;
                                                byte[] bArr7 = a;
                                                byte[] bArrCopyOf = Arrays.copyOf(bArr7, bArr7.length + i89);
                                                jx2Var.G(i74 + 8);
                                                jx2Var.e(bArr7.length, bArrCopyOf, i89);
                                                listQ2 = i16.a(bArrCopyOf);
                                            } else {
                                                if (iG12 == 1684425825) {
                                                    byte[] bArr8 = new byte[iG11 - 8];
                                                    bArr8[0] = 102;
                                                    bArr8[1] = 76;
                                                    bArr8[2] = 97;
                                                    bArr8[3] = 67;
                                                    jx2Var.G(i74 + 12);
                                                    jx2Var.e(4, bArr8, iG11 - 12);
                                                    listQ2 = st1.q(bArr8);
                                                } else if (iG12 == 1634492771) {
                                                    int i90 = iG11 - 12;
                                                    byte[] bArr9 = new byte[i90];
                                                    jx2Var.G(i74 + 12);
                                                    jx2Var.e(0, bArr9, i90);
                                                    jx2 jx2Var2 = new jx2(bArr9);
                                                    jx2Var2.G(9);
                                                    int iU8 = jx2Var2.u();
                                                    jx2Var2.G(20);
                                                    Pair pairCreate = Pair.create(Integer.valueOf(jx2Var2.y()), Integer.valueOf(iU8));
                                                    int iIntValue = ((Integer) pairCreate.first).intValue();
                                                    iA = ((Integer) pairCreate.second).intValue();
                                                    listQ2 = st1.q(bArr9);
                                                    i76 = iIntValue;
                                                }
                                                str3 = str3;
                                                str5 = str5;
                                                str18 = str18;
                                            }
                                            listQ2 = list;
                                            str3 = str3;
                                            str5 = str5;
                                            str18 = str18;
                                        } else {
                                            if (i29 <= 0) {
                                                throw nx2.a(null, "Invalid sample rate for Dolby TrueHD MLP stream: " + i29);
                                            }
                                            i76 = i29;
                                            listQ2 = list;
                                            iA = 2;
                                        }
                                        i35 = iG11;
                                    }
                                }
                                listQ2 = list;
                                str3 = str3;
                                str5 = str5;
                                str18 = str18;
                                i35 = iG11;
                            }
                            if (iG12 != i33) {
                                int i91 = jx2Var.b;
                                sa6.a(null, i91 >= i74);
                                i34 = i91;
                                while (true) {
                                    if (i34 - i74 >= iG11) {
                                        str5 = str8;
                                        i34 = -1;
                                        break;
                                    }
                                    jx2Var.G(i34);
                                    int iG13 = jx2Var.g();
                                    str5 = str8;
                                    sa6.a(str5, iG13 > 0);
                                    if (jx2Var.g() == 1702061171) {
                                        break;
                                    }
                                    i34 += iG13;
                                    str8 = str5;
                                }
                            } else {
                                i34 = i74;
                                str5 = str8;
                            }
                            if (i34 != -1) {
                                bi biVarA2 = a(i34, jx2Var);
                                str3 = (String) biVarA2.T;
                                byte[] bArr10 = (byte[]) biVarA2.U;
                                if (bArr10 != null) {
                                    if ("audio/vorbis".equals(str3)) {
                                        jx2 jx2Var3 = new jx2(bArr10);
                                        jx2Var3.H(1);
                                        int i92 = 0;
                                        while (true) {
                                            if (jx2Var3.a() <= 0) {
                                                biVar2 = biVarA2;
                                                break;
                                            }
                                            biVar2 = biVarA2;
                                            if ((jx2Var3.a[jx2Var3.b] & 255) != 255) {
                                                break;
                                            }
                                            i92 += 255;
                                            jx2Var3.H(1);
                                            biVarA2 = biVar2;
                                        }
                                        int iU9 = jx2Var3.u() + i92;
                                        int i93 = 0;
                                        while (true) {
                                            if (jx2Var3.a() <= 0) {
                                                i35 = iG11;
                                                break;
                                            }
                                            i35 = iG11;
                                            if ((jx2Var3.a[jx2Var3.b] & 255) != 255) {
                                                break;
                                            }
                                            i93 += 255;
                                            jx2Var3.H(1);
                                            iG11 = i35;
                                        }
                                        int iU10 = jx2Var3.u() + i93;
                                        byte[] bArr11 = new byte[iU9];
                                        int i94 = jx2Var3.b;
                                        System.arraycopy(bArr10, i94, bArr11, 0, iU9);
                                        int i95 = i94 + iU9 + iU10;
                                        int length = bArr10.length - i95;
                                        byte[] bArr12 = new byte[length];
                                        System.arraycopy(bArr10, i95, bArr12, 0, length);
                                        listQ2 = st1.r(bArr11, bArr12);
                                    } else {
                                        i35 = iG11;
                                        if ("audio/mp4a-latm".equals(str3)) {
                                            f fVarE = s55.e(bArr10);
                                            i76 = fVarE.b;
                                            iA = fVarE.c;
                                            str6 = fVarE.a;
                                        } else {
                                            str6 = str18;
                                        }
                                        str3 = str3;
                                        biVar = biVarA2;
                                        str18 = str6;
                                        listQ2 = st1.q(bArr10);
                                    }
                                    biVar5 = biVar;
                                } else {
                                    biVar2 = biVarA2;
                                    i35 = iG11;
                                    listQ2 = listQ2;
                                }
                                biVar = biVar2;
                            } else {
                                i35 = iG11;
                                listQ2 = listQ2;
                                biVar = biVar5;
                                str3 = str3;
                            }
                            str18 = str18;
                            biVar5 = biVar;
                        }
                        i74 += i35;
                        str8 = str5;
                        iG3 = i77;
                        i30 = i78;
                        str17 = str4;
                        i28 = 4;
                    }
                    i35 = iG11;
                    str5 = str8;
                    i74 += i35;
                    str8 = str5;
                    iG3 = i77;
                    i30 = i78;
                    str17 = str4;
                    i28 = 4;
                }
                List list3 = listQ2;
                String str19 = str3;
                String str20 = str18;
                i31 = iG3;
                int i96 = i30;
                if (((mc1) diVar2.d) == null && str19 != null) {
                    lc1 lc1Var6 = new lc1();
                    lc1Var6.a = Integer.toString(i);
                    lc1Var6.l = nl2.n(str19);
                    lc1Var6.i = str20;
                    lc1Var6.z = iA;
                    lc1Var6.A = i76;
                    lc1Var6.B = i96;
                    lc1Var6.o = list3;
                    lc1Var6.p = ly0Var2;
                    lc1Var6.d = str;
                    if (biVar5 != null) {
                        bi biVar6 = biVar5;
                        lc1Var6.g = ex2.h(biVar6.R);
                        lc1Var6.h = ex2.h(biVar6.S);
                    }
                    diVar2.d = new mc1(lc1Var6);
                }
                diVar = diVar2;
                i6 = i32;
                i7 = i31;
            } else {
                if (iG4 == 1414810956 || iG4 == 1954034535 || iG4 == 2004251764 || iG4 == 1937010800 || iG4 == 1664495672) {
                    jx2Var.G(i37 + 16);
                    String str21 = "application/ttml+xml";
                    long j2 = Long.MAX_VALUE;
                    if (iG4 == 1414810956) {
                        j = j2;
                        dj3VarQ = null;
                    } else if (iG4 == 1954034535) {
                        int i97 = iG3 - 16;
                        byte[] bArr13 = new byte[i97];
                        jx2Var.e(0, bArr13, i97);
                        dj3VarQ = st1.q(bArr13);
                        str21 = "application/x-quicktime-tx3g";
                        j = Long.MAX_VALUE;
                    } else {
                        if (iG4 == 2004251764) {
                            str21 = "application/x-mp4-vtt";
                        } else if (iG4 == 1937010800) {
                            j2 = 0;
                        } else {
                            if (iG4 != 1664495672) {
                                throw new IllegalStateException();
                            }
                            diVar2.b = 1;
                            str21 = "application/x-mp4-cea-608";
                        }
                        j = j2;
                        dj3VarQ = null;
                    }
                    lc1 lc1Var7 = new lc1();
                    lc1Var7.a = Integer.toString(i);
                    lc1Var7.l = nl2.n(str21);
                    lc1Var7.d = str;
                    lc1Var7.q = j;
                    lc1Var7.o = dj3VarQ;
                    diVar2.d = new mc1(lc1Var7);
                } else if (iG4 == 1835365492) {
                    jx2Var.G(i37 + 16);
                    if (iG4 == 1835365492) {
                        jx2Var.p();
                        String strP = jx2Var.p();
                        if (strP != null) {
                            lc1 lc1Var8 = new lc1();
                            lc1Var8.a = Integer.toString(i);
                            lc1Var8.l = nl2.n(strP);
                            diVar2.d = new mc1(lc1Var8);
                        }
                    }
                } else if (iG4 == 1667329389) {
                    lc1 lc1Var9 = new lc1();
                    lc1Var9.a = Integer.toString(i);
                    lc1Var9.l = nl2.n("application/x-camera-motion");
                    diVar2.d = new mc1(lc1Var9);
                }
                iG2 = iG2;
                diVar = diVar2;
                i3 = i36;
                i6 = i37;
                i7 = iG3;
            }
            jx2Var.G(i6 + i7);
            i36 = i3 + 1;
            diVar2 = diVar;
            iG2 = iG2;
        }
        return diVar2;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0277  */
    /* JADX WARN: Code duplicated, block: B:125:0x0285  */
    /* JADX WARN: Code duplicated, block: B:126:0x0289  */
    /* JADX WARN: Code duplicated, block: B:130:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:138:0x0304  */
    /* JADX WARN: Code duplicated, block: B:140:0x0323  */
    /* JADX WARN: Code duplicated, block: B:142:0x032c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0338  */
    /* JADX WARN: Code duplicated, block: B:146:0x035c  */
    /* JADX WARN: Code duplicated, block: B:147:0x035f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0369  */
    /* JADX WARN: Code duplicated, block: B:151:0x036c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0389  */
    /* JADX WARN: Code duplicated, block: B:155:0x0391  */
    /* JADX WARN: Code duplicated, block: B:157:0x0395  */
    /* JADX WARN: Code duplicated, block: B:159:0x039e  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:162:0x03af  */
    /* JADX WARN: Code duplicated, block: B:165:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:188:0x049e  */
    /* JADX WARN: Code duplicated, block: B:190:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:192:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:194:0x04d9 A[LOOP:11: B:191:0x04d1->B:194:0x04d9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x050d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0511 A[ADDED_TO_REGION, LOOP:12: B:201:0x0511->B:203:0x0515, LOOP_START, PHI: r7 r9 r17
  0x0511: PHI (r7v24 int) = (r7v21 int), (r7v26 int) binds: [B:200:0x050f, B:203:0x0515] A[DONT_GENERATE, DONT_INLINE]
  0x0511: PHI (r9v29 int) = (r9v26 int), (r9v30 int) binds: [B:200:0x050f, B:203:0x0515] A[DONT_GENERATE, DONT_INLINE]
  0x0511: PHI (r17v19 int) = (r17v11 int), (r17v20 int) binds: [B:200:0x050f, B:203:0x0515] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:202:0x0513 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:207:0x052c  */
    /* JADX WARN: Code duplicated, block: B:210:0x0536  */
    /* JADX WARN: Code duplicated, block: B:211:0x0538  */
    /* JADX WARN: Code duplicated, block: B:214:0x053d  */
    /* JADX WARN: Code duplicated, block: B:216:0x0545  */
    /* JADX WARN: Code duplicated, block: B:219:0x0555 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x057c A[DONT_INVERT, LOOP:13: B:225:0x057c->B:229:0x0586, LOOP_START, PHI: r17
  0x057c: PHI (r17v16 int) = (r17v11 int), (r17v17 int) binds: [B:224:0x057a, B:229:0x0586] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:226:0x057e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0586 A[LOOP:13: B:225:0x057c->B:229:0x0586, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:230:0x058c A[EDGE_INSN: B:230:0x058c->B:231:0x058d BREAK  A[LOOP:13: B:225:0x057c->B:229:0x0586]] */
    /* JADX WARN: Code duplicated, block: B:232:0x058f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:239:0x059f  */
    /* JADX WARN: Code duplicated, block: B:241:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:242:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:247:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:249:0x0608  */
    /* JADX WARN: Code duplicated, block: B:251:0x0611  */
    /* JADX WARN: Code duplicated, block: B:253:0x0615  */
    /* JADX WARN: Code duplicated, block: B:257:0x064a  */
    /* JADX WARN: Code duplicated, block: B:264:0x065c  */
    /* JADX WARN: Code duplicated, block: B:266:0x065f  */
    /* JADX WARN: Code duplicated, block: B:268:0x0683  */
    /* JADX WARN: Code duplicated, block: B:272:0x068b  */
    /* JADX WARN: Code duplicated, block: B:277:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:280:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:282:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:285:0x06d3 A[LOOP:5: B:283:0x06d0->B:285:0x06d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:288:0x0703  */
    /* JADX WARN: Code duplicated, block: B:289:0x0704 A[PHI: r9
  0x0704: PHI (r9v34 int) = (r9v33 int), (r9v43 int) binds: [B:279:0x06c1, B:288:0x0703] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:291:0x070a  */
    /* JADX WARN: Code duplicated, block: B:292:0x070c  */
    /* JADX WARN: Code duplicated, block: B:296:0x071f  */
    /* JADX WARN: Code duplicated, block: B:298:0x0729  */
    /* JADX WARN: Code duplicated, block: B:301:0x0754  */
    /* JADX WARN: Code duplicated, block: B:306:0x0764  */
    /* JADX WARN: Code duplicated, block: B:307:0x0766  */
    /* JADX WARN: Code duplicated, block: B:309:0x076d  */
    /* JADX WARN: Code duplicated, block: B:313:0x077e  */
    /* JADX WARN: Code duplicated, block: B:314:0x0780  */
    /* JADX WARN: Code duplicated, block: B:317:0x0785  */
    /* JADX WARN: Code duplicated, block: B:318:0x0788  */
    /* JADX WARN: Code duplicated, block: B:320:0x078b  */
    /* JADX WARN: Code duplicated, block: B:321:0x078e  */
    /* JADX WARN: Code duplicated, block: B:323:0x0791  */
    /* JADX WARN: Code duplicated, block: B:325:0x0795  */
    /* JADX WARN: Code duplicated, block: B:326:0x0798  */
    /* JADX WARN: Code duplicated, block: B:330:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:332:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:335:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:337:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:338:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:340:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:341:0x07f9  */
    /* JADX WARN: Code duplicated, block: B:344:0x0803  */
    /* JADX WARN: Code duplicated, block: B:359:0x0864 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x085c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x075f A[ADDED_TO_REGION, EDGE_INSN: B:372:0x075f->B:304:0x075f BREAK  A[LOOP:7: B:299:0x074e->B:303:0x0759], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x0809 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0571 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x0562 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x04ea A[EDGE_INSN: B:384:0x04ea->B:195:0x04ea BREAK  A[LOOP:11: B:191:0x04d1->B:194:0x04d9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x058c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x0584 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0135  */
    /* JADX WARN: Code duplicated, block: B:80:0x0138  */
    /* JADX WARN: Code duplicated, block: B:83:0x0146  */
    /* JADX WARN: Code duplicated, block: B:85:0x014c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0187  */
    /* JADX WARN: Code duplicated, block: B:89:0x018a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0195  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d6  */
    public static ArrayList f(xh xhVar, ug1 ug1Var, long j, ly0 ly0Var, boolean z, boolean z2, nf1 nf1Var) {
        int i;
        long jY;
        long jW;
        int i2;
        int i3;
        int i4;
        long j2;
        long j3;
        long j4;
        int iT;
        int i5;
        int i6;
        Pair pairCreate;
        yh yhVarY;
        di diVarE;
        int i7;
        long[] jArr;
        long[] jArr2;
        xi4 xi4Var;
        xh xhVarX;
        Pair pairCreate2;
        xi4 xi4Var2;
        mc1 mc1Var;
        xh xhVarX2;
        yh yhVarY2;
        yh yhVarY3;
        ci eiVar;
        int iB;
        yh yhVarY4;
        boolean z3;
        yh yhVarY5;
        jx2 jx2Var;
        yh yhVarY6;
        jx2 jx2Var2;
        ai aiVar;
        int iY;
        int iY2;
        int iY3;
        int iY4;
        int iY5;
        int iY6;
        int iA;
        ci ciVar;
        int i8;
        long j5;
        int i9;
        int i10;
        long[] jArr3;
        long[] jArr4;
        int i11;
        long[] jArr5;
        int[] iArr;
        long[] jArr6;
        int[] iArrCopyOf;
        int iY7;
        int i12;
        jx2 jx2Var3;
        int i13;
        int iY8;
        int iG;
        long j6;
        long j7;
        int i14;
        int i15;
        int i16;
        int i17;
        int iG2;
        int i18;
        int i19;
        long[] jArrCopyOf;
        int i20;
        boolean z4;
        String str;
        int i21;
        long j8;
        long[] jArr7;
        int[] iArr2;
        long[] jArr8;
        int[] iArr3;
        boolean zA;
        int i22;
        int iY9;
        int iC;
        int i23;
        RoundingMode roundingMode;
        long jY2;
        long[] jArr9;
        long[] jArr10;
        int i24;
        int i25;
        int[] iArr4;
        int[] iArr5;
        boolean z5;
        int[] iArr6;
        int[] iArr7;
        int i26;
        boolean z6;
        int i27;
        int i28;
        int[] iArr8;
        int[] iArr9;
        boolean z7;
        boolean z8;
        long[] jArr11;
        int[] iArr10;
        int[] iArr11;
        long[] jArr12;
        int i29;
        int i30;
        long j9;
        ej4 ej4Var;
        long j10;
        int i31;
        boolean z9;
        int i32;
        long[] jArr13;
        long jY3;
        boolean z10;
        long j11;
        int[] iArr12;
        long j12;
        int[] iArr13;
        int i33;
        int i34;
        int i35;
        int i36;
        boolean z11;
        long j13;
        int i37;
        long j14;
        long jY4;
        long j15;
        boolean z12;
        long jY5;
        long jY6;
        xh xhVar2 = xhVar;
        ArrayList arrayList = xhVar2.V;
        ArrayList arrayList2 = new ArrayList();
        int i38 = 0;
        while (i38 < arrayList.size()) {
            xh xhVar3 = (xh) arrayList.get(i38);
            if (xhVar3.S != 1953653099) {
                arrayList = arrayList;
            } else {
                yh yhVarY7 = xhVar2.y(1836476516);
                yhVarY7.getClass();
                xh xhVarX3 = xhVar3.x(1835297121);
                xhVarX3.getClass();
                yh yhVarY8 = xhVarX3.y(1751411826);
                yhVarY8.getClass();
                jx2 jx2Var4 = yhVarY8.T;
                jx2Var4.G(16);
                int iG3 = jx2Var4.g();
                if (iG3 == 1936684398) {
                    i = 1;
                } else if (iG3 == 1986618469) {
                    i = 2;
                } else if (iG3 == 1952807028 || iG3 == 1935832172 || iG3 == 1937072756 || iG3 == 1668047728) {
                    i = 3;
                } else {
                    i = iG3 == 1835365473 ? 5 : -1;
                }
                long j16 = 0;
                if (i == -1) {
                    arrayList = arrayList;
                } else {
                    yh yhVarY9 = xhVar3.y(1953196132);
                    yhVarY9.getClass();
                    jx2 jx2Var5 = yhVarY9.T;
                    jx2Var5.G(8);
                    int iT2 = zh.t(jx2Var5.g());
                    jx2Var5.H(iT2 != 0 ? 16 : 8);
                    int iG4 = jx2Var5.g();
                    jx2Var5.H(4);
                    int i39 = jx2Var5.b;
                    int i40 = iT2 == 0 ? 4 : 8;
                    int i41 = 0;
                    while (true) {
                        jY = -9223372036854775807L;
                        if (i41 >= i40) {
                            jx2Var5.H(i40);
                        } else {
                            if (jx2Var5.a[i39 + i41] != -1) {
                                jW = iT2 == 0 ? jx2Var5.w() : jx2Var5.z();
                                if (jW != 0) {
                                    break;
                                }
                                break;
                            }
                            i41++;
                        }
                        jW = -9223372036854775807L;
                        break;
                    }
                    jx2Var5.H(16);
                    int iG5 = jx2Var5.g();
                    int iG6 = jx2Var5.g();
                    jx2Var5.H(4);
                    int iG7 = jx2Var5.g();
                    int iG8 = jx2Var5.g();
                    if (iG5 == 0 && iG6 == 65536) {
                        i2 = -65536;
                        if (iG7 == -65536 && iG8 == 0) {
                            i4 = 90;
                        }
                        i3 = i4;
                        if (j == jY) {
                            j2 = jW;
                        } else {
                            j2 = j;
                        }
                        j3 = c(yhVarY7.T).T;
                        if (j2 == jY) {
                            j4 = j3;
                        } else {
                            int i42 = lw4.a;
                            j4 = j3;
                            jY = lw4.Y(j2, 1000000L, j4, RoundingMode.FLOOR);
                        }
                        xh xhVarX4 = xhVarX3.x(1835626086);
                        xhVarX4.getClass();
                        xh xhVarX5 = xhVarX4.x(1937007212);
                        xhVarX5.getClass();
                        yh yhVarY10 = xhVarX3.y(1835296868);
                        yhVarY10.getClass();
                        jx2 jx2Var6 = yhVarY10.T;
                        jx2Var6.G(8);
                        iT = zh.t(jx2Var6.g());
                        if (iT == 0) {
                            i5 = 8;
                        } else {
                            i5 = 16;
                        }
                        jx2Var6.H(i5);
                        long jW2 = jx2Var6.w();
                        if (iT == 0) {
                            i6 = 4;
                        } else {
                            i6 = 8;
                        }
                        jx2Var6.H(i6);
                        int iA2 = jx2Var6.A();
                        pairCreate = Pair.create(Long.valueOf(jW2), "" + ((char) (((iA2 >> 10) & 31) + 96)) + ((char) (((iA2 >> 5) & 31) + 96)) + ((char) ((iA2 & 31) + 96)));
                        yhVarY = xhVarX5.y(1937011556);
                        if (yhVarY != null) {
                            throw nx2.a(null, "Malformed sample table (stbl) missing sample description (stsd)");
                        }
                        diVarE = e(yhVarY.T, iG4, i3, (String) pairCreate.second, ly0Var, z2);
                        if (!z || (xhVarX = xhVar3.x(1701082227)) == null) {
                            arrayList = arrayList;
                            i7 = i;
                        } else {
                            yh yhVarY11 = xhVarX.y(1701606260);
                            if (yhVarY11 == null) {
                                i7 = i;
                                pairCreate2 = null;
                            } else {
                                jx2 jx2Var7 = yhVarY11.T;
                                jx2Var7.G(8);
                                int iT3 = zh.t(jx2Var7.g());
                                int iY10 = jx2Var7.y();
                                long[] jArr14 = new long[iY10];
                                long[] jArr15 = new long[iY10];
                                int i43 = 0;
                                while (i43 < iY10) {
                                    int i44 = i43;
                                    jArr14[i44] = iT3 == 1 ? jx2Var7.z() : jx2Var7.w();
                                    jArr15[i44] = iT3 == 1 ? jx2Var7.o() : jx2Var7.g();
                                    if (jx2Var7.r() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    jx2Var7.H(2);
                                    i43 = i44 + 1;
                                    iT3 = iT3;
                                    i = i;
                                }
                                i7 = i;
                                pairCreate2 = Pair.create(jArr14, jArr15);
                            }
                            if (pairCreate2 != null) {
                                long[] jArr16 = (long[]) pairCreate2.first;
                                jArr2 = (long[]) pairCreate2.second;
                                jArr = jArr16;
                            }
                            if (((mc1) diVarE.d) != null) {
                                nf1Var = nf1Var;
                                xi4Var = new xi4(iG4, i7, ((Long) pairCreate.first).longValue(), j4, jY, (mc1) diVarE.d, diVarE.b, (yi4[]) diVarE.c, diVarE.a, jArr, jArr2);
                            }
                            xi4Var2 = (xi4) nf1Var.apply(xi4Var);
                            if (xi4Var2 == null) {
                                mc1Var = xi4Var2.f;
                                xh xhVarX6 = xhVar3.x(1835297121);
                                xhVarX6.getClass();
                                xh xhVarX7 = xhVarX6.x(1835626086);
                                xhVarX7.getClass();
                                xhVarX2 = xhVarX7.x(1937007212);
                                xhVarX2.getClass();
                                yhVarY2 = xhVarX2.y(1937011578);
                                if (yhVarY2 != null) {
                                    eiVar = new lt2(yhVarY2, mc1Var);
                                } else {
                                    yhVarY3 = xhVarX2.y(1937013298);
                                    if (yhVarY3 != null) {
                                        throw nx2.a(null, "Track has no sample table size information");
                                    }
                                    eiVar = new ei(yhVarY3);
                                }
                                iB = eiVar.b();
                                if (iB == 0) {
                                    ej4Var = new ej4(xi4Var2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                                    i9 = i38;
                                } else {
                                    yhVarY4 = xhVarX2.y(1937007471);
                                    if (yhVarY4 == null) {
                                        yhVarY4 = xhVarX2.y(1668232756);
                                        yhVarY4.getClass();
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    jx2 jx2Var8 = yhVarY4.T;
                                    yh yhVarY12 = xhVarX2.y(1937011555);
                                    yhVarY12.getClass();
                                    jx2 jx2Var9 = yhVarY12.T;
                                    yh yhVarY13 = xhVarX2.y(1937011827);
                                    yhVarY13.getClass();
                                    jx2 jx2Var10 = yhVarY13.T;
                                    yhVarY5 = xhVarX2.y(1937011571);
                                    if (yhVarY5 != null) {
                                        jx2Var = yhVarY5.T;
                                    } else {
                                        jx2Var = null;
                                    }
                                    yhVarY6 = xhVarX2.y(1668576371);
                                    if (yhVarY6 != null) {
                                        jx2Var2 = yhVarY6.T;
                                    } else {
                                        jx2Var2 = null;
                                    }
                                    aiVar = new ai(jx2Var9, jx2Var8, z3);
                                    jx2Var10.G(12);
                                    iY = jx2Var10.y() - 1;
                                    iY2 = jx2Var10.y();
                                    iY3 = jx2Var10.y();
                                    if (jx2Var2 != null) {
                                        jx2Var2.G(12);
                                        iY4 = jx2Var2.y();
                                    } else {
                                        iY4 = 0;
                                    }
                                    if (jx2Var != null) {
                                        jx2Var.G(12);
                                        iY5 = jx2Var.y();
                                        if (iY5 > 0) {
                                            iY6 = jx2Var.y() - 1;
                                            jx2Var2 = jx2Var2;
                                        } else {
                                            jx2Var = null;
                                        }
                                        iA = eiVar.a();
                                        ciVar = eiVar;
                                        i8 = iY5;
                                        j5 = xi4Var2.c;
                                        i9 = i38;
                                        i10 = xi4Var2.b;
                                        jArr3 = xi4Var2.i;
                                        jArr4 = xi4Var2.h;
                                        String str2 = mc1Var.m;
                                        i11 = mc1Var.B;
                                        if (iA == -1 && (("audio/raw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/g711-alaw".equals(str2)) && iY == 0 && iY4 == 0 && i8 == 0)) {
                                            int i45 = aiVar.a;
                                            long[] jArr17 = new long[i45];
                                            int[] iArr14 = new int[i45];
                                            while (aiVar.a()) {
                                                int i46 = aiVar.b;
                                                long[] jArr18 = jArr17;
                                                int[] iArr15 = iArr14;
                                                jArr18[i46] = aiVar.d;
                                                iArr15[i46] = aiVar.c;
                                                jArr17 = jArr18;
                                                iArr14 = iArr15;
                                            }
                                            long[] jArr19 = jArr17;
                                            int[] iArr16 = iArr14;
                                            long j17 = iY3;
                                            int i47 = 8192 / iA;
                                            int i48 = 0;
                                            int iF = 0;
                                            while (i48 < i45) {
                                                iF += lw4.f(iArr16[i48], i47);
                                                i48++;
                                                iA = iA;
                                            }
                                            int i49 = iA;
                                            long[] jArr20 = new long[iF];
                                            int[] iArr17 = new int[iF];
                                            long[] jArr21 = new long[iF];
                                            int[] iArr18 = new int[iF];
                                            int i50 = 0;
                                            int i51 = 0;
                                            int i52 = 0;
                                            int i53 = 0;
                                            while (i50 < i45) {
                                                int i54 = iArr16[i50];
                                                long j18 = jArr19[i50];
                                                int i55 = i50;
                                                int i56 = i54;
                                                while (i56 > 0) {
                                                    int iMin = Math.min(i47, i56);
                                                    jArr20[i53] = j18;
                                                    int i57 = i47;
                                                    int i58 = i49 * iMin;
                                                    iArr17[i53] = i58;
                                                    int iMax = Math.max(i52, i58);
                                                    int[] iArr19 = iArr17;
                                                    jArr21[i53] = ((long) i51) * j17;
                                                    iArr18[i53] = 1;
                                                    j18 += (long) iArr19[i53];
                                                    i51 += iMin;
                                                    i56 -= iMin;
                                                    i53++;
                                                    iArr17 = iArr19;
                                                    i47 = i57;
                                                    i52 = iMax;
                                                }
                                                i50 = i55 + 1;
                                                i47 = i47;
                                            }
                                            iArr3 = iArr17;
                                            j8 = ((long) i51) * j17;
                                            i21 = i52;
                                            jArr7 = jArr21;
                                            iArr2 = iArr18;
                                            jArr8 = jArr20;
                                        } else {
                                            jArr5 = new long[iB];
                                            iArr = new int[iB];
                                            jArr6 = new long[iB];
                                            iArrCopyOf = new int[iB];
                                            iY7 = iY6;
                                            i12 = iY4;
                                            jx2Var3 = jx2Var;
                                            i13 = i8;
                                            iY8 = iY2;
                                            iG = iY3;
                                            j6 = 0;
                                            j7 = 0;
                                            i14 = 0;
                                            i15 = 0;
                                            i16 = 0;
                                            i17 = iY;
                                            iG2 = 0;
                                            i18 = 0;
                                            while (true) {
                                                if (i18 >= iB) {
                                                    i19 = i14;
                                                    jArrCopyOf = jArr5;
                                                    break;
                                                }
                                                zA = true;
                                                while (i16 == 0) {
                                                    zA = aiVar.a();
                                                    if (!zA) {
                                                        break;
                                                    }
                                                    j7 = aiVar.d;
                                                    i16 = aiVar.c;
                                                    iB = iB;
                                                    i14 = i14;
                                                }
                                                i22 = iB;
                                                i19 = i14;
                                                if (!zA) {
                                                    qi5.g("Unexpected end of chunk data");
                                                    jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                                    int[] iArrCopyOf2 = Arrays.copyOf(iArr, i18);
                                                    long[] jArrCopyOf2 = Arrays.copyOf(jArr6, i18);
                                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                                    iArr = iArrCopyOf2;
                                                    jArr6 = jArrCopyOf2;
                                                    iB = i18;
                                                    break;
                                                }
                                                iY9 = i19;
                                                if (jx2Var2 != null) {
                                                    while (iY9 == 0 && i12 > 0) {
                                                        iY9 = jx2Var2.y();
                                                        iG2 = jx2Var2.g();
                                                        i12--;
                                                    }
                                                    iY9--;
                                                }
                                                jArr5[i18] = j7;
                                                iC = ciVar.c();
                                                iArr[i18] = iC;
                                                if (iC > i15) {
                                                    i15 = iC;
                                                }
                                                int i59 = iY9;
                                                jArr6[i18] = j6 + ((long) iG2);
                                                if (jx2Var3 == null) {
                                                    i23 = 1;
                                                } else {
                                                    i23 = 0;
                                                }
                                                iArrCopyOf[i18] = i23;
                                                if (i18 == iY7) {
                                                    iArrCopyOf[i18] = 1;
                                                    i13--;
                                                    if (i13 > 0) {
                                                        jx2Var3.getClass();
                                                        iY7 = jx2Var3.y() - 1;
                                                    }
                                                }
                                                j6 += (long) iG;
                                                iY8--;
                                                if (iY8 != 0 && i17 > 0) {
                                                    iY8 = jx2Var10.y();
                                                    i17--;
                                                    iG = jx2Var10.g();
                                                }
                                                j7 += (long) iArr[i18];
                                                i16--;
                                                i18++;
                                                i14 = i59;
                                                iB = i22;
                                            }
                                            int[] iArr20 = iArrCopyOf;
                                            i20 = i16;
                                            long j19 = j6 + ((long) iG2);
                                            if (jx2Var2 == null) {
                                                z4 = true;
                                                break;
                                            }
                                            while (true) {
                                                if (i12 <= 0) {
                                                    z4 = true;
                                                    break;
                                                }
                                                if (jx2Var2.y() != 0) {
                                                    z4 = false;
                                                    break;
                                                }
                                                jx2Var2.g();
                                                i12--;
                                            }
                                            if (i13 == 0 || iY8 != 0 || i20 != 0 || i17 != 0 || i19 != 0 || !z4) {
                                                StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                                sc0.t(sb, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                                sc0.t(sb, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                                sb.append(i17);
                                                sb.append(", remainingSamplesAtTimestampOffset ");
                                                sb.append(i19);
                                                if (z4) {
                                                    str = "";
                                                } else {
                                                    str = ", ctts invalid";
                                                }
                                                sb.append(str);
                                                qi5.g(sb.toString());
                                            }
                                            i21 = i15;
                                            j8 = j19;
                                            jArr7 = jArr6;
                                            iArr2 = iArr20;
                                            jArr8 = jArrCopyOf;
                                            iArr3 = iArr;
                                        }
                                        long j20 = xi4Var2.c;
                                        int i60 = lw4.a;
                                        roundingMode = RoundingMode.FLOOR;
                                        jY2 = lw4.Y(j8, 1000000L, j20, roundingMode);
                                        if (jArr4 == 0) {
                                            lw4.X(jArr7, j5);
                                            ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr7, iArr2, jY2);
                                        } else {
                                            jArr9 = jArr7;
                                            jArr10 = jArr4;
                                            if (jArr10.length == 1) {
                                                i24 = i10;
                                                if (i24 == 1 && jArr9.length >= 2) {
                                                    jArr3.getClass();
                                                    j14 = jArr3[0];
                                                    jY4 = lw4.Y(jArr10[0], xi4Var2.c, xi4Var2.d, roundingMode) + j14;
                                                    int length = jArr9.length - 1;
                                                    int iH = lw4.h(4, 0, length);
                                                    int iH2 = lw4.h(jArr9.length - 4, 0, length);
                                                    j15 = jArr9[0];
                                                    if (j15 <= j14 || j14 >= jArr9[iH] || jArr9[iH2] >= jY4 || jY4 > j8) {
                                                        z12 = false;
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    if (z12) {
                                                        long j21 = j8 - jY4;
                                                        jY5 = lw4.Y(j14 - j15, i11, xi4Var2.c, roundingMode);
                                                        jY6 = lw4.Y(j21, i11, xi4Var2.c, roundingMode);
                                                        if ((jY5 == 0 || jY6 != 0) && jY5 <= 2147483647L && jY6 <= 2147483647L) {
                                                            ug1Var.a = (int) jY5;
                                                            ug1Var.b = (int) jY6;
                                                            lw4.X(jArr9, j5);
                                                            ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                        }
                                                    }
                                                }
                                            } else {
                                                i24 = i10;
                                            }
                                            i25 = 1;
                                            if (jArr10.length != 1) {
                                                iArr4 = iArr3;
                                                iArr5 = iArr2;
                                                if (i24 == i25) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                iArr6 = new int[jArr10.length];
                                                iArr7 = new int[jArr10.length];
                                                jArr3.getClass();
                                                i26 = 0;
                                                z6 = false;
                                                i27 = 0;
                                                i28 = 0;
                                                while (i26 < jArr10.length) {
                                                    iArr12 = iArr6;
                                                    j12 = jArr3[i26];
                                                    if (j12 != -1) {
                                                        iArr13 = iArr7;
                                                        i33 = i26;
                                                        long jY7 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                        i34 = 1;
                                                        iArr12[i33] = lw4.e(jArr9, j12, true);
                                                        iArr13[i33] = lw4.b(jArr9, j12 + jY7, z5);
                                                        while (true) {
                                                            i35 = iArr12[i33];
                                                            i36 = iArr13[i33];
                                                            if (i35 >= i36 || (iArr5[i35] & i34) != 0) {
                                                                break;
                                                            }
                                                            iArr12[i33] = i35 + 1;
                                                            i34 = 1;
                                                        }
                                                        int i61 = (i36 - i35) + i27;
                                                        if (i28 != i35) {
                                                            z11 = true;
                                                        } else {
                                                            z11 = false;
                                                        }
                                                        z6 = z11 | z6;
                                                        i28 = i36;
                                                        i27 = i61;
                                                    } else {
                                                        iArr13 = iArr7;
                                                        i33 = i26;
                                                    }
                                                    i26 = i33 + 1;
                                                    iArr6 = iArr12;
                                                    iArr7 = iArr13;
                                                }
                                                iArr8 = iArr6;
                                                iArr9 = iArr7;
                                                if (i27 != iB) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                z8 = z7 | z6;
                                                if (z8) {
                                                    jArr11 = new long[i27];
                                                } else {
                                                    jArr11 = jArr8;
                                                }
                                                if (z8) {
                                                    iArr10 = new int[i27];
                                                } else {
                                                    iArr10 = iArr4;
                                                }
                                                if (z8) {
                                                    i21 = 0;
                                                }
                                                if (z8) {
                                                    iArr11 = new int[i27];
                                                } else {
                                                    iArr11 = iArr5;
                                                }
                                                jArr12 = new long[i27];
                                                i29 = 0;
                                                i30 = 0;
                                                j9 = 0;
                                                while (i29 < jArr10.length) {
                                                    j10 = jArr3[i29];
                                                    long[] jArr22 = jArr10;
                                                    i31 = iArr8[i29];
                                                    z9 = z8;
                                                    i32 = iArr9[i29];
                                                    jArr13 = jArr12;
                                                    if (z9) {
                                                        int i62 = i32 - i31;
                                                        System.arraycopy(jArr8, i31, jArr11, i30, i62);
                                                        System.arraycopy(iArr4, i31, iArr10, i30, i62);
                                                        System.arraycopy(iArr5, i31, iArr11, i30, i62);
                                                    }
                                                    int i63 = i21;
                                                    while (i31 < i32) {
                                                        int[] iArr21 = iArr5;
                                                        int i64 = i32;
                                                        long j22 = xi4Var2.d;
                                                        RoundingMode roundingMode2 = RoundingMode.FLOOR;
                                                        long jY8 = lw4.Y(j9, 1000000L, j22, roundingMode2);
                                                        jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode2);
                                                        int i65 = i31;
                                                        if (i24 != 1) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        if (z10) {
                                                            j11 = j16;
                                                            jY3 = Math.max(j11, jY3);
                                                        } else {
                                                            j11 = j16;
                                                        }
                                                        jArr13[i30] = jY8 + jY3;
                                                        if (!z9 && iArr10[i30] > i63) {
                                                            i63 = iArr4[i65];
                                                        }
                                                        i30++;
                                                        j16 = j11;
                                                        i31 = i65 + 1;
                                                        iArr5 = iArr21;
                                                        i32 = i64;
                                                        i24 = i24;
                                                    }
                                                    j9 += jArr22[i29];
                                                    i29++;
                                                    i21 = i63;
                                                    z8 = z9;
                                                    jArr12 = jArr13;
                                                    iArr5 = iArr5;
                                                    jArr10 = jArr22;
                                                    i24 = i24;
                                                }
                                                ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                            } else if (jArr10[0] == 0) {
                                                jArr3.getClass();
                                                j13 = jArr3[0];
                                                for (i37 = 0; i37 < jArr9.length; i37++) {
                                                    jArr9[i37] = lw4.Y(jArr9[i37] - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR);
                                                }
                                                ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(j8 - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR));
                                            } else {
                                                i25 = 1;
                                                iArr4 = iArr3;
                                                iArr5 = iArr2;
                                                if (i24 == i25) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                iArr6 = new int[jArr10.length];
                                                iArr7 = new int[jArr10.length];
                                                jArr3.getClass();
                                                i26 = 0;
                                                z6 = false;
                                                i27 = 0;
                                                i28 = 0;
                                                while (i26 < jArr10.length) {
                                                    iArr12 = iArr6;
                                                    j12 = jArr3[i26];
                                                    if (j12 != -1) {
                                                        iArr13 = iArr7;
                                                        i33 = i26;
                                                        long jY9 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                        i34 = 1;
                                                        iArr12[i33] = lw4.e(jArr9, j12, true);
                                                        iArr13[i33] = lw4.b(jArr9, j12 + jY9, z5);
                                                        while (true) {
                                                            i35 = iArr12[i33];
                                                            i36 = iArr13[i33];
                                                            if (i35 >= i36) {
                                                                break;
                                                            }
                                                            break;
                                                            break;
                                                            iArr12[i33] = i35 + 1;
                                                            i34 = 1;
                                                        }
                                                        int i66 = (i36 - i35) + i27;
                                                        if (i28 != i35) {
                                                            z11 = true;
                                                        } else {
                                                            z11 = false;
                                                        }
                                                        z6 = z11 | z6;
                                                        i28 = i36;
                                                        i27 = i66;
                                                    } else {
                                                        iArr13 = iArr7;
                                                        i33 = i26;
                                                    }
                                                    i26 = i33 + 1;
                                                    iArr6 = iArr12;
                                                    iArr7 = iArr13;
                                                }
                                                iArr8 = iArr6;
                                                iArr9 = iArr7;
                                                if (i27 != iB) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                z8 = z7 | z6;
                                                if (z8) {
                                                    jArr11 = new long[i27];
                                                } else {
                                                    jArr11 = jArr8;
                                                }
                                                if (z8) {
                                                    iArr10 = new int[i27];
                                                } else {
                                                    iArr10 = iArr4;
                                                }
                                                if (z8) {
                                                    i21 = 0;
                                                }
                                                if (z8) {
                                                    iArr11 = new int[i27];
                                                } else {
                                                    iArr11 = iArr5;
                                                }
                                                jArr12 = new long[i27];
                                                i29 = 0;
                                                i30 = 0;
                                                j9 = 0;
                                                while (i29 < jArr10.length) {
                                                    j10 = jArr3[i29];
                                                    long[] jArr23 = jArr10;
                                                    i31 = iArr8[i29];
                                                    z9 = z8;
                                                    i32 = iArr9[i29];
                                                    jArr13 = jArr12;
                                                    if (z9) {
                                                        int i67 = i32 - i31;
                                                        System.arraycopy(jArr8, i31, jArr11, i30, i67);
                                                        System.arraycopy(iArr4, i31, iArr10, i30, i67);
                                                        System.arraycopy(iArr5, i31, iArr11, i30, i67);
                                                    }
                                                    int i68 = i21;
                                                    while (i31 < i32) {
                                                        int[] iArr22 = iArr5;
                                                        int i69 = i32;
                                                        long j23 = xi4Var2.d;
                                                        RoundingMode roundingMode3 = RoundingMode.FLOOR;
                                                        long jY10 = lw4.Y(j9, 1000000L, j23, roundingMode3);
                                                        jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode3);
                                                        int i610 = i31;
                                                        if (i24 != 1) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        if (z10) {
                                                            j11 = j16;
                                                            jY3 = Math.max(j11, jY3);
                                                        } else {
                                                            j11 = j16;
                                                        }
                                                        jArr13[i30] = jY10 + jY3;
                                                        if (!z9) {
                                                        }
                                                        i30++;
                                                        j16 = j11;
                                                        i31 = i610 + 1;
                                                        iArr5 = iArr22;
                                                        i32 = i69;
                                                        i24 = i24;
                                                    }
                                                    j9 += jArr23[i29];
                                                    i29++;
                                                    i21 = i68;
                                                    z8 = z9;
                                                    jArr12 = jArr13;
                                                    iArr5 = iArr5;
                                                    jArr10 = jArr23;
                                                    i24 = i24;
                                                }
                                                ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                            }
                                            arrayList2 = arrayList2;
                                            arrayList2.add(ej4Var);
                                        }
                                    } else {
                                        iY5 = 0;
                                    }
                                    iY6 = -1;
                                    iA = eiVar.a();
                                    ciVar = eiVar;
                                    i8 = iY5;
                                    j5 = xi4Var2.c;
                                    i9 = i38;
                                    i10 = xi4Var2.b;
                                    jArr3 = xi4Var2.i;
                                    jArr4 = xi4Var2.h;
                                    String str3 = mc1Var.m;
                                    i11 = mc1Var.B;
                                    if (iA == -1) {
                                        jArr5 = new long[iB];
                                        iArr = new int[iB];
                                        jArr6 = new long[iB];
                                        iArrCopyOf = new int[iB];
                                        iY7 = iY6;
                                        i12 = iY4;
                                        jx2Var3 = jx2Var;
                                        i13 = i8;
                                        iY8 = iY2;
                                        iG = iY3;
                                        j6 = 0;
                                        j7 = 0;
                                        i14 = 0;
                                        i15 = 0;
                                        i16 = 0;
                                        i17 = iY;
                                        iG2 = 0;
                                        i18 = 0;
                                        while (true) {
                                            if (i18 >= iB) {
                                                i19 = i14;
                                                jArrCopyOf = jArr5;
                                                break;
                                            }
                                            zA = true;
                                            while (i16 == 0) {
                                                zA = aiVar.a();
                                                if (!zA) {
                                                    break;
                                                    break;
                                                }
                                                j7 = aiVar.d;
                                                i16 = aiVar.c;
                                                iB = iB;
                                                i14 = i14;
                                            }
                                            i22 = iB;
                                            i19 = i14;
                                            if (!zA) {
                                                qi5.g("Unexpected end of chunk data");
                                                jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                                int[] iArrCopyOf3 = Arrays.copyOf(iArr, i18);
                                                long[] jArrCopyOf3 = Arrays.copyOf(jArr6, i18);
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                                iArr = iArrCopyOf3;
                                                jArr6 = jArrCopyOf3;
                                                iB = i18;
                                                break;
                                            }
                                            iY9 = i19;
                                            if (jx2Var2 != null) {
                                                while (iY9 == 0) {
                                                    iY9 = jx2Var2.y();
                                                    iG2 = jx2Var2.g();
                                                    i12--;
                                                }
                                                iY9--;
                                            }
                                            jArr5[i18] = j7;
                                            iC = ciVar.c();
                                            iArr[i18] = iC;
                                            if (iC > i15) {
                                                i15 = iC;
                                            }
                                            int i510 = iY9;
                                            jArr6[i18] = j6 + ((long) iG2);
                                            if (jx2Var3 == null) {
                                                i23 = 1;
                                            } else {
                                                i23 = 0;
                                            }
                                            iArrCopyOf[i18] = i23;
                                            if (i18 == iY7) {
                                                iArrCopyOf[i18] = 1;
                                                i13--;
                                                if (i13 > 0) {
                                                    jx2Var3.getClass();
                                                    iY7 = jx2Var3.y() - 1;
                                                }
                                            }
                                            j6 += (long) iG;
                                            iY8--;
                                            if (iY8 != 0) {
                                            }
                                            j7 += (long) iArr[i18];
                                            i16--;
                                            i18++;
                                            i14 = i510;
                                            iB = i22;
                                        }
                                        int[] iArr23 = iArrCopyOf;
                                        i20 = i16;
                                        long j110 = j6 + ((long) iG2);
                                        if (jx2Var2 == null) {
                                            z4 = true;
                                            break;
                                        }
                                        while (true) {
                                            if (i12 <= 0) {
                                                z4 = true;
                                                break;
                                            }
                                            if (jx2Var2.y() != 0) {
                                                z4 = false;
                                                break;
                                            }
                                            jx2Var2.g();
                                            i12--;
                                        }
                                        if (i13 == 0) {
                                            StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                            sc0.t(sb2, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                            sc0.t(sb2, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                            sb2.append(i17);
                                            sb2.append(", remainingSamplesAtTimestampOffset ");
                                            sb2.append(i19);
                                            if (z4) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            sb2.append(str);
                                            qi5.g(sb2.toString());
                                        } else {
                                            StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                            sc0.t(sb3, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                            sc0.t(sb3, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                            sb3.append(i17);
                                            sb3.append(", remainingSamplesAtTimestampOffset ");
                                            sb3.append(i19);
                                            if (z4) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            sb3.append(str);
                                            qi5.g(sb3.toString());
                                        }
                                        i21 = i15;
                                        j8 = j110;
                                        jArr7 = jArr6;
                                        iArr2 = iArr23;
                                        jArr8 = jArrCopyOf;
                                        iArr3 = iArr;
                                    } else {
                                        jArr5 = new long[iB];
                                        iArr = new int[iB];
                                        jArr6 = new long[iB];
                                        iArrCopyOf = new int[iB];
                                        iY7 = iY6;
                                        i12 = iY4;
                                        jx2Var3 = jx2Var;
                                        i13 = i8;
                                        iY8 = iY2;
                                        iG = iY3;
                                        j6 = 0;
                                        j7 = 0;
                                        i14 = 0;
                                        i15 = 0;
                                        i16 = 0;
                                        i17 = iY;
                                        iG2 = 0;
                                        i18 = 0;
                                        while (true) {
                                            if (i18 >= iB) {
                                                i19 = i14;
                                                jArrCopyOf = jArr5;
                                                break;
                                            }
                                            zA = true;
                                            while (i16 == 0) {
                                                zA = aiVar.a();
                                                if (!zA) {
                                                    break;
                                                    break;
                                                }
                                                j7 = aiVar.d;
                                                i16 = aiVar.c;
                                                iB = iB;
                                                i14 = i14;
                                            }
                                            i22 = iB;
                                            i19 = i14;
                                            if (!zA) {
                                                qi5.g("Unexpected end of chunk data");
                                                jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                                int[] iArrCopyOf4 = Arrays.copyOf(iArr, i18);
                                                long[] jArrCopyOf4 = Arrays.copyOf(jArr6, i18);
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                                iArr = iArrCopyOf4;
                                                jArr6 = jArrCopyOf4;
                                                iB = i18;
                                                break;
                                            }
                                            iY9 = i19;
                                            if (jx2Var2 != null) {
                                                while (iY9 == 0) {
                                                    iY9 = jx2Var2.y();
                                                    iG2 = jx2Var2.g();
                                                    i12--;
                                                }
                                                iY9--;
                                            }
                                            jArr5[i18] = j7;
                                            iC = ciVar.c();
                                            iArr[i18] = iC;
                                            if (iC > i15) {
                                                i15 = iC;
                                            }
                                            int i511 = iY9;
                                            jArr6[i18] = j6 + ((long) iG2);
                                            if (jx2Var3 == null) {
                                                i23 = 1;
                                            } else {
                                                i23 = 0;
                                            }
                                            iArrCopyOf[i18] = i23;
                                            if (i18 == iY7) {
                                                iArrCopyOf[i18] = 1;
                                                i13--;
                                                if (i13 > 0) {
                                                    jx2Var3.getClass();
                                                    iY7 = jx2Var3.y() - 1;
                                                }
                                            }
                                            j6 += (long) iG;
                                            iY8--;
                                            if (iY8 != 0) {
                                            }
                                            j7 += (long) iArr[i18];
                                            i16--;
                                            i18++;
                                            i14 = i511;
                                            iB = i22;
                                        }
                                        int[] iArr24 = iArrCopyOf;
                                        i20 = i16;
                                        long j111 = j6 + ((long) iG2);
                                        if (jx2Var2 == null) {
                                            z4 = true;
                                            break;
                                        }
                                        while (true) {
                                            if (i12 <= 0) {
                                                z4 = true;
                                                break;
                                            }
                                            if (jx2Var2.y() != 0) {
                                                z4 = false;
                                                break;
                                            }
                                            jx2Var2.g();
                                            i12--;
                                        }
                                        if (i13 == 0) {
                                            StringBuilder sb4 = new StringBuilder("Inconsistent stbl box for track ");
                                            sc0.t(sb4, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                            sc0.t(sb4, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                            sb4.append(i17);
                                            sb4.append(", remainingSamplesAtTimestampOffset ");
                                            sb4.append(i19);
                                            if (z4) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            sb4.append(str);
                                            qi5.g(sb4.toString());
                                        } else {
                                            StringBuilder sb5 = new StringBuilder("Inconsistent stbl box for track ");
                                            sc0.t(sb5, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                            sc0.t(sb5, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                            sb5.append(i17);
                                            sb5.append(", remainingSamplesAtTimestampOffset ");
                                            sb5.append(i19);
                                            if (z4) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            sb5.append(str);
                                            qi5.g(sb5.toString());
                                        }
                                        i21 = i15;
                                        j8 = j111;
                                        jArr7 = jArr6;
                                        iArr2 = iArr24;
                                        jArr8 = jArrCopyOf;
                                        iArr3 = iArr;
                                    }
                                    long j24 = xi4Var2.c;
                                    int i611 = lw4.a;
                                    roundingMode = RoundingMode.FLOOR;
                                    jY2 = lw4.Y(j8, 1000000L, j24, roundingMode);
                                    if (jArr4 == 0) {
                                        lw4.X(jArr7, j5);
                                        ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr7, iArr2, jY2);
                                    } else {
                                        jArr9 = jArr7;
                                        jArr10 = jArr4;
                                        if (jArr10.length == 1) {
                                            i24 = i10;
                                            if (i24 == 1) {
                                                jArr3.getClass();
                                                j14 = jArr3[0];
                                                jY4 = lw4.Y(jArr10[0], xi4Var2.c, xi4Var2.d, roundingMode) + j14;
                                                int length2 = jArr9.length - 1;
                                                int iH3 = lw4.h(4, 0, length2);
                                                int iH4 = lw4.h(jArr9.length - 4, 0, length2);
                                                j15 = jArr9[0];
                                                if (j15 <= j14) {
                                                    z12 = false;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (z12) {
                                                    long j25 = j8 - jY4;
                                                    jY5 = lw4.Y(j14 - j15, i11, xi4Var2.c, roundingMode);
                                                    jY6 = lw4.Y(j25, i11, xi4Var2.c, roundingMode);
                                                    if (jY5 == 0) {
                                                        ug1Var.a = (int) jY5;
                                                        ug1Var.b = (int) jY6;
                                                        lw4.X(jArr9, j5);
                                                        ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                    } else {
                                                        ug1Var.a = (int) jY5;
                                                        ug1Var.b = (int) jY6;
                                                        lw4.X(jArr9, j5);
                                                        ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                    }
                                                }
                                            }
                                        } else {
                                            i24 = i10;
                                        }
                                        i25 = 1;
                                        if (jArr10.length != 1) {
                                            iArr4 = iArr3;
                                            iArr5 = iArr2;
                                            if (i24 == i25) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            iArr6 = new int[jArr10.length];
                                            iArr7 = new int[jArr10.length];
                                            jArr3.getClass();
                                            i26 = 0;
                                            z6 = false;
                                            i27 = 0;
                                            i28 = 0;
                                            while (i26 < jArr10.length) {
                                                iArr12 = iArr6;
                                                j12 = jArr3[i26];
                                                if (j12 != -1) {
                                                    iArr13 = iArr7;
                                                    i33 = i26;
                                                    long jY11 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                    i34 = 1;
                                                    iArr12[i33] = lw4.e(jArr9, j12, true);
                                                    iArr13[i33] = lw4.b(jArr9, j12 + jY11, z5);
                                                    while (true) {
                                                        i35 = iArr12[i33];
                                                        i36 = iArr13[i33];
                                                        if (i35 >= i36) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr12[i33] = i35 + 1;
                                                        i34 = 1;
                                                    }
                                                    int i612 = (i36 - i35) + i27;
                                                    if (i28 != i35) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    z6 = z11 | z6;
                                                    i28 = i36;
                                                    i27 = i612;
                                                } else {
                                                    iArr13 = iArr7;
                                                    i33 = i26;
                                                }
                                                i26 = i33 + 1;
                                                iArr6 = iArr12;
                                                iArr7 = iArr13;
                                            }
                                            iArr8 = iArr6;
                                            iArr9 = iArr7;
                                            if (i27 != iB) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            z8 = z7 | z6;
                                            if (z8) {
                                                jArr11 = new long[i27];
                                            } else {
                                                jArr11 = jArr8;
                                            }
                                            if (z8) {
                                                iArr10 = new int[i27];
                                            } else {
                                                iArr10 = iArr4;
                                            }
                                            if (z8) {
                                                i21 = 0;
                                            }
                                            if (z8) {
                                                iArr11 = new int[i27];
                                            } else {
                                                iArr11 = iArr5;
                                            }
                                            jArr12 = new long[i27];
                                            i29 = 0;
                                            i30 = 0;
                                            j9 = 0;
                                            while (i29 < jArr10.length) {
                                                j10 = jArr3[i29];
                                                long[] jArr24 = jArr10;
                                                i31 = iArr8[i29];
                                                z9 = z8;
                                                i32 = iArr9[i29];
                                                jArr13 = jArr12;
                                                if (z9) {
                                                    int i613 = i32 - i31;
                                                    System.arraycopy(jArr8, i31, jArr11, i30, i613);
                                                    System.arraycopy(iArr4, i31, iArr10, i30, i613);
                                                    System.arraycopy(iArr5, i31, iArr11, i30, i613);
                                                }
                                                int i614 = i21;
                                                while (i31 < i32) {
                                                    int[] iArr25 = iArr5;
                                                    int i615 = i32;
                                                    long j26 = xi4Var2.d;
                                                    RoundingMode roundingMode4 = RoundingMode.FLOOR;
                                                    long jY12 = lw4.Y(j9, 1000000L, j26, roundingMode4);
                                                    jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode4);
                                                    int i616 = i31;
                                                    if (i24 != 1) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    if (z10) {
                                                        j11 = j16;
                                                        jY3 = Math.max(j11, jY3);
                                                    } else {
                                                        j11 = j16;
                                                    }
                                                    jArr13[i30] = jY12 + jY3;
                                                    if (!z9) {
                                                    }
                                                    i30++;
                                                    j16 = j11;
                                                    i31 = i616 + 1;
                                                    iArr5 = iArr25;
                                                    i32 = i615;
                                                    i24 = i24;
                                                }
                                                j9 += jArr24[i29];
                                                i29++;
                                                i21 = i614;
                                                z8 = z9;
                                                jArr12 = jArr13;
                                                iArr5 = iArr5;
                                                jArr10 = jArr24;
                                                i24 = i24;
                                            }
                                            ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                        } else if (jArr10[0] == 0) {
                                            jArr3.getClass();
                                            j13 = jArr3[0];
                                            while (i37 < jArr9.length) {
                                                jArr9[i37] = lw4.Y(jArr9[i37] - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR);
                                            }
                                            ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(j8 - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR));
                                        } else {
                                            i25 = 1;
                                            iArr4 = iArr3;
                                            iArr5 = iArr2;
                                            if (i24 == i25) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            iArr6 = new int[jArr10.length];
                                            iArr7 = new int[jArr10.length];
                                            jArr3.getClass();
                                            i26 = 0;
                                            z6 = false;
                                            i27 = 0;
                                            i28 = 0;
                                            while (i26 < jArr10.length) {
                                                iArr12 = iArr6;
                                                j12 = jArr3[i26];
                                                if (j12 != -1) {
                                                    iArr13 = iArr7;
                                                    i33 = i26;
                                                    long jY13 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                    i34 = 1;
                                                    iArr12[i33] = lw4.e(jArr9, j12, true);
                                                    iArr13[i33] = lw4.b(jArr9, j12 + jY13, z5);
                                                    while (true) {
                                                        i35 = iArr12[i33];
                                                        i36 = iArr13[i33];
                                                        if (i35 >= i36) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr12[i33] = i35 + 1;
                                                        i34 = 1;
                                                    }
                                                    int i617 = (i36 - i35) + i27;
                                                    if (i28 != i35) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    z6 = z11 | z6;
                                                    i28 = i36;
                                                    i27 = i617;
                                                } else {
                                                    iArr13 = iArr7;
                                                    i33 = i26;
                                                }
                                                i26 = i33 + 1;
                                                iArr6 = iArr12;
                                                iArr7 = iArr13;
                                            }
                                            iArr8 = iArr6;
                                            iArr9 = iArr7;
                                            if (i27 != iB) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            z8 = z7 | z6;
                                            if (z8) {
                                                jArr11 = new long[i27];
                                            } else {
                                                jArr11 = jArr8;
                                            }
                                            if (z8) {
                                                iArr10 = new int[i27];
                                            } else {
                                                iArr10 = iArr4;
                                            }
                                            if (z8) {
                                                i21 = 0;
                                            }
                                            if (z8) {
                                                iArr11 = new int[i27];
                                            } else {
                                                iArr11 = iArr5;
                                            }
                                            jArr12 = new long[i27];
                                            i29 = 0;
                                            i30 = 0;
                                            j9 = 0;
                                            while (i29 < jArr10.length) {
                                                j10 = jArr3[i29];
                                                long[] jArr25 = jArr10;
                                                i31 = iArr8[i29];
                                                z9 = z8;
                                                i32 = iArr9[i29];
                                                jArr13 = jArr12;
                                                if (z9) {
                                                    int i618 = i32 - i31;
                                                    System.arraycopy(jArr8, i31, jArr11, i30, i618);
                                                    System.arraycopy(iArr4, i31, iArr10, i30, i618);
                                                    System.arraycopy(iArr5, i31, iArr11, i30, i618);
                                                }
                                                int i619 = i21;
                                                while (i31 < i32) {
                                                    int[] iArr26 = iArr5;
                                                    int i6110 = i32;
                                                    long j27 = xi4Var2.d;
                                                    RoundingMode roundingMode5 = RoundingMode.FLOOR;
                                                    long jY14 = lw4.Y(j9, 1000000L, j27, roundingMode5);
                                                    jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode5);
                                                    int i6111 = i31;
                                                    if (i24 != 1) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    if (z10) {
                                                        j11 = j16;
                                                        jY3 = Math.max(j11, jY3);
                                                    } else {
                                                        j11 = j16;
                                                    }
                                                    jArr13[i30] = jY14 + jY3;
                                                    if (!z9) {
                                                    }
                                                    i30++;
                                                    j16 = j11;
                                                    i31 = i6111 + 1;
                                                    iArr5 = iArr26;
                                                    i32 = i6110;
                                                    i24 = i24;
                                                }
                                                j9 += jArr25[i29];
                                                i29++;
                                                i21 = i619;
                                                z8 = z9;
                                                jArr12 = jArr13;
                                                iArr5 = iArr5;
                                                jArr10 = jArr25;
                                                i24 = i24;
                                            }
                                            ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                        }
                                        arrayList2 = arrayList2;
                                        arrayList2.add(ej4Var);
                                    }
                                }
                                arrayList2.add(ej4Var);
                            }
                            i38 = i9 + 1;
                            arrayList2 = arrayList2;
                            arrayList = arrayList;
                            xhVar2 = xhVar;
                        }
                        jArr = null;
                        jArr2 = null;
                        if (((mc1) diVarE.d) != null) {
                            nf1Var = nf1Var;
                            xi4Var = new xi4(iG4, i7, ((Long) pairCreate.first).longValue(), j4, jY, (mc1) diVarE.d, diVarE.b, (yi4[]) diVarE.c, diVarE.a, jArr, jArr2);
                        }
                        xi4Var2 = (xi4) nf1Var.apply(xi4Var);
                        if (xi4Var2 == null) {
                            mc1Var = xi4Var2.f;
                            xh xhVarX8 = xhVar3.x(1835297121);
                            xhVarX8.getClass();
                            xh xhVarX9 = xhVarX8.x(1835626086);
                            xhVarX9.getClass();
                            xhVarX2 = xhVarX9.x(1937007212);
                            xhVarX2.getClass();
                            yhVarY2 = xhVarX2.y(1937011578);
                            if (yhVarY2 != null) {
                                eiVar = new lt2(yhVarY2, mc1Var);
                            } else {
                                yhVarY3 = xhVarX2.y(1937013298);
                                if (yhVarY3 != null) {
                                    throw nx2.a(null, "Track has no sample table size information");
                                }
                                eiVar = new ei(yhVarY3);
                            }
                            iB = eiVar.b();
                            if (iB == 0) {
                                ej4Var = new ej4(xi4Var2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                                i9 = i38;
                            } else {
                                yhVarY4 = xhVarX2.y(1937007471);
                                if (yhVarY4 == null) {
                                    yhVarY4 = xhVarX2.y(1668232756);
                                    yhVarY4.getClass();
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                jx2 jx2Var11 = yhVarY4.T;
                                yh yhVarY14 = xhVarX2.y(1937011555);
                                yhVarY14.getClass();
                                jx2 jx2Var12 = yhVarY14.T;
                                yh yhVarY15 = xhVarX2.y(1937011827);
                                yhVarY15.getClass();
                                jx2 jx2Var13 = yhVarY15.T;
                                yhVarY5 = xhVarX2.y(1937011571);
                                if (yhVarY5 != null) {
                                    jx2Var = yhVarY5.T;
                                } else {
                                    jx2Var = null;
                                }
                                yhVarY6 = xhVarX2.y(1668576371);
                                if (yhVarY6 != null) {
                                    jx2Var2 = yhVarY6.T;
                                } else {
                                    jx2Var2 = null;
                                }
                                aiVar = new ai(jx2Var12, jx2Var11, z3);
                                jx2Var13.G(12);
                                iY = jx2Var13.y() - 1;
                                iY2 = jx2Var13.y();
                                iY3 = jx2Var13.y();
                                if (jx2Var2 != null) {
                                    jx2Var2.G(12);
                                    iY4 = jx2Var2.y();
                                } else {
                                    iY4 = 0;
                                }
                                if (jx2Var != null) {
                                    jx2Var.G(12);
                                    iY5 = jx2Var.y();
                                    if (iY5 > 0) {
                                        iY6 = jx2Var.y() - 1;
                                        jx2Var2 = jx2Var2;
                                    } else {
                                        jx2Var = null;
                                    }
                                    iA = eiVar.a();
                                    ciVar = eiVar;
                                    i8 = iY5;
                                    j5 = xi4Var2.c;
                                    i9 = i38;
                                    i10 = xi4Var2.b;
                                    jArr3 = xi4Var2.i;
                                    jArr4 = xi4Var2.h;
                                    String str4 = mc1Var.m;
                                    i11 = mc1Var.B;
                                    if (iA == -1) {
                                        jArr5 = new long[iB];
                                        iArr = new int[iB];
                                        jArr6 = new long[iB];
                                        iArrCopyOf = new int[iB];
                                        iY7 = iY6;
                                        i12 = iY4;
                                        jx2Var3 = jx2Var;
                                        i13 = i8;
                                        iY8 = iY2;
                                        iG = iY3;
                                        j6 = 0;
                                        j7 = 0;
                                        i14 = 0;
                                        i15 = 0;
                                        i16 = 0;
                                        i17 = iY;
                                        iG2 = 0;
                                        i18 = 0;
                                        while (true) {
                                            if (i18 >= iB) {
                                                i19 = i14;
                                                jArrCopyOf = jArr5;
                                                break;
                                            }
                                            zA = true;
                                            while (i16 == 0) {
                                                zA = aiVar.a();
                                                if (!zA) {
                                                    break;
                                                    break;
                                                }
                                                j7 = aiVar.d;
                                                i16 = aiVar.c;
                                                iB = iB;
                                                i14 = i14;
                                            }
                                            i22 = iB;
                                            i19 = i14;
                                            if (!zA) {
                                                qi5.g("Unexpected end of chunk data");
                                                jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                                int[] iArrCopyOf5 = Arrays.copyOf(iArr, i18);
                                                long[] jArrCopyOf5 = Arrays.copyOf(jArr6, i18);
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                                iArr = iArrCopyOf5;
                                                jArr6 = jArrCopyOf5;
                                                iB = i18;
                                                break;
                                            }
                                            iY9 = i19;
                                            if (jx2Var2 != null) {
                                                while (iY9 == 0) {
                                                    iY9 = jx2Var2.y();
                                                    iG2 = jx2Var2.g();
                                                    i12--;
                                                }
                                                iY9--;
                                            }
                                            jArr5[i18] = j7;
                                            iC = ciVar.c();
                                            iArr[i18] = iC;
                                            if (iC > i15) {
                                                i15 = iC;
                                            }
                                            int i512 = iY9;
                                            jArr6[i18] = j6 + ((long) iG2);
                                            if (jx2Var3 == null) {
                                                i23 = 1;
                                            } else {
                                                i23 = 0;
                                            }
                                            iArrCopyOf[i18] = i23;
                                            if (i18 == iY7) {
                                                iArrCopyOf[i18] = 1;
                                                i13--;
                                                if (i13 > 0) {
                                                    jx2Var3.getClass();
                                                    iY7 = jx2Var3.y() - 1;
                                                }
                                            }
                                            j6 += (long) iG;
                                            iY8--;
                                            if (iY8 != 0) {
                                            }
                                            j7 += (long) iArr[i18];
                                            i16--;
                                            i18++;
                                            i14 = i512;
                                            iB = i22;
                                        }
                                        int[] iArr27 = iArrCopyOf;
                                        i20 = i16;
                                        long j112 = j6 + ((long) iG2);
                                        if (jx2Var2 == null) {
                                            z4 = true;
                                            break;
                                        }
                                        while (true) {
                                            if (i12 <= 0) {
                                                z4 = true;
                                                break;
                                            }
                                            if (jx2Var2.y() != 0) {
                                                z4 = false;
                                                break;
                                            }
                                            jx2Var2.g();
                                            i12--;
                                        }
                                        if (i13 == 0) {
                                            StringBuilder sb6 = new StringBuilder("Inconsistent stbl box for track ");
                                            sc0.t(sb6, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                            sc0.t(sb6, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                            sb6.append(i17);
                                            sb6.append(", remainingSamplesAtTimestampOffset ");
                                            sb6.append(i19);
                                            if (z4) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            sb6.append(str);
                                            qi5.g(sb6.toString());
                                        } else {
                                            StringBuilder sb7 = new StringBuilder("Inconsistent stbl box for track ");
                                            sc0.t(sb7, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                            sc0.t(sb7, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                            sb7.append(i17);
                                            sb7.append(", remainingSamplesAtTimestampOffset ");
                                            sb7.append(i19);
                                            if (z4) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            sb7.append(str);
                                            qi5.g(sb7.toString());
                                        }
                                        i21 = i15;
                                        j8 = j112;
                                        jArr7 = jArr6;
                                        iArr2 = iArr27;
                                        jArr8 = jArrCopyOf;
                                        iArr3 = iArr;
                                    } else {
                                        jArr5 = new long[iB];
                                        iArr = new int[iB];
                                        jArr6 = new long[iB];
                                        iArrCopyOf = new int[iB];
                                        iY7 = iY6;
                                        i12 = iY4;
                                        jx2Var3 = jx2Var;
                                        i13 = i8;
                                        iY8 = iY2;
                                        iG = iY3;
                                        j6 = 0;
                                        j7 = 0;
                                        i14 = 0;
                                        i15 = 0;
                                        i16 = 0;
                                        i17 = iY;
                                        iG2 = 0;
                                        i18 = 0;
                                        while (true) {
                                            if (i18 >= iB) {
                                                i19 = i14;
                                                jArrCopyOf = jArr5;
                                                break;
                                            }
                                            zA = true;
                                            while (i16 == 0) {
                                                zA = aiVar.a();
                                                if (!zA) {
                                                    break;
                                                    break;
                                                }
                                                j7 = aiVar.d;
                                                i16 = aiVar.c;
                                                iB = iB;
                                                i14 = i14;
                                            }
                                            i22 = iB;
                                            i19 = i14;
                                            if (!zA) {
                                                qi5.g("Unexpected end of chunk data");
                                                jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                                int[] iArrCopyOf6 = Arrays.copyOf(iArr, i18);
                                                long[] jArrCopyOf6 = Arrays.copyOf(jArr6, i18);
                                                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                                iArr = iArrCopyOf6;
                                                jArr6 = jArrCopyOf6;
                                                iB = i18;
                                                break;
                                            }
                                            iY9 = i19;
                                            if (jx2Var2 != null) {
                                                while (iY9 == 0) {
                                                    iY9 = jx2Var2.y();
                                                    iG2 = jx2Var2.g();
                                                    i12--;
                                                }
                                                iY9--;
                                            }
                                            jArr5[i18] = j7;
                                            iC = ciVar.c();
                                            iArr[i18] = iC;
                                            if (iC > i15) {
                                                i15 = iC;
                                            }
                                            int i513 = iY9;
                                            jArr6[i18] = j6 + ((long) iG2);
                                            if (jx2Var3 == null) {
                                                i23 = 1;
                                            } else {
                                                i23 = 0;
                                            }
                                            iArrCopyOf[i18] = i23;
                                            if (i18 == iY7) {
                                                iArrCopyOf[i18] = 1;
                                                i13--;
                                                if (i13 > 0) {
                                                    jx2Var3.getClass();
                                                    iY7 = jx2Var3.y() - 1;
                                                }
                                            }
                                            j6 += (long) iG;
                                            iY8--;
                                            if (iY8 != 0) {
                                            }
                                            j7 += (long) iArr[i18];
                                            i16--;
                                            i18++;
                                            i14 = i513;
                                            iB = i22;
                                        }
                                        int[] iArr28 = iArrCopyOf;
                                        i20 = i16;
                                        long j113 = j6 + ((long) iG2);
                                        if (jx2Var2 == null) {
                                            z4 = true;
                                            break;
                                        }
                                        while (true) {
                                            if (i12 <= 0) {
                                                z4 = true;
                                                break;
                                            }
                                            if (jx2Var2.y() != 0) {
                                                z4 = false;
                                                break;
                                            }
                                            jx2Var2.g();
                                            i12--;
                                        }
                                        if (i13 == 0) {
                                            StringBuilder sb8 = new StringBuilder("Inconsistent stbl box for track ");
                                            sc0.t(sb8, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                            sc0.t(sb8, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                            sb8.append(i17);
                                            sb8.append(", remainingSamplesAtTimestampOffset ");
                                            sb8.append(i19);
                                            if (z4) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            sb8.append(str);
                                            qi5.g(sb8.toString());
                                        } else {
                                            StringBuilder sb9 = new StringBuilder("Inconsistent stbl box for track ");
                                            sc0.t(sb9, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                            sc0.t(sb9, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                            sb9.append(i17);
                                            sb9.append(", remainingSamplesAtTimestampOffset ");
                                            sb9.append(i19);
                                            if (z4) {
                                                str = ", ctts invalid";
                                            } else {
                                                str = "";
                                            }
                                            sb9.append(str);
                                            qi5.g(sb9.toString());
                                        }
                                        i21 = i15;
                                        j8 = j113;
                                        jArr7 = jArr6;
                                        iArr2 = iArr28;
                                        jArr8 = jArrCopyOf;
                                        iArr3 = iArr;
                                    }
                                    long j28 = xi4Var2.c;
                                    int i6112 = lw4.a;
                                    roundingMode = RoundingMode.FLOOR;
                                    jY2 = lw4.Y(j8, 1000000L, j28, roundingMode);
                                    if (jArr4 == 0) {
                                        lw4.X(jArr7, j5);
                                        ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr7, iArr2, jY2);
                                    } else {
                                        jArr9 = jArr7;
                                        jArr10 = jArr4;
                                        if (jArr10.length == 1) {
                                            i24 = i10;
                                            if (i24 == 1) {
                                                jArr3.getClass();
                                                j14 = jArr3[0];
                                                jY4 = lw4.Y(jArr10[0], xi4Var2.c, xi4Var2.d, roundingMode) + j14;
                                                int length3 = jArr9.length - 1;
                                                int iH5 = lw4.h(4, 0, length3);
                                                int iH6 = lw4.h(jArr9.length - 4, 0, length3);
                                                j15 = jArr9[0];
                                                if (j15 <= j14) {
                                                    z12 = false;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (z12) {
                                                    long j29 = j8 - jY4;
                                                    jY5 = lw4.Y(j14 - j15, i11, xi4Var2.c, roundingMode);
                                                    jY6 = lw4.Y(j29, i11, xi4Var2.c, roundingMode);
                                                    if (jY5 == 0) {
                                                        ug1Var.a = (int) jY5;
                                                        ug1Var.b = (int) jY6;
                                                        lw4.X(jArr9, j5);
                                                        ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                    } else {
                                                        ug1Var.a = (int) jY5;
                                                        ug1Var.b = (int) jY6;
                                                        lw4.X(jArr9, j5);
                                                        ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                    }
                                                }
                                            }
                                        } else {
                                            i24 = i10;
                                        }
                                        i25 = 1;
                                        if (jArr10.length != 1) {
                                            iArr4 = iArr3;
                                            iArr5 = iArr2;
                                            if (i24 == i25) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            iArr6 = new int[jArr10.length];
                                            iArr7 = new int[jArr10.length];
                                            jArr3.getClass();
                                            i26 = 0;
                                            z6 = false;
                                            i27 = 0;
                                            i28 = 0;
                                            while (i26 < jArr10.length) {
                                                iArr12 = iArr6;
                                                j12 = jArr3[i26];
                                                if (j12 != -1) {
                                                    iArr13 = iArr7;
                                                    i33 = i26;
                                                    long jY15 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                    i34 = 1;
                                                    iArr12[i33] = lw4.e(jArr9, j12, true);
                                                    iArr13[i33] = lw4.b(jArr9, j12 + jY15, z5);
                                                    while (true) {
                                                        i35 = iArr12[i33];
                                                        i36 = iArr13[i33];
                                                        if (i35 >= i36) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr12[i33] = i35 + 1;
                                                        i34 = 1;
                                                    }
                                                    int i6113 = (i36 - i35) + i27;
                                                    if (i28 != i35) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    z6 = z11 | z6;
                                                    i28 = i36;
                                                    i27 = i6113;
                                                } else {
                                                    iArr13 = iArr7;
                                                    i33 = i26;
                                                }
                                                i26 = i33 + 1;
                                                iArr6 = iArr12;
                                                iArr7 = iArr13;
                                            }
                                            iArr8 = iArr6;
                                            iArr9 = iArr7;
                                            if (i27 != iB) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            z8 = z7 | z6;
                                            if (z8) {
                                                jArr11 = new long[i27];
                                            } else {
                                                jArr11 = jArr8;
                                            }
                                            if (z8) {
                                                iArr10 = new int[i27];
                                            } else {
                                                iArr10 = iArr4;
                                            }
                                            if (z8) {
                                                i21 = 0;
                                            }
                                            if (z8) {
                                                iArr11 = new int[i27];
                                            } else {
                                                iArr11 = iArr5;
                                            }
                                            jArr12 = new long[i27];
                                            i29 = 0;
                                            i30 = 0;
                                            j9 = 0;
                                            while (i29 < jArr10.length) {
                                                j10 = jArr3[i29];
                                                long[] jArr26 = jArr10;
                                                i31 = iArr8[i29];
                                                z9 = z8;
                                                i32 = iArr9[i29];
                                                jArr13 = jArr12;
                                                if (z9) {
                                                    int i6114 = i32 - i31;
                                                    System.arraycopy(jArr8, i31, jArr11, i30, i6114);
                                                    System.arraycopy(iArr4, i31, iArr10, i30, i6114);
                                                    System.arraycopy(iArr5, i31, iArr11, i30, i6114);
                                                }
                                                int i6115 = i21;
                                                while (i31 < i32) {
                                                    int[] iArr29 = iArr5;
                                                    int i6116 = i32;
                                                    long j210 = xi4Var2.d;
                                                    RoundingMode roundingMode6 = RoundingMode.FLOOR;
                                                    long jY16 = lw4.Y(j9, 1000000L, j210, roundingMode6);
                                                    jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode6);
                                                    int i6117 = i31;
                                                    if (i24 != 1) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    if (z10) {
                                                        j11 = j16;
                                                        jY3 = Math.max(j11, jY3);
                                                    } else {
                                                        j11 = j16;
                                                    }
                                                    jArr13[i30] = jY16 + jY3;
                                                    if (!z9) {
                                                    }
                                                    i30++;
                                                    j16 = j11;
                                                    i31 = i6117 + 1;
                                                    iArr5 = iArr29;
                                                    i32 = i6116;
                                                    i24 = i24;
                                                }
                                                j9 += jArr26[i29];
                                                i29++;
                                                i21 = i6115;
                                                z8 = z9;
                                                jArr12 = jArr13;
                                                iArr5 = iArr5;
                                                jArr10 = jArr26;
                                                i24 = i24;
                                            }
                                            ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                        } else if (jArr10[0] == 0) {
                                            jArr3.getClass();
                                            j13 = jArr3[0];
                                            while (i37 < jArr9.length) {
                                                jArr9[i37] = lw4.Y(jArr9[i37] - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR);
                                            }
                                            ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(j8 - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR));
                                        } else {
                                            i25 = 1;
                                            iArr4 = iArr3;
                                            iArr5 = iArr2;
                                            if (i24 == i25) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            iArr6 = new int[jArr10.length];
                                            iArr7 = new int[jArr10.length];
                                            jArr3.getClass();
                                            i26 = 0;
                                            z6 = false;
                                            i27 = 0;
                                            i28 = 0;
                                            while (i26 < jArr10.length) {
                                                iArr12 = iArr6;
                                                j12 = jArr3[i26];
                                                if (j12 != -1) {
                                                    iArr13 = iArr7;
                                                    i33 = i26;
                                                    long jY17 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                    i34 = 1;
                                                    iArr12[i33] = lw4.e(jArr9, j12, true);
                                                    iArr13[i33] = lw4.b(jArr9, j12 + jY17, z5);
                                                    while (true) {
                                                        i35 = iArr12[i33];
                                                        i36 = iArr13[i33];
                                                        if (i35 >= i36) {
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                        iArr12[i33] = i35 + 1;
                                                        i34 = 1;
                                                    }
                                                    int i6118 = (i36 - i35) + i27;
                                                    if (i28 != i35) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    z6 = z11 | z6;
                                                    i28 = i36;
                                                    i27 = i6118;
                                                } else {
                                                    iArr13 = iArr7;
                                                    i33 = i26;
                                                }
                                                i26 = i33 + 1;
                                                iArr6 = iArr12;
                                                iArr7 = iArr13;
                                            }
                                            iArr8 = iArr6;
                                            iArr9 = iArr7;
                                            if (i27 != iB) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            z8 = z7 | z6;
                                            if (z8) {
                                                jArr11 = new long[i27];
                                            } else {
                                                jArr11 = jArr8;
                                            }
                                            if (z8) {
                                                iArr10 = new int[i27];
                                            } else {
                                                iArr10 = iArr4;
                                            }
                                            if (z8) {
                                                i21 = 0;
                                            }
                                            if (z8) {
                                                iArr11 = new int[i27];
                                            } else {
                                                iArr11 = iArr5;
                                            }
                                            jArr12 = new long[i27];
                                            i29 = 0;
                                            i30 = 0;
                                            j9 = 0;
                                            while (i29 < jArr10.length) {
                                                j10 = jArr3[i29];
                                                long[] jArr27 = jArr10;
                                                i31 = iArr8[i29];
                                                z9 = z8;
                                                i32 = iArr9[i29];
                                                jArr13 = jArr12;
                                                if (z9) {
                                                    int i6119 = i32 - i31;
                                                    System.arraycopy(jArr8, i31, jArr11, i30, i6119);
                                                    System.arraycopy(iArr4, i31, iArr10, i30, i6119);
                                                    System.arraycopy(iArr5, i31, iArr11, i30, i6119);
                                                }
                                                int i61110 = i21;
                                                while (i31 < i32) {
                                                    int[] iArr210 = iArr5;
                                                    int i61111 = i32;
                                                    long j211 = xi4Var2.d;
                                                    RoundingMode roundingMode7 = RoundingMode.FLOOR;
                                                    long jY18 = lw4.Y(j9, 1000000L, j211, roundingMode7);
                                                    jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode7);
                                                    int i61112 = i31;
                                                    if (i24 != 1) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    if (z10) {
                                                        j11 = j16;
                                                        jY3 = Math.max(j11, jY3);
                                                    } else {
                                                        j11 = j16;
                                                    }
                                                    jArr13[i30] = jY18 + jY3;
                                                    if (!z9) {
                                                    }
                                                    i30++;
                                                    j16 = j11;
                                                    i31 = i61112 + 1;
                                                    iArr5 = iArr210;
                                                    i32 = i61111;
                                                    i24 = i24;
                                                }
                                                j9 += jArr27[i29];
                                                i29++;
                                                i21 = i61110;
                                                z8 = z9;
                                                jArr12 = jArr13;
                                                iArr5 = iArr5;
                                                jArr10 = jArr27;
                                                i24 = i24;
                                            }
                                            ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                        }
                                        arrayList2 = arrayList2;
                                        arrayList2.add(ej4Var);
                                    }
                                } else {
                                    iY5 = 0;
                                }
                                iY6 = -1;
                                iA = eiVar.a();
                                ciVar = eiVar;
                                i8 = iY5;
                                j5 = xi4Var2.c;
                                i9 = i38;
                                i10 = xi4Var2.b;
                                jArr3 = xi4Var2.i;
                                jArr4 = xi4Var2.h;
                                String str5 = mc1Var.m;
                                i11 = mc1Var.B;
                                if (iA == -1) {
                                    jArr5 = new long[iB];
                                    iArr = new int[iB];
                                    jArr6 = new long[iB];
                                    iArrCopyOf = new int[iB];
                                    iY7 = iY6;
                                    i12 = iY4;
                                    jx2Var3 = jx2Var;
                                    i13 = i8;
                                    iY8 = iY2;
                                    iG = iY3;
                                    j6 = 0;
                                    j7 = 0;
                                    i14 = 0;
                                    i15 = 0;
                                    i16 = 0;
                                    i17 = iY;
                                    iG2 = 0;
                                    i18 = 0;
                                    while (true) {
                                        if (i18 >= iB) {
                                            i19 = i14;
                                            jArrCopyOf = jArr5;
                                            break;
                                        }
                                        zA = true;
                                        while (i16 == 0) {
                                            zA = aiVar.a();
                                            if (!zA) {
                                                break;
                                                break;
                                            }
                                            j7 = aiVar.d;
                                            i16 = aiVar.c;
                                            iB = iB;
                                            i14 = i14;
                                        }
                                        i22 = iB;
                                        i19 = i14;
                                        if (!zA) {
                                            qi5.g("Unexpected end of chunk data");
                                            jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                            int[] iArrCopyOf7 = Arrays.copyOf(iArr, i18);
                                            long[] jArrCopyOf7 = Arrays.copyOf(jArr6, i18);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                            iArr = iArrCopyOf7;
                                            jArr6 = jArrCopyOf7;
                                            iB = i18;
                                            break;
                                        }
                                        iY9 = i19;
                                        if (jx2Var2 != null) {
                                            while (iY9 == 0) {
                                                iY9 = jx2Var2.y();
                                                iG2 = jx2Var2.g();
                                                i12--;
                                            }
                                            iY9--;
                                        }
                                        jArr5[i18] = j7;
                                        iC = ciVar.c();
                                        iArr[i18] = iC;
                                        if (iC > i15) {
                                            i15 = iC;
                                        }
                                        int i514 = iY9;
                                        jArr6[i18] = j6 + ((long) iG2);
                                        if (jx2Var3 == null) {
                                            i23 = 1;
                                        } else {
                                            i23 = 0;
                                        }
                                        iArrCopyOf[i18] = i23;
                                        if (i18 == iY7) {
                                            iArrCopyOf[i18] = 1;
                                            i13--;
                                            if (i13 > 0) {
                                                jx2Var3.getClass();
                                                iY7 = jx2Var3.y() - 1;
                                            }
                                        }
                                        j6 += (long) iG;
                                        iY8--;
                                        if (iY8 != 0) {
                                        }
                                        j7 += (long) iArr[i18];
                                        i16--;
                                        i18++;
                                        i14 = i514;
                                        iB = i22;
                                    }
                                    int[] iArr211 = iArrCopyOf;
                                    i20 = i16;
                                    long j114 = j6 + ((long) iG2);
                                    if (jx2Var2 == null) {
                                        z4 = true;
                                        break;
                                    }
                                    while (true) {
                                        if (i12 <= 0) {
                                            z4 = true;
                                            break;
                                        }
                                        if (jx2Var2.y() != 0) {
                                            z4 = false;
                                            break;
                                        }
                                        jx2Var2.g();
                                        i12--;
                                    }
                                    if (i13 == 0) {
                                        StringBuilder sb10 = new StringBuilder("Inconsistent stbl box for track ");
                                        sc0.t(sb10, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                        sc0.t(sb10, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                        sb10.append(i17);
                                        sb10.append(", remainingSamplesAtTimestampOffset ");
                                        sb10.append(i19);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        sb10.append(str);
                                        qi5.g(sb10.toString());
                                    } else {
                                        StringBuilder sb11 = new StringBuilder("Inconsistent stbl box for track ");
                                        sc0.t(sb11, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                        sc0.t(sb11, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                        sb11.append(i17);
                                        sb11.append(", remainingSamplesAtTimestampOffset ");
                                        sb11.append(i19);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        sb11.append(str);
                                        qi5.g(sb11.toString());
                                    }
                                    i21 = i15;
                                    j8 = j114;
                                    jArr7 = jArr6;
                                    iArr2 = iArr211;
                                    jArr8 = jArrCopyOf;
                                    iArr3 = iArr;
                                } else {
                                    jArr5 = new long[iB];
                                    iArr = new int[iB];
                                    jArr6 = new long[iB];
                                    iArrCopyOf = new int[iB];
                                    iY7 = iY6;
                                    i12 = iY4;
                                    jx2Var3 = jx2Var;
                                    i13 = i8;
                                    iY8 = iY2;
                                    iG = iY3;
                                    j6 = 0;
                                    j7 = 0;
                                    i14 = 0;
                                    i15 = 0;
                                    i16 = 0;
                                    i17 = iY;
                                    iG2 = 0;
                                    i18 = 0;
                                    while (true) {
                                        if (i18 >= iB) {
                                            i19 = i14;
                                            jArrCopyOf = jArr5;
                                            break;
                                        }
                                        zA = true;
                                        while (i16 == 0) {
                                            zA = aiVar.a();
                                            if (!zA) {
                                                break;
                                                break;
                                            }
                                            j7 = aiVar.d;
                                            i16 = aiVar.c;
                                            iB = iB;
                                            i14 = i14;
                                        }
                                        i22 = iB;
                                        i19 = i14;
                                        if (!zA) {
                                            qi5.g("Unexpected end of chunk data");
                                            jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                            int[] iArrCopyOf8 = Arrays.copyOf(iArr, i18);
                                            long[] jArrCopyOf8 = Arrays.copyOf(jArr6, i18);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                            iArr = iArrCopyOf8;
                                            jArr6 = jArrCopyOf8;
                                            iB = i18;
                                            break;
                                        }
                                        iY9 = i19;
                                        if (jx2Var2 != null) {
                                            while (iY9 == 0) {
                                                iY9 = jx2Var2.y();
                                                iG2 = jx2Var2.g();
                                                i12--;
                                            }
                                            iY9--;
                                        }
                                        jArr5[i18] = j7;
                                        iC = ciVar.c();
                                        iArr[i18] = iC;
                                        if (iC > i15) {
                                            i15 = iC;
                                        }
                                        int i515 = iY9;
                                        jArr6[i18] = j6 + ((long) iG2);
                                        if (jx2Var3 == null) {
                                            i23 = 1;
                                        } else {
                                            i23 = 0;
                                        }
                                        iArrCopyOf[i18] = i23;
                                        if (i18 == iY7) {
                                            iArrCopyOf[i18] = 1;
                                            i13--;
                                            if (i13 > 0) {
                                                jx2Var3.getClass();
                                                iY7 = jx2Var3.y() - 1;
                                            }
                                        }
                                        j6 += (long) iG;
                                        iY8--;
                                        if (iY8 != 0) {
                                        }
                                        j7 += (long) iArr[i18];
                                        i16--;
                                        i18++;
                                        i14 = i515;
                                        iB = i22;
                                    }
                                    int[] iArr212 = iArrCopyOf;
                                    i20 = i16;
                                    long j115 = j6 + ((long) iG2);
                                    if (jx2Var2 == null) {
                                        z4 = true;
                                        break;
                                    }
                                    while (true) {
                                        if (i12 <= 0) {
                                            z4 = true;
                                            break;
                                        }
                                        if (jx2Var2.y() != 0) {
                                            z4 = false;
                                            break;
                                        }
                                        jx2Var2.g();
                                        i12--;
                                    }
                                    if (i13 == 0) {
                                        StringBuilder sb12 = new StringBuilder("Inconsistent stbl box for track ");
                                        sc0.t(sb12, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                        sc0.t(sb12, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                        sb12.append(i17);
                                        sb12.append(", remainingSamplesAtTimestampOffset ");
                                        sb12.append(i19);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        sb12.append(str);
                                        qi5.g(sb12.toString());
                                    } else {
                                        StringBuilder sb13 = new StringBuilder("Inconsistent stbl box for track ");
                                        sc0.t(sb13, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                        sc0.t(sb13, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                        sb13.append(i17);
                                        sb13.append(", remainingSamplesAtTimestampOffset ");
                                        sb13.append(i19);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        sb13.append(str);
                                        qi5.g(sb13.toString());
                                    }
                                    i21 = i15;
                                    j8 = j115;
                                    jArr7 = jArr6;
                                    iArr2 = iArr212;
                                    jArr8 = jArrCopyOf;
                                    iArr3 = iArr;
                                }
                                long j212 = xi4Var2.c;
                                int i61113 = lw4.a;
                                roundingMode = RoundingMode.FLOOR;
                                jY2 = lw4.Y(j8, 1000000L, j212, roundingMode);
                                if (jArr4 == 0) {
                                    lw4.X(jArr7, j5);
                                    ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr7, iArr2, jY2);
                                } else {
                                    jArr9 = jArr7;
                                    jArr10 = jArr4;
                                    if (jArr10.length == 1) {
                                        i24 = i10;
                                        if (i24 == 1) {
                                            jArr3.getClass();
                                            j14 = jArr3[0];
                                            jY4 = lw4.Y(jArr10[0], xi4Var2.c, xi4Var2.d, roundingMode) + j14;
                                            int length4 = jArr9.length - 1;
                                            int iH7 = lw4.h(4, 0, length4);
                                            int iH8 = lw4.h(jArr9.length - 4, 0, length4);
                                            j15 = jArr9[0];
                                            if (j15 <= j14) {
                                                z12 = false;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                long j213 = j8 - jY4;
                                                jY5 = lw4.Y(j14 - j15, i11, xi4Var2.c, roundingMode);
                                                jY6 = lw4.Y(j213, i11, xi4Var2.c, roundingMode);
                                                if (jY5 == 0) {
                                                    ug1Var.a = (int) jY5;
                                                    ug1Var.b = (int) jY6;
                                                    lw4.X(jArr9, j5);
                                                    ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                } else {
                                                    ug1Var.a = (int) jY5;
                                                    ug1Var.b = (int) jY6;
                                                    lw4.X(jArr9, j5);
                                                    ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                }
                                            }
                                        }
                                    } else {
                                        i24 = i10;
                                    }
                                    i25 = 1;
                                    if (jArr10.length != 1) {
                                        iArr4 = iArr3;
                                        iArr5 = iArr2;
                                        if (i24 == i25) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        iArr6 = new int[jArr10.length];
                                        iArr7 = new int[jArr10.length];
                                        jArr3.getClass();
                                        i26 = 0;
                                        z6 = false;
                                        i27 = 0;
                                        i28 = 0;
                                        while (i26 < jArr10.length) {
                                            iArr12 = iArr6;
                                            j12 = jArr3[i26];
                                            if (j12 != -1) {
                                                iArr13 = iArr7;
                                                i33 = i26;
                                                long jY19 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                i34 = 1;
                                                iArr12[i33] = lw4.e(jArr9, j12, true);
                                                iArr13[i33] = lw4.b(jArr9, j12 + jY19, z5);
                                                while (true) {
                                                    i35 = iArr12[i33];
                                                    i36 = iArr13[i33];
                                                    if (i35 >= i36) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr12[i33] = i35 + 1;
                                                    i34 = 1;
                                                }
                                                int i61114 = (i36 - i35) + i27;
                                                if (i28 != i35) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                z6 = z11 | z6;
                                                i28 = i36;
                                                i27 = i61114;
                                            } else {
                                                iArr13 = iArr7;
                                                i33 = i26;
                                            }
                                            i26 = i33 + 1;
                                            iArr6 = iArr12;
                                            iArr7 = iArr13;
                                        }
                                        iArr8 = iArr6;
                                        iArr9 = iArr7;
                                        if (i27 != iB) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        z8 = z7 | z6;
                                        if (z8) {
                                            jArr11 = new long[i27];
                                        } else {
                                            jArr11 = jArr8;
                                        }
                                        if (z8) {
                                            iArr10 = new int[i27];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z8) {
                                            i21 = 0;
                                        }
                                        if (z8) {
                                            iArr11 = new int[i27];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr12 = new long[i27];
                                        i29 = 0;
                                        i30 = 0;
                                        j9 = 0;
                                        while (i29 < jArr10.length) {
                                            j10 = jArr3[i29];
                                            long[] jArr28 = jArr10;
                                            i31 = iArr8[i29];
                                            z9 = z8;
                                            i32 = iArr9[i29];
                                            jArr13 = jArr12;
                                            if (z9) {
                                                int i61115 = i32 - i31;
                                                System.arraycopy(jArr8, i31, jArr11, i30, i61115);
                                                System.arraycopy(iArr4, i31, iArr10, i30, i61115);
                                                System.arraycopy(iArr5, i31, iArr11, i30, i61115);
                                            }
                                            int i61116 = i21;
                                            while (i31 < i32) {
                                                int[] iArr213 = iArr5;
                                                int i61117 = i32;
                                                long j214 = xi4Var2.d;
                                                RoundingMode roundingMode8 = RoundingMode.FLOOR;
                                                long jY110 = lw4.Y(j9, 1000000L, j214, roundingMode8);
                                                jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode8);
                                                int i61118 = i31;
                                                if (i24 != 1) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (z10) {
                                                    j11 = j16;
                                                    jY3 = Math.max(j11, jY3);
                                                } else {
                                                    j11 = j16;
                                                }
                                                jArr13[i30] = jY110 + jY3;
                                                if (!z9) {
                                                }
                                                i30++;
                                                j16 = j11;
                                                i31 = i61118 + 1;
                                                iArr5 = iArr213;
                                                i32 = i61117;
                                                i24 = i24;
                                            }
                                            j9 += jArr28[i29];
                                            i29++;
                                            i21 = i61116;
                                            z8 = z9;
                                            jArr12 = jArr13;
                                            iArr5 = iArr5;
                                            jArr10 = jArr28;
                                            i24 = i24;
                                        }
                                        ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                    } else if (jArr10[0] == 0) {
                                        jArr3.getClass();
                                        j13 = jArr3[0];
                                        while (i37 < jArr9.length) {
                                            jArr9[i37] = lw4.Y(jArr9[i37] - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR);
                                        }
                                        ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(j8 - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR));
                                    } else {
                                        i25 = 1;
                                        iArr4 = iArr3;
                                        iArr5 = iArr2;
                                        if (i24 == i25) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        iArr6 = new int[jArr10.length];
                                        iArr7 = new int[jArr10.length];
                                        jArr3.getClass();
                                        i26 = 0;
                                        z6 = false;
                                        i27 = 0;
                                        i28 = 0;
                                        while (i26 < jArr10.length) {
                                            iArr12 = iArr6;
                                            j12 = jArr3[i26];
                                            if (j12 != -1) {
                                                iArr13 = iArr7;
                                                i33 = i26;
                                                long jY111 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                i34 = 1;
                                                iArr12[i33] = lw4.e(jArr9, j12, true);
                                                iArr13[i33] = lw4.b(jArr9, j12 + jY111, z5);
                                                while (true) {
                                                    i35 = iArr12[i33];
                                                    i36 = iArr13[i33];
                                                    if (i35 >= i36) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr12[i33] = i35 + 1;
                                                    i34 = 1;
                                                }
                                                int i61119 = (i36 - i35) + i27;
                                                if (i28 != i35) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                z6 = z11 | z6;
                                                i28 = i36;
                                                i27 = i61119;
                                            } else {
                                                iArr13 = iArr7;
                                                i33 = i26;
                                            }
                                            i26 = i33 + 1;
                                            iArr6 = iArr12;
                                            iArr7 = iArr13;
                                        }
                                        iArr8 = iArr6;
                                        iArr9 = iArr7;
                                        if (i27 != iB) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        z8 = z7 | z6;
                                        if (z8) {
                                            jArr11 = new long[i27];
                                        } else {
                                            jArr11 = jArr8;
                                        }
                                        if (z8) {
                                            iArr10 = new int[i27];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z8) {
                                            i21 = 0;
                                        }
                                        if (z8) {
                                            iArr11 = new int[i27];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr12 = new long[i27];
                                        i29 = 0;
                                        i30 = 0;
                                        j9 = 0;
                                        while (i29 < jArr10.length) {
                                            j10 = jArr3[i29];
                                            long[] jArr29 = jArr10;
                                            i31 = iArr8[i29];
                                            z9 = z8;
                                            i32 = iArr9[i29];
                                            jArr13 = jArr12;
                                            if (z9) {
                                                int i611110 = i32 - i31;
                                                System.arraycopy(jArr8, i31, jArr11, i30, i611110);
                                                System.arraycopy(iArr4, i31, iArr10, i30, i611110);
                                                System.arraycopy(iArr5, i31, iArr11, i30, i611110);
                                            }
                                            int i611111 = i21;
                                            while (i31 < i32) {
                                                int[] iArr214 = iArr5;
                                                int i611112 = i32;
                                                long j215 = xi4Var2.d;
                                                RoundingMode roundingMode9 = RoundingMode.FLOOR;
                                                long jY112 = lw4.Y(j9, 1000000L, j215, roundingMode9);
                                                jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode9);
                                                int i611113 = i31;
                                                if (i24 != 1) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (z10) {
                                                    j11 = j16;
                                                    jY3 = Math.max(j11, jY3);
                                                } else {
                                                    j11 = j16;
                                                }
                                                jArr13[i30] = jY112 + jY3;
                                                if (!z9) {
                                                }
                                                i30++;
                                                j16 = j11;
                                                i31 = i611113 + 1;
                                                iArr5 = iArr214;
                                                i32 = i611112;
                                                i24 = i24;
                                            }
                                            j9 += jArr29[i29];
                                            i29++;
                                            i21 = i611111;
                                            z8 = z9;
                                            jArr12 = jArr13;
                                            iArr5 = iArr5;
                                            jArr10 = jArr29;
                                            i24 = i24;
                                        }
                                        ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                    }
                                    arrayList2 = arrayList2;
                                    arrayList2.add(ej4Var);
                                }
                            }
                            arrayList2.add(ej4Var);
                        }
                        i38 = i9 + 1;
                        arrayList2 = arrayList2;
                        arrayList = arrayList;
                        xhVar2 = xhVar;
                    } else {
                        i2 = -65536;
                    }
                    if (iG5 == 0 && iG6 == i2) {
                        if (iG7 == 65536 && iG8 == 0) {
                            i4 = 270;
                        } else {
                            i2 = -65536;
                            if (iG5 != i2) {
                            }
                            i3 = 0;
                        }
                        i3 = i4;
                    } else if (iG5 != i2 && iG6 == 0 && iG7 == 0 && iG8 == i2) {
                        i4 = 180;
                        i3 = i4;
                    } else {
                        i3 = 0;
                    }
                    if (j == jY) {
                        j2 = jW;
                    } else {
                        j2 = j;
                    }
                    j3 = c(yhVarY7.T).T;
                    if (j2 == jY) {
                        j4 = j3;
                    } else {
                        int i410 = lw4.a;
                        j4 = j3;
                        jY = lw4.Y(j2, 1000000L, j4, RoundingMode.FLOOR);
                    }
                    xh xhVarX10 = xhVarX3.x(1835626086);
                    xhVarX10.getClass();
                    xh xhVarX11 = xhVarX10.x(1937007212);
                    xhVarX11.getClass();
                    yh yhVarY16 = xhVarX3.y(1835296868);
                    yhVarY16.getClass();
                    jx2 jx2Var14 = yhVarY16.T;
                    jx2Var14.G(8);
                    iT = zh.t(jx2Var14.g());
                    if (iT == 0) {
                        i5 = 8;
                    } else {
                        i5 = 16;
                    }
                    jx2Var14.H(i5);
                    long jW3 = jx2Var14.w();
                    if (iT == 0) {
                        i6 = 4;
                    } else {
                        i6 = 8;
                    }
                    jx2Var14.H(i6);
                    int iA3 = jx2Var14.A();
                    pairCreate = Pair.create(Long.valueOf(jW3), "" + ((char) (((iA3 >> 10) & 31) + 96)) + ((char) (((iA3 >> 5) & 31) + 96)) + ((char) ((iA3 & 31) + 96)));
                    yhVarY = xhVarX11.y(1937011556);
                    if (yhVarY != null) {
                        throw nx2.a(null, "Malformed sample table (stbl) missing sample description (stsd)");
                    }
                    diVarE = e(yhVarY.T, iG4, i3, (String) pairCreate.second, ly0Var, z2);
                    if (z) {
                        arrayList = arrayList;
                        i7 = i;
                        jArr = null;
                        jArr2 = null;
                    } else {
                        arrayList = arrayList;
                        i7 = i;
                        jArr = null;
                        jArr2 = null;
                    }
                    if (((mc1) diVarE.d) != null) {
                        nf1Var = nf1Var;
                        xi4Var = new xi4(iG4, i7, ((Long) pairCreate.first).longValue(), j4, jY, (mc1) diVarE.d, diVarE.b, (yi4[]) diVarE.c, diVarE.a, jArr, jArr2);
                    }
                    xi4Var2 = (xi4) nf1Var.apply(xi4Var);
                    if (xi4Var2 == null) {
                        mc1Var = xi4Var2.f;
                        xh xhVarX12 = xhVar3.x(1835297121);
                        xhVarX12.getClass();
                        xh xhVarX13 = xhVarX12.x(1835626086);
                        xhVarX13.getClass();
                        xhVarX2 = xhVarX13.x(1937007212);
                        xhVarX2.getClass();
                        yhVarY2 = xhVarX2.y(1937011578);
                        if (yhVarY2 != null) {
                            eiVar = new lt2(yhVarY2, mc1Var);
                        } else {
                            yhVarY3 = xhVarX2.y(1937013298);
                            if (yhVarY3 != null) {
                                throw nx2.a(null, "Track has no sample table size information");
                            }
                            eiVar = new ei(yhVarY3);
                        }
                        iB = eiVar.b();
                        if (iB == 0) {
                            ej4Var = new ej4(xi4Var2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                            i9 = i38;
                        } else {
                            yhVarY4 = xhVarX2.y(1937007471);
                            if (yhVarY4 == null) {
                                yhVarY4 = xhVarX2.y(1668232756);
                                yhVarY4.getClass();
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            jx2 jx2Var15 = yhVarY4.T;
                            yh yhVarY17 = xhVarX2.y(1937011555);
                            yhVarY17.getClass();
                            jx2 jx2Var16 = yhVarY17.T;
                            yh yhVarY18 = xhVarX2.y(1937011827);
                            yhVarY18.getClass();
                            jx2 jx2Var17 = yhVarY18.T;
                            yhVarY5 = xhVarX2.y(1937011571);
                            if (yhVarY5 != null) {
                                jx2Var = yhVarY5.T;
                            } else {
                                jx2Var = null;
                            }
                            yhVarY6 = xhVarX2.y(1668576371);
                            if (yhVarY6 != null) {
                                jx2Var2 = yhVarY6.T;
                            } else {
                                jx2Var2 = null;
                            }
                            aiVar = new ai(jx2Var16, jx2Var15, z3);
                            jx2Var17.G(12);
                            iY = jx2Var17.y() - 1;
                            iY2 = jx2Var17.y();
                            iY3 = jx2Var17.y();
                            if (jx2Var2 != null) {
                                jx2Var2.G(12);
                                iY4 = jx2Var2.y();
                            } else {
                                iY4 = 0;
                            }
                            if (jx2Var != null) {
                                jx2Var.G(12);
                                iY5 = jx2Var.y();
                                if (iY5 > 0) {
                                    iY6 = jx2Var.y() - 1;
                                    jx2Var2 = jx2Var2;
                                } else {
                                    jx2Var = null;
                                }
                                iA = eiVar.a();
                                ciVar = eiVar;
                                i8 = iY5;
                                j5 = xi4Var2.c;
                                i9 = i38;
                                i10 = xi4Var2.b;
                                jArr3 = xi4Var2.i;
                                jArr4 = xi4Var2.h;
                                String str6 = mc1Var.m;
                                i11 = mc1Var.B;
                                if (iA == -1) {
                                    jArr5 = new long[iB];
                                    iArr = new int[iB];
                                    jArr6 = new long[iB];
                                    iArrCopyOf = new int[iB];
                                    iY7 = iY6;
                                    i12 = iY4;
                                    jx2Var3 = jx2Var;
                                    i13 = i8;
                                    iY8 = iY2;
                                    iG = iY3;
                                    j6 = 0;
                                    j7 = 0;
                                    i14 = 0;
                                    i15 = 0;
                                    i16 = 0;
                                    i17 = iY;
                                    iG2 = 0;
                                    i18 = 0;
                                    while (true) {
                                        if (i18 >= iB) {
                                            i19 = i14;
                                            jArrCopyOf = jArr5;
                                            break;
                                        }
                                        zA = true;
                                        while (i16 == 0) {
                                            zA = aiVar.a();
                                            if (!zA) {
                                                break;
                                                break;
                                            }
                                            j7 = aiVar.d;
                                            i16 = aiVar.c;
                                            iB = iB;
                                            i14 = i14;
                                        }
                                        i22 = iB;
                                        i19 = i14;
                                        if (!zA) {
                                            qi5.g("Unexpected end of chunk data");
                                            jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                            int[] iArrCopyOf9 = Arrays.copyOf(iArr, i18);
                                            long[] jArrCopyOf9 = Arrays.copyOf(jArr6, i18);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                            iArr = iArrCopyOf9;
                                            jArr6 = jArrCopyOf9;
                                            iB = i18;
                                            break;
                                        }
                                        iY9 = i19;
                                        if (jx2Var2 != null) {
                                            while (iY9 == 0) {
                                                iY9 = jx2Var2.y();
                                                iG2 = jx2Var2.g();
                                                i12--;
                                            }
                                            iY9--;
                                        }
                                        jArr5[i18] = j7;
                                        iC = ciVar.c();
                                        iArr[i18] = iC;
                                        if (iC > i15) {
                                            i15 = iC;
                                        }
                                        int i516 = iY9;
                                        jArr6[i18] = j6 + ((long) iG2);
                                        if (jx2Var3 == null) {
                                            i23 = 1;
                                        } else {
                                            i23 = 0;
                                        }
                                        iArrCopyOf[i18] = i23;
                                        if (i18 == iY7) {
                                            iArrCopyOf[i18] = 1;
                                            i13--;
                                            if (i13 > 0) {
                                                jx2Var3.getClass();
                                                iY7 = jx2Var3.y() - 1;
                                            }
                                        }
                                        j6 += (long) iG;
                                        iY8--;
                                        if (iY8 != 0) {
                                        }
                                        j7 += (long) iArr[i18];
                                        i16--;
                                        i18++;
                                        i14 = i516;
                                        iB = i22;
                                    }
                                    int[] iArr215 = iArrCopyOf;
                                    i20 = i16;
                                    long j116 = j6 + ((long) iG2);
                                    if (jx2Var2 == null) {
                                        z4 = true;
                                        break;
                                    }
                                    while (true) {
                                        if (i12 <= 0) {
                                            z4 = true;
                                            break;
                                        }
                                        if (jx2Var2.y() != 0) {
                                            z4 = false;
                                            break;
                                        }
                                        jx2Var2.g();
                                        i12--;
                                    }
                                    if (i13 == 0) {
                                        StringBuilder sb14 = new StringBuilder("Inconsistent stbl box for track ");
                                        sc0.t(sb14, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                        sc0.t(sb14, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                        sb14.append(i17);
                                        sb14.append(", remainingSamplesAtTimestampOffset ");
                                        sb14.append(i19);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        sb14.append(str);
                                        qi5.g(sb14.toString());
                                    } else {
                                        StringBuilder sb15 = new StringBuilder("Inconsistent stbl box for track ");
                                        sc0.t(sb15, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                        sc0.t(sb15, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                        sb15.append(i17);
                                        sb15.append(", remainingSamplesAtTimestampOffset ");
                                        sb15.append(i19);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        sb15.append(str);
                                        qi5.g(sb15.toString());
                                    }
                                    i21 = i15;
                                    j8 = j116;
                                    jArr7 = jArr6;
                                    iArr2 = iArr215;
                                    jArr8 = jArrCopyOf;
                                    iArr3 = iArr;
                                } else {
                                    jArr5 = new long[iB];
                                    iArr = new int[iB];
                                    jArr6 = new long[iB];
                                    iArrCopyOf = new int[iB];
                                    iY7 = iY6;
                                    i12 = iY4;
                                    jx2Var3 = jx2Var;
                                    i13 = i8;
                                    iY8 = iY2;
                                    iG = iY3;
                                    j6 = 0;
                                    j7 = 0;
                                    i14 = 0;
                                    i15 = 0;
                                    i16 = 0;
                                    i17 = iY;
                                    iG2 = 0;
                                    i18 = 0;
                                    while (true) {
                                        if (i18 >= iB) {
                                            i19 = i14;
                                            jArrCopyOf = jArr5;
                                            break;
                                        }
                                        zA = true;
                                        while (i16 == 0) {
                                            zA = aiVar.a();
                                            if (!zA) {
                                                break;
                                                break;
                                            }
                                            j7 = aiVar.d;
                                            i16 = aiVar.c;
                                            iB = iB;
                                            i14 = i14;
                                        }
                                        i22 = iB;
                                        i19 = i14;
                                        if (!zA) {
                                            qi5.g("Unexpected end of chunk data");
                                            jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                            int[] iArrCopyOf10 = Arrays.copyOf(iArr, i18);
                                            long[] jArrCopyOf10 = Arrays.copyOf(jArr6, i18);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                            iArr = iArrCopyOf10;
                                            jArr6 = jArrCopyOf10;
                                            iB = i18;
                                            break;
                                        }
                                        iY9 = i19;
                                        if (jx2Var2 != null) {
                                            while (iY9 == 0) {
                                                iY9 = jx2Var2.y();
                                                iG2 = jx2Var2.g();
                                                i12--;
                                            }
                                            iY9--;
                                        }
                                        jArr5[i18] = j7;
                                        iC = ciVar.c();
                                        iArr[i18] = iC;
                                        if (iC > i15) {
                                            i15 = iC;
                                        }
                                        int i517 = iY9;
                                        jArr6[i18] = j6 + ((long) iG2);
                                        if (jx2Var3 == null) {
                                            i23 = 1;
                                        } else {
                                            i23 = 0;
                                        }
                                        iArrCopyOf[i18] = i23;
                                        if (i18 == iY7) {
                                            iArrCopyOf[i18] = 1;
                                            i13--;
                                            if (i13 > 0) {
                                                jx2Var3.getClass();
                                                iY7 = jx2Var3.y() - 1;
                                            }
                                        }
                                        j6 += (long) iG;
                                        iY8--;
                                        if (iY8 != 0) {
                                        }
                                        j7 += (long) iArr[i18];
                                        i16--;
                                        i18++;
                                        i14 = i517;
                                        iB = i22;
                                    }
                                    int[] iArr216 = iArrCopyOf;
                                    i20 = i16;
                                    long j117 = j6 + ((long) iG2);
                                    if (jx2Var2 == null) {
                                        z4 = true;
                                        break;
                                    }
                                    while (true) {
                                        if (i12 <= 0) {
                                            z4 = true;
                                            break;
                                        }
                                        if (jx2Var2.y() != 0) {
                                            z4 = false;
                                            break;
                                        }
                                        jx2Var2.g();
                                        i12--;
                                    }
                                    if (i13 == 0) {
                                        StringBuilder sb16 = new StringBuilder("Inconsistent stbl box for track ");
                                        sc0.t(sb16, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                        sc0.t(sb16, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                        sb16.append(i17);
                                        sb16.append(", remainingSamplesAtTimestampOffset ");
                                        sb16.append(i19);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        sb16.append(str);
                                        qi5.g(sb16.toString());
                                    } else {
                                        StringBuilder sb17 = new StringBuilder("Inconsistent stbl box for track ");
                                        sc0.t(sb17, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                        sc0.t(sb17, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                        sb17.append(i17);
                                        sb17.append(", remainingSamplesAtTimestampOffset ");
                                        sb17.append(i19);
                                        if (z4) {
                                            str = ", ctts invalid";
                                        } else {
                                            str = "";
                                        }
                                        sb17.append(str);
                                        qi5.g(sb17.toString());
                                    }
                                    i21 = i15;
                                    j8 = j117;
                                    jArr7 = jArr6;
                                    iArr2 = iArr216;
                                    jArr8 = jArrCopyOf;
                                    iArr3 = iArr;
                                }
                                long j216 = xi4Var2.c;
                                int i611114 = lw4.a;
                                roundingMode = RoundingMode.FLOOR;
                                jY2 = lw4.Y(j8, 1000000L, j216, roundingMode);
                                if (jArr4 == 0) {
                                    lw4.X(jArr7, j5);
                                    ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr7, iArr2, jY2);
                                } else {
                                    jArr9 = jArr7;
                                    jArr10 = jArr4;
                                    if (jArr10.length == 1) {
                                        i24 = i10;
                                        if (i24 == 1) {
                                            jArr3.getClass();
                                            j14 = jArr3[0];
                                            jY4 = lw4.Y(jArr10[0], xi4Var2.c, xi4Var2.d, roundingMode) + j14;
                                            int length5 = jArr9.length - 1;
                                            int iH9 = lw4.h(4, 0, length5);
                                            int iH10 = lw4.h(jArr9.length - 4, 0, length5);
                                            j15 = jArr9[0];
                                            if (j15 <= j14) {
                                                z12 = false;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                long j217 = j8 - jY4;
                                                jY5 = lw4.Y(j14 - j15, i11, xi4Var2.c, roundingMode);
                                                jY6 = lw4.Y(j217, i11, xi4Var2.c, roundingMode);
                                                if (jY5 == 0) {
                                                    ug1Var.a = (int) jY5;
                                                    ug1Var.b = (int) jY6;
                                                    lw4.X(jArr9, j5);
                                                    ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                } else {
                                                    ug1Var.a = (int) jY5;
                                                    ug1Var.b = (int) jY6;
                                                    lw4.X(jArr9, j5);
                                                    ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                                }
                                            }
                                        }
                                    } else {
                                        i24 = i10;
                                    }
                                    i25 = 1;
                                    if (jArr10.length != 1) {
                                        iArr4 = iArr3;
                                        iArr5 = iArr2;
                                        if (i24 == i25) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        iArr6 = new int[jArr10.length];
                                        iArr7 = new int[jArr10.length];
                                        jArr3.getClass();
                                        i26 = 0;
                                        z6 = false;
                                        i27 = 0;
                                        i28 = 0;
                                        while (i26 < jArr10.length) {
                                            iArr12 = iArr6;
                                            j12 = jArr3[i26];
                                            if (j12 != -1) {
                                                iArr13 = iArr7;
                                                i33 = i26;
                                                long jY113 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                i34 = 1;
                                                iArr12[i33] = lw4.e(jArr9, j12, true);
                                                iArr13[i33] = lw4.b(jArr9, j12 + jY113, z5);
                                                while (true) {
                                                    i35 = iArr12[i33];
                                                    i36 = iArr13[i33];
                                                    if (i35 >= i36) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr12[i33] = i35 + 1;
                                                    i34 = 1;
                                                }
                                                int i611115 = (i36 - i35) + i27;
                                                if (i28 != i35) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                z6 = z11 | z6;
                                                i28 = i36;
                                                i27 = i611115;
                                            } else {
                                                iArr13 = iArr7;
                                                i33 = i26;
                                            }
                                            i26 = i33 + 1;
                                            iArr6 = iArr12;
                                            iArr7 = iArr13;
                                        }
                                        iArr8 = iArr6;
                                        iArr9 = iArr7;
                                        if (i27 != iB) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        z8 = z7 | z6;
                                        if (z8) {
                                            jArr11 = new long[i27];
                                        } else {
                                            jArr11 = jArr8;
                                        }
                                        if (z8) {
                                            iArr10 = new int[i27];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z8) {
                                            i21 = 0;
                                        }
                                        if (z8) {
                                            iArr11 = new int[i27];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr12 = new long[i27];
                                        i29 = 0;
                                        i30 = 0;
                                        j9 = 0;
                                        while (i29 < jArr10.length) {
                                            j10 = jArr3[i29];
                                            long[] jArr210 = jArr10;
                                            i31 = iArr8[i29];
                                            z9 = z8;
                                            i32 = iArr9[i29];
                                            jArr13 = jArr12;
                                            if (z9) {
                                                int i611116 = i32 - i31;
                                                System.arraycopy(jArr8, i31, jArr11, i30, i611116);
                                                System.arraycopy(iArr4, i31, iArr10, i30, i611116);
                                                System.arraycopy(iArr5, i31, iArr11, i30, i611116);
                                            }
                                            int i611117 = i21;
                                            while (i31 < i32) {
                                                int[] iArr217 = iArr5;
                                                int i611118 = i32;
                                                long j218 = xi4Var2.d;
                                                RoundingMode roundingMode10 = RoundingMode.FLOOR;
                                                long jY114 = lw4.Y(j9, 1000000L, j218, roundingMode10);
                                                jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode10);
                                                int i611119 = i31;
                                                if (i24 != 1) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (z10) {
                                                    j11 = j16;
                                                    jY3 = Math.max(j11, jY3);
                                                } else {
                                                    j11 = j16;
                                                }
                                                jArr13[i30] = jY114 + jY3;
                                                if (!z9) {
                                                }
                                                i30++;
                                                j16 = j11;
                                                i31 = i611119 + 1;
                                                iArr5 = iArr217;
                                                i32 = i611118;
                                                i24 = i24;
                                            }
                                            j9 += jArr210[i29];
                                            i29++;
                                            i21 = i611117;
                                            z8 = z9;
                                            jArr12 = jArr13;
                                            iArr5 = iArr5;
                                            jArr10 = jArr210;
                                            i24 = i24;
                                        }
                                        ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                    } else if (jArr10[0] == 0) {
                                        jArr3.getClass();
                                        j13 = jArr3[0];
                                        while (i37 < jArr9.length) {
                                            jArr9[i37] = lw4.Y(jArr9[i37] - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR);
                                        }
                                        ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(j8 - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR));
                                    } else {
                                        i25 = 1;
                                        iArr4 = iArr3;
                                        iArr5 = iArr2;
                                        if (i24 == i25) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        iArr6 = new int[jArr10.length];
                                        iArr7 = new int[jArr10.length];
                                        jArr3.getClass();
                                        i26 = 0;
                                        z6 = false;
                                        i27 = 0;
                                        i28 = 0;
                                        while (i26 < jArr10.length) {
                                            iArr12 = iArr6;
                                            j12 = jArr3[i26];
                                            if (j12 != -1) {
                                                iArr13 = iArr7;
                                                i33 = i26;
                                                long jY115 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                                i34 = 1;
                                                iArr12[i33] = lw4.e(jArr9, j12, true);
                                                iArr13[i33] = lw4.b(jArr9, j12 + jY115, z5);
                                                while (true) {
                                                    i35 = iArr12[i33];
                                                    i36 = iArr13[i33];
                                                    if (i35 >= i36) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr12[i33] = i35 + 1;
                                                    i34 = 1;
                                                }
                                                int i6111110 = (i36 - i35) + i27;
                                                if (i28 != i35) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                z6 = z11 | z6;
                                                i28 = i36;
                                                i27 = i6111110;
                                            } else {
                                                iArr13 = iArr7;
                                                i33 = i26;
                                            }
                                            i26 = i33 + 1;
                                            iArr6 = iArr12;
                                            iArr7 = iArr13;
                                        }
                                        iArr8 = iArr6;
                                        iArr9 = iArr7;
                                        if (i27 != iB) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        z8 = z7 | z6;
                                        if (z8) {
                                            jArr11 = new long[i27];
                                        } else {
                                            jArr11 = jArr8;
                                        }
                                        if (z8) {
                                            iArr10 = new int[i27];
                                        } else {
                                            iArr10 = iArr4;
                                        }
                                        if (z8) {
                                            i21 = 0;
                                        }
                                        if (z8) {
                                            iArr11 = new int[i27];
                                        } else {
                                            iArr11 = iArr5;
                                        }
                                        jArr12 = new long[i27];
                                        i29 = 0;
                                        i30 = 0;
                                        j9 = 0;
                                        while (i29 < jArr10.length) {
                                            j10 = jArr3[i29];
                                            long[] jArr211 = jArr10;
                                            i31 = iArr8[i29];
                                            z9 = z8;
                                            i32 = iArr9[i29];
                                            jArr13 = jArr12;
                                            if (z9) {
                                                int i6111111 = i32 - i31;
                                                System.arraycopy(jArr8, i31, jArr11, i30, i6111111);
                                                System.arraycopy(iArr4, i31, iArr10, i30, i6111111);
                                                System.arraycopy(iArr5, i31, iArr11, i30, i6111111);
                                            }
                                            int i6111112 = i21;
                                            while (i31 < i32) {
                                                int[] iArr218 = iArr5;
                                                int i6111113 = i32;
                                                long j219 = xi4Var2.d;
                                                RoundingMode roundingMode11 = RoundingMode.FLOOR;
                                                long jY116 = lw4.Y(j9, 1000000L, j219, roundingMode11);
                                                jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode11);
                                                int i6111114 = i31;
                                                if (i24 != 1) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (z10) {
                                                    j11 = j16;
                                                    jY3 = Math.max(j11, jY3);
                                                } else {
                                                    j11 = j16;
                                                }
                                                jArr13[i30] = jY116 + jY3;
                                                if (!z9) {
                                                }
                                                i30++;
                                                j16 = j11;
                                                i31 = i6111114 + 1;
                                                iArr5 = iArr218;
                                                i32 = i6111113;
                                                i24 = i24;
                                            }
                                            j9 += jArr211[i29];
                                            i29++;
                                            i21 = i6111112;
                                            z8 = z9;
                                            jArr12 = jArr13;
                                            iArr5 = iArr5;
                                            jArr10 = jArr211;
                                            i24 = i24;
                                        }
                                        ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                    }
                                    arrayList2 = arrayList2;
                                    arrayList2.add(ej4Var);
                                }
                            } else {
                                iY5 = 0;
                            }
                            iY6 = -1;
                            iA = eiVar.a();
                            ciVar = eiVar;
                            i8 = iY5;
                            j5 = xi4Var2.c;
                            i9 = i38;
                            i10 = xi4Var2.b;
                            jArr3 = xi4Var2.i;
                            jArr4 = xi4Var2.h;
                            String str7 = mc1Var.m;
                            i11 = mc1Var.B;
                            if (iA == -1) {
                                jArr5 = new long[iB];
                                iArr = new int[iB];
                                jArr6 = new long[iB];
                                iArrCopyOf = new int[iB];
                                iY7 = iY6;
                                i12 = iY4;
                                jx2Var3 = jx2Var;
                                i13 = i8;
                                iY8 = iY2;
                                iG = iY3;
                                j6 = 0;
                                j7 = 0;
                                i14 = 0;
                                i15 = 0;
                                i16 = 0;
                                i17 = iY;
                                iG2 = 0;
                                i18 = 0;
                                while (true) {
                                    if (i18 >= iB) {
                                        i19 = i14;
                                        jArrCopyOf = jArr5;
                                        break;
                                    }
                                    zA = true;
                                    while (i16 == 0) {
                                        zA = aiVar.a();
                                        if (!zA) {
                                            break;
                                            break;
                                        }
                                        j7 = aiVar.d;
                                        i16 = aiVar.c;
                                        iB = iB;
                                        i14 = i14;
                                    }
                                    i22 = iB;
                                    i19 = i14;
                                    if (!zA) {
                                        qi5.g("Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                        int[] iArrCopyOf11 = Arrays.copyOf(iArr, i18);
                                        long[] jArrCopyOf11 = Arrays.copyOf(jArr6, i18);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                        iArr = iArrCopyOf11;
                                        jArr6 = jArrCopyOf11;
                                        iB = i18;
                                        break;
                                    }
                                    iY9 = i19;
                                    if (jx2Var2 != null) {
                                        while (iY9 == 0) {
                                            iY9 = jx2Var2.y();
                                            iG2 = jx2Var2.g();
                                            i12--;
                                        }
                                        iY9--;
                                    }
                                    jArr5[i18] = j7;
                                    iC = ciVar.c();
                                    iArr[i18] = iC;
                                    if (iC > i15) {
                                        i15 = iC;
                                    }
                                    int i518 = iY9;
                                    jArr6[i18] = j6 + ((long) iG2);
                                    if (jx2Var3 == null) {
                                        i23 = 1;
                                    } else {
                                        i23 = 0;
                                    }
                                    iArrCopyOf[i18] = i23;
                                    if (i18 == iY7) {
                                        iArrCopyOf[i18] = 1;
                                        i13--;
                                        if (i13 > 0) {
                                            jx2Var3.getClass();
                                            iY7 = jx2Var3.y() - 1;
                                        }
                                    }
                                    j6 += (long) iG;
                                    iY8--;
                                    if (iY8 != 0) {
                                    }
                                    j7 += (long) iArr[i18];
                                    i16--;
                                    i18++;
                                    i14 = i518;
                                    iB = i22;
                                }
                                int[] iArr219 = iArrCopyOf;
                                i20 = i16;
                                long j118 = j6 + ((long) iG2);
                                if (jx2Var2 == null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i12 <= 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (jx2Var2.y() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    jx2Var2.g();
                                    i12--;
                                }
                                if (i13 == 0) {
                                    StringBuilder sb18 = new StringBuilder("Inconsistent stbl box for track ");
                                    sc0.t(sb18, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    sc0.t(sb18, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb18.append(i17);
                                    sb18.append(", remainingSamplesAtTimestampOffset ");
                                    sb18.append(i19);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    sb18.append(str);
                                    qi5.g(sb18.toString());
                                } else {
                                    StringBuilder sb19 = new StringBuilder("Inconsistent stbl box for track ");
                                    sc0.t(sb19, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    sc0.t(sb19, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb19.append(i17);
                                    sb19.append(", remainingSamplesAtTimestampOffset ");
                                    sb19.append(i19);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    sb19.append(str);
                                    qi5.g(sb19.toString());
                                }
                                i21 = i15;
                                j8 = j118;
                                jArr7 = jArr6;
                                iArr2 = iArr219;
                                jArr8 = jArrCopyOf;
                                iArr3 = iArr;
                            } else {
                                jArr5 = new long[iB];
                                iArr = new int[iB];
                                jArr6 = new long[iB];
                                iArrCopyOf = new int[iB];
                                iY7 = iY6;
                                i12 = iY4;
                                jx2Var3 = jx2Var;
                                i13 = i8;
                                iY8 = iY2;
                                iG = iY3;
                                j6 = 0;
                                j7 = 0;
                                i14 = 0;
                                i15 = 0;
                                i16 = 0;
                                i17 = iY;
                                iG2 = 0;
                                i18 = 0;
                                while (true) {
                                    if (i18 >= iB) {
                                        i19 = i14;
                                        jArrCopyOf = jArr5;
                                        break;
                                    }
                                    zA = true;
                                    while (i16 == 0) {
                                        zA = aiVar.a();
                                        if (!zA) {
                                            break;
                                            break;
                                        }
                                        j7 = aiVar.d;
                                        i16 = aiVar.c;
                                        iB = iB;
                                        i14 = i14;
                                    }
                                    i22 = iB;
                                    i19 = i14;
                                    if (!zA) {
                                        qi5.g("Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                        int[] iArrCopyOf12 = Arrays.copyOf(iArr, i18);
                                        long[] jArrCopyOf12 = Arrays.copyOf(jArr6, i18);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                        iArr = iArrCopyOf12;
                                        jArr6 = jArrCopyOf12;
                                        iB = i18;
                                        break;
                                    }
                                    iY9 = i19;
                                    if (jx2Var2 != null) {
                                        while (iY9 == 0) {
                                            iY9 = jx2Var2.y();
                                            iG2 = jx2Var2.g();
                                            i12--;
                                        }
                                        iY9--;
                                    }
                                    jArr5[i18] = j7;
                                    iC = ciVar.c();
                                    iArr[i18] = iC;
                                    if (iC > i15) {
                                        i15 = iC;
                                    }
                                    int i519 = iY9;
                                    jArr6[i18] = j6 + ((long) iG2);
                                    if (jx2Var3 == null) {
                                        i23 = 1;
                                    } else {
                                        i23 = 0;
                                    }
                                    iArrCopyOf[i18] = i23;
                                    if (i18 == iY7) {
                                        iArrCopyOf[i18] = 1;
                                        i13--;
                                        if (i13 > 0) {
                                            jx2Var3.getClass();
                                            iY7 = jx2Var3.y() - 1;
                                        }
                                    }
                                    j6 += (long) iG;
                                    iY8--;
                                    if (iY8 != 0) {
                                    }
                                    j7 += (long) iArr[i18];
                                    i16--;
                                    i18++;
                                    i14 = i519;
                                    iB = i22;
                                }
                                int[] iArr2110 = iArrCopyOf;
                                i20 = i16;
                                long j119 = j6 + ((long) iG2);
                                if (jx2Var2 == null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i12 <= 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (jx2Var2.y() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    jx2Var2.g();
                                    i12--;
                                }
                                if (i13 == 0) {
                                    StringBuilder sb110 = new StringBuilder("Inconsistent stbl box for track ");
                                    sc0.t(sb110, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    sc0.t(sb110, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb110.append(i17);
                                    sb110.append(", remainingSamplesAtTimestampOffset ");
                                    sb110.append(i19);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    sb110.append(str);
                                    qi5.g(sb110.toString());
                                } else {
                                    StringBuilder sb111 = new StringBuilder("Inconsistent stbl box for track ");
                                    sc0.t(sb111, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    sc0.t(sb111, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb111.append(i17);
                                    sb111.append(", remainingSamplesAtTimestampOffset ");
                                    sb111.append(i19);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    sb111.append(str);
                                    qi5.g(sb111.toString());
                                }
                                i21 = i15;
                                j8 = j119;
                                jArr7 = jArr6;
                                iArr2 = iArr2110;
                                jArr8 = jArrCopyOf;
                                iArr3 = iArr;
                            }
                            long j2110 = xi4Var2.c;
                            int i6111115 = lw4.a;
                            roundingMode = RoundingMode.FLOOR;
                            jY2 = lw4.Y(j8, 1000000L, j2110, roundingMode);
                            if (jArr4 == 0) {
                                lw4.X(jArr7, j5);
                                ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr7, iArr2, jY2);
                            } else {
                                jArr9 = jArr7;
                                jArr10 = jArr4;
                                if (jArr10.length == 1) {
                                    i24 = i10;
                                    if (i24 == 1) {
                                        jArr3.getClass();
                                        j14 = jArr3[0];
                                        jY4 = lw4.Y(jArr10[0], xi4Var2.c, xi4Var2.d, roundingMode) + j14;
                                        int length6 = jArr9.length - 1;
                                        int iH11 = lw4.h(4, 0, length6);
                                        int iH12 = lw4.h(jArr9.length - 4, 0, length6);
                                        j15 = jArr9[0];
                                        if (j15 <= j14) {
                                            z12 = false;
                                        } else {
                                            z12 = false;
                                        }
                                        if (z12) {
                                            long j2111 = j8 - jY4;
                                            jY5 = lw4.Y(j14 - j15, i11, xi4Var2.c, roundingMode);
                                            jY6 = lw4.Y(j2111, i11, xi4Var2.c, roundingMode);
                                            if (jY5 == 0) {
                                                ug1Var.a = (int) jY5;
                                                ug1Var.b = (int) jY6;
                                                lw4.X(jArr9, j5);
                                                ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                            } else {
                                                ug1Var.a = (int) jY5;
                                                ug1Var.b = (int) jY6;
                                                lw4.X(jArr9, j5);
                                                ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                            }
                                        }
                                    }
                                } else {
                                    i24 = i10;
                                }
                                i25 = 1;
                                if (jArr10.length != 1) {
                                    iArr4 = iArr3;
                                    iArr5 = iArr2;
                                    if (i24 == i25) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr6 = new int[jArr10.length];
                                    iArr7 = new int[jArr10.length];
                                    jArr3.getClass();
                                    i26 = 0;
                                    z6 = false;
                                    i27 = 0;
                                    i28 = 0;
                                    while (i26 < jArr10.length) {
                                        iArr12 = iArr6;
                                        j12 = jArr3[i26];
                                        if (j12 != -1) {
                                            iArr13 = iArr7;
                                            i33 = i26;
                                            long jY117 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                            i34 = 1;
                                            iArr12[i33] = lw4.e(jArr9, j12, true);
                                            iArr13[i33] = lw4.b(jArr9, j12 + jY117, z5);
                                            while (true) {
                                                i35 = iArr12[i33];
                                                i36 = iArr13[i33];
                                                if (i35 >= i36) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr12[i33] = i35 + 1;
                                                i34 = 1;
                                            }
                                            int i6111116 = (i36 - i35) + i27;
                                            if (i28 != i35) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            z6 = z11 | z6;
                                            i28 = i36;
                                            i27 = i6111116;
                                        } else {
                                            iArr13 = iArr7;
                                            i33 = i26;
                                        }
                                        i26 = i33 + 1;
                                        iArr6 = iArr12;
                                        iArr7 = iArr13;
                                    }
                                    iArr8 = iArr6;
                                    iArr9 = iArr7;
                                    if (i27 != iB) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z7 | z6;
                                    if (z8) {
                                        jArr11 = new long[i27];
                                    } else {
                                        jArr11 = jArr8;
                                    }
                                    if (z8) {
                                        iArr10 = new int[i27];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z8) {
                                        i21 = 0;
                                    }
                                    if (z8) {
                                        iArr11 = new int[i27];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr12 = new long[i27];
                                    i29 = 0;
                                    i30 = 0;
                                    j9 = 0;
                                    while (i29 < jArr10.length) {
                                        j10 = jArr3[i29];
                                        long[] jArr212 = jArr10;
                                        i31 = iArr8[i29];
                                        z9 = z8;
                                        i32 = iArr9[i29];
                                        jArr13 = jArr12;
                                        if (z9) {
                                            int i6111117 = i32 - i31;
                                            System.arraycopy(jArr8, i31, jArr11, i30, i6111117);
                                            System.arraycopy(iArr4, i31, iArr10, i30, i6111117);
                                            System.arraycopy(iArr5, i31, iArr11, i30, i6111117);
                                        }
                                        int i6111118 = i21;
                                        while (i31 < i32) {
                                            int[] iArr2111 = iArr5;
                                            int i6111119 = i32;
                                            long j2112 = xi4Var2.d;
                                            RoundingMode roundingMode12 = RoundingMode.FLOOR;
                                            long jY118 = lw4.Y(j9, 1000000L, j2112, roundingMode12);
                                            jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode12);
                                            int i61111110 = i31;
                                            if (i24 != 1) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                j11 = j16;
                                                jY3 = Math.max(j11, jY3);
                                            } else {
                                                j11 = j16;
                                            }
                                            jArr13[i30] = jY118 + jY3;
                                            if (!z9) {
                                            }
                                            i30++;
                                            j16 = j11;
                                            i31 = i61111110 + 1;
                                            iArr5 = iArr2111;
                                            i32 = i6111119;
                                            i24 = i24;
                                        }
                                        j9 += jArr212[i29];
                                        i29++;
                                        i21 = i6111118;
                                        z8 = z9;
                                        jArr12 = jArr13;
                                        iArr5 = iArr5;
                                        jArr10 = jArr212;
                                        i24 = i24;
                                    }
                                    ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                } else if (jArr10[0] == 0) {
                                    jArr3.getClass();
                                    j13 = jArr3[0];
                                    while (i37 < jArr9.length) {
                                        jArr9[i37] = lw4.Y(jArr9[i37] - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR);
                                    }
                                    ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(j8 - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR));
                                } else {
                                    i25 = 1;
                                    iArr4 = iArr3;
                                    iArr5 = iArr2;
                                    if (i24 == i25) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr6 = new int[jArr10.length];
                                    iArr7 = new int[jArr10.length];
                                    jArr3.getClass();
                                    i26 = 0;
                                    z6 = false;
                                    i27 = 0;
                                    i28 = 0;
                                    while (i26 < jArr10.length) {
                                        iArr12 = iArr6;
                                        j12 = jArr3[i26];
                                        if (j12 != -1) {
                                            iArr13 = iArr7;
                                            i33 = i26;
                                            long jY119 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                            i34 = 1;
                                            iArr12[i33] = lw4.e(jArr9, j12, true);
                                            iArr13[i33] = lw4.b(jArr9, j12 + jY119, z5);
                                            while (true) {
                                                i35 = iArr12[i33];
                                                i36 = iArr13[i33];
                                                if (i35 >= i36) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr12[i33] = i35 + 1;
                                                i34 = 1;
                                            }
                                            int i61111111 = (i36 - i35) + i27;
                                            if (i28 != i35) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            z6 = z11 | z6;
                                            i28 = i36;
                                            i27 = i61111111;
                                        } else {
                                            iArr13 = iArr7;
                                            i33 = i26;
                                        }
                                        i26 = i33 + 1;
                                        iArr6 = iArr12;
                                        iArr7 = iArr13;
                                    }
                                    iArr8 = iArr6;
                                    iArr9 = iArr7;
                                    if (i27 != iB) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z7 | z6;
                                    if (z8) {
                                        jArr11 = new long[i27];
                                    } else {
                                        jArr11 = jArr8;
                                    }
                                    if (z8) {
                                        iArr10 = new int[i27];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z8) {
                                        i21 = 0;
                                    }
                                    if (z8) {
                                        iArr11 = new int[i27];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr12 = new long[i27];
                                    i29 = 0;
                                    i30 = 0;
                                    j9 = 0;
                                    while (i29 < jArr10.length) {
                                        j10 = jArr3[i29];
                                        long[] jArr213 = jArr10;
                                        i31 = iArr8[i29];
                                        z9 = z8;
                                        i32 = iArr9[i29];
                                        jArr13 = jArr12;
                                        if (z9) {
                                            int i61111112 = i32 - i31;
                                            System.arraycopy(jArr8, i31, jArr11, i30, i61111112);
                                            System.arraycopy(iArr4, i31, iArr10, i30, i61111112);
                                            System.arraycopy(iArr5, i31, iArr11, i30, i61111112);
                                        }
                                        int i61111113 = i21;
                                        while (i31 < i32) {
                                            int[] iArr2112 = iArr5;
                                            int i61111114 = i32;
                                            long j2113 = xi4Var2.d;
                                            RoundingMode roundingMode13 = RoundingMode.FLOOR;
                                            long jY1110 = lw4.Y(j9, 1000000L, j2113, roundingMode13);
                                            jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode13);
                                            int i61111115 = i31;
                                            if (i24 != 1) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                j11 = j16;
                                                jY3 = Math.max(j11, jY3);
                                            } else {
                                                j11 = j16;
                                            }
                                            jArr13[i30] = jY1110 + jY3;
                                            if (!z9) {
                                            }
                                            i30++;
                                            j16 = j11;
                                            i31 = i61111115 + 1;
                                            iArr5 = iArr2112;
                                            i32 = i61111114;
                                            i24 = i24;
                                        }
                                        j9 += jArr213[i29];
                                        i29++;
                                        i21 = i61111113;
                                        z8 = z9;
                                        jArr12 = jArr13;
                                        iArr5 = iArr5;
                                        jArr10 = jArr213;
                                        i24 = i24;
                                    }
                                    ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                }
                                arrayList2 = arrayList2;
                                arrayList2.add(ej4Var);
                            }
                        }
                        arrayList2.add(ej4Var);
                    }
                    i38 = i9 + 1;
                    arrayList2 = arrayList2;
                    arrayList = arrayList;
                    xhVar2 = xhVar;
                }
                xi4Var = null;
                xi4Var2 = (xi4) nf1Var.apply(xi4Var);
                if (xi4Var2 == null) {
                    mc1Var = xi4Var2.f;
                    xh xhVarX14 = xhVar3.x(1835297121);
                    xhVarX14.getClass();
                    xh xhVarX15 = xhVarX14.x(1835626086);
                    xhVarX15.getClass();
                    xhVarX2 = xhVarX15.x(1937007212);
                    xhVarX2.getClass();
                    yhVarY2 = xhVarX2.y(1937011578);
                    if (yhVarY2 != null) {
                        eiVar = new lt2(yhVarY2, mc1Var);
                    } else {
                        yhVarY3 = xhVarX2.y(1937013298);
                        if (yhVarY3 != null) {
                            throw nx2.a(null, "Track has no sample table size information");
                        }
                        eiVar = new ei(yhVarY3);
                    }
                    iB = eiVar.b();
                    if (iB == 0) {
                        ej4Var = new ej4(xi4Var2, new long[0], new int[0], 0, new long[0], new int[0], 0L);
                        i9 = i38;
                    } else {
                        yhVarY4 = xhVarX2.y(1937007471);
                        if (yhVarY4 == null) {
                            yhVarY4 = xhVarX2.y(1668232756);
                            yhVarY4.getClass();
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        jx2 jx2Var18 = yhVarY4.T;
                        yh yhVarY19 = xhVarX2.y(1937011555);
                        yhVarY19.getClass();
                        jx2 jx2Var19 = yhVarY19.T;
                        yh yhVarY110 = xhVarX2.y(1937011827);
                        yhVarY110.getClass();
                        jx2 jx2Var110 = yhVarY110.T;
                        yhVarY5 = xhVarX2.y(1937011571);
                        if (yhVarY5 != null) {
                            jx2Var = yhVarY5.T;
                        } else {
                            jx2Var = null;
                        }
                        yhVarY6 = xhVarX2.y(1668576371);
                        if (yhVarY6 != null) {
                            jx2Var2 = yhVarY6.T;
                        } else {
                            jx2Var2 = null;
                        }
                        aiVar = new ai(jx2Var19, jx2Var18, z3);
                        jx2Var110.G(12);
                        iY = jx2Var110.y() - 1;
                        iY2 = jx2Var110.y();
                        iY3 = jx2Var110.y();
                        if (jx2Var2 != null) {
                            jx2Var2.G(12);
                            iY4 = jx2Var2.y();
                        } else {
                            iY4 = 0;
                        }
                        if (jx2Var != null) {
                            jx2Var.G(12);
                            iY5 = jx2Var.y();
                            if (iY5 > 0) {
                                iY6 = jx2Var.y() - 1;
                                jx2Var2 = jx2Var2;
                            } else {
                                jx2Var = null;
                            }
                            iA = eiVar.a();
                            ciVar = eiVar;
                            i8 = iY5;
                            j5 = xi4Var2.c;
                            i9 = i38;
                            i10 = xi4Var2.b;
                            jArr3 = xi4Var2.i;
                            jArr4 = xi4Var2.h;
                            String str8 = mc1Var.m;
                            i11 = mc1Var.B;
                            if (iA == -1) {
                                jArr5 = new long[iB];
                                iArr = new int[iB];
                                jArr6 = new long[iB];
                                iArrCopyOf = new int[iB];
                                iY7 = iY6;
                                i12 = iY4;
                                jx2Var3 = jx2Var;
                                i13 = i8;
                                iY8 = iY2;
                                iG = iY3;
                                j6 = 0;
                                j7 = 0;
                                i14 = 0;
                                i15 = 0;
                                i16 = 0;
                                i17 = iY;
                                iG2 = 0;
                                i18 = 0;
                                while (true) {
                                    if (i18 >= iB) {
                                        i19 = i14;
                                        jArrCopyOf = jArr5;
                                        break;
                                    }
                                    zA = true;
                                    while (i16 == 0) {
                                        zA = aiVar.a();
                                        if (!zA) {
                                            break;
                                            break;
                                        }
                                        j7 = aiVar.d;
                                        i16 = aiVar.c;
                                        iB = iB;
                                        i14 = i14;
                                    }
                                    i22 = iB;
                                    i19 = i14;
                                    if (!zA) {
                                        qi5.g("Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                        int[] iArrCopyOf13 = Arrays.copyOf(iArr, i18);
                                        long[] jArrCopyOf13 = Arrays.copyOf(jArr6, i18);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                        iArr = iArrCopyOf13;
                                        jArr6 = jArrCopyOf13;
                                        iB = i18;
                                        break;
                                    }
                                    iY9 = i19;
                                    if (jx2Var2 != null) {
                                        while (iY9 == 0) {
                                            iY9 = jx2Var2.y();
                                            iG2 = jx2Var2.g();
                                            i12--;
                                        }
                                        iY9--;
                                    }
                                    jArr5[i18] = j7;
                                    iC = ciVar.c();
                                    iArr[i18] = iC;
                                    if (iC > i15) {
                                        i15 = iC;
                                    }
                                    int i5110 = iY9;
                                    jArr6[i18] = j6 + ((long) iG2);
                                    if (jx2Var3 == null) {
                                        i23 = 1;
                                    } else {
                                        i23 = 0;
                                    }
                                    iArrCopyOf[i18] = i23;
                                    if (i18 == iY7) {
                                        iArrCopyOf[i18] = 1;
                                        i13--;
                                        if (i13 > 0) {
                                            jx2Var3.getClass();
                                            iY7 = jx2Var3.y() - 1;
                                        }
                                    }
                                    j6 += (long) iG;
                                    iY8--;
                                    if (iY8 != 0) {
                                    }
                                    j7 += (long) iArr[i18];
                                    i16--;
                                    i18++;
                                    i14 = i5110;
                                    iB = i22;
                                }
                                int[] iArr2113 = iArrCopyOf;
                                i20 = i16;
                                long j1110 = j6 + ((long) iG2);
                                if (jx2Var2 == null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i12 <= 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (jx2Var2.y() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    jx2Var2.g();
                                    i12--;
                                }
                                if (i13 == 0) {
                                    StringBuilder sb112 = new StringBuilder("Inconsistent stbl box for track ");
                                    sc0.t(sb112, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    sc0.t(sb112, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb112.append(i17);
                                    sb112.append(", remainingSamplesAtTimestampOffset ");
                                    sb112.append(i19);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    sb112.append(str);
                                    qi5.g(sb112.toString());
                                } else {
                                    StringBuilder sb113 = new StringBuilder("Inconsistent stbl box for track ");
                                    sc0.t(sb113, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    sc0.t(sb113, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb113.append(i17);
                                    sb113.append(", remainingSamplesAtTimestampOffset ");
                                    sb113.append(i19);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    sb113.append(str);
                                    qi5.g(sb113.toString());
                                }
                                i21 = i15;
                                j8 = j1110;
                                jArr7 = jArr6;
                                iArr2 = iArr2113;
                                jArr8 = jArrCopyOf;
                                iArr3 = iArr;
                            } else {
                                jArr5 = new long[iB];
                                iArr = new int[iB];
                                jArr6 = new long[iB];
                                iArrCopyOf = new int[iB];
                                iY7 = iY6;
                                i12 = iY4;
                                jx2Var3 = jx2Var;
                                i13 = i8;
                                iY8 = iY2;
                                iG = iY3;
                                j6 = 0;
                                j7 = 0;
                                i14 = 0;
                                i15 = 0;
                                i16 = 0;
                                i17 = iY;
                                iG2 = 0;
                                i18 = 0;
                                while (true) {
                                    if (i18 >= iB) {
                                        i19 = i14;
                                        jArrCopyOf = jArr5;
                                        break;
                                    }
                                    zA = true;
                                    while (i16 == 0) {
                                        zA = aiVar.a();
                                        if (!zA) {
                                            break;
                                            break;
                                        }
                                        j7 = aiVar.d;
                                        i16 = aiVar.c;
                                        iB = iB;
                                        i14 = i14;
                                    }
                                    i22 = iB;
                                    i19 = i14;
                                    if (!zA) {
                                        qi5.g("Unexpected end of chunk data");
                                        jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                        int[] iArrCopyOf14 = Arrays.copyOf(iArr, i18);
                                        long[] jArrCopyOf14 = Arrays.copyOf(jArr6, i18);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                        iArr = iArrCopyOf14;
                                        jArr6 = jArrCopyOf14;
                                        iB = i18;
                                        break;
                                    }
                                    iY9 = i19;
                                    if (jx2Var2 != null) {
                                        while (iY9 == 0) {
                                            iY9 = jx2Var2.y();
                                            iG2 = jx2Var2.g();
                                            i12--;
                                        }
                                        iY9--;
                                    }
                                    jArr5[i18] = j7;
                                    iC = ciVar.c();
                                    iArr[i18] = iC;
                                    if (iC > i15) {
                                        i15 = iC;
                                    }
                                    int i5111 = iY9;
                                    jArr6[i18] = j6 + ((long) iG2);
                                    if (jx2Var3 == null) {
                                        i23 = 1;
                                    } else {
                                        i23 = 0;
                                    }
                                    iArrCopyOf[i18] = i23;
                                    if (i18 == iY7) {
                                        iArrCopyOf[i18] = 1;
                                        i13--;
                                        if (i13 > 0) {
                                            jx2Var3.getClass();
                                            iY7 = jx2Var3.y() - 1;
                                        }
                                    }
                                    j6 += (long) iG;
                                    iY8--;
                                    if (iY8 != 0) {
                                    }
                                    j7 += (long) iArr[i18];
                                    i16--;
                                    i18++;
                                    i14 = i5111;
                                    iB = i22;
                                }
                                int[] iArr2114 = iArrCopyOf;
                                i20 = i16;
                                long j1111 = j6 + ((long) iG2);
                                if (jx2Var2 == null) {
                                    z4 = true;
                                    break;
                                }
                                while (true) {
                                    if (i12 <= 0) {
                                        z4 = true;
                                        break;
                                    }
                                    if (jx2Var2.y() != 0) {
                                        z4 = false;
                                        break;
                                    }
                                    jx2Var2.g();
                                    i12--;
                                }
                                if (i13 == 0) {
                                    StringBuilder sb114 = new StringBuilder("Inconsistent stbl box for track ");
                                    sc0.t(sb114, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    sc0.t(sb114, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb114.append(i17);
                                    sb114.append(", remainingSamplesAtTimestampOffset ");
                                    sb114.append(i19);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    sb114.append(str);
                                    qi5.g(sb114.toString());
                                } else {
                                    StringBuilder sb115 = new StringBuilder("Inconsistent stbl box for track ");
                                    sc0.t(sb115, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                    sc0.t(sb115, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                    sb115.append(i17);
                                    sb115.append(", remainingSamplesAtTimestampOffset ");
                                    sb115.append(i19);
                                    if (z4) {
                                        str = ", ctts invalid";
                                    } else {
                                        str = "";
                                    }
                                    sb115.append(str);
                                    qi5.g(sb115.toString());
                                }
                                i21 = i15;
                                j8 = j1111;
                                jArr7 = jArr6;
                                iArr2 = iArr2114;
                                jArr8 = jArrCopyOf;
                                iArr3 = iArr;
                            }
                            long j2114 = xi4Var2.c;
                            int i61111116 = lw4.a;
                            roundingMode = RoundingMode.FLOOR;
                            jY2 = lw4.Y(j8, 1000000L, j2114, roundingMode);
                            if (jArr4 == 0) {
                                lw4.X(jArr7, j5);
                                ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr7, iArr2, jY2);
                            } else {
                                jArr9 = jArr7;
                                jArr10 = jArr4;
                                if (jArr10.length == 1) {
                                    i24 = i10;
                                    if (i24 == 1) {
                                        jArr3.getClass();
                                        j14 = jArr3[0];
                                        jY4 = lw4.Y(jArr10[0], xi4Var2.c, xi4Var2.d, roundingMode) + j14;
                                        int length7 = jArr9.length - 1;
                                        int iH13 = lw4.h(4, 0, length7);
                                        int iH14 = lw4.h(jArr9.length - 4, 0, length7);
                                        j15 = jArr9[0];
                                        if (j15 <= j14) {
                                            z12 = false;
                                        } else {
                                            z12 = false;
                                        }
                                        if (z12) {
                                            long j2115 = j8 - jY4;
                                            jY5 = lw4.Y(j14 - j15, i11, xi4Var2.c, roundingMode);
                                            jY6 = lw4.Y(j2115, i11, xi4Var2.c, roundingMode);
                                            if (jY5 == 0) {
                                                ug1Var.a = (int) jY5;
                                                ug1Var.b = (int) jY6;
                                                lw4.X(jArr9, j5);
                                                ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                            } else {
                                                ug1Var.a = (int) jY5;
                                                ug1Var.b = (int) jY6;
                                                lw4.X(jArr9, j5);
                                                ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                            }
                                        }
                                    }
                                } else {
                                    i24 = i10;
                                }
                                i25 = 1;
                                if (jArr10.length != 1) {
                                    iArr4 = iArr3;
                                    iArr5 = iArr2;
                                    if (i24 == i25) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr6 = new int[jArr10.length];
                                    iArr7 = new int[jArr10.length];
                                    jArr3.getClass();
                                    i26 = 0;
                                    z6 = false;
                                    i27 = 0;
                                    i28 = 0;
                                    while (i26 < jArr10.length) {
                                        iArr12 = iArr6;
                                        j12 = jArr3[i26];
                                        if (j12 != -1) {
                                            iArr13 = iArr7;
                                            i33 = i26;
                                            long jY1111 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                            i34 = 1;
                                            iArr12[i33] = lw4.e(jArr9, j12, true);
                                            iArr13[i33] = lw4.b(jArr9, j12 + jY1111, z5);
                                            while (true) {
                                                i35 = iArr12[i33];
                                                i36 = iArr13[i33];
                                                if (i35 >= i36) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr12[i33] = i35 + 1;
                                                i34 = 1;
                                            }
                                            int i61111117 = (i36 - i35) + i27;
                                            if (i28 != i35) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            z6 = z11 | z6;
                                            i28 = i36;
                                            i27 = i61111117;
                                        } else {
                                            iArr13 = iArr7;
                                            i33 = i26;
                                        }
                                        i26 = i33 + 1;
                                        iArr6 = iArr12;
                                        iArr7 = iArr13;
                                    }
                                    iArr8 = iArr6;
                                    iArr9 = iArr7;
                                    if (i27 != iB) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z7 | z6;
                                    if (z8) {
                                        jArr11 = new long[i27];
                                    } else {
                                        jArr11 = jArr8;
                                    }
                                    if (z8) {
                                        iArr10 = new int[i27];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z8) {
                                        i21 = 0;
                                    }
                                    if (z8) {
                                        iArr11 = new int[i27];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr12 = new long[i27];
                                    i29 = 0;
                                    i30 = 0;
                                    j9 = 0;
                                    while (i29 < jArr10.length) {
                                        j10 = jArr3[i29];
                                        long[] jArr214 = jArr10;
                                        i31 = iArr8[i29];
                                        z9 = z8;
                                        i32 = iArr9[i29];
                                        jArr13 = jArr12;
                                        if (z9) {
                                            int i61111118 = i32 - i31;
                                            System.arraycopy(jArr8, i31, jArr11, i30, i61111118);
                                            System.arraycopy(iArr4, i31, iArr10, i30, i61111118);
                                            System.arraycopy(iArr5, i31, iArr11, i30, i61111118);
                                        }
                                        int i61111119 = i21;
                                        while (i31 < i32) {
                                            int[] iArr2115 = iArr5;
                                            int i611111110 = i32;
                                            long j2116 = xi4Var2.d;
                                            RoundingMode roundingMode14 = RoundingMode.FLOOR;
                                            long jY1112 = lw4.Y(j9, 1000000L, j2116, roundingMode14);
                                            jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode14);
                                            int i611111111 = i31;
                                            if (i24 != 1) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                j11 = j16;
                                                jY3 = Math.max(j11, jY3);
                                            } else {
                                                j11 = j16;
                                            }
                                            jArr13[i30] = jY1112 + jY3;
                                            if (!z9) {
                                            }
                                            i30++;
                                            j16 = j11;
                                            i31 = i611111111 + 1;
                                            iArr5 = iArr2115;
                                            i32 = i611111110;
                                            i24 = i24;
                                        }
                                        j9 += jArr214[i29];
                                        i29++;
                                        i21 = i61111119;
                                        z8 = z9;
                                        jArr12 = jArr13;
                                        iArr5 = iArr5;
                                        jArr10 = jArr214;
                                        i24 = i24;
                                    }
                                    ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                } else if (jArr10[0] == 0) {
                                    jArr3.getClass();
                                    j13 = jArr3[0];
                                    while (i37 < jArr9.length) {
                                        jArr9[i37] = lw4.Y(jArr9[i37] - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR);
                                    }
                                    ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(j8 - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR));
                                } else {
                                    i25 = 1;
                                    iArr4 = iArr3;
                                    iArr5 = iArr2;
                                    if (i24 == i25) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    iArr6 = new int[jArr10.length];
                                    iArr7 = new int[jArr10.length];
                                    jArr3.getClass();
                                    i26 = 0;
                                    z6 = false;
                                    i27 = 0;
                                    i28 = 0;
                                    while (i26 < jArr10.length) {
                                        iArr12 = iArr6;
                                        j12 = jArr3[i26];
                                        if (j12 != -1) {
                                            iArr13 = iArr7;
                                            i33 = i26;
                                            long jY1113 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                            i34 = 1;
                                            iArr12[i33] = lw4.e(jArr9, j12, true);
                                            iArr13[i33] = lw4.b(jArr9, j12 + jY1113, z5);
                                            while (true) {
                                                i35 = iArr12[i33];
                                                i36 = iArr13[i33];
                                                if (i35 >= i36) {
                                                    break;
                                                    break;
                                                }
                                                break;
                                                break;
                                                iArr12[i33] = i35 + 1;
                                                i34 = 1;
                                            }
                                            int i611111112 = (i36 - i35) + i27;
                                            if (i28 != i35) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            z6 = z11 | z6;
                                            i28 = i36;
                                            i27 = i611111112;
                                        } else {
                                            iArr13 = iArr7;
                                            i33 = i26;
                                        }
                                        i26 = i33 + 1;
                                        iArr6 = iArr12;
                                        iArr7 = iArr13;
                                    }
                                    iArr8 = iArr6;
                                    iArr9 = iArr7;
                                    if (i27 != iB) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    z8 = z7 | z6;
                                    if (z8) {
                                        jArr11 = new long[i27];
                                    } else {
                                        jArr11 = jArr8;
                                    }
                                    if (z8) {
                                        iArr10 = new int[i27];
                                    } else {
                                        iArr10 = iArr4;
                                    }
                                    if (z8) {
                                        i21 = 0;
                                    }
                                    if (z8) {
                                        iArr11 = new int[i27];
                                    } else {
                                        iArr11 = iArr5;
                                    }
                                    jArr12 = new long[i27];
                                    i29 = 0;
                                    i30 = 0;
                                    j9 = 0;
                                    while (i29 < jArr10.length) {
                                        j10 = jArr3[i29];
                                        long[] jArr215 = jArr10;
                                        i31 = iArr8[i29];
                                        z9 = z8;
                                        i32 = iArr9[i29];
                                        jArr13 = jArr12;
                                        if (z9) {
                                            int i611111113 = i32 - i31;
                                            System.arraycopy(jArr8, i31, jArr11, i30, i611111113);
                                            System.arraycopy(iArr4, i31, iArr10, i30, i611111113);
                                            System.arraycopy(iArr5, i31, iArr11, i30, i611111113);
                                        }
                                        int i611111114 = i21;
                                        while (i31 < i32) {
                                            int[] iArr2116 = iArr5;
                                            int i611111115 = i32;
                                            long j2117 = xi4Var2.d;
                                            RoundingMode roundingMode15 = RoundingMode.FLOOR;
                                            long jY1114 = lw4.Y(j9, 1000000L, j2117, roundingMode15);
                                            jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode15);
                                            int i611111116 = i31;
                                            if (i24 != 1) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                j11 = j16;
                                                jY3 = Math.max(j11, jY3);
                                            } else {
                                                j11 = j16;
                                            }
                                            jArr13[i30] = jY1114 + jY3;
                                            if (!z9) {
                                            }
                                            i30++;
                                            j16 = j11;
                                            i31 = i611111116 + 1;
                                            iArr5 = iArr2116;
                                            i32 = i611111115;
                                            i24 = i24;
                                        }
                                        j9 += jArr215[i29];
                                        i29++;
                                        i21 = i611111114;
                                        z8 = z9;
                                        jArr12 = jArr13;
                                        iArr5 = iArr5;
                                        jArr10 = jArr215;
                                        i24 = i24;
                                    }
                                    ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                                }
                                arrayList2 = arrayList2;
                                arrayList2.add(ej4Var);
                            }
                        } else {
                            iY5 = 0;
                        }
                        iY6 = -1;
                        iA = eiVar.a();
                        ciVar = eiVar;
                        i8 = iY5;
                        j5 = xi4Var2.c;
                        i9 = i38;
                        i10 = xi4Var2.b;
                        jArr3 = xi4Var2.i;
                        jArr4 = xi4Var2.h;
                        String str9 = mc1Var.m;
                        i11 = mc1Var.B;
                        if (iA == -1) {
                            jArr5 = new long[iB];
                            iArr = new int[iB];
                            jArr6 = new long[iB];
                            iArrCopyOf = new int[iB];
                            iY7 = iY6;
                            i12 = iY4;
                            jx2Var3 = jx2Var;
                            i13 = i8;
                            iY8 = iY2;
                            iG = iY3;
                            j6 = 0;
                            j7 = 0;
                            i14 = 0;
                            i15 = 0;
                            i16 = 0;
                            i17 = iY;
                            iG2 = 0;
                            i18 = 0;
                            while (true) {
                                if (i18 >= iB) {
                                    i19 = i14;
                                    jArrCopyOf = jArr5;
                                    break;
                                }
                                zA = true;
                                while (i16 == 0) {
                                    zA = aiVar.a();
                                    if (!zA) {
                                        break;
                                        break;
                                    }
                                    j7 = aiVar.d;
                                    i16 = aiVar.c;
                                    iB = iB;
                                    i14 = i14;
                                }
                                i22 = iB;
                                i19 = i14;
                                if (!zA) {
                                    qi5.g("Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                    int[] iArrCopyOf15 = Arrays.copyOf(iArr, i18);
                                    long[] jArrCopyOf15 = Arrays.copyOf(jArr6, i18);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                    iArr = iArrCopyOf15;
                                    jArr6 = jArrCopyOf15;
                                    iB = i18;
                                    break;
                                }
                                iY9 = i19;
                                if (jx2Var2 != null) {
                                    while (iY9 == 0) {
                                        iY9 = jx2Var2.y();
                                        iG2 = jx2Var2.g();
                                        i12--;
                                    }
                                    iY9--;
                                }
                                jArr5[i18] = j7;
                                iC = ciVar.c();
                                iArr[i18] = iC;
                                if (iC > i15) {
                                    i15 = iC;
                                }
                                int i5112 = iY9;
                                jArr6[i18] = j6 + ((long) iG2);
                                if (jx2Var3 == null) {
                                    i23 = 1;
                                } else {
                                    i23 = 0;
                                }
                                iArrCopyOf[i18] = i23;
                                if (i18 == iY7) {
                                    iArrCopyOf[i18] = 1;
                                    i13--;
                                    if (i13 > 0) {
                                        jx2Var3.getClass();
                                        iY7 = jx2Var3.y() - 1;
                                    }
                                }
                                j6 += (long) iG;
                                iY8--;
                                if (iY8 != 0) {
                                }
                                j7 += (long) iArr[i18];
                                i16--;
                                i18++;
                                i14 = i5112;
                                iB = i22;
                            }
                            int[] iArr2117 = iArrCopyOf;
                            i20 = i16;
                            long j1112 = j6 + ((long) iG2);
                            if (jx2Var2 == null) {
                                z4 = true;
                                break;
                            }
                            while (true) {
                                if (i12 <= 0) {
                                    z4 = true;
                                    break;
                                }
                                if (jx2Var2.y() != 0) {
                                    z4 = false;
                                    break;
                                }
                                jx2Var2.g();
                                i12--;
                            }
                            if (i13 == 0) {
                                StringBuilder sb116 = new StringBuilder("Inconsistent stbl box for track ");
                                sc0.t(sb116, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                sc0.t(sb116, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                sb116.append(i17);
                                sb116.append(", remainingSamplesAtTimestampOffset ");
                                sb116.append(i19);
                                if (z4) {
                                    str = ", ctts invalid";
                                } else {
                                    str = "";
                                }
                                sb116.append(str);
                                qi5.g(sb116.toString());
                            } else {
                                StringBuilder sb117 = new StringBuilder("Inconsistent stbl box for track ");
                                sc0.t(sb117, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                sc0.t(sb117, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                sb117.append(i17);
                                sb117.append(", remainingSamplesAtTimestampOffset ");
                                sb117.append(i19);
                                if (z4) {
                                    str = ", ctts invalid";
                                } else {
                                    str = "";
                                }
                                sb117.append(str);
                                qi5.g(sb117.toString());
                            }
                            i21 = i15;
                            j8 = j1112;
                            jArr7 = jArr6;
                            iArr2 = iArr2117;
                            jArr8 = jArrCopyOf;
                            iArr3 = iArr;
                        } else {
                            jArr5 = new long[iB];
                            iArr = new int[iB];
                            jArr6 = new long[iB];
                            iArrCopyOf = new int[iB];
                            iY7 = iY6;
                            i12 = iY4;
                            jx2Var3 = jx2Var;
                            i13 = i8;
                            iY8 = iY2;
                            iG = iY3;
                            j6 = 0;
                            j7 = 0;
                            i14 = 0;
                            i15 = 0;
                            i16 = 0;
                            i17 = iY;
                            iG2 = 0;
                            i18 = 0;
                            while (true) {
                                if (i18 >= iB) {
                                    i19 = i14;
                                    jArrCopyOf = jArr5;
                                    break;
                                }
                                zA = true;
                                while (i16 == 0) {
                                    zA = aiVar.a();
                                    if (!zA) {
                                        break;
                                        break;
                                    }
                                    j7 = aiVar.d;
                                    i16 = aiVar.c;
                                    iB = iB;
                                    i14 = i14;
                                }
                                i22 = iB;
                                i19 = i14;
                                if (!zA) {
                                    qi5.g("Unexpected end of chunk data");
                                    jArrCopyOf = Arrays.copyOf(jArr5, i18);
                                    int[] iArrCopyOf16 = Arrays.copyOf(iArr, i18);
                                    long[] jArrCopyOf16 = Arrays.copyOf(jArr6, i18);
                                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i18);
                                    iArr = iArrCopyOf16;
                                    jArr6 = jArrCopyOf16;
                                    iB = i18;
                                    break;
                                }
                                iY9 = i19;
                                if (jx2Var2 != null) {
                                    while (iY9 == 0) {
                                        iY9 = jx2Var2.y();
                                        iG2 = jx2Var2.g();
                                        i12--;
                                    }
                                    iY9--;
                                }
                                jArr5[i18] = j7;
                                iC = ciVar.c();
                                iArr[i18] = iC;
                                if (iC > i15) {
                                    i15 = iC;
                                }
                                int i5113 = iY9;
                                jArr6[i18] = j6 + ((long) iG2);
                                if (jx2Var3 == null) {
                                    i23 = 1;
                                } else {
                                    i23 = 0;
                                }
                                iArrCopyOf[i18] = i23;
                                if (i18 == iY7) {
                                    iArrCopyOf[i18] = 1;
                                    i13--;
                                    if (i13 > 0) {
                                        jx2Var3.getClass();
                                        iY7 = jx2Var3.y() - 1;
                                    }
                                }
                                j6 += (long) iG;
                                iY8--;
                                if (iY8 != 0) {
                                }
                                j7 += (long) iArr[i18];
                                i16--;
                                i18++;
                                i14 = i5113;
                                iB = i22;
                            }
                            int[] iArr2118 = iArrCopyOf;
                            i20 = i16;
                            long j1113 = j6 + ((long) iG2);
                            if (jx2Var2 == null) {
                                z4 = true;
                                break;
                            }
                            while (true) {
                                if (i12 <= 0) {
                                    z4 = true;
                                    break;
                                }
                                if (jx2Var2.y() != 0) {
                                    z4 = false;
                                    break;
                                }
                                jx2Var2.g();
                                i12--;
                            }
                            if (i13 == 0) {
                                StringBuilder sb118 = new StringBuilder("Inconsistent stbl box for track ");
                                sc0.t(sb118, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                sc0.t(sb118, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                sb118.append(i17);
                                sb118.append(", remainingSamplesAtTimestampOffset ");
                                sb118.append(i19);
                                if (z4) {
                                    str = ", ctts invalid";
                                } else {
                                    str = "";
                                }
                                sb118.append(str);
                                qi5.g(sb118.toString());
                            } else {
                                StringBuilder sb119 = new StringBuilder("Inconsistent stbl box for track ");
                                sc0.t(sb119, xi4Var2.a, ": remainingSynchronizationSamples ", i13, ", remainingSamplesAtTimestampDelta ");
                                sc0.t(sb119, iY8, ", remainingSamplesInChunk ", i20, ", remainingTimestampDeltaChanges ");
                                sb119.append(i17);
                                sb119.append(", remainingSamplesAtTimestampOffset ");
                                sb119.append(i19);
                                if (z4) {
                                    str = ", ctts invalid";
                                } else {
                                    str = "";
                                }
                                sb119.append(str);
                                qi5.g(sb119.toString());
                            }
                            i21 = i15;
                            j8 = j1113;
                            jArr7 = jArr6;
                            iArr2 = iArr2118;
                            jArr8 = jArrCopyOf;
                            iArr3 = iArr;
                        }
                        long j2118 = xi4Var2.c;
                        int i611111117 = lw4.a;
                        roundingMode = RoundingMode.FLOOR;
                        jY2 = lw4.Y(j8, 1000000L, j2118, roundingMode);
                        if (jArr4 == 0) {
                            lw4.X(jArr7, j5);
                            ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr7, iArr2, jY2);
                        } else {
                            jArr9 = jArr7;
                            jArr10 = jArr4;
                            if (jArr10.length == 1) {
                                i24 = i10;
                                if (i24 == 1) {
                                    jArr3.getClass();
                                    j14 = jArr3[0];
                                    jY4 = lw4.Y(jArr10[0], xi4Var2.c, xi4Var2.d, roundingMode) + j14;
                                    int length8 = jArr9.length - 1;
                                    int iH15 = lw4.h(4, 0, length8);
                                    int iH16 = lw4.h(jArr9.length - 4, 0, length8);
                                    j15 = jArr9[0];
                                    if (j15 <= j14) {
                                        z12 = false;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        long j2119 = j8 - jY4;
                                        jY5 = lw4.Y(j14 - j15, i11, xi4Var2.c, roundingMode);
                                        jY6 = lw4.Y(j2119, i11, xi4Var2.c, roundingMode);
                                        if (jY5 == 0) {
                                            ug1Var.a = (int) jY5;
                                            ug1Var.b = (int) jY6;
                                            lw4.X(jArr9, j5);
                                            ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                        } else {
                                            ug1Var.a = (int) jY5;
                                            ug1Var.b = (int) jY6;
                                            lw4.X(jArr9, j5);
                                            ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(jArr10[0], 1000000L, xi4Var2.d, roundingMode));
                                        }
                                    }
                                }
                            } else {
                                i24 = i10;
                            }
                            i25 = 1;
                            if (jArr10.length != 1) {
                                iArr4 = iArr3;
                                iArr5 = iArr2;
                                if (i24 == i25) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iArr6 = new int[jArr10.length];
                                iArr7 = new int[jArr10.length];
                                jArr3.getClass();
                                i26 = 0;
                                z6 = false;
                                i27 = 0;
                                i28 = 0;
                                while (i26 < jArr10.length) {
                                    iArr12 = iArr6;
                                    j12 = jArr3[i26];
                                    if (j12 != -1) {
                                        iArr13 = iArr7;
                                        i33 = i26;
                                        long jY1115 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                        i34 = 1;
                                        iArr12[i33] = lw4.e(jArr9, j12, true);
                                        iArr13[i33] = lw4.b(jArr9, j12 + jY1115, z5);
                                        while (true) {
                                            i35 = iArr12[i33];
                                            i36 = iArr13[i33];
                                            if (i35 >= i36) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr12[i33] = i35 + 1;
                                            i34 = 1;
                                        }
                                        int i611111118 = (i36 - i35) + i27;
                                        if (i28 != i35) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        z6 = z11 | z6;
                                        i28 = i36;
                                        i27 = i611111118;
                                    } else {
                                        iArr13 = iArr7;
                                        i33 = i26;
                                    }
                                    i26 = i33 + 1;
                                    iArr6 = iArr12;
                                    iArr7 = iArr13;
                                }
                                iArr8 = iArr6;
                                iArr9 = iArr7;
                                if (i27 != iB) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z7 | z6;
                                if (z8) {
                                    jArr11 = new long[i27];
                                } else {
                                    jArr11 = jArr8;
                                }
                                if (z8) {
                                    iArr10 = new int[i27];
                                } else {
                                    iArr10 = iArr4;
                                }
                                if (z8) {
                                    i21 = 0;
                                }
                                if (z8) {
                                    iArr11 = new int[i27];
                                } else {
                                    iArr11 = iArr5;
                                }
                                jArr12 = new long[i27];
                                i29 = 0;
                                i30 = 0;
                                j9 = 0;
                                while (i29 < jArr10.length) {
                                    j10 = jArr3[i29];
                                    long[] jArr216 = jArr10;
                                    i31 = iArr8[i29];
                                    z9 = z8;
                                    i32 = iArr9[i29];
                                    jArr13 = jArr12;
                                    if (z9) {
                                        int i611111119 = i32 - i31;
                                        System.arraycopy(jArr8, i31, jArr11, i30, i611111119);
                                        System.arraycopy(iArr4, i31, iArr10, i30, i611111119);
                                        System.arraycopy(iArr5, i31, iArr11, i30, i611111119);
                                    }
                                    int i6111111110 = i21;
                                    while (i31 < i32) {
                                        int[] iArr2119 = iArr5;
                                        int i6111111111 = i32;
                                        long j21110 = xi4Var2.d;
                                        RoundingMode roundingMode16 = RoundingMode.FLOOR;
                                        long jY1116 = lw4.Y(j9, 1000000L, j21110, roundingMode16);
                                        jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode16);
                                        int i6111111112 = i31;
                                        if (i24 != 1) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            j11 = j16;
                                            jY3 = Math.max(j11, jY3);
                                        } else {
                                            j11 = j16;
                                        }
                                        jArr13[i30] = jY1116 + jY3;
                                        if (!z9) {
                                        }
                                        i30++;
                                        j16 = j11;
                                        i31 = i6111111112 + 1;
                                        iArr5 = iArr2119;
                                        i32 = i6111111111;
                                        i24 = i24;
                                    }
                                    j9 += jArr216[i29];
                                    i29++;
                                    i21 = i6111111110;
                                    z8 = z9;
                                    jArr12 = jArr13;
                                    iArr5 = iArr5;
                                    jArr10 = jArr216;
                                    i24 = i24;
                                }
                                ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                            } else if (jArr10[0] == 0) {
                                jArr3.getClass();
                                j13 = jArr3[0];
                                while (i37 < jArr9.length) {
                                    jArr9[i37] = lw4.Y(jArr9[i37] - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR);
                                }
                                ej4Var = new ej4(xi4Var2, jArr8, iArr3, i21, jArr9, iArr2, lw4.Y(j8 - j13, 1000000L, xi4Var2.c, RoundingMode.FLOOR));
                            } else {
                                i25 = 1;
                                iArr4 = iArr3;
                                iArr5 = iArr2;
                                if (i24 == i25) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                iArr6 = new int[jArr10.length];
                                iArr7 = new int[jArr10.length];
                                jArr3.getClass();
                                i26 = 0;
                                z6 = false;
                                i27 = 0;
                                i28 = 0;
                                while (i26 < jArr10.length) {
                                    iArr12 = iArr6;
                                    j12 = jArr3[i26];
                                    if (j12 != -1) {
                                        iArr13 = iArr7;
                                        i33 = i26;
                                        long jY1117 = lw4.Y(jArr10[i26], xi4Var2.c, xi4Var2.d, RoundingMode.FLOOR);
                                        i34 = 1;
                                        iArr12[i33] = lw4.e(jArr9, j12, true);
                                        iArr13[i33] = lw4.b(jArr9, j12 + jY1117, z5);
                                        while (true) {
                                            i35 = iArr12[i33];
                                            i36 = iArr13[i33];
                                            if (i35 >= i36) {
                                                break;
                                                break;
                                            }
                                            break;
                                            break;
                                            iArr12[i33] = i35 + 1;
                                            i34 = 1;
                                        }
                                        int i6111111113 = (i36 - i35) + i27;
                                        if (i28 != i35) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        z6 = z11 | z6;
                                        i28 = i36;
                                        i27 = i6111111113;
                                    } else {
                                        iArr13 = iArr7;
                                        i33 = i26;
                                    }
                                    i26 = i33 + 1;
                                    iArr6 = iArr12;
                                    iArr7 = iArr13;
                                }
                                iArr8 = iArr6;
                                iArr9 = iArr7;
                                if (i27 != iB) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z7 | z6;
                                if (z8) {
                                    jArr11 = new long[i27];
                                } else {
                                    jArr11 = jArr8;
                                }
                                if (z8) {
                                    iArr10 = new int[i27];
                                } else {
                                    iArr10 = iArr4;
                                }
                                if (z8) {
                                    i21 = 0;
                                }
                                if (z8) {
                                    iArr11 = new int[i27];
                                } else {
                                    iArr11 = iArr5;
                                }
                                jArr12 = new long[i27];
                                i29 = 0;
                                i30 = 0;
                                j9 = 0;
                                while (i29 < jArr10.length) {
                                    j10 = jArr3[i29];
                                    long[] jArr217 = jArr10;
                                    i31 = iArr8[i29];
                                    z9 = z8;
                                    i32 = iArr9[i29];
                                    jArr13 = jArr12;
                                    if (z9) {
                                        int i6111111114 = i32 - i31;
                                        System.arraycopy(jArr8, i31, jArr11, i30, i6111111114);
                                        System.arraycopy(iArr4, i31, iArr10, i30, i6111111114);
                                        System.arraycopy(iArr5, i31, iArr11, i30, i6111111114);
                                    }
                                    int i6111111115 = i21;
                                    while (i31 < i32) {
                                        int[] iArr21110 = iArr5;
                                        int i6111111116 = i32;
                                        long j21111 = xi4Var2.d;
                                        RoundingMode roundingMode17 = RoundingMode.FLOOR;
                                        long jY1118 = lw4.Y(j9, 1000000L, j21111, roundingMode17);
                                        jY3 = lw4.Y(jArr9[i31] - j10, 1000000L, xi4Var2.c, roundingMode17);
                                        int i6111111117 = i31;
                                        if (i24 != 1) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            j11 = j16;
                                            jY3 = Math.max(j11, jY3);
                                        } else {
                                            j11 = j16;
                                        }
                                        jArr13[i30] = jY1118 + jY3;
                                        if (!z9) {
                                        }
                                        i30++;
                                        j16 = j11;
                                        i31 = i6111111117 + 1;
                                        iArr5 = iArr21110;
                                        i32 = i6111111116;
                                        i24 = i24;
                                    }
                                    j9 += jArr217[i29];
                                    i29++;
                                    i21 = i6111111115;
                                    z8 = z9;
                                    jArr12 = jArr13;
                                    iArr5 = iArr5;
                                    jArr10 = jArr217;
                                    i24 = i24;
                                }
                                ej4Var = new ej4(xi4Var2, jArr11, iArr10, i21, jArr12, iArr11, lw4.Y(j9, 1000000L, xi4Var2.d, RoundingMode.FLOOR));
                            }
                            arrayList2 = arrayList2;
                            arrayList2.add(ej4Var);
                        }
                    }
                    arrayList2.add(ej4Var);
                }
                i38 = i9 + 1;
                arrayList2 = arrayList2;
                arrayList = arrayList;
                xhVar2 = xhVar;
            }
            arrayList2 = arrayList2;
            i9 = i38;
            i38 = i9 + 1;
            arrayList2 = arrayList2;
            arrayList = arrayList;
            xhVar2 = xhVar;
        }
        return arrayList2;
    }
}
