package defpackage;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ic5 implements qc5 {
    public static final int[] m = new int[0];
    public static final Unsafe n = gd5.f();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final qa5 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final zb5 k;
    public final zc5 l;

    public ic5(int[] iArr, Object[] objArr, int i, int i2, qa5 qa5Var, boolean z, int[] iArr2, int i3, int i4, zb5 zb5Var, zc5 zc5Var, cb5 cb5Var, fc5 fc5Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = qa5Var instanceof hb5;
        this.g = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = zb5Var;
        this.l = zc5Var;
        this.e = qa5Var;
    }

    public static yc5 A(Object obj) {
        hb5 hb5Var = (hb5) obj;
        yc5 yc5Var = hb5Var.zzc;
        if (yc5Var != yc5.f) {
            return yc5Var;
        }
        yc5 yc5VarB = yc5.b();
        hb5Var.zzc = yc5VarB;
        return yc5VarB;
    }

    public static ic5 B(pc5 pc5Var, zb5 zb5Var, zc5 zc5Var, cb5 cb5Var, fc5 fc5Var) {
        if (pc5Var instanceof pc5) {
            return C(pc5Var, zb5Var, zc5Var, cb5Var, fc5Var);
        }
        pc5Var.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Code duplicated, block: B:128:0x027a  */
    /* JADX WARN: Code duplicated, block: B:130:0x027f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0297  */
    /* JADX WARN: Code duplicated, block: B:134:0x029a  */
    /* JADX WARN: Code duplicated, block: B:182:0x038a  */
    /* JADX WARN: Code duplicated, block: B:189:0x03a0  */
    public static ic5 C(pc5 pc5Var, zb5 zb5Var, zc5 zc5Var, cb5 cb5Var, fc5 fc5Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        int i15;
        Object[] objArr;
        int iObjectFieldOffset;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Field fieldO;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldO2;
        int i24;
        Object obj2;
        Field fieldO3;
        int i25;
        char cCharAt10;
        int i26;
        int i27;
        char cCharAt11;
        int i28;
        int i29;
        char cCharAt12;
        int i30;
        char cCharAt13;
        boolean z = ((pc5Var.d & 1) == 1 ? (char) 1 : (char) 2) == 2;
        String str = pc5Var.b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (str.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt5 = str.charAt(i);
        if (iCharAt5 >= 55296) {
            int i33 = iCharAt5 & 8191;
            int i34 = 13;
            while (true) {
                i30 = i32 + 1;
                cCharAt13 = str.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i30;
            }
            iCharAt5 = i33 | (cCharAt13 << i34);
            i32 = i30;
        }
        if (iCharAt5 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i2 = 0;
            iCharAt4 = 0;
            iArr = m;
            i3 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt6 = str.charAt(i32);
            if (iCharAt6 >= 55296) {
                int i36 = iCharAt6 & 8191;
                int i37 = 13;
                while (true) {
                    i12 = i35 + 1;
                    cCharAt8 = str.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i12;
                }
                iCharAt6 = i36 | (cCharAt8 << i37);
                i35 = i12;
            }
            int i38 = i35 + 1;
            int iCharAt7 = str.charAt(i35);
            if (iCharAt7 >= 55296) {
                int i39 = iCharAt7 & 8191;
                int i40 = 13;
                while (true) {
                    i11 = i38 + 1;
                    cCharAt7 = str.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i11;
                }
                iCharAt7 = i39 | (cCharAt7 << i40);
                i38 = i11;
            }
            int i41 = i38 + 1;
            iCharAt = str.charAt(i38);
            if (iCharAt >= 55296) {
                int i42 = iCharAt & 8191;
                int i43 = 13;
                while (true) {
                    i10 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i10;
                }
                iCharAt = i42 | (cCharAt6 << i43);
                i41 = i10;
            }
            int i44 = i41 + 1;
            iCharAt2 = str.charAt(i41);
            if (iCharAt2 >= 55296) {
                int i45 = iCharAt2 & 8191;
                int i46 = 13;
                while (true) {
                    i9 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i9;
                }
                iCharAt2 = i45 | (cCharAt5 << i46);
                i44 = i9;
            }
            int i47 = i44 + 1;
            int iCharAt8 = str.charAt(i44);
            if (iCharAt8 >= 55296) {
                int i48 = iCharAt8 & 8191;
                int i49 = 13;
                while (true) {
                    i8 = i47 + 1;
                    cCharAt4 = str.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i8;
                }
                iCharAt8 = i48 | (cCharAt4 << i49);
                i47 = i8;
            }
            int i50 = i47 + 1;
            iCharAt3 = str.charAt(i47);
            if (iCharAt3 >= 55296) {
                int i51 = iCharAt3 & 8191;
                int i52 = 13;
                while (true) {
                    i7 = i50 + 1;
                    cCharAt3 = str.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i7;
                }
                iCharAt3 = i51 | (cCharAt3 << i52);
                i50 = i7;
            }
            int i53 = i50 + 1;
            int iCharAt9 = str.charAt(i50);
            if (iCharAt9 >= 55296) {
                int i54 = iCharAt9 & 8191;
                int i55 = 13;
                while (true) {
                    i6 = i53 + 1;
                    cCharAt2 = str.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i6;
                }
                iCharAt9 = i54 | (cCharAt2 << i55);
                i53 = i6;
            }
            int i56 = i53 + 1;
            iCharAt4 = str.charAt(i53);
            if (iCharAt4 >= 55296) {
                int i57 = iCharAt4 & 8191;
                int i58 = i56;
                int i59 = 13;
                while (true) {
                    i5 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i58 = i5;
                }
                iCharAt4 = i57 | (cCharAt << i59);
                i56 = i5;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt3 + iCharAt9];
            i2 = iCharAt6 + iCharAt6 + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr2;
            i4 = iCharAt6;
            i32 = i56;
        }
        Unsafe unsafe = n;
        Object[] objArr2 = pc5Var.c;
        Class<?> cls = pc5Var.a.getClass();
        int i60 = i4;
        int[] iArr3 = new int[i3 * 3];
        Object[] objArr3 = new Object[i3 + i3];
        int i61 = iCharAt3 + iCharAt4;
        int i62 = i61;
        int i63 = iCharAt4;
        int i64 = 0;
        int i65 = 0;
        while (i32 < length) {
            int i66 = i32 + 1;
            int iCharAt10 = str.charAt(i32);
            int[] iArr4 = iArr3;
            if (iCharAt10 >= 55296) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i29 = i68 + 1;
                    cCharAt12 = str.charAt(i68);
                    i13 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i29;
                    length = i13;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i14 = i29;
            } else {
                i13 = length;
                i14 = i66;
            }
            int i70 = i14 + 1;
            int iCharAt11 = str.charAt(i14);
            if (iCharAt11 >= 55296) {
                int i71 = iCharAt11 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i27 = i72 + 1;
                    cCharAt11 = str.charAt(i72);
                    i28 = i71;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i71 = i28 | ((cCharAt11 & 8191) << i73);
                    i73 += 13;
                    i72 = i27;
                }
                iCharAt11 = i28 | (cCharAt11 << i73);
                i15 = i27;
            } else {
                i15 = i70;
            }
            int i74 = iCharAt10;
            int i75 = iCharAt11 & 255;
            Object[] objArr4 = objArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            if (i75 >= 51) {
                int i76 = i15 + 1;
                int iCharAt12 = str.charAt(i15);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i25 = i78 + 1;
                        cCharAt10 = str.charAt(i78);
                        i26 = i77;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 = i26 | ((cCharAt10 & 8191) << i79);
                        i79 += 13;
                        i78 = i25;
                    }
                    iCharAt12 = i26 | (cCharAt10 << i79);
                    i21 = i25;
                } else {
                    i21 = i76;
                }
                int i80 = iCharAt12;
                int i81 = i75 - 51;
                i16 = i21;
                if (i81 == 9 || i81 == 17) {
                    int i82 = i64 / 3;
                    i22 = i2 + 1;
                    objArr4[i82 + i82 + 1] = objArr2[i2];
                } else {
                    if (i81 == 12 && !z) {
                        int i83 = i64 / 3;
                        i22 = i2 + 1;
                        objArr4[i83 + i83 + 1] = objArr2[i2];
                    }
                    i23 = i80 + i80;
                    obj = objArr2[i23];
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = o(cls, (String) obj);
                        objArr2[i23] = fieldO2;
                    }
                    objArr = objArr2;
                    int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO2);
                    i24 = i23 + 1;
                    obj2 = objArr[i24];
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = o(cls, (String) obj2);
                        objArr[i24] = fieldO3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
                    i19 = iObjectFieldOffset2;
                    i18 = 0;
                }
                i2 = i22;
                i23 = i80 + i80;
                obj = objArr2[i23];
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = o(cls, (String) obj);
                    objArr2[i23] = fieldO2;
                }
                objArr = objArr2;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                i24 = i23 + 1;
                obj2 = objArr[i24];
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = o(cls, (String) obj2);
                    objArr[i24] = fieldO3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO3);
                i19 = iObjectFieldOffset3;
                i18 = 0;
            } else {
                objArr = objArr2;
                int i84 = i2 + 1;
                Field fieldO4 = o(cls, (String) objArr[i2]);
                if (i75 == 9 || i75 == 17) {
                    int i85 = i64 / 3;
                    objArr4[i85 + i85 + 1] = fieldO4.getType();
                } else {
                    if (i75 == 27 || i75 == 49) {
                        int i86 = i64 / 3;
                        i2 += 2;
                        objArr4[i86 + i86 + 1] = objArr[i84];
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        if (!z) {
                            int i87 = i64 / 3;
                            i2 += 2;
                            objArr4[i87 + i87 + 1] = objArr[i84];
                        }
                    } else if (i75 == 50) {
                        int i88 = i63 + 1;
                        iArr[i63] = i64;
                        int i89 = i64 / 3;
                        int i90 = i89 + i89;
                        int i91 = i2 + 2;
                        objArr4[i90] = objArr[i84];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr4[i90 + 1] = objArr[i91];
                            i2 += 3;
                        } else {
                            i2 = i91;
                        }
                        i63 = i88;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO4);
                    iObjectFieldOffset = 1048575;
                    if ((iCharAt11 & 4096) == 4096 || i75 > 17) {
                        i16 = i15;
                        i17 = 0;
                    } else {
                        int i92 = i15 + 1;
                        int iCharAt13 = str.charAt(i15);
                        if (iCharAt13 >= 55296) {
                            int i93 = iCharAt13 & 8191;
                            int i94 = 13;
                            while (true) {
                                i20 = i92 + 1;
                                cCharAt9 = str.charAt(i92);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i93 |= (cCharAt9 & 8191) << i94;
                                i94 += 13;
                                i92 = i20;
                            }
                            iCharAt13 = i93 | (cCharAt9 << i94);
                        } else {
                            i20 = i92;
                        }
                        int i95 = (iCharAt13 / 32) + i60 + i60;
                        Object obj3 = objArr[i95];
                        if (obj3 instanceof Field) {
                            fieldO = (Field) obj3;
                        } else {
                            fieldO = o(cls, (String) obj3);
                            objArr[i95] = fieldO;
                        }
                        i17 = iCharAt13 % 32;
                        int i96 = i20;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO);
                        i16 = i96;
                    }
                    if (i75 < 18 && i75 <= 49) {
                        iArr[i62] = iObjectFieldOffset4;
                        i62++;
                    }
                    i18 = i17;
                    i19 = iObjectFieldOffset4;
                }
                i2 = i84;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldO4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i16 = i15;
                    i17 = 0;
                } else {
                    i16 = i15;
                    i17 = 0;
                }
                if (i75 < 18) {
                }
                i18 = i17;
                i19 = iObjectFieldOffset5;
            }
            int i97 = i64 + 1;
            iArr4[i64] = i74;
            int i98 = i64 + 2;
            String str2 = str;
            iArr4[i97] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i75 << 20) | i19;
            i64 += 3;
            iArr4[i98] = (i18 << 20) | iObjectFieldOffset;
            str = str2;
            iArr3 = iArr4;
            objArr3 = objArr4;
            length = i13;
            i32 = i16;
            objArr2 = objArr;
        }
        return new ic5(iArr3, objArr3, iCharAt, iCharAt2, pc5Var.a, z, iArr, iCharAt4, i61, zb5Var, zc5Var, cb5Var, fc5Var);
    }

    public static int F(Object obj, long j) {
        return ((Integer) gd5.c.m(obj, j)).intValue();
    }

    public static int h(int i) {
        return (i >>> 20) & 255;
    }

    public static long j(Object obj, long j) {
        return ((Long) gd5.c.m(obj, j)).longValue();
    }

    public static Field o(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbT = t00.t("Field ", str, " for ", name, " not found. Known fields are ");
            sbT.append(string);
            throw new RuntimeException(sbT.toString());
        }
    }

    public static final void y(int i, Object obj, m35 m35Var) throws am0 {
        if (!(obj instanceof String)) {
            m35Var.I(i, (va5) obj);
        } else {
            ((ab5) m35Var.S).s(i, (String) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0333  */
    public final int D(Object obj) {
        int i;
        int iJ;
        int iK;
        int iJ2;
        int iY;
        int iD;
        int iX;
        Unsafe unsafe = n;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int iM = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i4 >= iArr.length) {
                this.l.getClass();
                return ((hb5) obj).zzc.a() + iM;
            }
            int i6 = i(i4);
            int i7 = iArr[i4];
            int iH = h(i6);
            if (iH <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i2;
                i = 1 << (i8 >>> 20);
                if (i9 != i3) {
                    i5 = unsafe.getInt(obj, i9);
                    i3 = i9;
                }
            } else {
                i = 0;
            }
            long j = i6 & i2;
            switch (iH) {
                case 0:
                    if ((i5 & i) != 0) {
                        iM = u95.m(i7 << 3, 8, iM);
                    }
                    break;
                case 1:
                    if ((i5 & i) != 0) {
                        iM = u95.m(i7 << 3, 4, iM);
                    }
                    break;
                case 2:
                    if ((i & i5) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        iJ = ab5.j(i7 << 3);
                        iK = ab5.k(j2);
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 3:
                    if ((i & i5) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        iJ = ab5.j(i7 << 3);
                        iK = ab5.k(j3);
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 4:
                    if ((i & i5) != 0) {
                        int i10 = unsafe.getInt(obj, j);
                        iJ2 = ab5.j(i7 << 3);
                        iY = ab5.y(i10);
                        iD = iY + iJ2;
                        iM += iD;
                    }
                    break;
                case 5:
                    if ((i5 & i) != 0) {
                        iM = u95.m(i7 << 3, 8, iM);
                    }
                    break;
                case 6:
                    if ((i5 & i) != 0) {
                        iM = u95.m(i7 << 3, 4, iM);
                    }
                    break;
                case 7:
                    if ((i5 & i) != 0) {
                        iM = u95.m(i7 << 3, 1, iM);
                    }
                    break;
                case 8:
                    if ((i & i5) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof va5) {
                            int iJ3 = ab5.j(i7 << 3);
                            int iF = ((va5) object).f();
                            iM = u95.b(iF, iF, iJ3, iM);
                        } else {
                            iJ2 = ab5.j(i7 << 3);
                            iY = ab5.z((String) object);
                            iD = iY + iJ2;
                            iM += iD;
                        }
                    }
                    break;
                case 9:
                    if ((i & i5) != 0) {
                        iD = rc5.D(i7, unsafe.getObject(obj, j), l(i4));
                        iM += iD;
                    }
                    break;
                case 10:
                    if ((i & i5) != 0) {
                        va5 va5Var = (va5) unsafe.getObject(obj, j);
                        int iJ4 = ab5.j(i7 << 3);
                        int iF2 = va5Var.f();
                        iM = u95.b(iF2, iF2, iJ4, iM);
                    }
                    break;
                case 11:
                    if ((i & i5) != 0) {
                        iM = u95.m(unsafe.getInt(obj, j), ab5.j(i7 << 3), iM);
                    }
                    break;
                case 12:
                    if ((i & i5) != 0) {
                        int i11 = unsafe.getInt(obj, j);
                        iJ2 = ab5.j(i7 << 3);
                        iY = ab5.y(i11);
                        iD = iY + iJ2;
                        iM += iD;
                    }
                    break;
                case 13:
                    if ((i5 & i) != 0) {
                        iM = u95.m(i7 << 3, 4, iM);
                    }
                    break;
                case 14:
                    if ((i5 & i) != 0) {
                        iM = u95.m(i7 << 3, 8, iM);
                    }
                    break;
                case 15:
                    if ((i & i5) != 0) {
                        int i12 = unsafe.getInt(obj, j);
                        iM = u95.m((i12 >> 31) ^ (i12 + i12), ab5.j(i7 << 3), iM);
                    }
                    break;
                case 16:
                    if ((i & i5) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        iJ = ab5.j(i7 << 3);
                        iK = ab5.k((j4 >> 63) ^ (j4 + j4));
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 17:
                    if ((i & i5) != 0) {
                        iD = ab5.x(i7, (qa5) unsafe.getObject(obj, j), l(i4));
                        iM += iD;
                    }
                    break;
                case 18:
                    iD = rc5.z(i7, (List) unsafe.getObject(obj, j));
                    iM += iD;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iD = rc5.x(i7, (List) unsafe.getObject(obj, j));
                    iM += iD;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = rc5.a;
                    if (list.size() == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i7, list.size(), rc5.C(list));
                    }
                    iM += iD;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    Class cls2 = rc5.a;
                    int size = list2.size();
                    if (size == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i7, size, rc5.J(list2));
                    }
                    iM += iD;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = rc5.a;
                    int size2 = list3.size();
                    if (size2 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i7, size2, rc5.B(list3));
                    }
                    iM += iD;
                    break;
                case 23:
                    iD = rc5.z(i7, (List) unsafe.getObject(obj, j));
                    iM += iD;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    iD = rc5.x(i7, (List) unsafe.getObject(obj, j));
                    iM += iD;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    Class cls4 = rc5.a;
                    int size3 = list4.size();
                    iM += size3 == 0 ? 0 : (ab5.j(i7 << 3) + 1) * size3;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    iD = rc5.H(i7, (List) unsafe.getObject(obj, j));
                    iM += iD;
                    break;
                case 27:
                    iD = rc5.E(i7, (List) unsafe.getObject(obj, j), l(i4));
                    iM += iD;
                    break;
                case 28:
                    iD = rc5.v(i7, (List) unsafe.getObject(obj, j));
                    iM += iD;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    Class cls5 = rc5.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i7, size4, rc5.I(list5));
                    }
                    iM += iD;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    Class cls6 = rc5.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i7, size5, rc5.w(list6));
                    }
                    iM += iD;
                    break;
                case 31:
                    iD = rc5.x(i7, (List) unsafe.getObject(obj, j));
                    iM += iD;
                    break;
                case 32:
                    iD = rc5.z(i7, (List) unsafe.getObject(obj, j));
                    iM += iD;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    Class cls7 = rc5.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i7, size6, rc5.F(list7));
                    }
                    iM += iD;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    Class cls8 = rc5.a;
                    int size7 = list8.size();
                    if (size7 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i7, size7, rc5.G(list8));
                    }
                    iM += iD;
                    break;
                case 35:
                    int iA = rc5.A((List) unsafe.getObject(obj, j));
                    if (iA > 0) {
                        iM = u95.b(iA, ab5.A(i7), iA, iM);
                    }
                    break;
                case 36:
                    int iY2 = rc5.y((List) unsafe.getObject(obj, j));
                    if (iY2 > 0) {
                        iM = u95.b(iY2, ab5.A(i7), iY2, iM);
                    }
                    break;
                case 37:
                    int iC = rc5.C((List) unsafe.getObject(obj, j));
                    if (iC > 0) {
                        iM = u95.b(iC, ab5.A(i7), iC, iM);
                    }
                    break;
                case 38:
                    int iJ5 = rc5.J((List) unsafe.getObject(obj, j));
                    if (iJ5 > 0) {
                        iM = u95.b(iJ5, ab5.A(i7), iJ5, iM);
                    }
                    break;
                case 39:
                    int iB = rc5.B((List) unsafe.getObject(obj, j));
                    if (iB > 0) {
                        iM = u95.b(iB, ab5.A(i7), iB, iM);
                    }
                    break;
                case 40:
                    int iA2 = rc5.A((List) unsafe.getObject(obj, j));
                    if (iA2 > 0) {
                        iM = u95.b(iA2, ab5.A(i7), iA2, iM);
                    }
                    break;
                case 41:
                    int iY3 = rc5.y((List) unsafe.getObject(obj, j));
                    if (iY3 > 0) {
                        iM = u95.b(iY3, ab5.A(i7), iY3, iM);
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    Class cls9 = rc5.a;
                    int size8 = list9.size();
                    if (size8 > 0) {
                        iM = u95.b(size8, ab5.A(i7), size8, iM);
                    }
                    break;
                case 43:
                    int I = rc5.I((List) unsafe.getObject(obj, j));
                    if (I > 0) {
                        iM = u95.b(I, ab5.A(i7), I, iM);
                    }
                    break;
                case 44:
                    int iW = rc5.w((List) unsafe.getObject(obj, j));
                    if (iW > 0) {
                        iM = u95.b(iW, ab5.A(i7), iW, iM);
                    }
                    break;
                case 45:
                    int iY4 = rc5.y((List) unsafe.getObject(obj, j));
                    if (iY4 > 0) {
                        iM = u95.b(iY4, ab5.A(i7), iY4, iM);
                    }
                    break;
                case 46:
                    int iA3 = rc5.A((List) unsafe.getObject(obj, j));
                    if (iA3 > 0) {
                        iM = u95.b(iA3, ab5.A(i7), iA3, iM);
                    }
                    break;
                case 47:
                    int iF3 = rc5.F((List) unsafe.getObject(obj, j));
                    if (iF3 > 0) {
                        iM = u95.b(iF3, ab5.A(i7), iF3, iM);
                    }
                    break;
                case 48:
                    int iG = rc5.G((List) unsafe.getObject(obj, j));
                    if (iG > 0) {
                        iM = u95.b(iG, ab5.A(i7), iG, iM);
                    }
                    break;
                case 49:
                    List list10 = (List) unsafe.getObject(obj, j);
                    qc5 qc5VarL = l(i4);
                    Class cls10 = rc5.a;
                    int size9 = list10.size();
                    if (size9 != 0) {
                        iX = 0;
                        for (int i13 = 0; i13 < size9; i13++) {
                            iX += ab5.x(i7, (qa5) list10.get(i13), qc5VarL);
                        }
                    } else {
                        iX = 0;
                    }
                    iM += iX;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    fc5.a(unsafe.getObject(obj, j), n(i4));
                    break;
                case 51:
                    if (x(i7, i4, obj)) {
                        iM = u95.m(i7 << 3, 8, iM);
                    }
                    break;
                case 52:
                    if (x(i7, i4, obj)) {
                        iM = u95.m(i7 << 3, 4, iM);
                    }
                    break;
                case 53:
                    if (x(i7, i4, obj)) {
                        long j5 = j(obj, j);
                        iJ = ab5.j(i7 << 3);
                        iK = ab5.k(j5);
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 54:
                    if (x(i7, i4, obj)) {
                        long j6 = j(obj, j);
                        iJ = ab5.j(i7 << 3);
                        iK = ab5.k(j6);
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 55:
                    if (x(i7, i4, obj)) {
                        int iF4 = F(obj, j);
                        iJ2 = ab5.j(i7 << 3);
                        iY = ab5.y(iF4);
                        iD = iY + iJ2;
                        iM += iD;
                    }
                    break;
                case 56:
                    if (x(i7, i4, obj)) {
                        iM = u95.m(i7 << 3, 8, iM);
                    }
                    break;
                case 57:
                    if (x(i7, i4, obj)) {
                        iM = u95.m(i7 << 3, 4, iM);
                    }
                    break;
                case 58:
                    if (x(i7, i4, obj)) {
                        iM = u95.m(i7 << 3, 1, iM);
                    }
                    break;
                case 59:
                    if (x(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof va5) {
                            int iJ6 = ab5.j(i7 << 3);
                            int iF5 = ((va5) object2).f();
                            iM = u95.b(iF5, iF5, iJ6, iM);
                        } else {
                            iJ2 = ab5.j(i7 << 3);
                            iY = ab5.z((String) object2);
                            iD = iY + iJ2;
                            iM += iD;
                        }
                    }
                    break;
                case 60:
                    if (x(i7, i4, obj)) {
                        iD = rc5.D(i7, unsafe.getObject(obj, j), l(i4));
                        iM += iD;
                    }
                    break;
                case 61:
                    if (x(i7, i4, obj)) {
                        va5 va5Var2 = (va5) unsafe.getObject(obj, j);
                        int iJ7 = ab5.j(i7 << 3);
                        int iF6 = va5Var2.f();
                        iM = u95.b(iF6, iF6, iJ7, iM);
                    }
                    break;
                case 62:
                    if (x(i7, i4, obj)) {
                        iM = u95.m(F(obj, j), ab5.j(i7 << 3), iM);
                    }
                    break;
                case 63:
                    if (x(i7, i4, obj)) {
                        int iF7 = F(obj, j);
                        iJ2 = ab5.j(i7 << 3);
                        iY = ab5.y(iF7);
                        iD = iY + iJ2;
                        iM += iD;
                    }
                    break;
                case 64:
                    if (x(i7, i4, obj)) {
                        iM = u95.m(i7 << 3, 4, iM);
                    }
                    break;
                case 65:
                    if (x(i7, i4, obj)) {
                        iM = u95.m(i7 << 3, 8, iM);
                    }
                    break;
                case 66:
                    if (x(i7, i4, obj)) {
                        int iF8 = F(obj, j);
                        iM = u95.m((iF8 >> 31) ^ (iF8 + iF8), ab5.j(i7 << 3), iM);
                    }
                    break;
                case 67:
                    if (x(i7, i4, obj)) {
                        long j7 = j(obj, j);
                        iJ = ab5.j(i7 << 3);
                        iK = ab5.k((j7 >> 63) ^ (j7 + j7));
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 68:
                    if (x(i7, i4, obj)) {
                        iD = ab5.x(i7, (qa5) unsafe.getObject(obj, j), l(i4));
                        iM += iD;
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0337  */
    public final int E(Object obj) {
        int iJ;
        int iK;
        int iJ2;
        int iY;
        int iD;
        int iJ3;
        int iK2;
        int iX;
        Unsafe unsafe = n;
        int i = 0;
        int iM = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.l.getClass();
                return ((hb5) obj).zzc.a() + iM;
            }
            int i2 = i(i);
            int iH = h(i2);
            int i3 = iArr[i];
            long j = i2 & 1048575;
            if (iH >= eb5.S.R && iH <= eb5.T.R) {
                int i4 = iArr[i + 2];
            }
            switch (iH) {
                case 0:
                    if (w(i, obj)) {
                        iM = u95.m(i3 << 3, 8, iM);
                    }
                    break;
                case 1:
                    if (w(i, obj)) {
                        iM = u95.m(i3 << 3, 4, iM);
                    }
                    break;
                case 2:
                    if (w(i, obj)) {
                        long jK = gd5.c.k(obj, j);
                        iJ = ab5.j(i3 << 3);
                        iK = ab5.k(jK);
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 3:
                    if (w(i, obj)) {
                        long jK2 = gd5.c.k(obj, j);
                        iJ = ab5.j(i3 << 3);
                        iK = ab5.k(jK2);
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 4:
                    if (w(i, obj)) {
                        int iJ4 = gd5.c.j(obj, j);
                        iJ2 = ab5.j(i3 << 3);
                        iY = ab5.y(iJ4);
                        iD = iY + iJ2;
                        iM += iD;
                    }
                    break;
                case 5:
                    if (w(i, obj)) {
                        iM = u95.m(i3 << 3, 8, iM);
                    }
                    break;
                case 6:
                    if (w(i, obj)) {
                        iM = u95.m(i3 << 3, 4, iM);
                    }
                    break;
                case 7:
                    if (w(i, obj)) {
                        iM = u95.m(i3 << 3, 1, iM);
                    }
                    break;
                case 8:
                    if (w(i, obj)) {
                        Object objM = gd5.c.m(obj, j);
                        if (objM instanceof va5) {
                            int iJ5 = ab5.j(i3 << 3);
                            int iF = ((va5) objM).f();
                            iM = u95.b(iF, iF, iJ5, iM);
                        } else {
                            iJ2 = ab5.j(i3 << 3);
                            iY = ab5.z((String) objM);
                            iD = iY + iJ2;
                            iM += iD;
                        }
                    }
                    break;
                case 9:
                    if (w(i, obj)) {
                        iD = rc5.D(i3, gd5.c.m(obj, j), l(i));
                        iM += iD;
                    }
                    break;
                case 10:
                    if (w(i, obj)) {
                        va5 va5Var = (va5) gd5.c.m(obj, j);
                        int iJ6 = ab5.j(i3 << 3);
                        int iF2 = va5Var.f();
                        iM = u95.b(iF2, iF2, iJ6, iM);
                    }
                    break;
                case 11:
                    if (w(i, obj)) {
                        iM = u95.m(gd5.c.j(obj, j), ab5.j(i3 << 3), iM);
                    }
                    break;
                case 12:
                    if (w(i, obj)) {
                        int iJ7 = gd5.c.j(obj, j);
                        iJ2 = ab5.j(i3 << 3);
                        iY = ab5.y(iJ7);
                        iD = iY + iJ2;
                        iM += iD;
                    }
                    break;
                case 13:
                    if (w(i, obj)) {
                        iM = u95.m(i3 << 3, 4, iM);
                    }
                    break;
                case 14:
                    if (w(i, obj)) {
                        iM = u95.m(i3 << 3, 8, iM);
                    }
                    break;
                case 15:
                    if (w(i, obj)) {
                        int iJ8 = gd5.c.j(obj, j);
                        iM = u95.m((iJ8 >> 31) ^ (iJ8 + iJ8), ab5.j(i3 << 3), iM);
                    }
                    break;
                case 16:
                    if (w(i, obj)) {
                        long jK3 = gd5.c.k(obj, j);
                        iJ3 = ab5.j(i3 << 3);
                        iK2 = ab5.k((jK3 + jK3) ^ (jK3 >> 63));
                        iM += iK2 + iJ3;
                    }
                    break;
                case 17:
                    if (w(i, obj)) {
                        iD = ab5.x(i3, (qa5) gd5.c.m(obj, j), l(i));
                        iM += iD;
                    }
                    break;
                case 18:
                    iD = rc5.z(i3, (List) gd5.c.m(obj, j));
                    iM += iD;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iD = rc5.x(i3, (List) gd5.c.m(obj, j));
                    iM += iD;
                    break;
                case 20:
                    List list = (List) gd5.c.m(obj, j);
                    Class cls = rc5.a;
                    if (list.size() == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i3, list.size(), rc5.C(list));
                    }
                    iM += iD;
                    break;
                case 21:
                    List list2 = (List) gd5.c.m(obj, j);
                    Class cls2 = rc5.a;
                    int size = list2.size();
                    if (size == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i3, size, rc5.J(list2));
                    }
                    iM += iD;
                    break;
                case 22:
                    List list3 = (List) gd5.c.m(obj, j);
                    Class cls3 = rc5.a;
                    int size2 = list3.size();
                    if (size2 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i3, size2, rc5.B(list3));
                    }
                    iM += iD;
                    break;
                case 23:
                    iD = rc5.z(i3, (List) gd5.c.m(obj, j));
                    iM += iD;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    iD = rc5.x(i3, (List) gd5.c.m(obj, j));
                    iM += iD;
                    break;
                case 25:
                    List list4 = (List) gd5.c.m(obj, j);
                    Class cls4 = rc5.a;
                    int size3 = list4.size();
                    iM += size3 == 0 ? 0 : (ab5.j(i3 << 3) + 1) * size3;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    iD = rc5.H(i3, (List) gd5.c.m(obj, j));
                    iM += iD;
                    break;
                case 27:
                    iD = rc5.E(i3, (List) gd5.c.m(obj, j), l(i));
                    iM += iD;
                    break;
                case 28:
                    iD = rc5.v(i3, (List) gd5.c.m(obj, j));
                    iM += iD;
                    break;
                case 29:
                    List list5 = (List) gd5.c.m(obj, j);
                    Class cls5 = rc5.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i3, size4, rc5.I(list5));
                    }
                    iM += iD;
                    break;
                case 30:
                    List list6 = (List) gd5.c.m(obj, j);
                    Class cls6 = rc5.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i3, size5, rc5.w(list6));
                    }
                    iM += iD;
                    break;
                case 31:
                    iD = rc5.x(i3, (List) gd5.c.m(obj, j));
                    iM += iD;
                    break;
                case 32:
                    iD = rc5.z(i3, (List) gd5.c.m(obj, j));
                    iM += iD;
                    break;
                case 33:
                    List list7 = (List) gd5.c.m(obj, j);
                    Class cls7 = rc5.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i3, size6, rc5.F(list7));
                    }
                    iM += iD;
                    break;
                case 34:
                    List list8 = (List) gd5.c.m(obj, j);
                    Class cls8 = rc5.a;
                    int size7 = list8.size();
                    if (size7 == 0) {
                        iD = 0;
                    } else {
                        iD = u95.o(i3, size7, rc5.G(list8));
                    }
                    iM += iD;
                    break;
                case 35:
                    int iA = rc5.A((List) unsafe.getObject(obj, j));
                    if (iA > 0) {
                        iM = u95.b(iA, ab5.A(i3), iA, iM);
                    }
                    break;
                case 36:
                    int iY2 = rc5.y((List) unsafe.getObject(obj, j));
                    if (iY2 > 0) {
                        iM = u95.b(iY2, ab5.A(i3), iY2, iM);
                    }
                    break;
                case 37:
                    int iC = rc5.C((List) unsafe.getObject(obj, j));
                    if (iC > 0) {
                        iM = u95.b(iC, ab5.A(i3), iC, iM);
                    }
                    break;
                case 38:
                    int iJ9 = rc5.J((List) unsafe.getObject(obj, j));
                    if (iJ9 > 0) {
                        iM = u95.b(iJ9, ab5.A(i3), iJ9, iM);
                    }
                    break;
                case 39:
                    int iB = rc5.B((List) unsafe.getObject(obj, j));
                    if (iB > 0) {
                        iM = u95.b(iB, ab5.A(i3), iB, iM);
                    }
                    break;
                case 40:
                    int iA2 = rc5.A((List) unsafe.getObject(obj, j));
                    if (iA2 > 0) {
                        iM = u95.b(iA2, ab5.A(i3), iA2, iM);
                    }
                    break;
                case 41:
                    int iY3 = rc5.y((List) unsafe.getObject(obj, j));
                    if (iY3 > 0) {
                        iM = u95.b(iY3, ab5.A(i3), iY3, iM);
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    Class cls9 = rc5.a;
                    int size8 = list9.size();
                    if (size8 > 0) {
                        iM = u95.b(size8, ab5.A(i3), size8, iM);
                    }
                    break;
                case 43:
                    int I = rc5.I((List) unsafe.getObject(obj, j));
                    if (I > 0) {
                        iM = u95.b(I, ab5.A(i3), I, iM);
                    }
                    break;
                case 44:
                    int iW = rc5.w((List) unsafe.getObject(obj, j));
                    if (iW > 0) {
                        iM = u95.b(iW, ab5.A(i3), iW, iM);
                    }
                    break;
                case 45:
                    int iY4 = rc5.y((List) unsafe.getObject(obj, j));
                    if (iY4 > 0) {
                        iM = u95.b(iY4, ab5.A(i3), iY4, iM);
                    }
                    break;
                case 46:
                    int iA3 = rc5.A((List) unsafe.getObject(obj, j));
                    if (iA3 > 0) {
                        iM = u95.b(iA3, ab5.A(i3), iA3, iM);
                    }
                    break;
                case 47:
                    int iF3 = rc5.F((List) unsafe.getObject(obj, j));
                    if (iF3 > 0) {
                        iM = u95.b(iF3, ab5.A(i3), iF3, iM);
                    }
                    break;
                case 48:
                    int iG = rc5.G((List) unsafe.getObject(obj, j));
                    if (iG > 0) {
                        iM = u95.b(iG, ab5.A(i3), iG, iM);
                    }
                    break;
                case 49:
                    List list10 = (List) gd5.c.m(obj, j);
                    qc5 qc5VarL = l(i);
                    Class cls10 = rc5.a;
                    int size9 = list10.size();
                    if (size9 != 0) {
                        iX = 0;
                        for (int i5 = 0; i5 < size9; i5++) {
                            iX += ab5.x(i3, (qa5) list10.get(i5), qc5VarL);
                        }
                    } else {
                        iX = 0;
                    }
                    iM += iX;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    fc5.a(gd5.c.m(obj, j), n(i));
                    break;
                case 51:
                    if (x(i3, i, obj)) {
                        iM = u95.m(i3 << 3, 8, iM);
                    }
                    break;
                case 52:
                    if (x(i3, i, obj)) {
                        iM = u95.m(i3 << 3, 4, iM);
                    }
                    break;
                case 53:
                    if (x(i3, i, obj)) {
                        long j2 = j(obj, j);
                        iJ = ab5.j(i3 << 3);
                        iK = ab5.k(j2);
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 54:
                    if (x(i3, i, obj)) {
                        long j3 = j(obj, j);
                        iJ = ab5.j(i3 << 3);
                        iK = ab5.k(j3);
                        iD = iK + iJ;
                        iM += iD;
                    }
                    break;
                case 55:
                    if (x(i3, i, obj)) {
                        int iF4 = F(obj, j);
                        iJ2 = ab5.j(i3 << 3);
                        iY = ab5.y(iF4);
                        iD = iY + iJ2;
                        iM += iD;
                    }
                    break;
                case 56:
                    if (x(i3, i, obj)) {
                        iM = u95.m(i3 << 3, 8, iM);
                    }
                    break;
                case 57:
                    if (x(i3, i, obj)) {
                        iM = u95.m(i3 << 3, 4, iM);
                    }
                    break;
                case 58:
                    if (x(i3, i, obj)) {
                        iM = u95.m(i3 << 3, 1, iM);
                    }
                    break;
                case 59:
                    if (x(i3, i, obj)) {
                        Object objM2 = gd5.c.m(obj, j);
                        if (objM2 instanceof va5) {
                            int iJ10 = ab5.j(i3 << 3);
                            int iF5 = ((va5) objM2).f();
                            iM = u95.b(iF5, iF5, iJ10, iM);
                        } else {
                            iJ2 = ab5.j(i3 << 3);
                            iY = ab5.z((String) objM2);
                            iD = iY + iJ2;
                            iM += iD;
                        }
                    }
                    break;
                case 60:
                    if (x(i3, i, obj)) {
                        iD = rc5.D(i3, gd5.c.m(obj, j), l(i));
                        iM += iD;
                    }
                    break;
                case 61:
                    if (x(i3, i, obj)) {
                        va5 va5Var2 = (va5) gd5.c.m(obj, j);
                        int iJ11 = ab5.j(i3 << 3);
                        int iF6 = va5Var2.f();
                        iM = u95.b(iF6, iF6, iJ11, iM);
                    }
                    break;
                case 62:
                    if (x(i3, i, obj)) {
                        iM = u95.m(F(obj, j), ab5.j(i3 << 3), iM);
                    }
                    break;
                case 63:
                    if (x(i3, i, obj)) {
                        int iF7 = F(obj, j);
                        iJ2 = ab5.j(i3 << 3);
                        iY = ab5.y(iF7);
                        iD = iY + iJ2;
                        iM += iD;
                    }
                    break;
                case 64:
                    if (x(i3, i, obj)) {
                        iM = u95.m(i3 << 3, 4, iM);
                    }
                    break;
                case 65:
                    if (x(i3, i, obj)) {
                        iM = u95.m(i3 << 3, 8, iM);
                    }
                    break;
                case 66:
                    if (x(i3, i, obj)) {
                        int iF8 = F(obj, j);
                        iM = u95.m((iF8 >> 31) ^ (iF8 + iF8), ab5.j(i3 << 3), iM);
                    }
                    break;
                case 67:
                    if (x(i3, i, obj)) {
                        long j4 = j(obj, j);
                        iJ3 = ab5.j(i3 << 3);
                        iK2 = ab5.k((j4 + j4) ^ (j4 >> 63));
                        iM += iK2 + iJ3;
                    }
                    break;
                case 68:
                    if (x(i3, i, obj)) {
                        iD = ab5.x(i3, (qa5) gd5.c.m(obj, j), l(i));
                        iM += iD;
                    }
                    break;
            }
            i += 3;
        }
    }

    public final void G(long j, Object obj, int i) {
        Unsafe unsafe = n;
        Object objN = n(i);
        Object object = unsafe.getObject(obj, j);
        if (!((bc5) object).R) {
            bc5 bc5VarA = bc5.S.a();
            fc5.b(bc5VarA, object);
            unsafe.putObject(obj, j, bc5VarA);
        }
        throw sc0.d(objN);
    }

    public final int H(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, h30 h30Var) throws tb5 {
        Object object;
        Unsafe unsafe = n;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(yf3.r(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(yf3.h(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iQ = yf3.q(bArr, i, h30Var);
                unsafe.putObject(obj, j, Long.valueOf(h30Var.b));
                unsafe.putInt(obj, j2, i4);
                return iQ;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iN = yf3.n(bArr, i, h30Var);
                unsafe.putObject(obj, j, Integer.valueOf(h30Var.a));
                unsafe.putInt(obj, j2, i4);
                return iN;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(yf3.r(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(yf3.h(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iQ2 = yf3.q(bArr, i, h30Var);
                unsafe.putObject(obj, j, Boolean.valueOf(h30Var.b != 0));
                unsafe.putInt(obj, j2, i4);
                return iQ2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iN2 = yf3.n(bArr, i, h30Var);
                int i9 = h30Var.a;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        id5.a.getClass();
                        if (!n34.i(bArr, iN2, iN2 + i9)) {
                            throw tb5.b();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iN2, i9, rb5.a));
                    iN2 += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return iN2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iJ = yf3.j(l(i8), bArr, i, i2, h30Var);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, h30Var.c);
                } else {
                    unsafe.putObject(obj, j, rb5.b(object, h30Var.c));
                }
                unsafe.putInt(obj, j2, i4);
                return iJ;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iG = yf3.g(bArr, i, h30Var);
                unsafe.putObject(obj, j, h30Var.c);
                unsafe.putInt(obj, j2, i4);
                return iG;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iN3 = yf3.n(bArr, i, h30Var);
                int i10 = h30Var.a;
                ob5 ob5VarK = k(i8);
                if (ob5VarK != null && !ob5VarK.zza(i10)) {
                    A(obj).c(i3, Long.valueOf(i10));
                    return iN3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i10));
                unsafe.putInt(obj, j2, i4);
                return iN3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iN4 = yf3.n(bArr, i, h30Var);
                unsafe.putObject(obj, j, Integer.valueOf(yc3.m(h30Var.a)));
                unsafe.putInt(obj, j2, i4);
                return iN4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iQ3 = yf3.q(bArr, i, h30Var);
                unsafe.putObject(obj, j, Long.valueOf(yc3.n(h30Var.b)));
                unsafe.putInt(obj, j2, i4);
                return iQ3;
            case 68:
                if (i5 == 3) {
                    int i11 = yf3.i(l(i8), bArr, i, i2, (i3 & (-8)) | 4, h30Var);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, h30Var.c);
                    } else {
                        unsafe.putObject(obj, j, rb5.b(object, h30Var.c));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                break;
        }
        return i;
    }

    public final void I(Object obj, byte[] bArr, int i, int i2, h30 h30Var) throws tb5 {
        int i3;
        int iG;
        Unsafe unsafe;
        int i4;
        int i5;
        Object obj2;
        int i6;
        int i7;
        byte b;
        int iQ;
        Object obj3;
        int i8;
        int i9;
        int i10;
        int iH;
        ic5 ic5Var = this;
        Object obj4 = obj;
        bArr = bArr;
        int i11 = i2;
        h30Var = h30Var;
        Unsafe unsafe2 = n;
        int iQ2 = i;
        int i12 = -1;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        while (iQ2 < i11) {
            int iO = iQ2 + 1;
            int i16 = bArr[iQ2];
            if (i16 < 0) {
                iO = yf3.o(i16, bArr, iO, h30Var);
                i16 = h30Var.a;
            }
            int i17 = iO;
            int i18 = i16 >>> 3;
            int i19 = i16 & 7;
            int i20 = ic5Var.d;
            int i21 = ic5Var.c;
            if (i18 > i12) {
                iG = (i18 < i21 || i18 > i20) ? -1 : ic5Var.g(i18, i13 / 3);
                i3 = 0;
            } else if (i18 < i21 || i18 > i20) {
                i3 = 0;
                iG = -1;
            } else {
                i3 = 0;
                iG = ic5Var.g(i18, 0);
            }
            int i22 = iG;
            if (i22 == -1) {
                unsafe = unsafe2;
                i4 = i16;
                i5 = i3;
                obj2 = obj4;
                i6 = i17;
            } else {
                int[] iArr = ic5Var.a;
                int i23 = iArr[i22 + 1];
                int iH2 = h(i23);
                int i24 = i16;
                long j = i23 & 1048575;
                if (iH2 <= 17) {
                    int i25 = iArr[i22 + 2];
                    int i26 = 1 << (i25 >>> 20);
                    int i27 = i25 & 1048575;
                    if (i27 != i14) {
                        int i28 = 1048575;
                        if (i14 != 1048575) {
                            unsafe2.putInt(obj4, i14, i15);
                            i28 = 1048575;
                        }
                        if (i27 != i28) {
                            i15 = unsafe2.getInt(obj4, i27);
                        }
                        i14 = i27;
                    }
                    switch (iH2) {
                        case 0:
                            i7 = i18;
                            b = -1;
                            if (i19 != 1) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                gd5.c.e(obj4, j, Double.longBitsToDouble(yf3.r(bArr, i17)));
                                iQ2 = i17 + 8;
                                i15 |= i26;
                                unsafe2 = unsafe2;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 1:
                            i7 = i18;
                            b = -1;
                            if (i19 != 5) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                gd5.c.f(obj4, j, Float.intBitsToFloat(yf3.h(bArr, i17)));
                                iQ2 = i17 + 4;
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 2:
                        case 3:
                            i7 = i18;
                            b = -1;
                            if (i19 != 0) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                iQ = yf3.q(bArr, i17, h30Var);
                                unsafe2.putLong(obj4, j, h30Var.b);
                                i15 |= i26;
                                iQ2 = iQ;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 4:
                        case 11:
                            i7 = i18;
                            b = -1;
                            if (i19 != 0) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                int iN = yf3.n(bArr, i17, h30Var);
                                unsafe2.putInt(obj4, j, h30Var.a);
                                i15 |= i26;
                                iQ2 = iN;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 5:
                        case 14:
                            i7 = i18;
                            b = -1;
                            if (i19 != 1) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                unsafe2.putLong(obj4, j, yf3.r(bArr, i17));
                                iQ2 = i17 + 8;
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 6:
                        case 13:
                            i7 = i18;
                            b = -1;
                            if (i19 != 5) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                unsafe2.putInt(obj4, j, yf3.h(bArr, i17));
                                iQ2 = i17 + 4;
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 7:
                            i7 = i18;
                            b = -1;
                            if (i19 != 0) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                iQ2 = yf3.q(bArr, i17, h30Var);
                                gd5.c.c(obj4, j, h30Var.b != 0);
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 8:
                            i7 = i18;
                            b = -1;
                            if (i19 != 2) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                if ((i23 & 536870912) == 0) {
                                    iQ2 = yf3.l(bArr, i17, h30Var);
                                } else {
                                    iQ2 = yf3.n(bArr, i17, h30Var);
                                    int i29 = h30Var.a;
                                    if (i29 < 0) {
                                        throw tb5.c();
                                    }
                                    if (i29 == 0) {
                                        h30Var.c = "";
                                    } else {
                                        h30Var.c = id5.d(iQ2, bArr, i29);
                                        iQ2 += i29;
                                    }
                                }
                                unsafe2.putObject(obj4, j, h30Var.c);
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 9:
                            i7 = i18;
                            b = -1;
                            if (i19 != 2) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                iQ2 = yf3.j(ic5Var.l(i22), bArr, i17, i11, h30Var);
                                Object object = unsafe2.getObject(obj4, j);
                                if (object == null) {
                                    unsafe2.putObject(obj4, j, h30Var.c);
                                } else {
                                    unsafe2.putObject(obj4, j, rb5.b(object, h30Var.c));
                                }
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 10:
                            i7 = i18;
                            b = -1;
                            if (i19 != 2) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                iQ2 = yf3.g(bArr, i17, h30Var);
                                unsafe2.putObject(obj4, j, h30Var.c);
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 12:
                            i7 = i18;
                            b = -1;
                            if (i19 != 0) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                iQ2 = yf3.n(bArr, i17, h30Var);
                                unsafe2.putInt(obj4, j, h30Var.a);
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 15:
                            i7 = i18;
                            b = -1;
                            if (i19 != 0) {
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                iQ2 = yf3.n(bArr, i17, h30Var);
                                unsafe2.putInt(obj4, j, yc3.m(h30Var.a));
                                i15 |= i26;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        case 16:
                            if (i19 != 0) {
                                i7 = i18;
                                b = -1;
                                i4 = i24 == true ? 1 : 0;
                                unsafe = unsafe2;
                                i5 = i22;
                                i6 = i17;
                                i18 = i7;
                                obj2 = obj4;
                            } else {
                                iQ = yf3.q(bArr, i17, h30Var);
                                i7 = i18;
                                unsafe2.putLong(obj4, j, yc3.n(h30Var.b));
                                i15 |= i26;
                                iQ2 = iQ;
                                i13 = i22;
                                i12 = i7;
                            }
                            break;
                        default:
                            i7 = i18;
                            b = -1;
                            i4 = i24 == true ? 1 : 0;
                            unsafe = unsafe2;
                            i5 = i22;
                            i6 = i17;
                            i18 = i7;
                            obj2 = obj4;
                            break;
                    }
                } else {
                    Object obj5 = obj4;
                    Unsafe unsafe3 = unsafe2;
                    if (iH2 != 27) {
                        i4 = i24 == true ? 1 : 0;
                        if (iH2 <= 49) {
                            i5 = i22;
                            i10 = i14;
                            unsafe = unsafe3;
                            i8 = i15;
                            i18 = i18;
                            iH = ic5Var.J(obj, bArr, i17, i2, i4 == true ? 1 : 0, i18, i19, i5, i23, iH2, j, h30Var);
                            obj4 = obj;
                            if (iH != i17) {
                                i12 = i18;
                                iQ2 = iH;
                                i13 = i5;
                                i14 = i10;
                                i15 = i8;
                                unsafe2 = unsafe;
                                i11 = i2;
                            } else {
                                obj2 = obj4;
                                i6 = iH;
                                i14 = i10;
                                i15 = i8;
                            }
                        } else {
                            obj3 = obj;
                            unsafe = unsafe3;
                            i5 = i22;
                            i8 = i15;
                            i9 = i17;
                            i10 = i14;
                            i18 = i18;
                            if (iH2 == 50) {
                                if (i19 == 2) {
                                    ic5Var.G(j, obj3, i5);
                                    throw null;
                                }
                                obj2 = obj3;
                                i6 = i9;
                                i14 = i10;
                                i15 = i8;
                            } else {
                                iH = ic5Var.H(obj3, bArr, i9, i2, i4 == true ? 1 : 0, i18, i19, i23, iH2, j, i5, h30Var);
                                obj2 = obj3;
                                i5 = i5;
                                if (iH != i9) {
                                    ic5Var = this;
                                    i12 = i18;
                                    iQ2 = iH;
                                    i13 = i5;
                                    obj4 = obj2;
                                    i14 = i10;
                                    i15 = i8;
                                    unsafe2 = unsafe;
                                    i11 = i2;
                                } else {
                                    i6 = iH;
                                    i14 = i10;
                                    i15 = i8;
                                }
                            }
                        }
                    } else if (i19 == 2) {
                        qb5 qb5VarZzd = (qb5) unsafe3.getObject(obj5, j);
                        if (!((ra5) qb5VarZzd).R) {
                            int size = qb5VarZzd.size();
                            qb5VarZzd = qb5VarZzd.zzd(size == 0 ? 10 : size + size);
                            unsafe3.putObject(obj5, j, qb5VarZzd);
                        }
                        int iK = yf3.k(ic5Var.l(i22), i24 == true ? 1 : 0, bArr, i17, i11, qb5VarZzd, h30Var);
                        obj4 = obj;
                        h30Var = h30Var;
                        iQ2 = iK;
                        unsafe2 = unsafe3;
                        i13 = i22;
                        i12 = i18;
                        i11 = i2;
                    } else {
                        i4 = i24 == true ? 1 : 0;
                        unsafe = unsafe3;
                        i5 = i22;
                        i10 = i14;
                        i8 = i15;
                        i9 = i17;
                        i18 = i18;
                        obj3 = obj;
                        obj2 = obj3;
                        i6 = i9;
                        i14 = i10;
                        i15 = i8;
                    }
                }
            }
            int iM = yf3.m(i4 == true ? 1 : 0, bArr, i6, i2, A(obj2), h30Var);
            bArr = bArr;
            h30Var = h30Var;
            i12 = i18;
            i13 = i5;
            obj4 = obj2;
            unsafe2 = unsafe;
            i11 = i2;
            iQ2 = iM;
            ic5Var = this;
        }
        Unsafe unsafe4 = unsafe2;
        Object obj6 = obj4;
        int i30 = i11;
        int i31 = i14;
        int i32 = i15;
        if (i31 != 1048575) {
            unsafe4.putInt(obj6, i31, i32);
        }
        if (iQ2 != i30) {
            throw tb5.d();
        }
    }

    public final int J(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, h30 h30Var) throws tb5 {
        int iP;
        Unsafe unsafe = n;
        qb5 qb5VarZzd = (qb5) unsafe.getObject(obj, j2);
        if (!((ra5) qb5VarZzd).R) {
            int size = qb5VarZzd.size();
            qb5VarZzd = qb5VarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, qb5VarZzd);
        }
        qb5 qb5Var = qb5VarZzd;
        switch (i7) {
            case 18:
            case 35:
                if (i5 != 2) {
                    if (i5 == 1) {
                        if (qb5Var != null) {
                            throw new ClassCastException();
                        }
                        Double.longBitsToDouble(yf3.r(bArr, i));
                        throw null;
                    }
                    return i;
                }
                if (qb5Var != null) {
                    throw new ClassCastException();
                }
                int iN = yf3.n(bArr, i, h30Var);
                int i8 = h30Var.a + iN;
                if (iN < i8) {
                    Double.longBitsToDouble(yf3.r(bArr, iN));
                    throw null;
                }
                if (iN == i8) {
                    return iN;
                }
                throw tb5.e();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 36:
                if (i5 != 2) {
                    if (i5 == 5) {
                        if (qb5Var != null) {
                            throw new ClassCastException();
                        }
                        Float.intBitsToFloat(yf3.h(bArr, i));
                        throw null;
                    }
                    return i;
                }
                if (qb5Var != null) {
                    throw new ClassCastException();
                }
                int iN2 = yf3.n(bArr, i, h30Var);
                int i9 = h30Var.a + iN2;
                if (iN2 < i9) {
                    Float.intBitsToFloat(yf3.h(bArr, iN2));
                    throw null;
                }
                if (iN2 == i9) {
                    return iN2;
                }
                throw tb5.e();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 != 2) {
                    if (i5 == 0) {
                        if (qb5Var != null) {
                            throw new ClassCastException();
                        }
                        yf3.q(bArr, i, h30Var);
                        throw null;
                    }
                    return i;
                }
                if (qb5Var != null) {
                    throw new ClassCastException();
                }
                int iN3 = yf3.n(bArr, i, h30Var);
                int i10 = h30Var.a + iN3;
                if (iN3 < i10) {
                    yf3.q(bArr, iN3, h30Var);
                    throw null;
                }
                if (iN3 == i10) {
                    return iN3;
                }
                throw tb5.e();
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 != 2) {
                    if (i5 == 0) {
                        return yf3.p(i3, bArr, i, i2, qb5Var, h30Var);
                    }
                    return i;
                }
                nb5 nb5Var = (nb5) qb5Var;
                int iN4 = yf3.n(bArr, i, h30Var);
                int i11 = h30Var.a + iN4;
                while (iN4 < i11) {
                    iN4 = yf3.n(bArr, iN4, h30Var);
                    nb5Var.e(h30Var.a);
                }
                if (iN4 == i11) {
                    return iN4;
                }
                throw tb5.e();
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 != 2) {
                    if (i5 == 1) {
                        if (qb5Var != null) {
                            throw new ClassCastException();
                        }
                        yf3.r(bArr, i);
                        throw null;
                    }
                    return i;
                }
                if (qb5Var != null) {
                    throw new ClassCastException();
                }
                int iN5 = yf3.n(bArr, i, h30Var);
                int i12 = h30Var.a + iN5;
                if (iN5 < i12) {
                    yf3.r(bArr, iN5);
                    throw null;
                }
                if (iN5 == i12) {
                    return iN5;
                }
                throw tb5.e();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    nb5 nb5Var2 = (nb5) qb5Var;
                    int iN6 = yf3.n(bArr, i, h30Var);
                    int i13 = h30Var.a + iN6;
                    while (iN6 < i13) {
                        nb5Var2.e(yf3.h(bArr, iN6));
                        iN6 += 4;
                    }
                    if (iN6 == i13) {
                        return iN6;
                    }
                    throw tb5.e();
                }
                if (i5 == 5) {
                    nb5 nb5Var3 = (nb5) qb5Var;
                    nb5Var3.e(yf3.h(bArr, i));
                    int i14 = i + 4;
                    while (i14 < i2) {
                        int iN7 = yf3.n(bArr, i14, h30Var);
                        if (i3 != h30Var.a) {
                            return i14;
                        }
                        nb5Var3.e(yf3.h(bArr, iN7));
                        i14 = iN7 + 4;
                    }
                    return i14;
                }
                return i;
            case 25:
            case 42:
                if (i5 != 2) {
                    if (i5 == 0) {
                        if (qb5Var != null) {
                            throw new ClassCastException();
                        }
                        yf3.q(bArr, i, h30Var);
                        throw null;
                    }
                    return i;
                }
                if (qb5Var != null) {
                    throw new ClassCastException();
                }
                int iN8 = yf3.n(bArr, i, h30Var);
                int i15 = h30Var.a + iN8;
                if (iN8 < i15) {
                    yf3.q(bArr, iN8, h30Var);
                    throw null;
                }
                if (iN8 == i15) {
                    return iN8;
                }
                throw tb5.e();
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iN9 = yf3.n(bArr, i, h30Var);
                        int i16 = h30Var.a;
                        if (i16 < 0) {
                            throw tb5.c();
                        }
                        if (i16 == 0) {
                            qb5Var.add("");
                        } else {
                            qb5Var.add(new String(bArr, iN9, i16, rb5.a));
                            iN9 += i16;
                        }
                        while (iN9 < i2) {
                            int iN10 = yf3.n(bArr, iN9, h30Var);
                            if (i3 != h30Var.a) {
                                return iN9;
                            }
                            iN9 = yf3.n(bArr, iN10, h30Var);
                            int i17 = h30Var.a;
                            if (i17 < 0) {
                                throw tb5.c();
                            }
                            if (i17 == 0) {
                                qb5Var.add("");
                            } else {
                                qb5Var.add(new String(bArr, iN9, i17, rb5.a));
                                iN9 += i17;
                            }
                        }
                        return iN9;
                    }
                    int iN11 = yf3.n(bArr, i, h30Var);
                    int i18 = h30Var.a;
                    if (i18 < 0) {
                        throw tb5.c();
                    }
                    if (i18 == 0) {
                        qb5Var.add("");
                    } else {
                        int i19 = iN11 + i18;
                        id5.a.getClass();
                        if (!n34.i(bArr, iN11, i19)) {
                            throw tb5.b();
                        }
                        qb5Var.add(new String(bArr, iN11, i18, rb5.a));
                        iN11 = i19;
                    }
                    while (iN11 < i2) {
                        int iN12 = yf3.n(bArr, iN11, h30Var);
                        if (i3 != h30Var.a) {
                            return iN11;
                        }
                        iN11 = yf3.n(bArr, iN12, h30Var);
                        int i20 = h30Var.a;
                        if (i20 < 0) {
                            throw tb5.c();
                        }
                        if (i20 == 0) {
                            qb5Var.add("");
                        } else {
                            int i21 = iN11 + i20;
                            id5.a.getClass();
                            if (!n34.i(bArr, iN11, i21)) {
                                throw tb5.b();
                            }
                            qb5Var.add(new String(bArr, iN11, i20, rb5.a));
                            iN11 = i21;
                        }
                    }
                    return iN11;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return yf3.k(l(i6), i3, bArr, i, i2, qb5Var, h30Var);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int iN13 = yf3.n(bArr, i, h30Var);
                    int i22 = h30Var.a;
                    if (i22 < 0) {
                        throw tb5.c();
                    }
                    if (i22 > bArr.length - iN13) {
                        throw tb5.e();
                    }
                    if (i22 == 0) {
                        qb5Var.add(va5.S);
                    } else {
                        qb5Var.add(va5.i(iN13, bArr, i22));
                        iN13 += i22;
                    }
                    while (iN13 < i2) {
                        int iN14 = yf3.n(bArr, iN13, h30Var);
                        if (i3 != h30Var.a) {
                            return iN13;
                        }
                        iN13 = yf3.n(bArr, iN14, h30Var);
                        int i23 = h30Var.a;
                        if (i23 < 0) {
                            throw tb5.c();
                        }
                        if (i23 > bArr.length - iN13) {
                            throw tb5.e();
                        }
                        if (i23 == 0) {
                            qb5Var.add(va5.S);
                        } else {
                            qb5Var.add(va5.i(iN13, bArr, i23));
                            iN13 += i23;
                        }
                    }
                    return iN13;
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iP = yf3.p(i3, bArr, i, i2, qb5Var, h30Var);
                    }
                    return i;
                }
                nb5 nb5Var4 = (nb5) qb5Var;
                iP = yf3.n(bArr, i, h30Var);
                int i24 = h30Var.a + iP;
                while (iP < i24) {
                    iP = yf3.n(bArr, iP, h30Var);
                    nb5Var4.e(h30Var.a);
                }
                if (iP != i24) {
                    throw tb5.e();
                }
                hb5 hb5Var = (hb5) obj;
                yc5 yc5Var = hb5Var.zzc;
                Object objA = rc5.a(i4, qb5Var, k(i6), yc5Var != yc5.f ? yc5Var : null, this.l);
                if (objA == null) {
                    return iP;
                }
                hb5Var.zzc = (yc5) objA;
                return iP;
            case 33:
            case 47:
                if (i5 == 2) {
                    nb5 nb5Var5 = (nb5) qb5Var;
                    int iN15 = yf3.n(bArr, i, h30Var);
                    int i25 = h30Var.a + iN15;
                    while (iN15 < i25) {
                        iN15 = yf3.n(bArr, iN15, h30Var);
                        nb5Var5.e(yc3.m(h30Var.a));
                    }
                    if (iN15 == i25) {
                        return iN15;
                    }
                    throw tb5.e();
                }
                if (i5 == 0) {
                    nb5 nb5Var6 = (nb5) qb5Var;
                    int iN16 = yf3.n(bArr, i, h30Var);
                    nb5Var6.e(yc3.m(h30Var.a));
                    while (iN16 < i2) {
                        int iN17 = yf3.n(bArr, iN16, h30Var);
                        if (i3 != h30Var.a) {
                            return iN16;
                        }
                        iN16 = yf3.n(bArr, iN17, h30Var);
                        nb5Var6.e(yc3.m(h30Var.a));
                    }
                    return iN16;
                }
                return i;
            case 34:
            case 48:
                if (i5 != 2) {
                    if (i5 == 0) {
                        if (qb5Var != null) {
                            throw new ClassCastException();
                        }
                        yf3.q(bArr, i, h30Var);
                        throw null;
                    }
                    return i;
                }
                if (qb5Var != null) {
                    throw new ClassCastException();
                }
                int iN18 = yf3.n(bArr, i, h30Var);
                int i26 = h30Var.a + iN18;
                if (iN18 < i26) {
                    yf3.q(bArr, iN18, h30Var);
                    throw null;
                }
                if (iN18 == i26) {
                    return iN18;
                }
                throw tb5.e();
            default:
                if (i5 == 3) {
                    qc5 qc5VarL = l(i6);
                    int i27 = (i3 & (-8)) | 4;
                    int i28 = yf3.i(qc5VarL, bArr, i, i2, i27, h30Var);
                    qc5 qc5Var = qc5VarL;
                    h30 h30Var2 = h30Var;
                    qb5Var.add(h30Var2.c);
                    while (i28 < i2) {
                        int iN19 = yf3.n(bArr, i28, h30Var2);
                        if (i3 != h30Var2.a) {
                            return i28;
                        }
                        qc5 qc5Var2 = qc5Var;
                        h30 h30Var3 = h30Var2;
                        i28 = yf3.i(qc5Var2, bArr, iN19, i2, i27, h30Var3);
                        qb5Var.add(h30Var3.c);
                        qc5Var = qc5Var2;
                        h30Var2 = h30Var3;
                    }
                    return i28;
                }
                return i;
        }
    }

    @Override // defpackage.qc5
    public final void a(Object obj, byte[] bArr, int i, int i2, h30 h30Var) throws tb5 {
        if (this.g) {
            I(obj, bArr, i, i2, h30Var);
        } else {
            z(obj, bArr, i, i2, 0, h30Var);
        }
    }

    @Override // defpackage.qc5
    public final boolean b(hb5 hb5Var, hb5 hb5Var2) {
        boolean zT;
        int[] iArr = this.a;
        int length = iArr.length;
        for (int i = 0; i < length; i += 3) {
            int i2 = i(i);
            long j = i2 & 1048575;
            switch (h(i2)) {
                case 0:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var = gd5.c;
                        if (Double.doubleToLongBits(fd5Var.a(hb5Var, j)) == Double.doubleToLongBits(fd5Var.a(hb5Var2, j))) {
                            continue;
                            break;
                        }
                    }
                case 1:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var2 = gd5.c;
                        if (Float.floatToIntBits(fd5Var2.b(hb5Var, j)) == Float.floatToIntBits(fd5Var2.b(hb5Var2, j))) {
                            continue;
                            break;
                        }
                    }
                case 2:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var3 = gd5.c;
                        if (fd5Var3.k(hb5Var, j) == fd5Var3.k(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 3:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var4 = gd5.c;
                        if (fd5Var4.k(hb5Var, j) == fd5Var4.k(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 4:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var5 = gd5.c;
                        if (fd5Var5.j(hb5Var, j) == fd5Var5.j(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 5:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var6 = gd5.c;
                        if (fd5Var6.k(hb5Var, j) == fd5Var6.k(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 6:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var7 = gd5.c;
                        if (fd5Var7.j(hb5Var, j) == fd5Var7.j(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 7:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var8 = gd5.c;
                        if (fd5Var8.g(hb5Var, j) == fd5Var8.g(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 8:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var9 = gd5.c;
                        if (rc5.t(fd5Var9.m(hb5Var, j), fd5Var9.m(hb5Var2, j))) {
                            continue;
                            break;
                        }
                    }
                case 9:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var10 = gd5.c;
                        if (rc5.t(fd5Var10.m(hb5Var, j), fd5Var10.m(hb5Var2, j))) {
                            continue;
                            break;
                        }
                    }
                case 10:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var11 = gd5.c;
                        if (rc5.t(fd5Var11.m(hb5Var, j), fd5Var11.m(hb5Var2, j))) {
                            continue;
                            break;
                        }
                    }
                case 11:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var12 = gd5.c;
                        if (fd5Var12.j(hb5Var, j) == fd5Var12.j(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 12:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var13 = gd5.c;
                        if (fd5Var13.j(hb5Var, j) == fd5Var13.j(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 13:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var14 = gd5.c;
                        if (fd5Var14.j(hb5Var, j) == fd5Var14.j(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 14:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var15 = gd5.c;
                        if (fd5Var15.k(hb5Var, j) == fd5Var15.k(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 15:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var16 = gd5.c;
                        if (fd5Var16.j(hb5Var, j) == fd5Var16.j(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 16:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var17 = gd5.c;
                        if (fd5Var17.k(hb5Var, j) == fd5Var17.k(hb5Var2, j)) {
                            continue;
                            break;
                        }
                    }
                case 17:
                    if (v(hb5Var, hb5Var2, i)) {
                        fd5 fd5Var18 = gd5.c;
                        if (rc5.t(fd5Var18.m(hb5Var, j), fd5Var18.m(hb5Var2, j))) {
                            continue;
                            break;
                        }
                    }
                case 18:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    fd5 fd5Var19 = gd5.c;
                    zT = rc5.t(fd5Var19.m(hb5Var, j), fd5Var19.m(hb5Var2, j));
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    fd5 fd5Var20 = gd5.c;
                    zT = rc5.t(fd5Var20.m(hb5Var, j), fd5Var20.m(hb5Var2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j2 = iArr[i + 2] & 1048575;
                    fd5 fd5Var21 = gd5.c;
                    if (fd5Var21.j(hb5Var, j2) == fd5Var21.j(hb5Var2, j2) && rc5.t(fd5Var21.m(hb5Var, j), fd5Var21.m(hb5Var2, j))) {
                        continue;
                        break;
                    }
                    break;
                default:
                    continue;
                    break;
            }
            if (zT) {
            }
        }
        this.l.getClass();
        return hb5Var.zzc.equals(hb5Var2.zzc);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.qc5
    public final void c(java.lang.Object r27, defpackage.ka0 r28, defpackage.bb5 r29) {
        /*
            Method dump skipped, instruction units count: 2276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic5.c(java.lang.Object, ka0, bb5):void");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
  0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.qc5
    public final int d(hb5 hb5Var) {
        int i;
        int iA;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int i5 = i(i4);
            int i6 = iArr[i4];
            long j = 1048575 & i5;
            int i7 = 1237;
            int iHashCode = 37;
            switch (h(i5)) {
                case 0:
                    i = i3 * 53;
                    iA = rb5.a(Double.doubleToLongBits(gd5.c.a(hb5Var, j)));
                    i3 = iA + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iA = Float.floatToIntBits(gd5.c.b(hb5Var, j));
                    i3 = iA + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iA = rb5.a(gd5.c.k(hb5Var, j));
                    i3 = iA + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iA = rb5.a(gd5.c.k(hb5Var, j));
                    i3 = iA + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iA = gd5.c.j(hb5Var, j);
                    i3 = iA + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iA = rb5.a(gd5.c.k(hb5Var, j));
                    i3 = iA + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iA = gd5.c.j(hb5Var, j);
                    i3 = iA + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zG = gd5.c.g(hb5Var, j);
                    Charset charset = rb5.a;
                    if (zG) {
                        i7 = 1231;
                    }
                    i3 = i7 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iA = ((String) gd5.c.m(hb5Var, j)).hashCode();
                    i3 = iA + i;
                    break;
                case 9:
                    Object objM = gd5.c.m(hb5Var, j);
                    if (objM != null) {
                        iHashCode = objM.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iA = gd5.c.m(hb5Var, j).hashCode();
                    i3 = iA + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iA = gd5.c.j(hb5Var, j);
                    i3 = iA + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iA = gd5.c.j(hb5Var, j);
                    i3 = iA + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iA = gd5.c.j(hb5Var, j);
                    i3 = iA + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iA = rb5.a(gd5.c.k(hb5Var, j));
                    i3 = iA + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iA = gd5.c.j(hb5Var, j);
                    i3 = iA + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iA = rb5.a(gd5.c.k(hb5Var, j));
                    i3 = iA + i;
                    break;
                case 17:
                    Object objM2 = gd5.c.m(hb5Var, j);
                    if (objM2 != null) {
                        iHashCode = objM2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    iA = gd5.c.m(hb5Var, j).hashCode();
                    i3 = iA + i;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    i = i3 * 53;
                    iA = gd5.c.m(hb5Var, j).hashCode();
                    i3 = iA + i;
                    break;
                case 51:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = rb5.a(Double.doubleToLongBits(((Double) gd5.c.m(hb5Var, j)).doubleValue()));
                        i3 = iA + i;
                    }
                    break;
                case 52:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = Float.floatToIntBits(((Float) gd5.c.m(hb5Var, j)).floatValue());
                        i3 = iA + i;
                    }
                    break;
                case 53:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = rb5.a(j(hb5Var, j));
                        i3 = iA + i;
                    }
                    break;
                case 54:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = rb5.a(j(hb5Var, j));
                        i3 = iA + i;
                    }
                    break;
                case 55:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = F(hb5Var, j);
                        i3 = iA + i;
                    }
                    break;
                case 56:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = rb5.a(j(hb5Var, j));
                        i3 = iA + i;
                    }
                    break;
                case 57:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = F(hb5Var, j);
                        i3 = iA + i;
                    }
                    break;
                case 58:
                    if (x(i6, i4, hb5Var)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) gd5.c.m(hb5Var, j)).booleanValue();
                        Charset charset2 = rb5.a;
                        if (zBooleanValue) {
                            i7 = 1231;
                        }
                        i3 = i7 + i2;
                    }
                    break;
                case 59:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = ((String) gd5.c.m(hb5Var, j)).hashCode();
                        i3 = iA + i;
                    }
                    break;
                case 60:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = gd5.c.m(hb5Var, j).hashCode();
                        i3 = iA + i;
                    }
                    break;
                case 61:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = gd5.c.m(hb5Var, j).hashCode();
                        i3 = iA + i;
                    }
                    break;
                case 62:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = F(hb5Var, j);
                        i3 = iA + i;
                    }
                    break;
                case 63:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = F(hb5Var, j);
                        i3 = iA + i;
                    }
                    break;
                case 64:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = F(hb5Var, j);
                        i3 = iA + i;
                    }
                    break;
                case 65:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = rb5.a(j(hb5Var, j));
                        i3 = iA + i;
                    }
                    break;
                case 66:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = F(hb5Var, j);
                        i3 = iA + i;
                    }
                    break;
                case 67:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = rb5.a(j(hb5Var, j));
                        i3 = iA + i;
                    }
                    break;
                case 68:
                    if (x(i6, i4, hb5Var)) {
                        i = i3 * 53;
                        iA = gd5.c.m(hb5Var, j).hashCode();
                        i3 = iA + i;
                    }
                    break;
            }
        }
        this.l.getClass();
        return hb5Var.zzc.hashCode() + (i3 * 53);
    }

    @Override // defpackage.qc5
    public final void e(Object obj, m35 m35Var) throws am0 {
        if (!this.g) {
            u(obj, m35Var);
            return;
        }
        int[] iArr = this.a;
        int length = iArr.length;
        for (int i = 0; i < length; i += 3) {
            int i2 = i(i);
            int i3 = iArr[i];
            switch (h(i2)) {
                case 0:
                    if (w(i, obj)) {
                        ((ab5) m35Var.S).q(i3, Double.doubleToRawLongBits(gd5.c.a(obj, i2 & 1048575)));
                    }
                    break;
                case 1:
                    if (w(i, obj)) {
                        ((ab5) m35Var.S).o(i3, Float.floatToRawIntBits(gd5.c.b(obj, i2 & 1048575)));
                    }
                    break;
                case 2:
                    if (w(i, obj)) {
                        ((ab5) m35Var.S).v(i3, gd5.c.k(obj, i2 & 1048575));
                    }
                    break;
                case 3:
                    if (w(i, obj)) {
                        ((ab5) m35Var.S).v(i3, gd5.c.k(obj, i2 & 1048575));
                    }
                    break;
                case 4:
                    if (w(i, obj)) {
                        int iJ = gd5.c.j(obj, i2 & 1048575);
                        ab5 ab5Var = (ab5) m35Var.S;
                        ab5Var.u(i3 << 3);
                        if (iJ >= 0) {
                            ab5Var.u(iJ);
                        } else {
                            ab5Var.w(iJ);
                        }
                    }
                    break;
                case 5:
                    if (w(i, obj)) {
                        ((ab5) m35Var.S).q(i3, gd5.c.k(obj, i2 & 1048575));
                    }
                    break;
                case 6:
                    if (w(i, obj)) {
                        ((ab5) m35Var.S).o(i3, gd5.c.j(obj, i2 & 1048575));
                    }
                    break;
                case 7:
                    if (w(i, obj)) {
                        boolean zG = gd5.c.g(obj, i2 & 1048575);
                        ab5 ab5Var2 = (ab5) m35Var.S;
                        ab5Var2.u(i3 << 3);
                        ab5Var2.l(zG ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 8:
                    if (w(i, obj)) {
                        y(i3, gd5.c.m(obj, i2 & 1048575), m35Var);
                    }
                    break;
                case 9:
                    if (w(i, obj)) {
                        m35Var.K(i3, gd5.c.m(obj, i2 & 1048575), l(i));
                    }
                    break;
                case 10:
                    if (w(i, obj)) {
                        m35Var.I(i3, (va5) gd5.c.m(obj, i2 & 1048575));
                    }
                    break;
                case 11:
                    if (w(i, obj)) {
                        int iJ2 = gd5.c.j(obj, i2 & 1048575);
                        ab5 ab5Var3 = (ab5) m35Var.S;
                        ab5Var3.u(i3 << 3);
                        ab5Var3.u(iJ2);
                    }
                    break;
                case 12:
                    if (w(i, obj)) {
                        int iJ3 = gd5.c.j(obj, i2 & 1048575);
                        ab5 ab5Var4 = (ab5) m35Var.S;
                        ab5Var4.u(i3 << 3);
                        if (iJ3 >= 0) {
                            ab5Var4.u(iJ3);
                        } else {
                            ab5Var4.w(iJ3);
                        }
                    }
                    break;
                case 13:
                    if (w(i, obj)) {
                        ((ab5) m35Var.S).o(i3, gd5.c.j(obj, i2 & 1048575));
                    }
                    break;
                case 14:
                    if (w(i, obj)) {
                        ((ab5) m35Var.S).q(i3, gd5.c.k(obj, i2 & 1048575));
                    }
                    break;
                case 15:
                    if (w(i, obj)) {
                        m35Var.G(i3, gd5.c.j(obj, i2 & 1048575));
                    }
                    break;
                case 16:
                    if (w(i, obj)) {
                        m35Var.H(i3, gd5.c.k(obj, i2 & 1048575));
                    }
                    break;
                case 17:
                    if (w(i, obj)) {
                        m35Var.J(i3, gd5.c.m(obj, i2 & 1048575), l(i));
                    }
                    break;
                case 18:
                    rc5.f(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    rc5.j(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 20:
                    rc5.l(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 21:
                    rc5.s(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 22:
                    rc5.k(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 23:
                    rc5.i(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    rc5.h(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 25:
                    rc5.d(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    rc5.q(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var);
                    break;
                case 27:
                    List list = (List) gd5.c.m(obj, i2 & 1048575);
                    qc5 qc5VarL = l(i);
                    Class cls = rc5.a;
                    if (list != null && !list.isEmpty()) {
                        for (int i4 = 0; i4 < list.size(); i4++) {
                            m35Var.K(i3, list.get(i4), qc5VarL);
                        }
                    }
                    break;
                case 28:
                    rc5.e(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var);
                    break;
                case 29:
                    rc5.r(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 30:
                    rc5.g(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 31:
                    rc5.m(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 32:
                    rc5.n(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 33:
                    rc5.o(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 34:
                    rc5.p(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, false);
                    break;
                case 35:
                    rc5.f(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 36:
                    rc5.j(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 37:
                    rc5.l(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 38:
                    rc5.s(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 39:
                    rc5.k(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 40:
                    rc5.i(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 41:
                    rc5.h(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 42:
                    rc5.d(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 43:
                    rc5.r(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 44:
                    rc5.g(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 45:
                    rc5.m(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 46:
                    rc5.n(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 47:
                    rc5.o(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 48:
                    rc5.p(i3, (List) gd5.c.m(obj, i2 & 1048575), m35Var, true);
                    break;
                case 49:
                    List list2 = (List) gd5.c.m(obj, i2 & 1048575);
                    qc5 qc5VarL2 = l(i);
                    Class cls2 = rc5.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i5 = 0; i5 < list2.size(); i5++) {
                            m35Var.J(i3, list2.get(i5), qc5VarL2);
                        }
                    }
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    if (gd5.c.m(obj, i2 & 1048575) != null) {
                        n(i).getClass();
                        throw new ClassCastException();
                    }
                    break;
                    break;
                case 51:
                    if (x(i3, i, obj)) {
                        ((ab5) m35Var.S).q(i3, Double.doubleToRawLongBits(((Double) gd5.c.m(obj, i2 & 1048575)).doubleValue()));
                    }
                    break;
                case 52:
                    if (x(i3, i, obj)) {
                        ((ab5) m35Var.S).o(i3, Float.floatToRawIntBits(((Float) gd5.c.m(obj, i2 & 1048575)).floatValue()));
                    }
                    break;
                case 53:
                    if (x(i3, i, obj)) {
                        ((ab5) m35Var.S).v(i3, j(obj, i2 & 1048575));
                    }
                    break;
                case 54:
                    if (x(i3, i, obj)) {
                        ((ab5) m35Var.S).v(i3, j(obj, i2 & 1048575));
                    }
                    break;
                case 55:
                    if (x(i3, i, obj)) {
                        int iF = F(obj, i2 & 1048575);
                        ab5 ab5Var5 = (ab5) m35Var.S;
                        ab5Var5.u(i3 << 3);
                        if (iF >= 0) {
                            ab5Var5.u(iF);
                        } else {
                            ab5Var5.w(iF);
                        }
                    }
                    break;
                case 56:
                    if (x(i3, i, obj)) {
                        ((ab5) m35Var.S).q(i3, j(obj, i2 & 1048575));
                    }
                    break;
                case 57:
                    if (x(i3, i, obj)) {
                        ((ab5) m35Var.S).o(i3, F(obj, i2 & 1048575));
                    }
                    break;
                case 58:
                    if (x(i3, i, obj)) {
                        boolean zBooleanValue = ((Boolean) gd5.c.m(obj, i2 & 1048575)).booleanValue();
                        ab5 ab5Var6 = (ab5) m35Var.S;
                        ab5Var6.u(i3 << 3);
                        ab5Var6.l(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    if (x(i3, i, obj)) {
                        y(i3, gd5.c.m(obj, i2 & 1048575), m35Var);
                    }
                    break;
                case 60:
                    if (x(i3, i, obj)) {
                        m35Var.K(i3, gd5.c.m(obj, i2 & 1048575), l(i));
                    }
                    break;
                case 61:
                    if (x(i3, i, obj)) {
                        m35Var.I(i3, (va5) gd5.c.m(obj, i2 & 1048575));
                    }
                    break;
                case 62:
                    if (x(i3, i, obj)) {
                        int iF2 = F(obj, i2 & 1048575);
                        ab5 ab5Var7 = (ab5) m35Var.S;
                        ab5Var7.u(i3 << 3);
                        ab5Var7.u(iF2);
                    }
                    break;
                case 63:
                    if (x(i3, i, obj)) {
                        int iF3 = F(obj, i2 & 1048575);
                        ab5 ab5Var8 = (ab5) m35Var.S;
                        ab5Var8.u(i3 << 3);
                        if (iF3 >= 0) {
                            ab5Var8.u(iF3);
                        } else {
                            ab5Var8.w(iF3);
                        }
                    }
                    break;
                case 64:
                    if (x(i3, i, obj)) {
                        ((ab5) m35Var.S).o(i3, F(obj, i2 & 1048575));
                    }
                    break;
                case 65:
                    if (x(i3, i, obj)) {
                        ((ab5) m35Var.S).q(i3, j(obj, i2 & 1048575));
                    }
                    break;
                case 66:
                    if (x(i3, i, obj)) {
                        m35Var.G(i3, F(obj, i2 & 1048575));
                    }
                    break;
                case 67:
                    if (x(i3, i, obj)) {
                        m35Var.H(i3, j(obj, i2 & 1048575));
                    }
                    break;
                case 68:
                    if (x(i3, i, obj)) {
                        m35Var.J(i3, gd5.c.m(obj, i2 & 1048575), l(i));
                    }
                    break;
            }
        }
        this.l.getClass();
        ((hb5) obj).zzc.d(m35Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // defpackage.qc5
    public final void f(hb5 hb5Var, hb5 hb5Var2) {
        hb5 hb5Var3;
        hb5Var2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                rc5.c(this.l, hb5Var, hb5Var2);
                return;
            }
            int i2 = i(i);
            long j = 1048575 & i2;
            int i3 = iArr[i];
            switch (h(i2)) {
                case 0:
                    if (!w(i, hb5Var2)) {
                        hb5Var3 = hb5Var;
                    } else {
                        fd5 fd5Var = gd5.c;
                        hb5Var3 = hb5Var;
                        fd5Var.e(hb5Var3, j, fd5Var.a(hb5Var2, j));
                        s(i, hb5Var3);
                    }
                    break;
                case 1:
                    if (w(i, hb5Var2)) {
                        fd5 fd5Var2 = gd5.c;
                        fd5Var2.f(hb5Var, j, fd5Var2.b(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 2:
                    if (w(i, hb5Var2)) {
                        gd5.h(hb5Var, j, gd5.c.k(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 3:
                    if (w(i, hb5Var2)) {
                        gd5.h(hb5Var, j, gd5.c.k(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 4:
                    if (w(i, hb5Var2)) {
                        gd5.g(hb5Var, j, gd5.c.j(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 5:
                    if (w(i, hb5Var2)) {
                        gd5.h(hb5Var, j, gd5.c.k(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 6:
                    if (w(i, hb5Var2)) {
                        gd5.g(hb5Var, j, gd5.c.j(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 7:
                    if (w(i, hb5Var2)) {
                        fd5 fd5Var3 = gd5.c;
                        fd5Var3.c(hb5Var, j, fd5Var3.g(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 8:
                    if (w(i, hb5Var2)) {
                        gd5.i(hb5Var, j, gd5.c.m(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 9:
                    p(i, hb5Var, hb5Var2);
                    hb5Var3 = hb5Var;
                    break;
                case 10:
                    if (w(i, hb5Var2)) {
                        gd5.i(hb5Var, j, gd5.c.m(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 11:
                    if (w(i, hb5Var2)) {
                        gd5.g(hb5Var, j, gd5.c.j(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 12:
                    if (w(i, hb5Var2)) {
                        gd5.g(hb5Var, j, gd5.c.j(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 13:
                    if (w(i, hb5Var2)) {
                        gd5.g(hb5Var, j, gd5.c.j(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 14:
                    if (w(i, hb5Var2)) {
                        gd5.h(hb5Var, j, gd5.c.k(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 15:
                    if (w(i, hb5Var2)) {
                        gd5.g(hb5Var, j, gd5.c.j(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 16:
                    if (w(i, hb5Var2)) {
                        gd5.h(hb5Var, j, gd5.c.k(hb5Var2, j));
                        s(i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 17:
                    p(i, hb5Var, hb5Var2);
                    hb5Var3 = hb5Var;
                    break;
                case 18:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.k.c(hb5Var, hb5Var2, j);
                    hb5Var3 = hb5Var;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    Class cls = rc5.a;
                    fd5 fd5Var4 = gd5.c;
                    gd5.i(hb5Var, j, fc5.b(fd5Var4.m(hb5Var, j), fd5Var4.m(hb5Var2, j)));
                    hb5Var3 = hb5Var;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (x(i3, i, hb5Var2)) {
                        gd5.i(hb5Var, j, gd5.c.m(hb5Var2, j));
                        t(i3, i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 60:
                    q(i, hb5Var, hb5Var2);
                    hb5Var3 = hb5Var;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (x(i3, i, hb5Var2)) {
                        gd5.i(hb5Var, j, gd5.c.m(hb5Var2, j));
                        t(i3, i, hb5Var);
                    }
                    hb5Var3 = hb5Var;
                    break;
                case 68:
                    q(i, hb5Var, hb5Var2);
                    hb5Var3 = hb5Var;
                    break;
                default:
                    hb5Var3 = hb5Var;
                    break;
            }
            i += 3;
            hb5Var = hb5Var3;
        }
    }

    public final int g(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int i(int i) {
        return this.a[i + 1];
    }

    public final ob5 k(int i) {
        int i2 = i / 3;
        return (ob5) this.b[i2 + i2 + 1];
    }

    public final qc5 l(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        qc5 qc5Var = (qc5) objArr[i3];
        if (qc5Var != null) {
            return qc5Var;
        }
        qc5 qc5VarA = nc5.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = qc5VarA;
        return qc5VarA;
    }

    public final void m(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        Object objM = gd5.c.m(obj, i(i) & 1048575);
        if (objM == null || k(i) == null) {
            return;
        }
        n(i).getClass();
        throw new ClassCastException();
    }

    public final Object n(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    public final void p(int i, Object obj, Object obj2) {
        long jI = i(i) & 1048575;
        if (w(i, obj2)) {
            fd5 fd5Var = gd5.c;
            Object objM = fd5Var.m(obj, jI);
            Object objM2 = fd5Var.m(obj2, jI);
            if (objM != null && objM2 != null) {
                gd5.i(obj, jI, rb5.b(objM, objM2));
                s(i, obj);
            } else if (objM2 != null) {
                gd5.i(obj, jI, objM2);
                s(i, obj);
            }
        }
    }

    public final void q(int i, Object obj, Object obj2) {
        int i2 = i(i);
        int i3 = this.a[i];
        long j = i2 & 1048575;
        if (x(i3, i, obj2)) {
            Object objM = x(i3, i, obj) ? gd5.c.m(obj, j) : null;
            Object objM2 = gd5.c.m(obj2, j);
            if (objM != null && objM2 != null) {
                gd5.i(obj, j, rb5.b(objM, objM2));
                t(i3, i, obj);
            } else if (objM2 != null) {
                gd5.i(obj, j, objM2);
                t(i3, i, obj);
            }
        }
    }

    public final void r(Object obj, int i, ka0 ka0Var) {
        if ((536870912 & i) != 0) {
            gd5.i(obj, i & 1048575, ka0Var.A());
        } else if (this.f) {
            gd5.i(obj, i & 1048575, ka0Var.z());
        } else {
            gd5.i(obj, i & 1048575, ka0Var.y());
        }
    }

    public final void s(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        gd5.g(obj, j, (1 << (i2 >>> 20)) | gd5.c.j(obj, j));
    }

    public final void t(int i, int i2, Object obj) {
        gd5.g(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final void u(Object obj, m35 m35Var) throws am0 {
        int i;
        int i2;
        int i3;
        int[] iArr = this.a;
        int length = iArr.length;
        Unsafe unsafe = n;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < length; i6 = i3 + 3) {
            int i7 = i(i6);
            int i8 = iArr[i6];
            int iH = h(i7);
            if (iH <= 17) {
                int i9 = iArr[i6 + 2];
                i = 1048575;
                int i10 = i9 & 1048575;
                if (i10 != i5) {
                    i4 = unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i2 = 1 << (i9 >>> 20);
            } else {
                i = 1048575;
                i2 = 0;
            }
            int i11 = i6;
            long j = i7 & i;
            switch (iH) {
                case 0:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        ((ab5) m35Var.S).q(i8, Double.doubleToRawLongBits(gd5.c.a(obj, j)));
                        continue;
                    }
                    break;
                case 1:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        ((ab5) m35Var.S).o(i8, Float.floatToRawIntBits(gd5.c.b(obj, j)));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        ((ab5) m35Var.S).v(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        ((ab5) m35Var.S).v(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        int i12 = unsafe.getInt(obj, j);
                        ab5 ab5Var = (ab5) m35Var.S;
                        ab5Var.u(i8 << 3);
                        if (i12 >= 0) {
                            ab5Var.u(i12);
                        } else {
                            ab5Var.w(i12);
                        }
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        ((ab5) m35Var.S).q(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        ((ab5) m35Var.S).o(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        boolean zG = gd5.c.g(obj, j);
                        ab5 ab5Var2 = (ab5) m35Var.S;
                        ab5Var2.u(i8 << 3);
                        ab5Var2.l(zG ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        y(i8, unsafe.getObject(obj, j), m35Var);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        m35Var.K(i8, unsafe.getObject(obj, j), l(i3));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        m35Var.I(i8, (va5) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        int i13 = unsafe.getInt(obj, j);
                        ab5 ab5Var3 = (ab5) m35Var.S;
                        ab5Var3.u(i8 << 3);
                        ab5Var3.u(i13);
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        int i14 = unsafe.getInt(obj, j);
                        ab5 ab5Var4 = (ab5) m35Var.S;
                        ab5Var4.u(i8 << 3);
                        if (i14 >= 0) {
                            ab5Var4.u(i14);
                        } else {
                            ab5Var4.w(i14);
                        }
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        ((ab5) m35Var.S).o(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        ((ab5) m35Var.S).q(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        m35Var.G(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        m35Var.H(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    i3 = i11;
                    if ((i2 & i4) != 0) {
                        m35Var.J(i8, unsafe.getObject(obj, j), l(i3));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    i3 = i11;
                    rc5.f(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    i3 = i11;
                    rc5.j(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 20:
                    i3 = i11;
                    rc5.l(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 21:
                    i3 = i11;
                    rc5.s(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 22:
                    i3 = i11;
                    rc5.k(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 23:
                    i3 = i11;
                    rc5.i(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    i3 = i11;
                    rc5.h(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 25:
                    i3 = i11;
                    rc5.d(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    i3 = i11;
                    rc5.q(iArr[i3], (List) unsafe.getObject(obj, j), m35Var);
                    break;
                case 27:
                    i3 = i11;
                    int i15 = iArr[i3];
                    List list = (List) unsafe.getObject(obj, j);
                    qc5 qc5VarL = l(i3);
                    Class cls = rc5.a;
                    if (list != null && !list.isEmpty()) {
                        for (int i16 = 0; i16 < list.size(); i16++) {
                            m35Var.K(i15, list.get(i16), qc5VarL);
                        }
                    }
                    break;
                case 28:
                    i3 = i11;
                    rc5.e(iArr[i3], (List) unsafe.getObject(obj, j), m35Var);
                    break;
                case 29:
                    i3 = i11;
                    rc5.r(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    break;
                case 30:
                    i3 = i11;
                    rc5.g(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 31:
                    i3 = i11;
                    rc5.m(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 32:
                    i3 = i11;
                    rc5.n(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 33:
                    i3 = i11;
                    rc5.o(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 34:
                    i3 = i11;
                    rc5.p(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, false);
                    continue;
                    break;
                case 35:
                    i3 = i11;
                    rc5.f(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 36:
                    i3 = i11;
                    rc5.j(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 37:
                    i3 = i11;
                    rc5.l(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 38:
                    i3 = i11;
                    rc5.s(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 39:
                    i3 = i11;
                    rc5.k(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 40:
                    i3 = i11;
                    rc5.i(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 41:
                    i3 = i11;
                    rc5.h(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 42:
                    i3 = i11;
                    rc5.d(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 43:
                    i3 = i11;
                    rc5.r(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 44:
                    i3 = i11;
                    rc5.g(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 45:
                    i3 = i11;
                    rc5.m(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 46:
                    i3 = i11;
                    rc5.n(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 47:
                    i3 = i11;
                    rc5.o(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 48:
                    i3 = i11;
                    rc5.p(iArr[i3], (List) unsafe.getObject(obj, j), m35Var, true);
                    break;
                case 49:
                    i3 = i11;
                    int i17 = iArr[i3];
                    List list2 = (List) unsafe.getObject(obj, j);
                    qc5 qc5VarL2 = l(i3);
                    Class cls2 = rc5.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i18 = 0; i18 < list2.size(); i18++) {
                            m35Var.J(i17, list2.get(i18), qc5VarL2);
                        }
                    }
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    i3 = i11;
                    if (unsafe.getObject(obj, j) != null) {
                        n(i3).getClass();
                        throw new ClassCastException();
                    }
                    break;
                case 51:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        ((ab5) m35Var.S).q(i8, Double.doubleToRawLongBits(((Double) gd5.c.m(obj, j)).doubleValue()));
                    }
                    break;
                case 52:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        ((ab5) m35Var.S).o(i8, Float.floatToRawIntBits(((Float) gd5.c.m(obj, j)).floatValue()));
                    }
                    break;
                case 53:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        ((ab5) m35Var.S).v(i8, j(obj, j));
                    }
                    break;
                case 54:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        ((ab5) m35Var.S).v(i8, j(obj, j));
                    }
                    break;
                case 55:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        int iF = F(obj, j);
                        ab5 ab5Var5 = (ab5) m35Var.S;
                        ab5Var5.u(i8 << 3);
                        if (iF >= 0) {
                            ab5Var5.u(iF);
                        } else {
                            ab5Var5.w(iF);
                        }
                    }
                    break;
                case 56:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        ((ab5) m35Var.S).q(i8, j(obj, j));
                    }
                    break;
                case 57:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        ((ab5) m35Var.S).o(i8, F(obj, j));
                    }
                    break;
                case 58:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        boolean zBooleanValue = ((Boolean) gd5.c.m(obj, j)).booleanValue();
                        ab5 ab5Var6 = (ab5) m35Var.S;
                        ab5Var6.u(i8 << 3);
                        ab5Var6.l(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        y(i8, unsafe.getObject(obj, j), m35Var);
                    }
                    break;
                case 60:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        m35Var.K(i8, unsafe.getObject(obj, j), l(i3));
                    }
                    break;
                case 61:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        m35Var.I(i8, (va5) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        int iF2 = F(obj, j);
                        ab5 ab5Var7 = (ab5) m35Var.S;
                        ab5Var7.u(i8 << 3);
                        ab5Var7.u(iF2);
                    }
                    break;
                case 63:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        int iF3 = F(obj, j);
                        ab5 ab5Var8 = (ab5) m35Var.S;
                        ab5Var8.u(i8 << 3);
                        if (iF3 >= 0) {
                            ab5Var8.u(iF3);
                        } else {
                            ab5Var8.w(iF3);
                        }
                    }
                    break;
                case 64:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        ((ab5) m35Var.S).o(i8, F(obj, j));
                    }
                    break;
                case 65:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        ((ab5) m35Var.S).q(i8, j(obj, j));
                    }
                    break;
                case 66:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        m35Var.G(i8, F(obj, j));
                    }
                    break;
                case 67:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        m35Var.H(i8, j(obj, j));
                    }
                    break;
                case 68:
                    i3 = i11;
                    if (x(i8, i3, obj)) {
                        m35Var.J(i8, unsafe.getObject(obj, j), l(i3));
                    }
                    break;
                default:
                    i3 = i11;
                    break;
            }
        }
        this.l.getClass();
        ((hb5) obj).zzc.d(m35Var);
    }

    public final boolean v(hb5 hb5Var, hb5 hb5Var2, int i) {
        return w(i, hb5Var) == w(i, hb5Var2);
    }

    public final boolean w(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j == 1048575) {
            int i3 = i(i);
            long j2 = i3 & 1048575;
            switch (h(i3)) {
                case 0:
                    if (Double.doubleToRawLongBits(gd5.c.a(obj, j2)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(gd5.c.b(obj, j2)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (gd5.c.k(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (gd5.c.k(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (gd5.c.j(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (gd5.c.k(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (gd5.c.j(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return gd5.c.g(obj, j2);
                case 8:
                    Object objM = gd5.c.m(obj, j2);
                    if (objM instanceof String) {
                        if (((String) objM).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objM instanceof va5)) {
                            throw new IllegalArgumentException();
                        }
                        if (va5.S.equals(objM)) {
                            return false;
                        }
                    }
                case 9:
                    if (gd5.c.m(obj, j2) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (va5.S.equals(gd5.c.m(obj, j2))) {
                        return false;
                    }
                    break;
                case 11:
                    if (gd5.c.j(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (gd5.c.j(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (gd5.c.j(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (gd5.c.k(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (gd5.c.j(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (gd5.c.k(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (gd5.c.m(obj, j2) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if ((gd5.c.j(obj, j) & (1 << (i2 >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    public final boolean x(int i, int i2, Object obj) {
        return gd5.c.j(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int z(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, defpackage.h30 r35) {
        /*
            Method dump skipped, instruction units count: 1262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic5.z(java.lang.Object, byte[], int, int, int, h30):int");
    }

    @Override // defpackage.qc5
    public final int zza(Object obj) {
        return this.g ? E(obj) : D(obj);
    }

    @Override // defpackage.qc5
    public final Object zze() {
        return ((hb5) this.e).l(4);
    }

    @Override // defpackage.qc5
    public final void zzf(Object obj) {
        int[] iArr;
        int i;
        int i2 = this.i;
        while (true) {
            iArr = this.h;
            i = this.j;
            if (i2 >= i) {
                break;
            }
            long jI = i(iArr[i2]) & 1048575;
            Object objM = gd5.c.m(obj, jI);
            if (objM != null) {
                ((bc5) objM).R = false;
                gd5.i(obj, jI, objM);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(obj, iArr[i]);
            i++;
        }
        this.l.getClass();
        ((hb5) obj).zzc.e = false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb A[SYNTHETIC] */
    @Override // defpackage.qc5
    public final boolean zzl(Object obj) {
        int iH;
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean zW = true;
            if (i2 >= this.i) {
                return true;
            }
            int i4 = this.h[i2];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int i6 = i(i4);
            int i7 = iArr[i4 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i) {
                if (i8 != 1048575) {
                    i3 = n.getInt(obj, i8);
                }
                i = i8;
            }
            if ((268435456 & i6) == 0) {
                iH = h(i6);
                if (iH != 9 || iH == 17) {
                    if (i == 1048575) {
                        zW = w(i4, obj);
                    } else if ((i9 & i3) == 0) {
                        zW = false;
                    }
                    if (zW) {
                        continue;
                    } else if (!l(i4).zzl(gd5.c.m(obj, i6 & 1048575))) {
                    }
                    i2++;
                } else {
                    if (iH != 27) {
                        if (iH == 60 || iH == 68) {
                            if (!x(i5, i4, obj)) {
                                continue;
                            } else if (!l(i4).zzl(gd5.c.m(obj, i6 & 1048575))) {
                            }
                        } else if (iH != 49) {
                            if (iH != 50) {
                                continue;
                            } else {
                                if (!((bc5) gd5.c.m(obj, i6 & 1048575)).isEmpty()) {
                                    n(i4).getClass();
                                    throw new ClassCastException();
                                }
                            }
                        }
                        i2++;
                    }
                    List list = (List) gd5.c.m(obj, i6 & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        qc5 qc5VarL = l(i4);
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            if (qc5VarL.zzl(list.get(i10))) {
                            }
                        }
                    }
                    i2++;
                }
            } else {
                if (i == 1048575 ? w(i4, obj) : (i3 & i9) != 0) {
                    iH = h(i6);
                    if (iH != 9) {
                    }
                    if (i == 1048575) {
                        zW = w(i4, obj);
                    } else if ((i9 & i3) == 0) {
                        zW = false;
                    }
                    if (zW) {
                        continue;
                    } else if (!l(i4).zzl(gd5.c.m(obj, i6 & 1048575))) {
                    }
                    i2++;
                }
            }
            return false;
        }
    }
}
