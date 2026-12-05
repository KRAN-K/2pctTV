package defpackage;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vo5 implements mp5 {
    public static final int[] i = new int[0];
    public static final Unsafe j = cs5.i();
    public final int[] a;
    public final Object[] b;
    public final fj5 c;
    public final boolean d;
    public final int[] e;
    public final int f;
    public final rn5 g;
    public final fr5 h;

    public vo5(int[] iArr, Object[] objArr, fj5 fj5Var, boolean z, int[] iArr2, int i2, rn5 rn5Var, fr5 fr5Var, rk5 rk5Var) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
        this.e = iArr2;
        this.f = i2;
        this.g = rn5Var;
        this.h = fr5Var;
        this.c = fj5Var;
    }

    public static boolean i(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof rl5) {
            return ((rl5) obj).b();
        }
        return true;
    }

    public static final void k(int i2, Object obj, j85 j85Var) throws am0 {
        if (obj instanceof String) {
            ((ek5) j85Var.S).i(i2, (String) obj);
        } else {
            ((ek5) j85Var.S).d(i2, (rj5) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0247  */
    /* JADX WARN: Code duplicated, block: B:128:0x024c  */
    /* JADX WARN: Code duplicated, block: B:131:0x0262  */
    /* JADX WARN: Code duplicated, block: B:132:0x0265  */
    public static vo5 l(jp5 jp5Var, rn5 rn5Var, fr5 fr5Var, rk5 rk5Var) {
        int i2;
        int iCharAt;
        int iCharAt2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        int i11;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        int i15;
        Object[] objArr;
        int i16;
        int i17;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        Field fieldS;
        int i18;
        char cCharAt7;
        int i19;
        int i20;
        int i21;
        int i22;
        Object obj;
        Field fieldS2;
        int i23;
        Object obj2;
        Field fieldS3;
        int i24;
        char cCharAt8;
        int i25;
        char cCharAt9;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        if (!(jp5Var instanceof jp5)) {
            jp5Var.getClass();
            throw new ClassCastException();
        }
        char c = 2;
        char c2 = (jp5Var.d & 1) == 1 ? (char) 1 : (char) 2;
        String str = jp5Var.b;
        int length = str.length();
        char c3 = 55296;
        if (str.charAt(0) >= 55296) {
            int i28 = 1;
            while (true) {
                i2 = i28 + 1;
                if (str.charAt(i28) < 55296) {
                    break;
                }
                i28 = i2;
            }
        } else {
            i2 = 1;
        }
        int i29 = i2 + 1;
        int iCharAt3 = str.charAt(i2);
        if (iCharAt3 >= 55296) {
            int i30 = iCharAt3 & 8191;
            int i31 = 13;
            while (true) {
                i27 = i29 + 1;
                cCharAt11 = str.charAt(i29);
                if (cCharAt11 < 55296) {
                    break;
                }
                i30 |= (cCharAt11 & 8191) << i31;
                i31 += 13;
                i29 = i27;
            }
            iCharAt3 = i30 | (cCharAt11 << i31);
            i29 = i27;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i4 = 0;
            i3 = 0;
            iArr = i;
            i5 = 0;
        } else {
            int i32 = i29 + 1;
            int iCharAt4 = str.charAt(i29);
            if (iCharAt4 >= 55296) {
                int i33 = iCharAt4 & 8191;
                int i34 = 13;
                while (true) {
                    i13 = i32 + 1;
                    cCharAt6 = str.charAt(i32);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i33 |= (cCharAt6 & 8191) << i34;
                    i34 += 13;
                    i32 = i13;
                }
                iCharAt4 = i33 | (cCharAt6 << i34);
                i32 = i13;
            }
            int i35 = i32 + 1;
            int iCharAt5 = str.charAt(i32);
            if (iCharAt5 >= 55296) {
                int i36 = iCharAt5 & 8191;
                int i37 = 13;
                while (true) {
                    i12 = i35 + 1;
                    cCharAt5 = str.charAt(i35);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt5 & 8191) << i37;
                    i37 += 13;
                    i35 = i12;
                }
                iCharAt5 = i36 | (cCharAt5 << i37);
                i35 = i12;
            }
            int i38 = i35 + 1;
            if (str.charAt(i35) >= 55296) {
                while (true) {
                    i11 = i38 + 1;
                    if (str.charAt(i38) < 55296) {
                        break;
                    }
                    i38 = i11;
                }
                i38 = i11;
            }
            int i39 = i38 + 1;
            if (str.charAt(i38) >= 55296) {
                while (true) {
                    i10 = i39 + 1;
                    if (str.charAt(i39) < 55296) {
                        break;
                    }
                    i39 = i10;
                }
                i39 = i10;
            }
            int i40 = i39 + 1;
            iCharAt = str.charAt(i39);
            if (iCharAt >= 55296) {
                int i41 = iCharAt & 8191;
                int i42 = 13;
                while (true) {
                    i9 = i40 + 1;
                    cCharAt4 = str.charAt(i40);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt4 & 8191) << i42;
                    i42 += 13;
                    i40 = i9;
                }
                iCharAt = i41 | (cCharAt4 << i42);
                i40 = i9;
            }
            int i43 = i40 + 1;
            iCharAt2 = str.charAt(i40);
            if (iCharAt2 >= 55296) {
                int i44 = iCharAt2 & 8191;
                int i45 = 13;
                while (true) {
                    i8 = i43 + 1;
                    cCharAt3 = str.charAt(i43);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt3 & 8191) << i45;
                    i45 += 13;
                    i43 = i8;
                }
                iCharAt2 = i44 | (cCharAt3 << i45);
                i43 = i8;
            }
            int i46 = i43 + 1;
            int iCharAt6 = str.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i7 = i46 + 1;
                    cCharAt2 = str.charAt(i46);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt2 & 8191) << i48;
                    i48 += 13;
                    i46 = i7;
                }
                iCharAt6 = i47 | (cCharAt2 << i48);
                i46 = i7;
            }
            int i49 = i46 + 1;
            int iCharAt7 = str.charAt(i46);
            if (iCharAt7 >= 55296) {
                int i50 = iCharAt7 & 8191;
                int i51 = 13;
                while (true) {
                    i6 = i49 + 1;
                    cCharAt = str.charAt(i49);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i50 |= (cCharAt & 8191) << i51;
                    i51 += 13;
                    i49 = i6;
                }
                iCharAt7 = i50 | (cCharAt << i51);
                i49 = i6;
            }
            int i52 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt7 + iCharAt2 + iCharAt6];
            i3 = iCharAt7;
            i4 = i52;
            iArr = iArr2;
            i5 = iCharAt4;
            i29 = i49;
        }
        Unsafe unsafe = j;
        Object[] objArr2 = jp5Var.c;
        Class<?> cls = jp5Var.a.getClass();
        int i53 = i3 + iCharAt2;
        int i54 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i54];
        int i55 = i3;
        int i56 = 0;
        int i57 = 0;
        while (true) {
            boolean z = c2 == c;
            if (i29 >= length) {
                return new vo5(iArr3, objArr3, jp5Var.a, z, iArr, i3, rn5Var, fr5Var, rk5Var);
            }
            int i58 = i29 + 1;
            int iCharAt8 = str.charAt(i29);
            if (iCharAt8 >= c3) {
                int i59 = iCharAt8 & 8191;
                int i60 = i58;
                int i61 = 13;
                while (true) {
                    i26 = i60 + 1;
                    cCharAt10 = str.charAt(i60);
                    if (cCharAt10 < c3) {
                        break;
                    }
                    i59 |= (cCharAt10 & 8191) << i61;
                    i61 += 13;
                    i60 = i26;
                }
                iCharAt8 = i59 | (cCharAt10 << i61);
                i14 = i26;
            } else {
                i14 = i58;
            }
            int i62 = i14 + 1;
            int iCharAt9 = str.charAt(i14);
            if (iCharAt9 >= c3) {
                int i63 = iCharAt9 & 8191;
                int i64 = i62;
                int i65 = 13;
                while (true) {
                    i25 = i64 + 1;
                    cCharAt9 = str.charAt(i64);
                    if (cCharAt9 < c3) {
                        break;
                    }
                    i63 |= (cCharAt9 & 8191) << i65;
                    i65 += 13;
                    i64 = i25;
                }
                iCharAt9 = i63 | (cCharAt9 << i65);
                i15 = i25;
            } else {
                i15 = i62;
            }
            if ((iCharAt9 & 1024) != 0) {
                iArr[i56] = i57;
                i56++;
            }
            int i66 = iCharAt9 & 255;
            char c4 = c2;
            if (i66 >= 51) {
                int i67 = i15 + 1;
                int iCharAt10 = str.charAt(i15);
                char c5 = 55296;
                if (iCharAt10 >= 55296) {
                    int i68 = iCharAt10 & 8191;
                    int i69 = i67;
                    int i70 = 13;
                    while (true) {
                        i24 = i69 + 1;
                        cCharAt8 = str.charAt(i69);
                        if (cCharAt8 < c5) {
                            break;
                        }
                        i68 |= (cCharAt8 & 8191) << i70;
                        i70 += 13;
                        i69 = i24;
                        c5 = 55296;
                    }
                    iCharAt10 = i68 | (cCharAt8 << i70);
                    i20 = i24;
                } else {
                    i20 = i67;
                }
                int i71 = i20;
                int i72 = i66 - 51;
                if (i72 == 9 || i72 == 17) {
                    int i73 = i57 / 3;
                    i21 = i4 + 1;
                    objArr3[i73 + i73 + 1] = objArr2[i4];
                } else {
                    if (i72 == 12 && !z) {
                        int i74 = i57 / 3;
                        i21 = i4 + 1;
                        objArr3[i74 + i74 + 1] = objArr2[i4];
                    }
                    i22 = iCharAt10 + iCharAt10;
                    obj = objArr2[i22];
                    if (obj instanceof Field) {
                        fieldS2 = (Field) obj;
                    } else {
                        fieldS2 = s(cls, (String) obj);
                        objArr2[i22] = fieldS2;
                    }
                    objArr = objArr3;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldS2);
                    i23 = i22 + 1;
                    obj2 = objArr2[i23];
                    if (obj2 instanceof Field) {
                        fieldS3 = (Field) obj2;
                    } else {
                        fieldS3 = s(cls, (String) obj2);
                        objArr2[i23] = fieldS3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldS3);
                    cls = cls;
                    i16 = i71;
                    i17 = 0;
                }
                i4 = i21;
                i22 = iCharAt10 + iCharAt10;
                obj = objArr2[i22];
                if (obj instanceof Field) {
                    fieldS2 = (Field) obj;
                } else {
                    fieldS2 = s(cls, (String) obj);
                    objArr2[i22] = fieldS2;
                }
                objArr = objArr3;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldS2);
                i23 = i22 + 1;
                obj2 = objArr2[i23];
                if (obj2 instanceof Field) {
                    fieldS3 = (Field) obj2;
                } else {
                    fieldS3 = s(cls, (String) obj2);
                    objArr2[i23] = fieldS3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldS3);
                cls = cls;
                i16 = i71;
                i17 = 0;
            } else {
                objArr = objArr3;
                int i75 = i4 + 1;
                Field fieldS4 = s(cls, (String) objArr2[i4]);
                if (i66 == 9 || i66 == 17) {
                    int i76 = i57 / 3;
                    objArr[i76 + i76 + 1] = fieldS4.getType();
                } else {
                    if (i66 == 27 || i66 == 49) {
                        int i77 = i57 / 3;
                        i19 = i4 + 2;
                        objArr[i77 + i77 + 1] = objArr2[i75];
                    } else if (i66 == 12 || i66 == 30 || i66 == 44) {
                        if (!z) {
                            int i78 = i57 / 3;
                            i19 = i4 + 2;
                            objArr[i78 + i78 + 1] = objArr2[i75];
                        }
                    } else if (i66 == 50) {
                        int i79 = i55 + 1;
                        iArr[i55] = i57;
                        int i80 = i57 / 3;
                        int i81 = i4 + 2;
                        Object obj3 = objArr2[i75];
                        int i82 = i80 + i80;
                        objArr[i82] = obj3;
                        if ((iCharAt9 & 2048) != 0) {
                            i75 = i4 + 3;
                            objArr[i82 + 1] = objArr2[i81];
                        } else {
                            i75 = i81;
                        }
                        i55 = i79;
                    }
                    i75 = i19;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldS4);
                int iObjectFieldOffset4 = 1048575;
                if ((iCharAt9 & 4096) != 4096 || i66 > 17) {
                    i16 = i15;
                    i17 = 0;
                } else {
                    i16 = i15 + 1;
                    int iCharAt11 = str.charAt(i15);
                    if (iCharAt11 >= 55296) {
                        int i83 = iCharAt11 & 8191;
                        int i84 = 13;
                        while (true) {
                            i18 = i16 + 1;
                            cCharAt7 = str.charAt(i16);
                            if (cCharAt7 < 55296) {
                                break;
                            }
                            i83 |= (cCharAt7 & 8191) << i84;
                            i84 += 13;
                            i16 = i18;
                        }
                        iCharAt11 = i83 | (cCharAt7 << i84);
                        i16 = i18;
                    }
                    int i85 = (iCharAt11 / 32) + i5 + i5;
                    Object obj4 = objArr2[i85];
                    if (obj4 instanceof Field) {
                        fieldS = (Field) obj4;
                    } else {
                        fieldS = s(cls, (String) obj4);
                        objArr2[i85] = fieldS;
                    }
                    i17 = iCharAt11 % 32;
                    iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldS);
                }
                if (i66 >= 18 && i66 <= 49) {
                    iArr[i53] = iObjectFieldOffset3;
                    i53++;
                }
                iObjectFieldOffset = iObjectFieldOffset3;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i4 = i75;
            }
            int i86 = i57 + 1;
            iArr3[i57] = iCharAt8;
            int i87 = i57 + 2;
            iArr3[i86] = iObjectFieldOffset | ((iCharAt9 & 256) != 0 ? 268435456 : 0) | ((iCharAt9 & 512) != 0 ? 536870912 : 0) | (i66 << 20);
            i57 += 3;
            iArr3[i87] = (i17 << 20) | iObjectFieldOffset2;
            i29 = i16;
            objArr2 = objArr2;
            cls = cls;
            c2 = c4;
            length = length;
            objArr3 = objArr;
            c = 2;
            c3 = 55296;
        }
    }

    public static int n(Object obj, long j2) {
        return ((Integer) cs5.h(obj, j2)).intValue();
    }

    public static int o(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long q(Object obj, long j2) {
        return ((Long) cs5.h(obj, j2)).longValue();
    }

    public static Field s(Class cls, String str) {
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

    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079 A[SYNTHETIC] */
    @Override // defpackage.mp5
    public final void a(Object obj) {
        if (i(obj)) {
            if (obj instanceof rl5) {
                rl5 rl5Var = (rl5) obj;
                rl5Var.k();
                rl5Var.zza = 0;
                rl5Var.i();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iP = p(i2);
                int i3 = 1048575 & iP;
                int iO = o(iP);
                long j2 = i3;
                if (iO != 9) {
                    if (iO != 60 && iO != 68) {
                        switch (iO) {
                            case 17:
                                if (h(i2, obj)) {
                                    r(i2).a(j.getObject(obj, j2));
                                }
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
                                this.g.a(obj, j2);
                                break;
                            case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                if (j.getObject(obj, j2) != null) {
                                    throw new ClassCastException();
                                }
                                break;
                                break;
                        }
                    } else if (j(iArr[i2], i2, obj)) {
                        r(i2).a(j.getObject(obj, j2));
                    }
                } else if (h(i2, obj)) {
                    r(i2).a(j.getObject(obj, j2));
                }
            }
            this.h.getClass();
            br5 br5Var = ((rl5) obj).zzc;
            if (br5Var.d) {
                br5Var.d = false;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.mp5
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!i(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                xp5.a(this.h, obj, obj2);
                return;
            }
            int iP = p(i2);
            int i3 = iArr[i2];
            long j2 = iP & 1048575;
            switch (o(iP)) {
                case 0:
                    if (h(i2, obj2)) {
                        zr5 zr5Var = cs5.c;
                        obj3 = obj;
                        zr5Var.e(obj3, j2, zr5Var.a(obj2, j2));
                        v(i2, obj3);
                    } else {
                        obj3 = obj;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 1:
                    if (h(i2, obj2)) {
                        zr5 zr5Var2 = cs5.c;
                        zr5Var2.f(obj, j2, zr5Var2.b(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 2:
                    if (h(i2, obj2)) {
                        cs5.k(obj, j2, cs5.f(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 3:
                    if (h(i2, obj2)) {
                        cs5.k(obj, j2, cs5.f(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 4:
                    if (h(i2, obj2)) {
                        cs5.j(obj, j2, cs5.e(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 5:
                    if (h(i2, obj2)) {
                        cs5.k(obj, j2, cs5.f(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 6:
                    if (h(i2, obj2)) {
                        cs5.j(obj, j2, cs5.e(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 7:
                    if (h(i2, obj2)) {
                        zr5 zr5Var3 = cs5.c;
                        zr5Var3.c(obj, j2, zr5Var3.g(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 8:
                    if (h(i2, obj2)) {
                        cs5.l(obj, j2, cs5.h(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 9:
                    t(i2, obj, obj2);
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 10:
                    if (h(i2, obj2)) {
                        cs5.l(obj, j2, cs5.h(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 11:
                    if (h(i2, obj2)) {
                        cs5.j(obj, j2, cs5.e(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 12:
                    if (h(i2, obj2)) {
                        cs5.j(obj, j2, cs5.e(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 13:
                    if (h(i2, obj2)) {
                        cs5.j(obj, j2, cs5.e(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 14:
                    if (h(i2, obj2)) {
                        cs5.k(obj, j2, cs5.f(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 15:
                    if (h(i2, obj2)) {
                        cs5.j(obj, j2, cs5.e(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (h(i2, obj2)) {
                        cs5.k(obj, j2, cs5.f(obj2, j2));
                        v(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 17:
                    t(i2, obj, obj2);
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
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
                    this.g.b(obj, j2, obj2);
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    Class cls = xp5.a;
                    Object objH = cs5.h(obj, j2);
                    Object objH2 = cs5.h(obj2, j2);
                    if (objH != null) {
                        throw new ClassCastException();
                    }
                    throw sc0.d(objH2);
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (j(i3, i2, obj2)) {
                        cs5.l(obj, j2, cs5.h(obj2, j2));
                        cs5.j(obj, iArr[i2 + 2] & 1048575, i3);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 60:
                    u(i2, obj, obj2);
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (j(i3, i2, obj2)) {
                        cs5.l(obj, j2, cs5.h(obj2, j2));
                        cs5.j(obj, iArr[i2 + 2] & 1048575, i3);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 68:
                    u(i2, obj, obj2);
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                default:
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c0  */
    @Override // defpackage.mp5
    public final boolean c(Object obj) {
        int iO;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1048575;
        while (true) {
            boolean zH = true;
            if (i2 >= this.f) {
                return true;
            }
            int i5 = this.e[i2];
            int[] iArr = this.a;
            int i6 = iArr[i5];
            int iP = p(i5);
            int i7 = iArr[i5 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i4) {
                if (i8 != 1048575) {
                    i3 = j.getInt(obj, i8);
                }
                i4 = i8;
            }
            if ((268435456 & iP) == 0) {
                iO = o(iP);
                if (iO != 9 || iO == 17) {
                    if (i4 == 1048575) {
                        zH = h(i5, obj);
                    } else if ((i9 & i3) == 0) {
                        zH = false;
                    }
                    if (!zH || r(i5).c(cs5.h(obj, iP & 1048575))) {
                        i2++;
                    }
                } else {
                    if (iO != 27) {
                        if (iO == 60 || iO == 68) {
                            if (!j(i6, i5, obj) || r(i5).c(cs5.h(obj, iP & 1048575))) {
                            }
                        } else if (iO != 49) {
                            if (iO == 50) {
                                cs5.h(obj, iP & 1048575).getClass();
                                throw new ClassCastException();
                            }
                        }
                        i2++;
                    }
                    List list = (List) cs5.h(obj, iP & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        mp5 mp5VarR = r(i5);
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            if (mp5VarR.c(list.get(i10))) {
                            }
                        }
                    }
                    i2++;
                }
            } else {
                if (i4 == 1048575 ? h(i5, obj) : (i3 & i9) != 0) {
                    iO = o(iP);
                    if (iO != 9) {
                    }
                    if (i4 == 1048575) {
                        zH = h(i5, obj);
                    } else if ((i9 & i3) == 0) {
                        zH = false;
                    }
                    if (!zH) {
                        continue;
                    }
                    i2++;
                }
            }
            return false;
        }
    }

    @Override // defpackage.mp5
    public final boolean d(rl5 rl5Var, rl5 rl5Var2) {
        boolean zR;
        int[] iArr = this.a;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iP = p(i2);
            long j2 = iP & 1048575;
            switch (o(iP)) {
                case 0:
                    if (w(rl5Var, rl5Var2, i2)) {
                        zr5 zr5Var = cs5.c;
                        if (Double.doubleToLongBits(zr5Var.a(rl5Var, j2)) == Double.doubleToLongBits(zr5Var.a(rl5Var2, j2))) {
                            continue;
                            break;
                        }
                    }
                case 1:
                    if (w(rl5Var, rl5Var2, i2)) {
                        zr5 zr5Var2 = cs5.c;
                        if (Float.floatToIntBits(zr5Var2.b(rl5Var, j2)) == Float.floatToIntBits(zr5Var2.b(rl5Var2, j2))) {
                            continue;
                            break;
                        }
                    }
                case 2:
                    if (w(rl5Var, rl5Var2, i2) && cs5.f(rl5Var, j2) == cs5.f(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 3:
                    if (w(rl5Var, rl5Var2, i2) && cs5.f(rl5Var, j2) == cs5.f(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 4:
                    if (w(rl5Var, rl5Var2, i2) && cs5.e(rl5Var, j2) == cs5.e(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 5:
                    if (w(rl5Var, rl5Var2, i2) && cs5.f(rl5Var, j2) == cs5.f(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 6:
                    if (w(rl5Var, rl5Var2, i2) && cs5.e(rl5Var, j2) == cs5.e(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 7:
                    if (w(rl5Var, rl5Var2, i2)) {
                        zr5 zr5Var3 = cs5.c;
                        if (zr5Var3.g(rl5Var, j2) == zr5Var3.g(rl5Var2, j2)) {
                            continue;
                            break;
                        }
                    }
                case 8:
                    if (w(rl5Var, rl5Var2, i2) && xp5.r(cs5.h(rl5Var, j2), cs5.h(rl5Var2, j2))) {
                        continue;
                        break;
                    }
                    break;
                case 9:
                    if (w(rl5Var, rl5Var2, i2) && xp5.r(cs5.h(rl5Var, j2), cs5.h(rl5Var2, j2))) {
                        continue;
                        break;
                    }
                    break;
                case 10:
                    if (w(rl5Var, rl5Var2, i2) && xp5.r(cs5.h(rl5Var, j2), cs5.h(rl5Var2, j2))) {
                        continue;
                        break;
                    }
                    break;
                case 11:
                    if (w(rl5Var, rl5Var2, i2) && cs5.e(rl5Var, j2) == cs5.e(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 12:
                    if (w(rl5Var, rl5Var2, i2) && cs5.e(rl5Var, j2) == cs5.e(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 13:
                    if (w(rl5Var, rl5Var2, i2) && cs5.e(rl5Var, j2) == cs5.e(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 14:
                    if (w(rl5Var, rl5Var2, i2) && cs5.f(rl5Var, j2) == cs5.f(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 15:
                    if (w(rl5Var, rl5Var2, i2) && cs5.e(rl5Var, j2) == cs5.e(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 16:
                    if (w(rl5Var, rl5Var2, i2) && cs5.f(rl5Var, j2) == cs5.f(rl5Var2, j2)) {
                        continue;
                        break;
                    }
                    break;
                case 17:
                    if (w(rl5Var, rl5Var2, i2) && xp5.r(cs5.h(rl5Var, j2), cs5.h(rl5Var2, j2))) {
                        continue;
                        break;
                    }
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
                    zR = xp5.r(cs5.h(rl5Var, j2), cs5.h(rl5Var2, j2));
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    zR = xp5.r(cs5.h(rl5Var, j2), cs5.h(rl5Var2, j2));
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
                    long j3 = iArr[i2 + 2] & 1048575;
                    if (cs5.e(rl5Var, j3) == cs5.e(rl5Var2, j3) && xp5.r(cs5.h(rl5Var, j2), cs5.h(rl5Var2, j2))) {
                        continue;
                        break;
                    }
                    break;
                default:
                    continue;
                    break;
            }
            if (zR) {
            }
        }
        this.h.getClass();
        return rl5Var.zzc.equals(rl5Var2.zzc);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mp5
    public final void e(Object obj, j85 j85Var) throws am0 {
        int i2;
        int i3;
        int[] iArr;
        boolean z;
        boolean z2 = this.d;
        Object[] objArr = this.b;
        fr5 fr5Var = this.h;
        int i4 = 1;
        int[] iArr2 = this.a;
        int i5 = 1048575;
        if (z2) {
            int length = iArr2.length;
            for (int i6 = 0; i6 < length; i6 += 3) {
                int iP = p(i6);
                int i7 = iArr2[i6];
                switch (o(iP)) {
                    case 0:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).g(i7, Double.doubleToRawLongBits(cs5.c.a(obj, iP & 1048575)));
                        }
                        break;
                    case 1:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).e(i7, Float.floatToRawIntBits(cs5.c.b(obj, iP & 1048575)));
                        }
                        break;
                    case 2:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).l(i7, cs5.f(obj, iP & 1048575));
                        }
                        break;
                    case 3:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).l(i7, cs5.f(obj, iP & 1048575));
                        }
                        break;
                    case 4:
                        if (h(i6, obj)) {
                            int iE = cs5.e(obj, iP & 1048575);
                            ek5 ek5Var = (ek5) j85Var.S;
                            ek5Var.k(i7 << 3);
                            if (iE >= 0) {
                                ek5Var.k(iE);
                            } else {
                                ek5Var.m(iE);
                            }
                        }
                        break;
                    case 5:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).g(i7, cs5.f(obj, iP & 1048575));
                        }
                        break;
                    case 6:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).e(i7, cs5.e(obj, iP & 1048575));
                        }
                        break;
                    case 7:
                        if (h(i6, obj)) {
                            boolean zG = cs5.c.g(obj, iP & 1048575);
                            ek5 ek5Var2 = (ek5) j85Var.S;
                            ek5Var2.k(i7 << 3);
                            ek5Var2.b(zG ? (byte) 1 : (byte) 0);
                        }
                        break;
                    case 8:
                        if (h(i6, obj)) {
                            k(i7, cs5.h(obj, iP & 1048575), j85Var);
                        }
                        break;
                    case 9:
                        if (h(i6, obj)) {
                            j85Var.d(i7, cs5.h(obj, iP & 1048575), r(i6));
                        }
                        break;
                    case 10:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).d(i7, (rj5) cs5.h(obj, iP & 1048575));
                        }
                        break;
                    case 11:
                        if (h(i6, obj)) {
                            int iE2 = cs5.e(obj, iP & 1048575);
                            ek5 ek5Var3 = (ek5) j85Var.S;
                            ek5Var3.k(i7 << 3);
                            ek5Var3.k(iE2);
                        }
                        break;
                    case 12:
                        if (h(i6, obj)) {
                            int iE3 = cs5.e(obj, iP & 1048575);
                            ek5 ek5Var4 = (ek5) j85Var.S;
                            ek5Var4.k(i7 << 3);
                            if (iE3 >= 0) {
                                ek5Var4.k(iE3);
                            } else {
                                ek5Var4.m(iE3);
                            }
                        }
                        break;
                    case 13:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).e(i7, cs5.e(obj, iP & 1048575));
                        }
                        break;
                    case 14:
                        if (h(i6, obj)) {
                            ((ek5) j85Var.S).g(i7, cs5.f(obj, iP & 1048575));
                        }
                        break;
                    case 15:
                        if (h(i6, obj)) {
                            j85Var.f(i7, cs5.e(obj, iP & 1048575));
                        }
                        break;
                    case 16:
                        if (h(i6, obj)) {
                            j85Var.a(i7, cs5.f(obj, iP & 1048575));
                        }
                        break;
                    case 17:
                        if (h(i6, obj)) {
                            j85Var.b(i7, cs5.h(obj, iP & 1048575), r(i6));
                        }
                        break;
                    case 18:
                        xp5.d(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        xp5.h(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 20:
                        xp5.j(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 21:
                        xp5.q(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 22:
                        xp5.i(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 23:
                        xp5.g(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        xp5.f(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 25:
                        xp5.b(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                        xp5.o(i7, (List) cs5.h(obj, iP & 1048575), j85Var);
                        break;
                    case 27:
                        List list = (List) cs5.h(obj, iP & 1048575);
                        mp5 mp5VarR = r(i6);
                        Class cls = xp5.a;
                        if (list != null && !list.isEmpty()) {
                            for (int i8 = 0; i8 < list.size(); i8++) {
                                j85Var.d(i7, list.get(i8), mp5VarR);
                            }
                        }
                        break;
                    case 28:
                        xp5.c(i7, (List) cs5.h(obj, iP & 1048575), j85Var);
                        break;
                    case 29:
                        xp5.p(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 30:
                        xp5.e(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 31:
                        xp5.k(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 32:
                        xp5.l(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 33:
                        xp5.m(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 34:
                        xp5.n(i7, (List) cs5.h(obj, iP & 1048575), j85Var, false);
                        break;
                    case 35:
                        xp5.d(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 36:
                        xp5.h(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 37:
                        xp5.j(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 38:
                        xp5.q(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 39:
                        xp5.i(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 40:
                        xp5.g(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 41:
                        xp5.f(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 42:
                        xp5.b(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 43:
                        xp5.p(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 44:
                        xp5.e(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 45:
                        xp5.k(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 46:
                        xp5.l(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 47:
                        xp5.m(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 48:
                        xp5.n(i7, (List) cs5.h(obj, iP & 1048575), j85Var, true);
                        break;
                    case 49:
                        List list2 = (List) cs5.h(obj, iP & 1048575);
                        mp5 mp5VarR2 = r(i6);
                        Class cls2 = xp5.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i9 = 0; i9 < list2.size(); i9++) {
                                j85Var.b(i7, list2.get(i9), mp5VarR2);
                            }
                        }
                        break;
                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                        if (cs5.h(obj, iP & 1048575) != null) {
                            int i10 = i6 / 3;
                            throw sc0.d(objArr[i10 + i10]);
                        }
                        break;
                        break;
                    case 51:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).g(i7, Double.doubleToRawLongBits(((Double) cs5.h(obj, iP & 1048575)).doubleValue()));
                        }
                        break;
                    case 52:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).e(i7, Float.floatToRawIntBits(((Float) cs5.h(obj, iP & 1048575)).floatValue()));
                        }
                        break;
                    case 53:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).l(i7, q(obj, iP & 1048575));
                        }
                        break;
                    case 54:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).l(i7, q(obj, iP & 1048575));
                        }
                        break;
                    case 55:
                        if (j(i7, i6, obj)) {
                            int iN = n(obj, iP & 1048575);
                            ek5 ek5Var5 = (ek5) j85Var.S;
                            ek5Var5.k(i7 << 3);
                            if (iN >= 0) {
                                ek5Var5.k(iN);
                            } else {
                                ek5Var5.m(iN);
                            }
                        }
                        break;
                    case 56:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).g(i7, q(obj, iP & 1048575));
                        }
                        break;
                    case 57:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).e(i7, n(obj, iP & 1048575));
                        }
                        break;
                    case 58:
                        if (j(i7, i6, obj)) {
                            boolean zBooleanValue = ((Boolean) cs5.h(obj, iP & 1048575)).booleanValue();
                            ek5 ek5Var6 = (ek5) j85Var.S;
                            ek5Var6.k(i7 << 3);
                            ek5Var6.b(zBooleanValue ? (byte) 1 : (byte) 0);
                        }
                        break;
                    case 59:
                        if (j(i7, i6, obj)) {
                            k(i7, cs5.h(obj, iP & 1048575), j85Var);
                        }
                        break;
                    case 60:
                        if (j(i7, i6, obj)) {
                            j85Var.d(i7, cs5.h(obj, iP & 1048575), r(i6));
                        }
                        break;
                    case 61:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).d(i7, (rj5) cs5.h(obj, iP & 1048575));
                        }
                        break;
                    case 62:
                        if (j(i7, i6, obj)) {
                            int iN2 = n(obj, iP & 1048575);
                            ek5 ek5Var7 = (ek5) j85Var.S;
                            ek5Var7.k(i7 << 3);
                            ek5Var7.k(iN2);
                        }
                        break;
                    case 63:
                        if (j(i7, i6, obj)) {
                            int iN3 = n(obj, iP & 1048575);
                            ek5 ek5Var8 = (ek5) j85Var.S;
                            ek5Var8.k(i7 << 3);
                            if (iN3 >= 0) {
                                ek5Var8.k(iN3);
                            } else {
                                ek5Var8.m(iN3);
                            }
                        }
                        break;
                    case 64:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).e(i7, n(obj, iP & 1048575));
                        }
                        break;
                    case 65:
                        if (j(i7, i6, obj)) {
                            ((ek5) j85Var.S).g(i7, q(obj, iP & 1048575));
                        }
                        break;
                    case 66:
                        if (j(i7, i6, obj)) {
                            j85Var.f(i7, n(obj, iP & 1048575));
                        }
                        break;
                    case 67:
                        if (j(i7, i6, obj)) {
                            j85Var.a(i7, q(obj, iP & 1048575));
                        }
                        break;
                    case 68:
                        if (j(i7, i6, obj)) {
                            j85Var.b(i7, cs5.h(obj, iP & 1048575), r(i6));
                        }
                        break;
                }
            }
            fr5Var.getClass();
            br5 br5Var = ((rl5) obj).zzc;
            return;
        }
        int length2 = iArr2.length;
        Unsafe unsafe = j;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i11 < length2) {
            int iP2 = p(i11);
            int i14 = iArr2[i11];
            int i15 = i5;
            int iO = o(iP2);
            if (iO <= 17) {
                int i16 = iArr2[i11 + 2];
                i2 = i4;
                int i17 = i16 & i15;
                if (i17 != i13) {
                    i12 = unsafe.getInt(obj, i17);
                    i13 = i17;
                }
                i3 = i2 << (i16 >>> 20);
            } else {
                i2 = i4;
                i3 = 0;
            }
            int i18 = iP2 & i15;
            int i19 = length2;
            Object[] objArr2 = objArr;
            long j2 = i18;
            switch (iO) {
                case 0:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).g(i14, Double.doubleToRawLongBits(cs5.c.a(obj, j2)));
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 1:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).e(i14, Float.floatToRawIntBits(cs5.c.b(obj, j2)));
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 2:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).l(i14, unsafe.getLong(obj, j2));
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 3:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).l(i14, unsafe.getLong(obj, j2));
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 4:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        int i20 = unsafe.getInt(obj, j2);
                        ek5 ek5Var9 = (ek5) j85Var.S;
                        ek5Var9.k(i14 << 3);
                        if (i20 >= 0) {
                            ek5Var9.k(i20);
                        } else {
                            ek5Var9.m(i20);
                        }
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 5:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).g(i14, unsafe.getLong(obj, j2));
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 6:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).e(i14, unsafe.getInt(obj, j2));
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 7:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        boolean zG2 = cs5.c.g(obj, j2);
                        ek5 ek5Var10 = (ek5) j85Var.S;
                        ek5Var10.k(i14 << 3);
                        ek5Var10.b(zG2 ? (byte) 1 : (byte) 0);
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 8:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        k(i14, unsafe.getObject(obj, j2), j85Var);
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 9:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        j85Var.d(i14, unsafe.getObject(obj, j2), r(i11));
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 10:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).d(i14, (rj5) unsafe.getObject(obj, j2));
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 11:
                    iArr = iArr2;
                    z = false;
                    if ((i3 & i12) != 0) {
                        int i21 = unsafe.getInt(obj, j2);
                        ek5 ek5Var11 = (ek5) j85Var.S;
                        ek5Var11.k(i14 << 3);
                        ek5Var11.k(i21);
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 12:
                    z = false;
                    if ((i3 & i12) != 0) {
                        int i22 = unsafe.getInt(obj, j2);
                        ek5 ek5Var12 = (ek5) j85Var.S;
                        ek5Var12.k(i14 << 3);
                        if (i22 >= 0) {
                            ek5Var12.k(i22);
                            iArr = iArr2;
                        } else {
                            iArr = iArr2;
                            ek5Var12.m(i22);
                        }
                    } else {
                        iArr = iArr2;
                    }
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 13:
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).e(i14, unsafe.getInt(obj, j2));
                    }
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 14:
                    z = false;
                    if ((i3 & i12) != 0) {
                        ((ek5) j85Var.S).g(i14, unsafe.getLong(obj, j2));
                    }
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 15:
                    z = false;
                    if ((i3 & i12) != 0) {
                        j85Var.f(i14, unsafe.getInt(obj, j2));
                    }
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 16:
                    z = false;
                    if ((i3 & i12) != 0) {
                        j85Var.a(i14, unsafe.getLong(obj, j2));
                    }
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 17:
                    z = false;
                    if ((i3 & i12) != 0) {
                        j85Var.b(i14, unsafe.getObject(obj, j2), r(i11));
                    }
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 18:
                    z = false;
                    xp5.d(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    z = false;
                    xp5.h(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 20:
                    z = false;
                    xp5.j(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 21:
                    z = false;
                    xp5.q(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 22:
                    z = false;
                    xp5.i(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 23:
                    z = false;
                    xp5.g(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    z = false;
                    xp5.f(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 25:
                    z = false;
                    xp5.b(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    xp5.o(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 27:
                    int i23 = iArr2[i11];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    mp5 mp5VarR3 = r(i11);
                    Class cls3 = xp5.a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i24 = 0; i24 < list3.size(); i24++) {
                            j85Var.d(i23, list3.get(i24), mp5VarR3);
                        }
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 28:
                    xp5.c(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 29:
                    z = false;
                    xp5.p(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 30:
                    z = false;
                    xp5.e(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 31:
                    z = false;
                    xp5.k(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 32:
                    z = false;
                    xp5.l(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 33:
                    z = false;
                    xp5.m(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 34:
                    z = false;
                    xp5.n(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, false);
                    iArr = iArr2;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 35:
                    xp5.d(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 36:
                    xp5.h(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 37:
                    xp5.j(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 38:
                    xp5.q(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 39:
                    xp5.i(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 40:
                    xp5.g(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 41:
                    xp5.f(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 42:
                    xp5.b(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 43:
                    xp5.p(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 44:
                    xp5.e(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 45:
                    xp5.k(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 46:
                    xp5.l(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 47:
                    xp5.m(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 48:
                    xp5.n(iArr2[i11], (List) unsafe.getObject(obj, j2), j85Var, i2);
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 49:
                    int i25 = iArr2[i11];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    mp5 mp5VarR4 = r(i11);
                    Class cls4 = xp5.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i26 = 0; i26 < list4.size(); i26++) {
                            j85Var.b(i25, list4.get(i26), mp5VarR4);
                        }
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    if (unsafe.getObject(obj, j2) != null) {
                        int i27 = i11 / 3;
                        throw sc0.d(objArr2[i27 + i27]);
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 51:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).g(i14, Double.doubleToRawLongBits(((Double) cs5.h(obj, j2)).doubleValue()));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 52:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).e(i14, Float.floatToRawIntBits(((Float) cs5.h(obj, j2)).floatValue()));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 53:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).l(i14, q(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 54:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).l(i14, q(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 55:
                    if (j(i14, i11, obj)) {
                        int iN4 = n(obj, j2);
                        ek5 ek5Var13 = (ek5) j85Var.S;
                        ek5Var13.k(i14 << 3);
                        if (iN4 >= 0) {
                            ek5Var13.k(iN4);
                        } else {
                            ek5Var13.m(iN4);
                        }
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 56:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).g(i14, q(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 57:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).e(i14, n(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 58:
                    if (j(i14, i11, obj)) {
                        boolean zBooleanValue2 = ((Boolean) cs5.h(obj, j2)).booleanValue();
                        ek5 ek5Var14 = (ek5) j85Var.S;
                        ek5Var14.k(i14 << 3);
                        ek5Var14.b(zBooleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 59:
                    if (j(i14, i11, obj)) {
                        k(i14, unsafe.getObject(obj, j2), j85Var);
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 60:
                    if (j(i14, i11, obj)) {
                        j85Var.d(i14, unsafe.getObject(obj, j2), r(i11));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 61:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).d(i14, (rj5) unsafe.getObject(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 62:
                    if (j(i14, i11, obj)) {
                        int iN5 = n(obj, j2);
                        ek5 ek5Var15 = (ek5) j85Var.S;
                        ek5Var15.k(i14 << 3);
                        ek5Var15.k(iN5);
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 63:
                    if (j(i14, i11, obj)) {
                        int iN6 = n(obj, j2);
                        ek5 ek5Var16 = (ek5) j85Var.S;
                        ek5Var16.k(i14 << 3);
                        if (iN6 >= 0) {
                            ek5Var16.k(iN6);
                        } else {
                            ek5Var16.m(iN6);
                        }
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 64:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).e(i14, n(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 65:
                    if (j(i14, i11, obj)) {
                        ((ek5) j85Var.S).g(i14, q(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 66:
                    if (j(i14, i11, obj)) {
                        j85Var.f(i14, n(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 67:
                    if (j(i14, i11, obj)) {
                        j85Var.a(i14, q(obj, j2));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                case 68:
                    if (j(i14, i11, obj)) {
                        j85Var.b(i14, unsafe.getObject(obj, j2), r(i11));
                    }
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
                default:
                    iArr = iArr2;
                    z = false;
                    i11 += 3;
                    objArr = objArr2;
                    i5 = i15;
                    iArr2 = iArr;
                    length2 = i19;
                    i4 = 1;
                    break;
            }
        }
        fr5Var.getClass();
        br5 br5Var2 = ((rl5) obj).zzc;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00db A[PHI: r3
  0x00db: PHI (r3v33 int) = (r3v11 int), (r3v34 int) binds: [B:84:0x01e8, B:42:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.mp5
    public final int f(rl5 rl5Var) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int i4;
        int[] iArr = this.a;
        int length = iArr.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int iP = p(i6);
            int i7 = iArr[i6];
            long j2 = 1048575 & iP;
            int i8 = 1237;
            int iHashCode = 37;
            switch (o(iP)) {
                case 0:
                    i2 = i5 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(cs5.c.a(rl5Var, j2));
                    Charset charset = im5.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i3 = i5 * 53;
                    iFloatToIntBits = Float.floatToIntBits(cs5.c.b(rl5Var, j2));
                    i5 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i5 * 53;
                    jDoubleToLongBits = cs5.f(rl5Var, j2);
                    Charset charset2 = im5.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i2 = i5 * 53;
                    jDoubleToLongBits = cs5.f(rl5Var, j2);
                    Charset charset3 = im5.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.e(rl5Var, j2);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 5:
                    i2 = i5 * 53;
                    jDoubleToLongBits = cs5.f(rl5Var, j2);
                    Charset charset4 = im5.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.e(rl5Var, j2);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 7:
                    i4 = i5 * 53;
                    boolean zG = cs5.c.g(rl5Var, j2);
                    Charset charset5 = im5.a;
                    if (zG) {
                        i8 = 1231;
                    }
                    i5 = i8 + i4;
                    break;
                case 8:
                    i3 = i5 * 53;
                    iFloatToIntBits = ((String) cs5.h(rl5Var, j2)).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 9:
                    Object objH = cs5.h(rl5Var, j2);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i5 = (i5 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.h(rl5Var, j2).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.e(rl5Var, j2);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 12:
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.e(rl5Var, j2);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 13:
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.e(rl5Var, j2);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 14:
                    i2 = i5 * 53;
                    jDoubleToLongBits = cs5.f(rl5Var, j2);
                    Charset charset6 = im5.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.e(rl5Var, j2);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 16:
                    i2 = i5 * 53;
                    jDoubleToLongBits = cs5.f(rl5Var, j2);
                    Charset charset7 = im5.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object objH2 = cs5.h(rl5Var, j2);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i5 = (i5 * 53) + iHashCode;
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
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.h(rl5Var, j2).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    i3 = i5 * 53;
                    iFloatToIntBits = cs5.h(rl5Var, j2).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (j(i7, i6, rl5Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) cs5.h(rl5Var, j2)).doubleValue());
                        Charset charset8 = im5.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) cs5.h(rl5Var, j2)).floatValue());
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (j(i7, i6, rl5Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = q(rl5Var, j2);
                        Charset charset9 = im5.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (j(i7, i6, rl5Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = q(rl5Var, j2);
                        Charset charset10 = im5.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = n(rl5Var, j2);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 56:
                    if (j(i7, i6, rl5Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = q(rl5Var, j2);
                        Charset charset11 = im5.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = n(rl5Var, j2);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 58:
                    if (j(i7, i6, rl5Var)) {
                        i4 = i5 * 53;
                        boolean zBooleanValue = ((Boolean) cs5.h(rl5Var, j2)).booleanValue();
                        Charset charset12 = im5.a;
                        if (zBooleanValue) {
                            i8 = 1231;
                        }
                        i5 = i8 + i4;
                    }
                    break;
                case 59:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = ((String) cs5.h(rl5Var, j2)).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 60:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = cs5.h(rl5Var, j2).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = cs5.h(rl5Var, j2).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = n(rl5Var, j2);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 63:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = n(rl5Var, j2);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 64:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = n(rl5Var, j2);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 65:
                    if (j(i7, i6, rl5Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = q(rl5Var, j2);
                        Charset charset13 = im5.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = n(rl5Var, j2);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 67:
                    if (j(i7, i6, rl5Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = q(rl5Var, j2);
                        Charset charset14 = im5.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (j(i7, i6, rl5Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = cs5.h(rl5Var, j2).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
            }
        }
        this.h.getClass();
        rl5Var.zzc.getClass();
        return (i5 * 53) + 506991;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    @Override // defpackage.mp5
    public final int g(rl5 rl5Var) {
        int i2;
        int iR;
        int i3;
        int iO;
        int i4;
        int iF;
        int iQ;
        int iA;
        int i5;
        int i6;
        int iQ2;
        int iQ3;
        int iR2;
        int size;
        int iG;
        int iX;
        int i7;
        int iQ4;
        int iN;
        if (!this.d) {
            return m(rl5Var);
        }
        Unsafe unsafe = j;
        int i8 = 0;
        int i9 = 0;
        int iQ5 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i9 >= iArr.length) {
                this.h.getClass();
                br5 br5Var = rl5Var.zzc;
                int i10 = br5Var.c;
                if (i10 == -1) {
                    br5Var.c = 0;
                } else {
                    i8 = i10;
                }
                return i8 + iQ5;
            }
            int iP = p(i9);
            int iO2 = o(iP);
            int i11 = iArr[i9];
            int i12 = iP & 1048575;
            if (iO2 >= kl5.S.R && iO2 <= kl5.T.R) {
                int i13 = iArr[i9 + 2];
            }
            long j2 = i12;
            switch (iO2) {
                case 0:
                    if (h(i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 8, iQ5);
                    }
                    i9 += 3;
                    break;
                case 1:
                    if (h(i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 4, iQ5);
                    }
                    i9 += 3;
                    break;
                case 2:
                    if (h(i9, rl5Var)) {
                        i2 = i11 << 3;
                        iR = ek5.r(cs5.f(rl5Var, j2));
                        iQ5 = u95.p(i2, iR, iQ5);
                    }
                    i9 += 3;
                    break;
                case 3:
                    if (h(i9, rl5Var)) {
                        i2 = i11 << 3;
                        iR = ek5.r(cs5.f(rl5Var, j2));
                        iQ5 = u95.p(i2, iR, iQ5);
                    }
                    i9 += 3;
                    break;
                case 4:
                    if (h(i9, rl5Var)) {
                        i3 = i11 << 3;
                        iO = ek5.o(cs5.e(rl5Var, j2));
                        iQ5 = u95.p(i3, iO, iQ5);
                    }
                    i9 += 3;
                    break;
                case 5:
                    if (h(i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 8, iQ5);
                    }
                    i9 += 3;
                    break;
                case 6:
                    if (h(i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 4, iQ5);
                    }
                    i9 += 3;
                    break;
                case 7:
                    if (h(i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 1, iQ5);
                    }
                    i9 += 3;
                    break;
                case 8:
                    if (h(i9, rl5Var)) {
                        Object objH = cs5.h(rl5Var, j2);
                        if (objH instanceof rj5) {
                            i4 = i11 << 3;
                            Logger logger = ek5.Q;
                            iF = ((rj5) objH).f();
                            iQ = ek5.q(iF);
                            iQ5 = u95.p(i4, iQ + iF, iQ5);
                        } else {
                            i3 = i11 << 3;
                            iO = ek5.p((String) objH);
                            iQ5 = u95.p(i3, iO, iQ5);
                        }
                    }
                    i9 += 3;
                    break;
                case 9:
                    if (h(i9, rl5Var)) {
                        iA = xp5.A(i11, cs5.h(rl5Var, j2), r(i9));
                        iQ5 += iA;
                    }
                    i9 += 3;
                    break;
                case 10:
                    if (h(i9, rl5Var)) {
                        rj5 rj5Var = (rj5) cs5.h(rl5Var, j2);
                        i4 = i11 << 3;
                        Logger logger2 = ek5.Q;
                        iF = rj5Var.f();
                        iQ = ek5.q(iF);
                        iQ5 = u95.p(i4, iQ + iF, iQ5);
                    }
                    i9 += 3;
                    break;
                case 11:
                    if (h(i9, rl5Var)) {
                        i3 = i11 << 3;
                        iO = ek5.q(cs5.e(rl5Var, j2));
                        iQ5 = u95.p(i3, iO, iQ5);
                    }
                    i9 += 3;
                    break;
                case 12:
                    if (h(i9, rl5Var)) {
                        i3 = i11 << 3;
                        iO = ek5.o(cs5.e(rl5Var, j2));
                        iQ5 = u95.p(i3, iO, iQ5);
                    }
                    i9 += 3;
                    break;
                case 13:
                    if (h(i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 4, iQ5);
                    }
                    i9 += 3;
                    break;
                case 14:
                    if (h(i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 8, iQ5);
                    }
                    i9 += 3;
                    break;
                case 15:
                    if (h(i9, rl5Var)) {
                        int iE = cs5.e(rl5Var, j2);
                        i5 = iE + iE;
                        i6 = iE >> 31;
                        iQ2 = ek5.q(i11 << 3);
                        iQ5 = u95.p(i6 ^ i5, iQ2, iQ5);
                    }
                    i9 += 3;
                    break;
                case 16:
                    if (h(i9, rl5Var)) {
                        long jF = cs5.f(rl5Var, j2);
                        iQ3 = ek5.q(i11 << 3);
                        iR2 = ek5.r((jF >> 63) ^ (jF + jF));
                        iA = iR2 + iQ3;
                        iQ5 += iA;
                    }
                    i9 += 3;
                    break;
                case 17:
                    if (h(i9, rl5Var)) {
                        iA = ek5.n(i11, (fj5) cs5.h(rl5Var, j2), r(i9));
                        iQ5 += iA;
                    }
                    i9 += 3;
                    break;
                case 18:
                    iA = xp5.w(i11, (List) cs5.h(rl5Var, j2));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iA = xp5.u(i11, (List) cs5.h(rl5Var, j2));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 20:
                    List list = (List) cs5.h(rl5Var, j2);
                    Class cls = xp5.a;
                    if (list.size() == 0) {
                        iA = 0;
                    } else {
                        iA = u95.q(i11 << 3, list.size(), xp5.z(list));
                    }
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 21:
                    List list2 = (List) cs5.h(rl5Var, j2);
                    Class cls2 = xp5.a;
                    size = list2.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.G(list2);
                        iA = u95.q(i11 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 22:
                    List list3 = (List) cs5.h(rl5Var, j2);
                    Class cls3 = xp5.a;
                    size = list3.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.y(list3);
                        iA = u95.q(i11 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 23:
                    iA = xp5.w(i11, (List) cs5.h(rl5Var, j2));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    iA = xp5.u(i11, (List) cs5.h(rl5Var, j2));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 25:
                    List list4 = (List) cs5.h(rl5Var, j2);
                    Class cls4 = xp5.a;
                    int size2 = list4.size();
                    iQ5 += size2 == 0 ? 0 : (ek5.q(i11 << 3) + 1) * size2;
                    i9 += 3;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    iA = xp5.E(i11, (List) cs5.h(rl5Var, j2));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 27:
                    iA = xp5.B(i11, (List) cs5.h(rl5Var, j2), r(i9));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 28:
                    iA = xp5.s(i11, (List) cs5.h(rl5Var, j2));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 29:
                    List list5 = (List) cs5.h(rl5Var, j2);
                    Class cls5 = xp5.a;
                    size = list5.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.F(list5);
                        iA = u95.q(i11 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 30:
                    List list6 = (List) cs5.h(rl5Var, j2);
                    Class cls6 = xp5.a;
                    size = list6.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.t(list6);
                        iA = u95.q(i11 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 31:
                    iA = xp5.u(i11, (List) cs5.h(rl5Var, j2));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 32:
                    iA = xp5.w(i11, (List) cs5.h(rl5Var, j2));
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 33:
                    List list7 = (List) cs5.h(rl5Var, j2);
                    Class cls7 = xp5.a;
                    size = list7.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.C(list7);
                        iA = u95.q(i11 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 34:
                    List list8 = (List) cs5.h(rl5Var, j2);
                    Class cls8 = xp5.a;
                    size = list8.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.D(list8);
                        iA = u95.q(i11 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i9 += 3;
                    break;
                case 35:
                    iX = xp5.x((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 36:
                    iX = xp5.v((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 37:
                    iX = xp5.z((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 38:
                    iX = xp5.G((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 39:
                    iX = xp5.y((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 40:
                    iX = xp5.x((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 41:
                    iX = xp5.v((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls9 = xp5.a;
                    iX = list9.size();
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 43:
                    iX = xp5.F((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 44:
                    iX = xp5.t((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 45:
                    iX = xp5.v((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 46:
                    iX = xp5.x((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 47:
                    iX = xp5.C((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 48:
                    iX = xp5.D((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i7 = i11 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i7, iQ4, iX, iQ5);
                    }
                    i9 += 3;
                    break;
                case 49:
                    List list10 = (List) cs5.h(rl5Var, j2);
                    mp5 mp5VarR = r(i9);
                    Class cls10 = xp5.a;
                    int size3 = list10.size();
                    if (size3 != 0) {
                        iN = 0;
                        for (int i14 = 0; i14 < size3; i14++) {
                            iN += ek5.n(i11, (fj5) list10.get(i14), mp5VarR);
                        }
                    } else {
                        iN = 0;
                    }
                    iQ5 += iN;
                    i9 += 3;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    Object objH2 = cs5.h(rl5Var, j2);
                    int i15 = i9 / 3;
                    Object obj = this.b[i15 + i15];
                    if (objH2 == null) {
                        throw sc0.d(obj);
                    }
                    throw new ClassCastException();
                case 51:
                    if (j(i11, i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 8, iQ5);
                    }
                    i9 += 3;
                    break;
                case 52:
                    if (j(i11, i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 4, iQ5);
                    }
                    i9 += 3;
                    break;
                case 53:
                    if (j(i11, i9, rl5Var)) {
                        i2 = i11 << 3;
                        iR = ek5.r(q(rl5Var, j2));
                        iQ5 = u95.p(i2, iR, iQ5);
                    }
                    i9 += 3;
                    break;
                case 54:
                    if (j(i11, i9, rl5Var)) {
                        i2 = i11 << 3;
                        iR = ek5.r(q(rl5Var, j2));
                        iQ5 = u95.p(i2, iR, iQ5);
                    }
                    i9 += 3;
                    break;
                case 55:
                    if (j(i11, i9, rl5Var)) {
                        i3 = i11 << 3;
                        iO = ek5.o(n(rl5Var, j2));
                        iQ5 = u95.p(i3, iO, iQ5);
                    }
                    i9 += 3;
                    break;
                case 56:
                    if (j(i11, i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 8, iQ5);
                    }
                    i9 += 3;
                    break;
                case 57:
                    if (j(i11, i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 4, iQ5);
                    }
                    i9 += 3;
                    break;
                case 58:
                    if (j(i11, i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 1, iQ5);
                    }
                    i9 += 3;
                    break;
                case 59:
                    if (j(i11, i9, rl5Var)) {
                        Object objH3 = cs5.h(rl5Var, j2);
                        if (objH3 instanceof rj5) {
                            i4 = i11 << 3;
                            Logger logger3 = ek5.Q;
                            iF = ((rj5) objH3).f();
                            iQ = ek5.q(iF);
                            iQ5 = u95.p(i4, iQ + iF, iQ5);
                        } else {
                            i3 = i11 << 3;
                            iO = ek5.p((String) objH3);
                            iQ5 = u95.p(i3, iO, iQ5);
                        }
                    }
                    i9 += 3;
                    break;
                case 60:
                    if (j(i11, i9, rl5Var)) {
                        iA = xp5.A(i11, cs5.h(rl5Var, j2), r(i9));
                        iQ5 += iA;
                    }
                    i9 += 3;
                    break;
                case 61:
                    if (j(i11, i9, rl5Var)) {
                        rj5 rj5Var2 = (rj5) cs5.h(rl5Var, j2);
                        i4 = i11 << 3;
                        Logger logger4 = ek5.Q;
                        iF = rj5Var2.f();
                        iQ = ek5.q(iF);
                        iQ5 = u95.p(i4, iQ + iF, iQ5);
                    }
                    i9 += 3;
                    break;
                case 62:
                    if (j(i11, i9, rl5Var)) {
                        i3 = i11 << 3;
                        iO = ek5.q(n(rl5Var, j2));
                        iQ5 = u95.p(i3, iO, iQ5);
                    }
                    i9 += 3;
                    break;
                case 63:
                    if (j(i11, i9, rl5Var)) {
                        i3 = i11 << 3;
                        iO = ek5.o(n(rl5Var, j2));
                        iQ5 = u95.p(i3, iO, iQ5);
                    }
                    i9 += 3;
                    break;
                case 64:
                    if (j(i11, i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 4, iQ5);
                    }
                    i9 += 3;
                    break;
                case 65:
                    if (j(i11, i9, rl5Var)) {
                        iQ5 = u95.p(i11 << 3, 8, iQ5);
                    }
                    i9 += 3;
                    break;
                case 66:
                    if (j(i11, i9, rl5Var)) {
                        int iN2 = n(rl5Var, j2);
                        i5 = iN2 + iN2;
                        i6 = iN2 >> 31;
                        iQ2 = ek5.q(i11 << 3);
                        iQ5 = u95.p(i6 ^ i5, iQ2, iQ5);
                    }
                    i9 += 3;
                    break;
                case 67:
                    if (j(i11, i9, rl5Var)) {
                        long jQ = q(rl5Var, j2);
                        iQ3 = ek5.q(i11 << 3);
                        iR2 = ek5.r((jQ >> 63) ^ (jQ + jQ));
                        iA = iR2 + iQ3;
                        iQ5 += iA;
                    }
                    i9 += 3;
                    break;
                case 68:
                    if (j(i11, i9, rl5Var)) {
                        iA = ek5.n(i11, (fj5) cs5.h(rl5Var, j2), r(i9));
                        iQ5 += iA;
                    }
                    i9 += 3;
                    break;
                default:
                    i9 += 3;
                    break;
            }
        }
    }

    public final boolean h(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j2 = i3 & 1048575;
        if (j2 == 1048575) {
            int iP = p(i2);
            long j3 = iP & 1048575;
            switch (o(iP)) {
                case 0:
                    if (Double.doubleToRawLongBits(cs5.c.a(obj, j3)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(cs5.c.b(obj, j3)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (cs5.f(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (cs5.f(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (cs5.e(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (cs5.f(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (cs5.e(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return cs5.c.g(obj, j3);
                case 8:
                    Object objH = cs5.h(obj, j3);
                    if (objH instanceof String) {
                        if (((String) objH).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objH instanceof rj5)) {
                            throw new IllegalArgumentException();
                        }
                        if (rj5.T.equals(objH)) {
                            return false;
                        }
                    }
                case 9:
                    if (cs5.h(obj, j3) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (rj5.T.equals(cs5.h(obj, j3))) {
                        return false;
                    }
                    break;
                case 11:
                    if (cs5.e(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (cs5.e(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (cs5.e(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (cs5.f(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (cs5.e(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (cs5.f(obj, j3) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (cs5.h(obj, j3) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i3 >>> 20)) & cs5.e(obj, j2)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean j(int i2, int i3, Object obj) {
        return cs5.e(obj, (long) (this.a[i3 + 2] & 1048575)) == i2;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    public final int m(rl5 rl5Var) {
        int i2;
        int i3;
        int i4;
        int iR;
        int i5;
        int iO;
        int i6;
        int iF;
        int iQ;
        int iA;
        int i7;
        int i8;
        int iQ2;
        int iQ3;
        int iR2;
        int size;
        int iG;
        int iX;
        int i9;
        int iQ4;
        int iN;
        Unsafe unsafe = j;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int iQ5 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i12 >= iArr.length) {
                this.h.getClass();
                br5 br5Var = rl5Var.zzc;
                int i14 = br5Var.c;
                if (i14 == -1) {
                    br5Var.c = 0;
                    i2 = 0;
                } else {
                    i2 = i14;
                }
                return i2 + iQ5;
            }
            int iP = p(i12);
            int i15 = iArr[i12];
            int iO2 = o(iP);
            if (iO2 <= 17) {
                int i16 = iArr[i12 + 2];
                int i17 = i16 & i10;
                int i18 = i16 >>> 20;
                if (i17 != i11) {
                    i13 = unsafe.getInt(rl5Var, i17);
                    i11 = i17;
                }
                i3 = 1 << i18;
            } else {
                i3 = 0;
            }
            long j2 = iP & i10;
            switch (iO2) {
                case 0:
                    if ((i13 & i3) != 0) {
                        iQ5 = u95.p(i15 << 3, 8, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 1:
                    if ((i13 & i3) != 0) {
                        iQ5 = u95.p(i15 << 3, 4, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 2:
                    if ((i3 & i13) != 0) {
                        i4 = i15 << 3;
                        iR = ek5.r(unsafe.getLong(rl5Var, j2));
                        iQ5 = u95.p(i4, iR, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 3:
                    if ((i3 & i13) != 0) {
                        i4 = i15 << 3;
                        iR = ek5.r(unsafe.getLong(rl5Var, j2));
                        iQ5 = u95.p(i4, iR, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 4:
                    if ((i3 & i13) != 0) {
                        i5 = i15 << 3;
                        iO = ek5.o(unsafe.getInt(rl5Var, j2));
                        iQ5 = u95.p(i5, iO, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 5:
                    if ((i13 & i3) != 0) {
                        iQ5 = u95.p(i15 << 3, 8, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 6:
                    if ((i13 & i3) != 0) {
                        iQ5 = u95.p(i15 << 3, 4, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 7:
                    if ((i13 & i3) != 0) {
                        iQ5 = u95.p(i15 << 3, 1, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 8:
                    if ((i3 & i13) != 0) {
                        Object object = unsafe.getObject(rl5Var, j2);
                        if (object instanceof rj5) {
                            i6 = i15 << 3;
                            Logger logger = ek5.Q;
                            iF = ((rj5) object).f();
                            iQ = ek5.q(iF);
                            iQ5 = u95.p(i6, iQ + iF, iQ5);
                        } else {
                            i5 = i15 << 3;
                            iO = ek5.p((String) object);
                            iQ5 = u95.p(i5, iO, iQ5);
                        }
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 9:
                    if ((i3 & i13) != 0) {
                        iA = xp5.A(i15, unsafe.getObject(rl5Var, j2), r(i12));
                        iQ5 += iA;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 10:
                    if ((i3 & i13) != 0) {
                        rj5 rj5Var = (rj5) unsafe.getObject(rl5Var, j2);
                        i6 = i15 << 3;
                        Logger logger2 = ek5.Q;
                        iF = rj5Var.f();
                        iQ = ek5.q(iF);
                        iQ5 = u95.p(i6, iQ + iF, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 11:
                    if ((i3 & i13) != 0) {
                        i5 = i15 << 3;
                        iO = ek5.q(unsafe.getInt(rl5Var, j2));
                        iQ5 = u95.p(i5, iO, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 12:
                    if ((i3 & i13) != 0) {
                        i5 = i15 << 3;
                        iO = ek5.o(unsafe.getInt(rl5Var, j2));
                        iQ5 = u95.p(i5, iO, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 13:
                    if ((i13 & i3) != 0) {
                        iQ5 = u95.p(i15 << 3, 4, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 14:
                    if ((i13 & i3) != 0) {
                        iQ5 = u95.p(i15 << 3, 8, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 15:
                    if ((i3 & i13) != 0) {
                        int i19 = unsafe.getInt(rl5Var, j2);
                        i7 = i19 + i19;
                        i8 = i19 >> 31;
                        iQ2 = ek5.q(i15 << 3);
                        iQ5 = u95.p(i8 ^ i7, iQ2, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 16:
                    if ((i3 & i13) != 0) {
                        long j3 = unsafe.getLong(rl5Var, j2);
                        iQ3 = ek5.q(i15 << 3);
                        iR2 = ek5.r((j3 >> 63) ^ (j3 + j3));
                        iA = iR2 + iQ3;
                        iQ5 += iA;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 17:
                    if ((i3 & i13) != 0) {
                        iA = ek5.n(i15, (fj5) unsafe.getObject(rl5Var, j2), r(i12));
                        iQ5 += iA;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 18:
                    iA = xp5.w(i15, (List) unsafe.getObject(rl5Var, j2));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iA = xp5.u(i15, (List) unsafe.getObject(rl5Var, j2));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(rl5Var, j2);
                    Class cls = xp5.a;
                    if (list.size() == 0) {
                        iA = 0;
                    } else {
                        iA = u95.q(i15 << 3, list.size(), xp5.z(list));
                    }
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls2 = xp5.a;
                    size = list2.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.G(list2);
                        iA = u95.q(i15 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls3 = xp5.a;
                    size = list3.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.y(list3);
                        iA = u95.q(i15 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 23:
                    iA = xp5.w(i15, (List) unsafe.getObject(rl5Var, j2));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    iA = xp5.u(i15, (List) unsafe.getObject(rl5Var, j2));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls4 = xp5.a;
                    int size2 = list4.size();
                    iQ5 += size2 == 0 ? 0 : (ek5.q(i15 << 3) + 1) * size2;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    iA = xp5.E(i15, (List) unsafe.getObject(rl5Var, j2));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 27:
                    iA = xp5.B(i15, (List) unsafe.getObject(rl5Var, j2), r(i12));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 28:
                    iA = xp5.s(i15, (List) unsafe.getObject(rl5Var, j2));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls5 = xp5.a;
                    size = list5.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.F(list5);
                        iA = u95.q(i15 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls6 = xp5.a;
                    size = list6.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.t(list6);
                        iA = u95.q(i15 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 31:
                    iA = xp5.u(i15, (List) unsafe.getObject(rl5Var, j2));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 32:
                    iA = xp5.w(i15, (List) unsafe.getObject(rl5Var, j2));
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls7 = xp5.a;
                    size = list7.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.C(list7);
                        iA = u95.q(i15 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls8 = xp5.a;
                    size = list8.size();
                    if (size == 0) {
                        iA = 0;
                    } else {
                        iG = xp5.D(list8);
                        iA = u95.q(i15 << 3, size, iG);
                    }
                    iQ5 += iA;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 35:
                    iX = xp5.x((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 36:
                    iX = xp5.v((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 37:
                    iX = xp5.z((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 38:
                    iX = xp5.G((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 39:
                    iX = xp5.y((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 40:
                    iX = xp5.x((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 41:
                    iX = xp5.v((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(rl5Var, j2);
                    Class cls9 = xp5.a;
                    iX = list9.size();
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 43:
                    iX = xp5.F((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 44:
                    iX = xp5.t((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 45:
                    iX = xp5.v((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 46:
                    iX = xp5.x((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 47:
                    iX = xp5.C((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 48:
                    iX = xp5.D((List) unsafe.getObject(rl5Var, j2));
                    if (iX > 0) {
                        i9 = i15 << 3;
                        iQ4 = ek5.q(iX);
                        iQ5 = u95.n(i9, iQ4, iX, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 49:
                    List list10 = (List) unsafe.getObject(rl5Var, j2);
                    mp5 mp5VarR = r(i12);
                    Class cls10 = xp5.a;
                    int size3 = list10.size();
                    if (size3 != 0) {
                        iN = 0;
                        for (int i20 = 0; i20 < size3; i20++) {
                            iN += ek5.n(i15, (fj5) list10.get(i20), mp5VarR);
                        }
                    } else {
                        iN = 0;
                    }
                    iQ5 += iN;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    Object object2 = unsafe.getObject(rl5Var, j2);
                    int i21 = i12 / 3;
                    Object obj = this.b[i21 + i21];
                    if (object2 == null) {
                        throw sc0.d(obj);
                    }
                    throw new ClassCastException();
                case 51:
                    if (j(i15, i12, rl5Var)) {
                        iQ5 = u95.p(i15 << 3, 8, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 52:
                    if (j(i15, i12, rl5Var)) {
                        iQ5 = u95.p(i15 << 3, 4, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 53:
                    if (j(i15, i12, rl5Var)) {
                        i4 = i15 << 3;
                        iR = ek5.r(q(rl5Var, j2));
                        iQ5 = u95.p(i4, iR, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 54:
                    if (j(i15, i12, rl5Var)) {
                        i4 = i15 << 3;
                        iR = ek5.r(q(rl5Var, j2));
                        iQ5 = u95.p(i4, iR, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 55:
                    if (j(i15, i12, rl5Var)) {
                        i5 = i15 << 3;
                        iO = ek5.o(n(rl5Var, j2));
                        iQ5 = u95.p(i5, iO, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 56:
                    if (j(i15, i12, rl5Var)) {
                        iQ5 = u95.p(i15 << 3, 8, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 57:
                    if (j(i15, i12, rl5Var)) {
                        iQ5 = u95.p(i15 << 3, 4, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 58:
                    if (j(i15, i12, rl5Var)) {
                        iQ5 = u95.p(i15 << 3, 1, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 59:
                    if (j(i15, i12, rl5Var)) {
                        Object object3 = unsafe.getObject(rl5Var, j2);
                        if (object3 instanceof rj5) {
                            i6 = i15 << 3;
                            Logger logger3 = ek5.Q;
                            iF = ((rj5) object3).f();
                            iQ = ek5.q(iF);
                            iQ5 = u95.p(i6, iQ + iF, iQ5);
                        } else {
                            i5 = i15 << 3;
                            iO = ek5.p((String) object3);
                            iQ5 = u95.p(i5, iO, iQ5);
                        }
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 60:
                    if (j(i15, i12, rl5Var)) {
                        iA = xp5.A(i15, unsafe.getObject(rl5Var, j2), r(i12));
                        iQ5 += iA;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 61:
                    if (j(i15, i12, rl5Var)) {
                        rj5 rj5Var2 = (rj5) unsafe.getObject(rl5Var, j2);
                        i6 = i15 << 3;
                        Logger logger4 = ek5.Q;
                        iF = rj5Var2.f();
                        iQ = ek5.q(iF);
                        iQ5 = u95.p(i6, iQ + iF, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 62:
                    if (j(i15, i12, rl5Var)) {
                        i5 = i15 << 3;
                        iO = ek5.q(n(rl5Var, j2));
                        iQ5 = u95.p(i5, iO, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 63:
                    if (j(i15, i12, rl5Var)) {
                        i5 = i15 << 3;
                        iO = ek5.o(n(rl5Var, j2));
                        iQ5 = u95.p(i5, iO, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 64:
                    if (j(i15, i12, rl5Var)) {
                        iQ5 = u95.p(i15 << 3, 4, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 65:
                    if (j(i15, i12, rl5Var)) {
                        iQ5 = u95.p(i15 << 3, 8, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 66:
                    if (j(i15, i12, rl5Var)) {
                        int iN2 = n(rl5Var, j2);
                        i7 = iN2 + iN2;
                        i8 = iN2 >> 31;
                        iQ2 = ek5.q(i15 << 3);
                        iQ5 = u95.p(i8 ^ i7, iQ2, iQ5);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 67:
                    if (j(i15, i12, rl5Var)) {
                        long jQ = q(rl5Var, j2);
                        iQ3 = ek5.q(i15 << 3);
                        iR2 = ek5.r((jQ >> 63) ^ (jQ + jQ));
                        iA = iR2 + iQ3;
                        iQ5 += iA;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 68:
                    if (j(i15, i12, rl5Var)) {
                        iA = ek5.n(i15, (fj5) unsafe.getObject(rl5Var, j2), r(i12));
                        iQ5 += iA;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                default:
                    i12 += 3;
                    i10 = 1048575;
                    break;
            }
        }
    }

    public final int p(int i2) {
        return this.a[i2 + 1];
    }

    public final mp5 r(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        Object[] objArr = this.b;
        mp5 mp5Var = (mp5) objArr[i4];
        if (mp5Var != null) {
            return mp5Var;
        }
        mp5 mp5VarA = gp5.c.a((Class) objArr[i4 + 1]);
        objArr[i4] = mp5VarA;
        return mp5VarA;
    }

    public final void t(int i2, Object obj, Object obj2) {
        if (h(i2, obj2)) {
            int iP = p(i2) & 1048575;
            Unsafe unsafe = j;
            long j2 = iP;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i2] + " is present but null: " + obj2.toString());
            }
            mp5 mp5VarR = r(i2);
            if (!h(i2, obj)) {
                if (i(object)) {
                    rl5 rl5VarZzc = mp5VarR.zzc();
                    mp5VarR.b(rl5VarZzc, object);
                    unsafe.putObject(obj, j2, rl5VarZzc);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                v(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!i(object2)) {
                rl5 rl5VarZzc2 = mp5VarR.zzc();
                mp5VarR.b(rl5VarZzc2, object2);
                unsafe.putObject(obj, j2, rl5VarZzc2);
                object2 = rl5VarZzc2;
            }
            mp5VarR.b(object2, object);
        }
    }

    public final void u(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (j(i3, i2, obj2)) {
            int iP = p(i2) & 1048575;
            Unsafe unsafe = j;
            long j2 = iP;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i2] + " is present but null: " + obj2.toString());
            }
            mp5 mp5VarR = r(i2);
            if (!j(i3, i2, obj)) {
                if (i(object)) {
                    rl5 rl5VarZzc = mp5VarR.zzc();
                    mp5VarR.b(rl5VarZzc, object);
                    unsafe.putObject(obj, j2, rl5VarZzc);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                cs5.j(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!i(object2)) {
                rl5 rl5VarZzc2 = mp5VarR.zzc();
                mp5VarR.b(rl5VarZzc2, object2);
                unsafe.putObject(obj, j2, rl5VarZzc2);
                object2 = rl5VarZzc2;
            }
            mp5VarR.b(object2, object);
        }
    }

    public final void v(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j2 = 1048575 & i3;
        if (j2 == 1048575) {
            return;
        }
        cs5.j(obj, j2, (1 << (i3 >>> 20)) | cs5.e(obj, j2));
    }

    public final boolean w(rl5 rl5Var, rl5 rl5Var2, int i2) {
        return h(i2, rl5Var) == h(i2, rl5Var2);
    }

    @Override // defpackage.mp5
    public final rl5 zzc() {
        return (rl5) ((rl5) this.c).d(4);
    }
}
