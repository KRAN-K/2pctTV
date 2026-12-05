package defpackage;

import com.google.mlkit.common.MlKitException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lx4 {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final lx4[] f = a();
    public final int a;
    public final int[] b;
    public final jf4[] c;
    public final int d;

    public lx4(int i, int[] iArr, jf4... jf4VarArr) {
        this.a = i;
        this.b = iArr;
        this.c = jf4VarArr;
        jf4 jf4Var = jf4VarArr[0];
        int i2 = jf4Var.S;
        int i3 = 0;
        for (ru0 ru0Var : (ru0[]) jf4Var.T) {
            i3 += (ru0Var.b + i2) * ru0Var.a;
        }
        this.d = i3;
    }

    public static lx4[] a() {
        int i = 1;
        int i2 = 11;
        int i3 = 16;
        int i4 = 10;
        int i5 = 13;
        int i6 = 17;
        lx4 lx4Var = new lx4(1, new int[0], new jf4(7, new ru0[]{new ru0(i, 19)}, i2), new jf4(i4, new ru0[]{new ru0(i, i3)}, i2), new jf4(i5, new ru0[]{new ru0(i, i5)}, i2), new jf4(i6, new ru0[]{new ru0(i, 9)}, i2));
        int i7 = 28;
        int i8 = 22;
        jf4[] jf4VarArr = {new jf4(i4, new ru0[]{new ru0(i, 34)}, i2), new jf4(i3, new ru0[]{new ru0(i, i7)}, i2), new jf4(i8, new ru0[]{new ru0(i, i8)}, i2), new jf4(i7, new ru0[]{new ru0(i, i3)}, i2)};
        int i9 = 2;
        lx4 lx4Var2 = new lx4(2, new int[]{6, 18}, jf4VarArr);
        int i10 = 26;
        lx4 lx4Var3 = new lx4(3, new int[]{6, 22}, new jf4(15, new ru0[]{new ru0(i, 55)}, i2), new jf4(i10, new ru0[]{new ru0(i, 44)}, i2), new jf4(18, new ru0[]{new ru0(i9, i6)}, i2), new jf4(i8, new ru0[]{new ru0(i9, 13)}, i2));
        lx4 lx4Var4 = new lx4(4, new int[]{6, 26}, new jf4(20, new ru0[]{new ru0(i, 80)}, i2), new jf4(18, new ru0[]{new ru0(i9, 32)}, i2), new jf4(i10, new ru0[]{new ru0(i9, 24)}, i2), new jf4(16, new ru0[]{new ru0(4, 9)}, i2));
        int i11 = 2;
        lx4 lx4Var5 = new lx4(5, new int[]{6, 30}, new jf4(i10, new ru0[]{new ru0(i, 108)}, i2), new jf4(24, new ru0[]{new ru0(i11, 43)}, i2), new jf4(18, new ru0[]{new ru0(i11, 15), new ru0(i11, 16)}, i2), new jf4(22, new ru0[]{new ru0(i11, i2), new ru0(i11, 12)}, i2));
        int i12 = 4;
        lx4 lx4Var6 = new lx4(6, new int[]{6, 34}, new jf4(18, new ru0[]{new ru0(i11, 68)}, i2), new jf4(16, new ru0[]{new ru0(i12, 27)}, i2), new jf4(24, new ru0[]{new ru0(i12, 19)}, i2), new jf4(28, new ru0[]{new ru0(i12, 15)}, i2));
        jf4 jf4Var = new jf4(20, new ru0[]{new ru0(2, 78)}, i2);
        int i13 = 4;
        int i14 = 18;
        jf4 jf4Var2 = new jf4(i14, new ru0[]{new ru0(i13, 31)}, i2);
        jf4 jf4Var3 = new jf4(i14, new ru0[]{new ru0(2, 14), new ru0(i13, 15)}, 11);
        ru0[] ru0VarArr = {new ru0(i13, 13), new ru0(1, 14)};
        int i15 = 11;
        lx4 lx4Var7 = new lx4(7, new int[]{6, 22, 38}, jf4Var, jf4Var2, jf4Var3, new jf4(26, ru0VarArr, i15));
        int i16 = 2;
        int i17 = 22;
        int i18 = 26;
        lx4 lx4Var8 = new lx4(8, new int[]{6, 24, 42}, new jf4(24, new ru0[]{new ru0(i16, 97)}, i15), new jf4(22, new ru0[]{new ru0(i16, 38), new ru0(i16, 39)}, i15), new jf4(i17, new ru0[]{new ru0(4, 18), new ru0(i16, 19)}, 11), new jf4(i18, new ru0[]{new ru0(4, 14), new ru0(2, 15)}, 11));
        int i19 = 2;
        int i20 = 11;
        int i21 = 4;
        lx4 lx4Var9 = new lx4(9, new int[]{6, 26, 46}, new jf4(30, new ru0[]{new ru0(i19, 116)}, i20), new jf4(22, new ru0[]{new ru0(3, 36), new ru0(i19, 37)}, i20), new jf4(20, new ru0[]{new ru0(i21, 16), new ru0(i21, 17)}, 11), new jf4(24, new ru0[]{new ru0(i21, 12), new ru0(i21, 13)}, 11));
        int i22 = 2;
        int i23 = 11;
        int i24 = 24;
        int i25 = 11;
        lx4 lx4Var10 = new lx4(10, new int[]{6, 28, 50}, new jf4(18, new ru0[]{new ru0(i22, 68), new ru0(i22, 69)}, i23), new jf4(26, new ru0[]{new ru0(4, 43), new ru0(1, 44)}, i23), new jf4(i24, new ru0[]{new ru0(6, 19), new ru0(2, 20)}, 11), new jf4(28, new ru0[]{new ru0(6, 15), new ru0(2, 16)}, i25));
        int i26 = 4;
        lx4 lx4Var11 = new lx4(11, new int[]{6, 30, 54}, new jf4(20, new ru0[]{new ru0(i26, 81)}, i25), new jf4(30, new ru0[]{new ru0(1, 50), new ru0(i26, 51)}, i25), new jf4(28, new ru0[]{new ru0(i26, 22), new ru0(i26, 23)}, 11), new jf4(24, new ru0[]{new ru0(3, 12), new ru0(8, 13)}, 11));
        int i27 = 2;
        int i28 = 11;
        int i29 = 26;
        int i30 = 4;
        int i31 = 11;
        lx4 lx4Var12 = new lx4(12, new int[]{6, 32, 58}, new jf4(24, new ru0[]{new ru0(i27, 92), new ru0(i27, 93)}, i28), new jf4(22, new ru0[]{new ru0(6, 36), new ru0(i27, 37)}, i28), new jf4(i29, new ru0[]{new ru0(4, 20), new ru0(6, 21)}, 11), new jf4(28, new ru0[]{new ru0(7, 14), new ru0(i30, 15)}, i31));
        jf4 jf4Var4 = new jf4(26, new ru0[]{new ru0(i30, 107)}, i31);
        jf4 jf4Var5 = new jf4(22, new ru0[]{new ru0(8, 37), new ru0(1, 38)}, i31);
        ru0[] ru0VarArr2 = {new ru0(8, 20), new ru0(4, 21)};
        int i32 = 11;
        int i33 = 12;
        lx4 lx4Var13 = new lx4(13, new int[]{6, 34, 62}, jf4Var4, jf4Var5, new jf4(24, ru0VarArr2, i32), new jf4(22, new ru0[]{new ru0(i33, i32), new ru0(4, i33)}, 11));
        ru0[] ru0VarArr3 = {new ru0(3, 115), new ru0(1, 116)};
        int i34 = 11;
        int i35 = 5;
        int i36 = 11;
        int i37 = 24;
        lx4 lx4Var14 = new lx4(14, new int[]{6, 26, 46, 66}, new jf4(30, ru0VarArr3, i34), new jf4(24, new ru0[]{new ru0(4, 40), new ru0(i35, 41)}, i34), new jf4(20, new ru0[]{new ru0(i34, 16), new ru0(i35, 17)}, i36), new jf4(i37, new ru0[]{new ru0(i36, 12), new ru0(5, 13)}, 11));
        int i38 = 5;
        ru0[] ru0VarArr4 = {new ru0(i38, 87), new ru0(1, 88)};
        int i39 = 11;
        jf4 jf4Var6 = new jf4(22, ru0VarArr4, i39);
        int i40 = 24;
        jf4 jf4Var7 = new jf4(i40, new ru0[]{new ru0(i38, 41), new ru0(i38, 42)}, i39);
        ru0[] ru0VarArr5 = {new ru0(i38, i40), new ru0(7, 25)};
        int i41 = 11;
        lx4 lx4Var15 = new lx4(15, new int[]{6, 26, 48, 70}, jf4Var6, jf4Var7, new jf4(30, ru0VarArr5, i41), new jf4(24, new ru0[]{new ru0(i41, 12), new ru0(7, 13)}, 11));
        ru0[] ru0VarArr6 = {new ru0(5, 98), new ru0(1, 99)};
        int i42 = 11;
        jf4 jf4Var8 = new jf4(24, ru0VarArr6, i42);
        jf4 jf4Var9 = new jf4(28, new ru0[]{new ru0(7, 45), new ru0(3, 46)}, i42);
        int i43 = 24;
        int i44 = 30;
        lx4 lx4Var16 = new lx4(16, new int[]{6, 26, 50, 74}, jf4Var8, jf4Var9, new jf4(i43, new ru0[]{new ru0(15, 19), new ru0(2, 20)}, 11), new jf4(i44, new ru0[]{new ru0(3, 15), new ru0(13, 16)}, 11));
        int i45 = 1;
        int i46 = 11;
        int i47 = 28;
        lx4 lx4Var17 = new lx4(17, new int[]{6, 30, 54, 78}, new jf4(28, new ru0[]{new ru0(i45, 107), new ru0(5, 108)}, i46), new jf4(28, new ru0[]{new ru0(10, 46), new ru0(i45, 47)}, i46), new jf4(28, new ru0[]{new ru0(i45, 22), new ru0(15, 23)}, 11), new jf4(i47, new ru0[]{new ru0(2, 14), new ru0(17, 15)}, 11));
        int i48 = 11;
        int i49 = 28;
        int i50 = 28;
        lx4 lx4Var18 = new lx4(18, new int[]{6, 30, 56, 82}, new jf4(30, new ru0[]{new ru0(5, 120), new ru0(1, 121)}, i48), new jf4(26, new ru0[]{new ru0(9, 43), new ru0(4, 44)}, i48), new jf4(i49, new ru0[]{new ru0(17, 22), new ru0(1, 23)}, 11), new jf4(i50, new ru0[]{new ru0(2, 14), new ru0(19, 15)}, 11));
        int i51 = 3;
        int i52 = 11;
        jf4 jf4Var10 = new jf4(28, new ru0[]{new ru0(i51, 113), new ru0(4, 114)}, i52);
        jf4 jf4Var11 = new jf4(26, new ru0[]{new ru0(i51, 44), new ru0(i52, 45)}, i52);
        int i53 = 26;
        lx4 lx4Var19 = new lx4(19, new int[]{6, 30, 58, 86}, jf4Var10, jf4Var11, new jf4(i53, new ru0[]{new ru0(17, 21), new ru0(4, 22)}, 11), new jf4(26, new ru0[]{new ru0(9, 13), new ru0(16, 14)}, 11));
        int i54 = 3;
        int i55 = 11;
        jf4 jf4Var12 = new jf4(28, new ru0[]{new ru0(i54, 107), new ru0(5, 108)}, i55);
        jf4 jf4Var13 = new jf4(26, new ru0[]{new ru0(i54, 41), new ru0(13, 42)}, i55);
        int i56 = 30;
        jf4 jf4Var14 = new jf4(i56, new ru0[]{new ru0(15, 24), new ru0(5, 25)}, 11);
        int i57 = 15;
        int i58 = 28;
        lx4 lx4Var20 = new lx4(20, new int[]{6, 34, 62, 90}, jf4Var12, jf4Var13, jf4Var14, new jf4(i58, new ru0[]{new ru0(i57, i57), new ru0(10, 16)}, 11));
        int i59 = 4;
        int i60 = 11;
        jf4 jf4Var15 = new jf4(i58, new ru0[]{new ru0(i59, 116), new ru0(i59, 117)}, i60);
        int i61 = 17;
        jf4 jf4Var16 = new jf4(26, new ru0[]{new ru0(i61, 42)}, i60);
        int i62 = 28;
        int i63 = 30;
        lx4 lx4Var21 = new lx4(21, new int[]{6, 28, 50, 72, 94}, jf4Var15, jf4Var16, new jf4(i62, new ru0[]{new ru0(i61, 22), new ru0(6, 23)}, 11), new jf4(i63, new ru0[]{new ru0(19, 16), new ru0(6, 17)}, 11));
        int i64 = 11;
        int i65 = 28;
        jf4 jf4Var17 = new jf4(i65, new ru0[]{new ru0(2, 111), new ru0(7, 112)}, i64);
        jf4 jf4Var18 = new jf4(i65, new ru0[]{new ru0(17, 46)}, i64);
        int i66 = 30;
        lx4 lx4Var22 = new lx4(22, new int[]{6, 26, 50, 74, 98}, jf4Var17, jf4Var18, new jf4(i66, new ru0[]{new ru0(7, 24), new ru0(16, 25)}, 11), new jf4(24, new ru0[]{new ru0(34, 13)}, 11));
        int[] iArr = {6, 30, 54, 78, MlKitException.MODEL_HASH_MISMATCH};
        jf4 jf4Var19 = new jf4(30, new ru0[]{new ru0(4, 121), new ru0(5, 122)}, 11);
        int i67 = 11;
        jf4 jf4Var20 = new jf4(28, new ru0[]{new ru0(4, 47), new ru0(14, 48)}, i67);
        int i68 = 30;
        jf4 jf4Var21 = new jf4(i68, new ru0[]{new ru0(i67, 24), new ru0(14, 25)}, 11);
        int i69 = 16;
        lx4 lx4Var23 = new lx4(23, iArr, jf4Var19, jf4Var20, jf4Var21, new jf4(30, new ru0[]{new ru0(i69, 15), new ru0(14, i69)}, 11));
        int i70 = 6;
        ru0[] ru0VarArr7 = {new ru0(i70, 117), new ru0(4, 118)};
        int i71 = 11;
        jf4 jf4Var22 = new jf4(30, ru0VarArr7, i71);
        jf4 jf4Var23 = new jf4(28, new ru0[]{new ru0(i70, 45), new ru0(14, 46)}, i71);
        int i72 = 16;
        int i73 = 30;
        int i74 = 30;
        lx4 lx4Var24 = new lx4(24, new int[]{6, 28, 54, 80, 106}, jf4Var22, jf4Var23, new jf4(i73, new ru0[]{new ru0(i71, 24), new ru0(i72, 25)}, 11), new jf4(i74, new ru0[]{new ru0(i73, i72), new ru0(2, 17)}, 11));
        int i75 = 8;
        int i76 = 11;
        int i77 = 22;
        lx4 lx4Var25 = new lx4(25, new int[]{6, 32, 58, 84, 110}, new jf4(26, new ru0[]{new ru0(i75, 106), new ru0(4, 107)}, i76), new jf4(28, new ru0[]{new ru0(i75, 47), new ru0(13, 48)}, i76), new jf4(30, new ru0[]{new ru0(7, 24), new ru0(i77, 25)}, 11), new jf4(30, new ru0[]{new ru0(i77, 15), new ru0(13, 16)}, 11));
        int i78 = 28;
        int i79 = 30;
        lx4 lx4Var26 = new lx4(26, new int[]{6, 30, 58, 86, 114}, new jf4(i78, new ru0[]{new ru0(10, 114), new ru0(2, 115)}, 11), new jf4(i78, new ru0[]{new ru0(19, 46), new ru0(4, 47)}, 11), new jf4(28, new ru0[]{new ru0(i78, 22), new ru0(6, 23)}, 11), new jf4(i79, new ru0[]{new ru0(33, 16), new ru0(4, 17)}, 11));
        int i80 = 11;
        int i81 = 30;
        int i82 = 30;
        lx4 lx4Var27 = new lx4(27, new int[]{6, 34, 62, 90, 118}, new jf4(30, new ru0[]{new ru0(8, 122), new ru0(4, 123)}, i80), new jf4(28, new ru0[]{new ru0(22, 45), new ru0(3, 46)}, i80), new jf4(i81, new ru0[]{new ru0(8, 23), new ru0(26, 24)}, 11), new jf4(i82, new ru0[]{new ru0(12, 15), new ru0(28, 16)}, 11));
        int i83 = 3;
        ru0[] ru0VarArr8 = {new ru0(i83, 117), new ru0(10, 118)};
        int i84 = 11;
        jf4 jf4Var24 = new jf4(30, ru0VarArr8, i84);
        jf4 jf4Var25 = new jf4(28, new ru0[]{new ru0(i83, 45), new ru0(23, 46)}, i84);
        int i85 = 11;
        lx4 lx4Var28 = new lx4(28, new int[]{6, 26, 50, 74, 98, 122}, jf4Var24, jf4Var25, new jf4(30, new ru0[]{new ru0(4, 24), new ru0(31, 25)}, i85), new jf4(30, new ru0[]{new ru0(i85, 15), new ru0(31, 16)}, 11));
        int i86 = 7;
        int i87 = 11;
        lx4 lx4Var29 = new lx4(29, new int[]{6, 30, 54, 78, MlKitException.MODEL_HASH_MISMATCH, 126}, new jf4(30, new ru0[]{new ru0(i86, 116), new ru0(i86, 117)}, i87), new jf4(28, new ru0[]{new ru0(21, 45), new ru0(i86, 46)}, i87), new jf4(30, new ru0[]{new ru0(1, 23), new ru0(37, 24)}, 11), new jf4(30, new ru0[]{new ru0(19, 15), new ru0(26, 16)}, 11));
        ru0 ru0Var = new ru0(5, 115);
        int i88 = 10;
        int i89 = 11;
        int i90 = 25;
        int i91 = 30;
        lx4 lx4Var30 = new lx4(30, new int[]{6, 26, 52, 78, 104, 130}, new jf4(30, new ru0[]{ru0Var, new ru0(i88, 116)}, i89), new jf4(28, new ru0[]{new ru0(19, 47), new ru0(i88, 48)}, i89), new jf4(30, new ru0[]{new ru0(15, 24), new ru0(i90, i90)}, i89), new jf4(i91, new ru0[]{new ru0(23, 15), new ru0(25, 16)}, 11));
        int i92 = 11;
        jf4 jf4Var26 = new jf4(i91, new ru0[]{new ru0(13, 115), new ru0(3, 116)}, i92);
        jf4 jf4Var27 = new jf4(28, new ru0[]{new ru0(2, 46), new ru0(29, 47)}, i92);
        int i93 = 30;
        jf4 jf4Var28 = new jf4(i93, new ru0[]{new ru0(42, 24), new ru0(1, 25)}, 11);
        ru0[] ru0VarArr9 = {new ru0(23, 15), new ru0(28, 16)};
        int i94 = 11;
        int i95 = 30;
        lx4 lx4Var31 = new lx4(31, new int[]{6, 30, 56, 82, 108, 134}, jf4Var26, jf4Var27, jf4Var28, new jf4(i95, ru0VarArr9, i94));
        jf4 jf4Var29 = new jf4(i95, new ru0[]{new ru0(17, 115)}, i94);
        jf4 jf4Var30 = new jf4(28, new ru0[]{new ru0(10, 46), new ru0(23, 47)}, i94);
        int i96 = 30;
        lx4 lx4Var32 = new lx4(32, new int[]{6, 34, 60, 86, 112, 138}, jf4Var29, jf4Var30, new jf4(i96, new ru0[]{new ru0(10, 24), new ru0(35, 25)}, 11), new jf4(30, new ru0[]{new ru0(19, 15), new ru0(35, 16)}, 11));
        int i97 = 11;
        jf4 jf4Var31 = new jf4(30, new ru0[]{new ru0(17, 115), new ru0(1, 116)}, i97);
        jf4 jf4Var32 = new jf4(28, new ru0[]{new ru0(14, 46), new ru0(21, 47)}, i97);
        int i98 = 11;
        lx4 lx4Var33 = new lx4(33, new int[]{6, 30, 58, 86, 114, 142}, jf4Var31, jf4Var32, new jf4(30, new ru0[]{new ru0(29, 24), new ru0(19, 25)}, i98), new jf4(30, new ru0[]{new ru0(i98, 15), new ru0(46, 16)}, 11));
        int i99 = 11;
        int i100 = 30;
        lx4 lx4Var34 = new lx4(34, new int[]{6, 34, 62, 90, 118, 146}, new jf4(30, new ru0[]{new ru0(13, 115), new ru0(6, 116)}, i99), new jf4(28, new ru0[]{new ru0(14, 46), new ru0(23, 47)}, i99), new jf4(i100, new ru0[]{new ru0(44, 24), new ru0(7, 25)}, 11), new jf4(30, new ru0[]{new ru0(59, 16), new ru0(1, 17)}, 11));
        int i101 = 12;
        int i102 = 11;
        int i103 = 30;
        lx4 lx4Var35 = new lx4(35, new int[]{6, 30, 54, 78, MlKitException.MODEL_HASH_MISMATCH, 126, 150}, new jf4(30, new ru0[]{new ru0(i101, 121), new ru0(7, 122)}, i102), new jf4(28, new ru0[]{new ru0(i101, 47), new ru0(26, 48)}, i102), new jf4(i103, new ru0[]{new ru0(39, 24), new ru0(14, 25)}, 11), new jf4(30, new ru0[]{new ru0(22, 15), new ru0(41, 16)}, 11));
        int[] iArr2 = {6, 24, 50, 76, MlKitException.MODEL_HASH_MISMATCH, 128, 154};
        int i104 = 6;
        ru0[] ru0VarArr10 = {new ru0(i104, 121), new ru0(14, 122)};
        int i105 = 11;
        jf4 jf4Var33 = new jf4(30, ru0VarArr10, i105);
        jf4 jf4Var34 = new jf4(28, new ru0[]{new ru0(i104, 47), new ru0(34, 48)}, i105);
        int i106 = 30;
        lx4 lx4Var36 = new lx4(36, iArr2, jf4Var33, jf4Var34, new jf4(i106, new ru0[]{new ru0(46, 24), new ru0(10, 25)}, 11), new jf4(30, new ru0[]{new ru0(2, 15), new ru0(64, 16)}, 11));
        int i107 = 11;
        int i108 = 30;
        int i109 = 30;
        lx4 lx4Var37 = new lx4(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new jf4(30, new ru0[]{new ru0(17, 122), new ru0(4, 123)}, i107), new jf4(28, new ru0[]{new ru0(29, 46), new ru0(14, 47)}, i107), new jf4(i108, new ru0[]{new ru0(49, 24), new ru0(10, 25)}, 11), new jf4(i109, new ru0[]{new ru0(24, 15), new ru0(46, 16)}, 11));
        ru0[] ru0VarArr11 = {new ru0(4, 122), new ru0(18, 123)};
        int i110 = 11;
        int i111 = 30;
        int i112 = 30;
        lx4 lx4Var38 = new lx4(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new jf4(30, ru0VarArr11, i110), new jf4(28, new ru0[]{new ru0(13, 46), new ru0(32, 47)}, i110), new jf4(i111, new ru0[]{new ru0(48, 24), new ru0(14, 25)}, 11), new jf4(i112, new ru0[]{new ru0(42, 15), new ru0(32, 16)}, 11));
        int i113 = 11;
        int i114 = 30;
        lx4 lx4Var39 = new lx4(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new jf4(30, new ru0[]{new ru0(20, 117), new ru0(4, 118)}, i113), new jf4(28, new ru0[]{new ru0(40, 47), new ru0(7, 48)}, i113), new jf4(i114, new ru0[]{new ru0(43, 24), new ru0(22, 25)}, 11), new jf4(30, new ru0[]{new ru0(10, 15), new ru0(67, 16)}, 11));
        ru0[] ru0VarArr12 = {new ru0(19, 118), new ru0(6, 119)};
        int i115 = 11;
        int i116 = 34;
        return new lx4[]{lx4Var, lx4Var2, lx4Var3, lx4Var4, lx4Var5, lx4Var6, lx4Var7, lx4Var8, lx4Var9, lx4Var10, lx4Var11, lx4Var12, lx4Var13, lx4Var14, lx4Var15, lx4Var16, lx4Var17, lx4Var18, lx4Var19, lx4Var20, lx4Var21, lx4Var22, lx4Var23, lx4Var24, lx4Var25, lx4Var26, lx4Var27, lx4Var28, lx4Var29, lx4Var30, lx4Var31, lx4Var32, lx4Var33, lx4Var34, lx4Var35, lx4Var36, lx4Var37, lx4Var38, lx4Var39, new lx4(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new jf4(30, ru0VarArr12, i115), new jf4(28, new ru0[]{new ru0(18, 47), new ru0(31, 48)}, i115), new jf4(30, new ru0[]{new ru0(i116, 24), new ru0(i116, 25)}, 11), new jf4(30, new ru0[]{new ru0(20, 15), new ru0(61, 16)}, 11))};
    }

    public static lx4 b(int i) {
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        for (int i4 = 0; i4 < 34; i4++) {
            int i5 = e[i4];
            if (i5 == i) {
                return c(i4 + 7);
            }
            int iBitCount = Integer.bitCount(i5 ^ i);
            if (iBitCount < i2) {
                i3 = i4 + 7;
                i2 = iBitCount;
            }
        }
        if (i2 <= 3) {
            return c(i3);
        }
        return null;
    }

    public static lx4 c(int i) {
        if (i < 1 || i > 40) {
            throw new IllegalArgumentException();
        }
        return f[i - 1];
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
