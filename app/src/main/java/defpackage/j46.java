package defpackage;

import android.graphics.Color;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Map;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j46 {
    /* JADX WARN: Code duplicated, block: B:275:0x0610  */
    /* JADX WARN: Code duplicated, block: B:346:0x06db  */
    /* JADX WARN: Code duplicated, block: B:387:0x0752  */
    /* JADX WARN: Code duplicated, block: B:501:0x0754 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v45, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v48, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v68 */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Type inference failed for: r6v7, types: [cu] */
    /* JADX WARN: Type inference failed for: r6v8, types: [cu] */
    public static du a(String str, int i, int i2, Map map) throws gk {
        Charset charsetForName;
        int i3;
        int i4;
        dm2 dm2Var;
        int i5;
        lx4 lx4VarC;
        ?? r6;
        lx4 lx4Var;
        t80 t80Var;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        char c;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        }
        d31 d31Var = d31.R;
        p41 p41VarValueOf = map.containsKey(d31Var) ? p41.valueOf(map.get(d31Var).toString()) : p41.L;
        d31 d31Var2 = d31.T;
        int i10 = 4;
        int i11 = map.containsKey(d31Var2) ? Integer.parseInt(map.get(d31Var2).toString()) : 4;
        Charset charset = h31.b;
        d31 d31Var3 = d31.X;
        boolean z5 = map.containsKey(d31Var3) && Boolean.parseBoolean(map.get(d31Var3).toString());
        d31 d31Var4 = d31.W;
        boolean z6 = map.containsKey(d31Var4) && Boolean.parseBoolean(map.get(d31Var4).toString());
        d31 d31Var5 = d31.S;
        boolean zContainsKey = map.containsKey(d31Var5);
        if (zContainsKey) {
            try {
                charsetForName = Charset.forName(map.get(d31Var5).toString());
            } catch (UnsupportedCharsetException unused) {
                charsetForName = charset;
            }
        } else {
            charsetForName = charset;
        }
        int i12 = 1;
        if (z6) {
            if (charsetForName.equals(charset)) {
                charsetForName = null;
            }
            qa1 qa1Var = new qa1(str, charsetForName, z5, p41VarValueOf);
            p41 p41Var = (p41) qa1Var.e;
            lx4[] lx4VarArr = {qa1.r(1), qa1.r(2), qa1.r(3)};
            i4 = 0;
            l65[] l65VarArr = {qa1Var.k(lx4VarArr[0]), qa1Var.k(lx4VarArr[1]), qa1Var.k(lx4VarArr[2])};
            int i13 = Integer.MAX_VALUE;
            int i14 = 0;
            int i15 = -1;
            for (int i16 = 3; i14 < i16; i16 = 3) {
                l65 l65Var = l65VarArr[i14];
                int iT = l65Var.t((lx4) l65Var.T);
                if (h31.c(iT, lx4VarArr[i14], p41Var) && iT < i13) {
                    i15 = i14;
                    i13 = iT;
                }
                i14++;
            }
            if (i15 < 0) {
                throw new gk("Data too big for any version");
            }
            l65 l65Var2 = l65VarArr[i15];
            cu cuVar = new cu();
            ArrayList arrayList = (ArrayList) l65Var2.S;
            int size = arrayList.size();
            int i17 = 0;
            while (i17 < size) {
                Object obj = arrayList.get(i17);
                i17++;
                pl2 pl2Var = (pl2) obj;
                int i18 = pl2Var.c;
                l65 l65Var3 = pl2Var.e;
                qa1 qa1Var2 = (qa1) l65Var3.U;
                dm2 dm2Var2 = pl2Var.a;
                int i19 = i11;
                cuVar.b(dm2Var2.S, i10);
                int i20 = pl2Var.d;
                if (i20 > 0) {
                    cuVar.b(pl2Var.a(), dm2Var2.a((lx4) l65Var3.T));
                }
                if (dm2Var2 == dm2.ECI) {
                    cuVar.b(((t80) t80.U.get(((o01) qa1Var2.d).a[i18].charset().name())).R[0], 8);
                } else if (i20 > 0) {
                    String str2 = (String) qa1Var2.b;
                    int i21 = pl2Var.b;
                    h31.a(str2.substring(i21, i20 + i21), dm2Var2, cuVar, ((o01) qa1Var2.d).a[i18].charset());
                }
                i11 = i19;
                i10 = 4;
            }
            i3 = i11;
            lx4Var = (lx4) l65Var2.T;
            r6 = cuVar;
        } else {
            i3 = i11;
            i4 = 0;
            Charset charset2 = b24.b;
            dm2 dm2Var3 = dm2.BYTE;
            if (charset2 == null || !charset2.equals(charsetForName) || !h31.b(str)) {
                boolean z7 = false;
                boolean z8 = false;
                int i22 = 0;
                while (true) {
                    if (i22 < str.length()) {
                        char cCharAt = str.charAt(i22);
                        if (cCharAt >= '0' && cCharAt <= '9') {
                            z8 = true;
                        } else if ((cCharAt < '`' ? h31.a[cCharAt] : -1) != -1) {
                            z7 = true;
                        }
                        i22++;
                    } else {
                        if (z7) {
                            dm2Var = dm2.ALPHANUMERIC;
                            break;
                        }
                        if (z8) {
                            dm2Var = dm2.NUMERIC;
                            break;
                        }
                    }
                    dm2Var = dm2Var3;
                    break;
                }
            }
            dm2Var = dm2.KANJI;
            cu cuVar2 = new cu();
            if (dm2Var == dm2Var3 && zContainsKey && (t80Var = (t80) t80.U.get(charsetForName.name())) != null) {
                i5 = 4;
                cuVar2.b(7, 4);
                cuVar2.b(t80Var.R[0], 8);
            } else {
                i5 = 4;
            }
            if (z5) {
                cuVar2.b(5, i5);
            }
            cuVar2.b(dm2Var.S, i5);
            cu cuVar3 = new cu();
            h31.a(str, dm2Var, cuVar3, charsetForName);
            d31 d31Var6 = d31.U;
            if (map.containsKey(d31Var6)) {
                lx4 lx4VarC2 = lx4.c(Integer.parseInt(map.get(d31Var6).toString()));
                if (!h31.c(dm2Var.a(lx4VarC2) + cuVar2.S + cuVar3.S, lx4VarC2, p41VarValueOf)) {
                    throw new gk("Data too big for requested version");
                }
                lx4VarC = lx4VarC2;
            } else {
                int iA = dm2Var.a(lx4.c(1)) + cuVar2.S + cuVar3.S;
                int i23 = 1;
                while (true) {
                    if (i23 > 40) {
                        throw new gk("Data too big");
                    }
                    lx4 lx4VarC3 = lx4.c(i23);
                    if (h31.c(iA, lx4VarC3, p41VarValueOf)) {
                        int iA2 = dm2Var.a(lx4VarC3) + cuVar2.S + cuVar3.S;
                        int i24 = 1;
                        while (true) {
                            if (i24 > 40) {
                                throw new gk("Data too big");
                            }
                            lx4VarC = lx4.c(i24);
                            if (h31.c(iA2, lx4VarC, p41VarValueOf)) {
                                break;
                            }
                            i24++;
                            p41VarValueOf = p41VarValueOf;
                        }
                    } else {
                        i23++;
                        p41VarValueOf = p41VarValueOf;
                    }
                }
            }
            cu cuVar4 = new cu();
            int i25 = cuVar2.S;
            cuVar4.c(i25);
            for (int i26 = 0; i26 < i25; i26++) {
                cuVar4.a(cuVar2.e(i26));
            }
            int iG = dm2Var == dm2Var3 ? cuVar3.g() : str.length();
            int iA3 = dm2Var.a(lx4VarC);
            int i27 = 1 << iA3;
            if (iG >= i27) {
                StringBuilder sb = new StringBuilder();
                sb.append(iG);
                sb.append(" is bigger than ");
                sb.append(i27 - 1);
                throw new gk(sb.toString());
            }
            cuVar4.b(iG, iA3);
            int i28 = cuVar3.S;
            cuVar4.c(cuVar4.S + i28);
            for (int i29 = 0; i29 < i28; i29++) {
                cuVar4.a(cuVar3.e(i29));
            }
            r6 = cuVar4;
            lx4Var = lx4VarC;
        }
        jf4 jf4Var = lx4Var.c[p41VarValueOf.ordinal()];
        int i30 = lx4Var.d;
        int i31 = jf4Var.S;
        ru0[] ru0VarArr = (ru0[]) jf4Var.T;
        int length = ru0VarArr.length;
        int i32 = i4;
        int i33 = i32;
        while (i32 < length) {
            i33 += ru0VarArr[i32].a;
            i32++;
        }
        int i34 = i30 - (i33 * i31);
        int i35 = i34 * 8;
        if (r6.S > i35) {
            throw new gk("data bits cannot fit in the QR Code" + r6.S + " > " + i35);
        }
        for (int i36 = i4; i36 < 4 && r6.S < i35; i36++) {
            r6.a(i4);
        }
        ?? r11 = i4;
        int i37 = r6.S & 7;
        if (i37 > 0) {
            while (i37 < 8) {
                r6.a(r11);
                i37++;
                r11 = 0;
            }
        }
        int iG2 = i34 - r6.g();
        for (int i38 = 0; i38 < iG2; i38++) {
            r6.b((i38 & 1) == 0 ? 236 : 17, 8);
        }
        if (r6.S != i35) {
            throw new gk("Bits size does not equal capacity");
        }
        int i39 = 0;
        for (ru0 ru0Var : ru0VarArr) {
            i39 += ru0Var.a;
        }
        if (r6.g() != i34) {
            throw new gk("Number of bits and data bytes does not match");
        }
        ArrayList arrayList2 = new ArrayList(i39);
        int i40 = 0;
        int i41 = 0;
        int iMax = 0;
        int iMax2 = 0;
        ?? r7 = r6;
        while (i40 < i39) {
            int i42 = i12;
            int[] iArr = new int[i42];
            int[] iArr2 = new int[i42];
            if (i40 >= i39) {
                throw new gk("Block ID too large");
            }
            int i43 = i30 % i39;
            int i44 = i39 - i43;
            int i45 = i30 / i39;
            int i46 = i34 / i39;
            int i47 = i46 + 1;
            int i48 = i45 - i46;
            int i49 = (i45 + 1) - i47;
            if (i48 != i49) {
                throw new gk("EC bytes mismatch");
            }
            if (i39 != i44 + i43) {
                throw new gk("RS blocks mismatch");
            }
            if (i30 != ((i47 + i49) * i43) + ((i46 + i48) * i44)) {
                throw new gk("Total bytes mismatch");
            }
            if (i40 < i44) {
                c = 0;
                iArr[0] = i46;
                iArr2[0] = i48;
            } else {
                c = 0;
                iArr[0] = i47;
                iArr2[0] = i49;
            }
            int i50 = iArr[c];
            byte[] bArr = new byte[i50];
            int i51 = i41 * 8;
            int i52 = i40;
            int i53 = 0;
            while (i53 < i50) {
                int i54 = i53;
                int i55 = i39;
                int i56 = 0;
                for (int i57 = 0; i57 < 8; i57++) {
                    if (r7.e(i51)) {
                        i56 = (1 << (7 - i57)) | i56;
                    }
                    i51++;
                }
                bArr[i54] = (byte) i56;
                i53 = i54 + 1;
                i39 = i55;
            }
            int i58 = i39;
            int i59 = iArr2[0];
            int i60 = i50 + i59;
            int[] iArr3 = new int[i60];
            int i61 = 0;
            while (i61 < i50) {
                iArr3[i61] = bArr[i61] & 255;
                i61++;
                i60 = i60;
            }
            int i62 = i60;
            yg1 yg1Var = yg1.h;
            ArrayList arrayList3 = new ArrayList();
            ?? r25 = r7;
            p41 p41Var2 = p41VarValueOf;
            arrayList3.add(new zg1(yg1Var, new int[]{1}));
            if (i59 == 0) {
                throw new IllegalArgumentException("No error correction bytes");
            }
            int i63 = i62 - i59;
            if (i63 <= 0) {
                throw new IllegalArgumentException("No data bytes provided");
            }
            if (i59 >= arrayList3.size()) {
                zg1 zg1Var = (zg1) t00.h(1, arrayList3);
                int size2 = arrayList3.size();
                zg1 zg1VarG = zg1Var;
                while (size2 <= i59) {
                    int i64 = size2;
                    zg1VarG = zg1VarG.g(new zg1(yg1Var, new int[]{1, yg1Var.a[(i64 - 1) + yg1Var.g]}));
                    arrayList3.add(zg1VarG);
                    size2 = i64 + 1;
                    i30 = i30;
                    lx4Var = lx4Var;
                }
            }
            lx4 lx4Var2 = lx4Var;
            int i65 = i30;
            zg1 zg1Var2 = (zg1) arrayList3.get(i59);
            int[] iArr4 = new int[i63];
            System.arraycopy(iArr3, 0, iArr4, 0, i63);
            if (i63 == 0) {
                throw new IllegalArgumentException();
            }
            if (i63 > 1 && iArr4[0] == 0) {
                int i66 = 1;
                while (i66 < i63 && iArr4[i66] == 0) {
                    i66++;
                }
                if (i66 == i63) {
                    iArr4 = new int[]{0};
                } else {
                    int i67 = i63 - i66;
                    int[] iArr5 = new int[i67];
                    System.arraycopy(iArr4, i66, iArr5, 0, i67);
                    iArr4 = iArr5;
                }
            }
            if (i59 < 0) {
                throw new IllegalArgumentException();
            }
            int length2 = iArr4.length;
            int[] iArr6 = new int[length2 + i59];
            int i68 = 0;
            while (i68 < length2) {
                iArr6[i68] = yg1Var.c(iArr4[i68], 1);
                i68++;
                iArr4 = iArr4;
            }
            zg1 zg1Var3 = new zg1(yg1Var, iArr6);
            if (!yg1Var.equals(zg1Var2.a)) {
                throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
            }
            if (zg1Var2.e()) {
                throw new IllegalArgumentException("Divide by 0");
            }
            zg1 zg1VarA = yg1Var.c;
            int iB = yg1Var.b(zg1Var2.c(zg1Var2.d()));
            while (zg1Var3.d() >= zg1Var2.d() && !zg1Var3.e()) {
                int iD = zg1Var3.d() - zg1Var2.d();
                int iC = yg1Var.c(zg1Var3.c(zg1Var3.d()), iB);
                int i69 = iB;
                zg1 zg1VarH = zg1Var2.h(iD, iC);
                zg1VarA = zg1VarA.a(yg1Var.a(iD, iC));
                zg1Var3 = zg1Var3.a(zg1VarH);
                iB = i69;
            }
            int[] iArr7 = new zg1[]{zg1VarA, zg1Var3}[1].b;
            int length3 = i59 - iArr7.length;
            for (int i70 = 0; i70 < length3; i70++) {
                iArr3[i63 + i70] = 0;
            }
            System.arraycopy(iArr7, 0, iArr3, i63 + length3, iArr7.length);
            byte[] bArr2 = new byte[i59];
            for (int i71 = 0; i71 < i59; i71++) {
                bArr2[i71] = (byte) iArr3[i50 + i71];
            }
            arrayList2.add(new nu(bArr, bArr2));
            iMax = Math.max(iMax, i50);
            iMax2 = Math.max(iMax2, i59);
            i41 += iArr[0];
            i40 = i52 + 1;
            r7 = r25;
            i39 = i58;
            i30 = i65;
            p41VarValueOf = p41Var2;
            lx4Var = lx4Var2;
            i12 = 1;
        }
        lx4 lx4Var3 = lx4Var;
        p41 p41Var3 = p41VarValueOf;
        int i72 = i30;
        if (i34 != i41) {
            throw new gk("Data bytes does not match offset");
        }
        cu cuVar5 = new cu();
        for (int i73 = 0; i73 < iMax; i73++) {
            int size3 = arrayList2.size();
            int i74 = 0;
            while (i74 < size3) {
                Object obj2 = arrayList2.get(i74);
                i74++;
                byte[] bArr3 = ((nu) obj2).a;
                if (i73 < bArr3.length) {
                    cuVar5.b(bArr3[i73], 8);
                }
            }
        }
        for (int i75 = 0; i75 < iMax2; i75++) {
            int size4 = arrayList2.size();
            int i76 = 0;
            while (i76 < size4) {
                Object obj3 = arrayList2.get(i76);
                i76++;
                byte[] bArr4 = ((nu) obj3).b;
                if (i75 < bArr4.length) {
                    cuVar5.b(bArr4[i75], 8);
                }
            }
        }
        if (i72 != cuVar5.g()) {
            StringBuilder sbL = sc0.l(i72, "Interleaving error: ", " and ");
            sbL.append(cuVar5.g());
            sbL.append(" differ.");
            throw new gk(sbL.toString());
        }
        int i77 = (lx4Var3.a * 4) + 17;
        lt2 lt2Var = new lt2(i77, i77, 2);
        int i78 = lt2Var.T;
        int i79 = lt2Var.S;
        d31 d31Var7 = d31.V;
        if (map.containsKey(d31Var7)) {
            i6 = Integer.parseInt(map.get(d31Var7).toString());
            if (!(i6 >= 0 && i6 < 8)) {
                i6 = -1;
            }
        } else {
            i6 = -1;
        }
        if (i6 == -1) {
            int i80 = -1;
            int i81 = Integer.MAX_VALUE;
            int i82 = 0;
            while (i82 < 8) {
                p41 p41Var4 = p41Var3;
                ui5.a(cuVar5, p41Var4, lx4Var3, i82, lt2Var);
                int i83 = 0;
                int iA4 = pj5.a(lt2Var, false) + pj5.a(lt2Var, true);
                byte[][] bArr5 = (byte[][]) lt2Var.U;
                int i84 = 0;
                int i85 = 0;
                while (i84 < i78 - 1) {
                    byte[] bArr6 = bArr5[i84];
                    while (i83 < i79 - 1) {
                        byte b = bArr6[i83];
                        int i86 = i83 + 1;
                        int i87 = i83;
                        if (b == bArr6[i86]) {
                            byte[] bArr7 = bArr5[i84 + 1];
                            if (b == bArr7[i87] && b == bArr7[i86]) {
                                i85++;
                            }
                        }
                        i83 = i86;
                    }
                    i84++;
                    i83 = 0;
                }
                int i88 = (i85 * 3) + iA4;
                int i89 = 0;
                int i90 = 0;
                while (i89 < i78) {
                    int i91 = 0;
                    while (i91 < i79) {
                        byte[] bArr8 = bArr5[i89];
                        int i92 = i91 + 6;
                        int i93 = i90;
                        if (i92 < i79) {
                            i7 = i88;
                            byte b2 = 1;
                            if (bArr8[i91] == 1 && bArr8[i91 + 1] == 0 && bArr8[i91 + 2] == 1 && bArr8[i91 + 3] == 1 && bArr8[i91 + 4] == 1 && bArr8[i91 + 5] == 0 && bArr8[i92] == 1) {
                                int i94 = i91 - 4;
                                if (i94 < 0 || bArr8.length < i91) {
                                    z3 = false;
                                    break;
                                }
                                while (true) {
                                    if (i94 >= i91) {
                                        z3 = true;
                                        break;
                                    }
                                    if (bArr8[i94] == b2) {
                                        z3 = false;
                                        break;
                                    }
                                    i94++;
                                    b2 = 1;
                                }
                                if (!z3) {
                                    int i95 = i91 + 7;
                                    int i96 = i91 + 11;
                                    if (i95 < 0 || bArr8.length < i96) {
                                        z4 = false;
                                        break;
                                    }
                                    while (true) {
                                        if (i95 >= i96) {
                                            z4 = true;
                                            break;
                                        }
                                        int i97 = i95;
                                        if (bArr8[i95] == 1) {
                                            z4 = false;
                                            break;
                                        }
                                        i95 = i97 + 1;
                                    }
                                    if (z4) {
                                    }
                                }
                                i90 = i93 + 1;
                            }
                            i8 = i89 + 6;
                            if (i8 < i78) {
                                byte b3 = 1;
                                if (bArr5[i89][i91] != 1 && bArr5[i89 + 1][i91] == 0 && bArr5[i89 + 2][i91] == 1 && bArr5[i89 + 3][i91] == 1 && bArr5[i89 + 4][i91] == 1 && bArr5[i89 + 5][i91] == 0 && bArr5[i8][i91] == 1) {
                                    int i98 = i89 - 4;
                                    if (i98 < 0 || bArr5.length < i89) {
                                        z = false;
                                        break;
                                    }
                                    while (true) {
                                        if (i98 >= i89) {
                                            z = true;
                                            break;
                                        }
                                        if (bArr5[i98][i91] == b3) {
                                            z = false;
                                            break;
                                        }
                                        i98++;
                                        b3 = 1;
                                    }
                                    if (z) {
                                        i9 = i89;
                                    } else {
                                        int i99 = i89 + 7;
                                        int i100 = i89 + 11;
                                        if (i99 < 0 || bArr5.length < i100) {
                                            i9 = i89;
                                        } else {
                                            while (true) {
                                                if (i99 >= i100) {
                                                    i9 = i89;
                                                    z2 = true;
                                                    break;
                                                }
                                                i9 = i89;
                                                if (bArr5[i99][i91] != 1) {
                                                    i99++;
                                                    i89 = i9;
                                                }
                                            }
                                            if (z2) {
                                            }
                                        }
                                        z2 = false;
                                        if (z2) {
                                        }
                                    }
                                    i90++;
                                } else {
                                    i9 = i89;
                                }
                            } else {
                                i9 = i89;
                            }
                            i91++;
                            i88 = i7;
                            i89 = i9;
                        } else {
                            i7 = i88;
                        }
                        i90 = i93;
                        i8 = i89 + 6;
                        if (i8 < i78) {
                            byte b4 = 1;
                            if (bArr5[i89][i91] != 1) {
                                i9 = i89;
                            } else {
                                i9 = i89;
                            }
                        } else {
                            i9 = i89;
                        }
                        i91++;
                        i88 = i7;
                        i89 = i9;
                    }
                    i89++;
                }
                int i101 = (i90 * 40) + i88;
                int i102 = 0;
                int i103 = 0;
                while (i102 < i78) {
                    byte[] bArr9 = bArr5[i102];
                    int i104 = 0;
                    while (i104 < i79) {
                        int i105 = i102;
                        if (bArr9[i104] == 1) {
                            i103++;
                        }
                        i104++;
                        i102 = i105;
                    }
                    i102++;
                }
                int i106 = i78 * i79;
                int iAbs = (((Math.abs((i103 * 2) - i106) * 10) / i106) * 10) + i101;
                if (iAbs < i81) {
                    i81 = iAbs;
                    i80 = i82;
                }
                i82++;
                p41Var3 = p41Var4;
            }
            i6 = i80;
        }
        ui5.a(cuVar5, p41Var3, lx4Var3, i6, lt2Var);
        int i107 = i3 * 2;
        int i108 = i79 + i107;
        int i109 = i107 + i78;
        int iMax3 = Math.max(i, i108);
        int iMax4 = Math.max(i2, i109);
        int iMin = Math.min(iMax3 / i108, iMax4 / i109);
        int i110 = (iMax3 - (i79 * iMin)) / 2;
        int i111 = (iMax4 - (i78 * iMin)) / 2;
        du duVar = new du(iMax3, iMax4);
        int i112 = 0;
        while (i112 < i78) {
            int i113 = i110;
            int i114 = 0;
            while (i114 < i79) {
                if (lt2Var.e(i114, i112) == 1) {
                    duVar.e(i113, i111, iMin, iMin);
                }
                i114++;
                i113 += iMin;
            }
            i112++;
            i111 += iMin;
        }
        return duVar;
    }

    public static void b(zc zcVar) {
        float f = zcVar.getResources().getDisplayMetrics().density;
        EditText editText = new EditText(zcVar);
        editText.setHint(zcVar.getString(R.string.bug_report_hint));
        editText.setHintTextColor(Color.parseColor("#8A8A90"));
        editText.setTextColor(-1);
        editText.setTextSize(15.0f);
        editText.setMinLines(4);
        editText.setMaxLines(8);
        editText.setGravity(8388659);
        editText.setInputType(147457);
        int i = gv0.a;
        editText.setBackground(gv0.j(zcVar, 12, (8 & 4) != 0 ? Color.parseColor("#17171A") : 536870911, true));
        int i2 = (int) (14 * f);
        int i3 = (int) (12 * f);
        editText.setPadding(i2, i3, i2, i3);
        TextView textView = new TextView(zcVar);
        textView.setText(zcVar.getString(R.string.bug_report_contact_hint));
        textView.setTextColor(Color.parseColor("#B8B8BE"));
        textView.setTextSize(13.0f);
        EditText editText2 = new EditText(zcVar);
        editText2.setHint(zcVar.getString(R.string.bug_report_contact_placeholder));
        editText2.setHintTextColor(Color.parseColor("#8A8A90"));
        editText2.setTextColor(-1);
        editText2.setTextSize(15.0f);
        editText2.setMaxLines(1);
        editText2.setInputType(33);
        editText2.setBackground(gv0.j(zcVar, 12, (8 & 4) != 0 ? Color.parseColor("#17171A") : 536870911, true));
        editText2.setPadding(i2, i3, i2, i3);
        LinearLayout linearLayout = new LinearLayout(zcVar);
        linearLayout.setOrientation(1);
        int i4 = (int) (24 * f);
        linearLayout.setPadding(i4, (int) (4 * f), i4, 0);
        linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = i2;
        layoutParams.bottomMargin = (int) (6 * f);
        linearLayout.addView(textView, layoutParams);
        linearLayout.addView(editText2, new LinearLayout.LayoutParams(-1, -2));
        j9 j9Var = new j9(zcVar);
        j9Var.l(R.string.bug_report_title);
        j9Var.c(R.string.bug_report_message);
        k9 k9VarM = j9Var.setView(linearLayout).setPositiveButton(R.string.bug_report_send, new sx(editText, zcVar, editText2)).g(android.R.string.cancel, null).m();
        gv0.g(k9VarM);
        if (c96.c(zcVar)) {
            Window window = k9VarM.getWindow();
            if (window != null) {
                window.setSoftInputMode(3);
            }
            editText.setFocusableInTouchMode(false);
            editText.clearFocus();
            Button buttonG = k9VarM.g(-1);
            if (buttonG != null) {
                buttonG.requestFocus();
            }
            boolean z = xn4.a;
            xn4.f(editText, 12.0f);
            xn4.f(editText2, 12.0f);
        }
    }
}
