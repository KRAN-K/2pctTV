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
public final class ph6 implements ci6 {
    public static final int[] h = new int[0];
    public static final Unsafe i = ej6.i();
    public final int[] a;
    public final Object[] b;
    public final je6 c;
    public final int[] d;
    public final int e;
    public final xg6 f;
    public final ti6 g;

    public ph6(int[] iArr, Object[] objArr, je6 je6Var, int[] iArr2, int i2, xg6 xg6Var, ti6 ti6Var, nf6 nf6Var) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = xg6Var;
        this.g = ti6Var;
        this.c = je6Var;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof xf6) {
            return ((xf6) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0241  */
    /* JADX WARN: Code duplicated, block: B:126:0x0247  */
    /* JADX WARN: Code duplicated, block: B:129:0x025f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0262  */
    /* JADX WARN: Code duplicated, block: B:184:0x0379  */
    public static ph6 j(ai6 ai6Var, xg6 xg6Var, ti6 ti6Var, nf6 nf6Var) {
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
        int i16;
        Object[] objArr;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        char c;
        int i20;
        int i21;
        int i22;
        int i23;
        Field fieldP;
        char cCharAt7;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field fieldP2;
        int i30;
        Object obj2;
        Field fieldP3;
        int i31;
        char cCharAt8;
        int i32;
        int i33;
        char cCharAt9;
        int i34;
        char cCharAt10;
        int i35;
        char cCharAt11;
        if (!(ai6Var instanceof ai6)) {
            ai6Var.getClass();
            throw new ClassCastException();
        }
        String str = ai6Var.b;
        int length = str.length();
        char c2 = 55296;
        if (str.charAt(0) >= 55296) {
            int i36 = 1;
            while (true) {
                i2 = i36 + 1;
                if (str.charAt(i36) < 55296) {
                    break;
                }
                i36 = i2;
            }
        } else {
            i2 = 1;
        }
        int i37 = i2 + 1;
        int iCharAt3 = str.charAt(i2);
        if (iCharAt3 >= 55296) {
            int i38 = iCharAt3 & 8191;
            int i39 = 13;
            while (true) {
                i35 = i37 + 1;
                cCharAt11 = str.charAt(i37);
                if (cCharAt11 < 55296) {
                    break;
                }
                i38 |= (cCharAt11 & 8191) << i39;
                i39 += 13;
                i37 = i35;
            }
            iCharAt3 = i38 | (cCharAt11 << i39);
            i37 = i35;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            i5 = 0;
            iArr = h;
            i4 = 0;
        } else {
            int i40 = i37 + 1;
            int iCharAt4 = str.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i13 = i40 + 1;
                    cCharAt6 = str.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i13;
                }
                iCharAt4 = i41 | (cCharAt6 << i42);
                i40 = i13;
            }
            int i43 = i40 + 1;
            int iCharAt5 = str.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i12 = i43 + 1;
                    cCharAt5 = str.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i12;
                }
                iCharAt5 = i44 | (cCharAt5 << i45);
                i43 = i12;
            }
            int i46 = i43 + 1;
            if (str.charAt(i43) >= 55296) {
                while (true) {
                    i11 = i46 + 1;
                    if (str.charAt(i46) < 55296) {
                        break;
                    }
                    i46 = i11;
                }
                i46 = i11;
            }
            int i47 = i46 + 1;
            if (str.charAt(i46) >= 55296) {
                while (true) {
                    i10 = i47 + 1;
                    if (str.charAt(i47) < 55296) {
                        break;
                    }
                    i47 = i10;
                }
                i47 = i10;
            }
            int i48 = i47 + 1;
            iCharAt = str.charAt(i47);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i9 = i48 + 1;
                    cCharAt4 = str.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i9;
                }
                iCharAt = i49 | (cCharAt4 << i50);
                i48 = i9;
            }
            int i51 = i48 + 1;
            iCharAt2 = str.charAt(i48);
            if (iCharAt2 >= 55296) {
                int i52 = iCharAt2 & 8191;
                int i53 = 13;
                while (true) {
                    i8 = i51 + 1;
                    cCharAt3 = str.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i8;
                }
                iCharAt2 = i52 | (cCharAt3 << i53);
                i51 = i8;
            }
            int i54 = i51 + 1;
            int iCharAt6 = str.charAt(i51);
            if (iCharAt6 >= 55296) {
                int i55 = iCharAt6 & 8191;
                int i56 = 13;
                while (true) {
                    i7 = i54 + 1;
                    cCharAt2 = str.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i7;
                }
                iCharAt6 = i55 | (cCharAt2 << i56);
                i54 = i7;
            }
            int i57 = i54 + 1;
            int iCharAt7 = str.charAt(i54);
            if (iCharAt7 >= 55296) {
                int i58 = iCharAt7 & 8191;
                int i59 = 13;
                while (true) {
                    i6 = i57 + 1;
                    cCharAt = str.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i6;
                }
                iCharAt7 = i58 | (cCharAt << i59);
                i57 = i6;
            }
            int i60 = iCharAt7 + iCharAt2 + iCharAt6;
            i3 = iCharAt4 + iCharAt4 + iCharAt5;
            i4 = iCharAt4;
            i37 = i57;
            iArr = new int[i60];
            i5 = iCharAt7;
        }
        Unsafe unsafe = i;
        Object[] objArr2 = ai6Var.c;
        Class<?> cls = ai6Var.a.getClass();
        int i61 = iCharAt2 + i5;
        int i62 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i62];
        int i63 = i5;
        int i64 = 0;
        int i65 = 0;
        while (i37 < length) {
            int i66 = i37 + 1;
            int iCharAt8 = str.charAt(i37);
            if (iCharAt8 >= c2) {
                int i67 = iCharAt8 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i34 = i68 + 1;
                    cCharAt10 = str.charAt(i68);
                    if (cCharAt10 < c2) {
                        break;
                    }
                    i67 |= (cCharAt10 & 8191) << i69;
                    i69 += 13;
                    i68 = i34;
                }
                iCharAt8 = i67 | (cCharAt10 << i69);
                i14 = i34;
            } else {
                i14 = i66;
            }
            int i70 = i14 + 1;
            int iCharAt9 = str.charAt(i14);
            if (iCharAt9 >= c2) {
                int i71 = iCharAt9 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i33 = i72 + 1;
                    cCharAt9 = str.charAt(i72);
                    i15 = length;
                    if (cCharAt9 < 55296) {
                        break;
                    }
                    i71 |= (cCharAt9 & 8191) << i73;
                    i73 += 13;
                    i72 = i33;
                    length = i15;
                }
                iCharAt9 = i71 | (cCharAt9 << i73);
                i16 = i33;
            } else {
                i15 = length;
                i16 = i70;
            }
            if ((iCharAt9 & 1024) != 0) {
                iArr[i64] = i65;
                i64++;
            }
            int i74 = iCharAt9 & 255;
            int i75 = iCharAt8;
            int i76 = iCharAt9 & 2048;
            if (i74 >= 51) {
                int i77 = i16 + 1;
                int iCharAt10 = str.charAt(i16);
                if (iCharAt10 >= 55296) {
                    int i78 = iCharAt10 & 8191;
                    int i79 = i77;
                    int i80 = 13;
                    while (true) {
                        i31 = i79 + 1;
                        cCharAt8 = str.charAt(i79);
                        i32 = i78;
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i78 = i32 | ((cCharAt8 & 8191) << i80);
                        i80 += 13;
                        i79 = i31;
                    }
                    iCharAt10 = i32 | (cCharAt8 << i80);
                    i26 = i31;
                } else {
                    i26 = i77;
                }
                int i81 = iCharAt10;
                int i82 = i74 - 51;
                int i83 = i26;
                if (i82 == 9 || i82 == 17) {
                    i27 = i3 + 1;
                    int i84 = i65 / 3;
                    objArr3[i84 + i84 + 1] = objArr2[i3];
                } else {
                    if (i82 != 12) {
                        i28 = i76;
                    } else if (ai6Var.a() == 1 || i76 != 0) {
                        i27 = i3 + 1;
                        int i85 = i65 / 3;
                        objArr3[i85 + i85 + 1] = objArr2[i3];
                    } else {
                        i28 = 0;
                    }
                    i29 = i81 + i81;
                    obj = objArr2[i29];
                    int i86 = i28;
                    if (obj instanceof Field) {
                        fieldP2 = (Field) obj;
                    } else {
                        fieldP2 = p(cls, (String) obj);
                        objArr2[i29] = fieldP2;
                    }
                    int i87 = i4;
                    objArr = objArr3;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP2);
                    i30 = i29 + 1;
                    obj2 = objArr2[i30];
                    if (obj2 instanceof Field) {
                        fieldP3 = (Field) obj2;
                    } else {
                        fieldP3 = p(cls, (String) obj2);
                        objArr2[i30] = fieldP3;
                    }
                    i17 = i87;
                    i19 = i86;
                    str = str;
                    i18 = i3;
                    i22 = 0;
                    c = 55296;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                    i23 = iObjectFieldOffset3;
                    i20 = i83;
                }
                i3 = i27;
                i28 = i76;
                i29 = i81 + i81;
                obj = objArr2[i29];
                int i88 = i28;
                if (obj instanceof Field) {
                    fieldP2 = (Field) obj;
                } else {
                    fieldP2 = p(cls, (String) obj);
                    objArr2[i29] = fieldP2;
                }
                int i89 = i4;
                objArr = objArr3;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldP2);
                i30 = i29 + 1;
                obj2 = objArr2[i30];
                if (obj2 instanceof Field) {
                    fieldP3 = (Field) obj2;
                } else {
                    fieldP3 = p(cls, (String) obj2);
                    objArr2[i30] = fieldP3;
                }
                i17 = i89;
                i19 = i88;
                str = str;
                i18 = i3;
                i22 = 0;
                c = 55296;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                i23 = iObjectFieldOffset4;
                i20 = i83;
            } else {
                int i90 = i4;
                objArr = objArr3;
                int i91 = i3 + 1;
                Field fieldP4 = p(cls, (String) objArr2[i3]);
                i17 = i90;
                if (i74 == 9 || i74 == 17) {
                    i18 = i91;
                    int i92 = i65 / 3;
                    objArr[i92 + i92 + 1] = fieldP4.getType();
                } else {
                    if (i74 != 27) {
                        if (i74 == 49) {
                            i25 = i3 + 2;
                            i24 = 1;
                        } else {
                            if (i74 == 12 || i74 == 30 || i74 == 44) {
                                i18 = i91;
                                if (ai6Var.a() == 1 || i76 != 0) {
                                    i25 = i3 + 2;
                                    int i93 = i65 / 3;
                                    objArr[i93 + i93 + 1] = objArr2[i18];
                                    i18 = i25;
                                }
                            } else if (i74 == 50) {
                                int i94 = i3 + 2;
                                int i95 = i63 + 1;
                                iArr[i63] = i65;
                                int i96 = i65 / 3;
                                int i97 = i96 + i96;
                                objArr[i97] = objArr2[i91];
                                if (i76 != 0) {
                                    objArr[i97 + 1] = objArr2[i94];
                                    i19 = i76;
                                    i63 = i95;
                                    i18 = i3 + 3;
                                } else {
                                    i63 = i95;
                                    i18 = i94;
                                }
                            } else {
                                i18 = i91;
                            }
                            i19 = 0;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt9 & 4096) != 0 || i74 > 17) {
                            c = 55296;
                            i20 = i16;
                            i21 = 0;
                        } else {
                            int i98 = i16 + 1;
                            int iCharAt11 = str.charAt(i16);
                            if (iCharAt11 >= 55296) {
                                int i99 = iCharAt11 & 8191;
                                int i100 = 13;
                                while (true) {
                                    i20 = i98 + 1;
                                    cCharAt7 = str.charAt(i98);
                                    if (cCharAt7 < 55296) {
                                        break;
                                    }
                                    i99 |= (cCharAt7 & 8191) << i100;
                                    i100 += 13;
                                    i98 = i20;
                                }
                                iCharAt11 = i99 | (cCharAt7 << i100);
                            } else {
                                i20 = i98;
                            }
                            int i101 = (iCharAt11 / 32) + i17 + i17;
                            Object obj3 = objArr2[i101];
                            if (obj3 instanceof Field) {
                                fieldP = (Field) obj3;
                            } else {
                                fieldP = p(cls, (String) obj3);
                                objArr2[i101] = fieldP;
                            }
                            i21 = iCharAt11 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP);
                            c = 55296;
                        }
                        if (i74 >= 18 && i74 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        i22 = i21;
                        i23 = iObjectFieldOffset;
                    } else {
                        i24 = 1;
                        i25 = i3 + 2;
                    }
                    int i102 = i65 / 3;
                    objArr[i102 + i102 + i24] = objArr2[i91];
                    i18 = i25;
                }
                i19 = i76;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt9 & 4096) != 0) {
                    c = 55296;
                    i20 = i16;
                    i21 = 0;
                } else {
                    c = 55296;
                    i20 = i16;
                    i21 = 0;
                }
                if (i74 >= 18) {
                    iArr[i61] = iObjectFieldOffset;
                    i61++;
                }
                i22 = i21;
                i23 = iObjectFieldOffset;
            }
            int i103 = i65 + 1;
            iArr2[i65] = i75;
            int i104 = i65 + 2;
            int i105 = i22;
            iArr2[i103] = ((iCharAt9 & 512) != 0 ? 536870912 : 0) | ((iCharAt9 & 256) != 0 ? 268435456 : 0) | (i19 != 0 ? Integer.MIN_VALUE : 0) | (i74 << 20) | i23;
            i65 += 3;
            iArr2[i104] = (i105 << 20) | iObjectFieldOffset2;
            str = str;
            i37 = i20;
            length = i15;
            i4 = i17;
            i3 = i18;
            c2 = c;
            objArr3 = objArr;
        }
        return new ph6(iArr2, objArr3, ai6Var.a, iArr, i5, xg6Var, ti6Var, nf6Var);
    }

    public static int k(Object obj, long j) {
        return ((Integer) ej6.h(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(Object obj, long j) {
        return ((Long) ej6.h(obj, j)).longValue();
    }

    public static Field p(Class cls, String str) {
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

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079 A[SYNTHETIC] */
    @Override // defpackage.ci6
    public final void a(Object obj) {
        if (!h(obj)) {
            return;
        }
        if (obj instanceof xf6) {
            xf6 xf6Var = (xf6) obj;
            xf6Var.f();
            xf6Var.zza = 0;
            xf6Var.d();
        }
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                this.g.getClass();
                ri6 ri6Var = ((xf6) obj).zzc;
                if (ri6Var.d) {
                    ri6Var.d = false;
                    return;
                }
                return;
            }
            int iM = m(i2);
            int i3 = 1048575 & iM;
            int iL = l(iM);
            long j = i3;
            if (iL != 9) {
                if (iL != 60 && iL != 68) {
                    switch (iL) {
                        case 17:
                            if (u(i2, obj)) {
                                o(i2).a(i.getObject(obj, j));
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
                            this.f.a(obj, j);
                            break;
                        case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                            if (i.getObject(obj, j) != null) {
                                throw new ClassCastException();
                            }
                            break;
                            break;
                    }
                } else if (i(iArr[i2], i2, obj)) {
                    o(i2).a(i.getObject(obj, j));
                }
            } else if (u(i2, obj)) {
                o(i2).a(i.getObject(obj, j));
            }
            i2 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.ci6
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!h(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                ei6.o(this.g, obj, obj2);
                return;
            }
            int iM = m(i2);
            int i3 = iM & 1048575;
            int iL = l(iM);
            int i4 = iArr[i2];
            long j = i3;
            switch (iL) {
                case 0:
                    if (u(i2, obj2)) {
                        zr5 zr5Var = ej6.c;
                        obj3 = obj;
                        zr5Var.e(obj3, j, zr5Var.a(obj2, j));
                        s(i2, obj3);
                    } else {
                        obj3 = obj;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 1:
                    if (u(i2, obj2)) {
                        zr5 zr5Var2 = ej6.c;
                        zr5Var2.f(obj, j, zr5Var2.b(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 2:
                    if (u(i2, obj2)) {
                        ej6.k(obj, j, ej6.f(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 3:
                    if (u(i2, obj2)) {
                        ej6.k(obj, j, ej6.f(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 4:
                    if (u(i2, obj2)) {
                        ej6.j(obj, j, ej6.e(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 5:
                    if (u(i2, obj2)) {
                        ej6.k(obj, j, ej6.f(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 6:
                    if (u(i2, obj2)) {
                        ej6.j(obj, j, ej6.e(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 7:
                    if (u(i2, obj2)) {
                        zr5 zr5Var3 = ej6.c;
                        zr5Var3.c(obj, j, zr5Var3.g(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 8:
                    if (u(i2, obj2)) {
                        ej6.l(obj, j, ej6.h(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 9:
                    q(i2, obj, obj2);
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 10:
                    if (u(i2, obj2)) {
                        ej6.l(obj, j, ej6.h(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 11:
                    if (u(i2, obj2)) {
                        ej6.j(obj, j, ej6.e(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 12:
                    if (u(i2, obj2)) {
                        ej6.j(obj, j, ej6.e(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 13:
                    if (u(i2, obj2)) {
                        ej6.j(obj, j, ej6.e(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 14:
                    if (u(i2, obj2)) {
                        ej6.k(obj, j, ej6.f(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 15:
                    if (u(i2, obj2)) {
                        ej6.j(obj, j, ej6.e(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (u(i2, obj2)) {
                        ej6.k(obj, j, ej6.f(obj2, j));
                        s(i2, obj);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 17:
                    q(i2, obj, obj2);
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
                    this.f.b(obj, j, obj2);
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    Class cls = ei6.a;
                    Object objH = ej6.h(obj, j);
                    Object objH2 = ej6.h(obj2, j);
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
                    if (i(i4, i2, obj2)) {
                        ej6.l(obj, j, ej6.h(obj2, j));
                        ej6.j(obj, iArr[i2 + 2] & 1048575, i4);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 60:
                    r(i2, obj, obj2);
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
                    if (i(i4, i2, obj2)) {
                        ej6.l(obj, j, ej6.h(obj2, j));
                        ej6.j(obj, iArr[i2 + 2] & 1048575, i4);
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 68:
                    r(i2, obj, obj2);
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

    @Override // defpackage.ci6
    public final boolean c(Object obj) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.e) {
            int i7 = this.d[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iM = m(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = i.getInt(obj, i10);
                }
                i3 = i4;
                i2 = i10;
            } else {
                int i12 = i4;
                i2 = i6;
                i3 = i12;
            }
            if ((268435456 & iM) == 0 || v(obj, i7, i2, i3, i11)) {
                int iL = l(iM);
                if (iL != 9 && iL != 17) {
                    if (iL != 27) {
                        if (iL == 60 || iL == 68) {
                            if (!i(i8, i7, obj) || o(i7).c(ej6.h(obj, iM & 1048575))) {
                            }
                        } else if (iL != 49) {
                            if (iL == 50) {
                                ej6.h(obj, iM & 1048575).getClass();
                                throw new ClassCastException();
                            }
                        }
                        i5++;
                        i6 = i2;
                        i4 = i3;
                    }
                    List list = (List) ej6.h(obj, iM & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        ci6 ci6VarO = o(i7);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (ci6VarO.c(list.get(i13))) {
                            }
                        }
                    }
                    i5++;
                    i6 = i2;
                    i4 = i3;
                } else if (!v(obj, i7, i2, i3, i11) || o(i7).c(ej6.h(obj, iM & 1048575))) {
                    i5++;
                    i6 = i2;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.ci6
    public final boolean d(xf6 xf6Var, xf6 xf6Var2) {
        boolean zE;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int iM = m(i2);
                long j = iM & 1048575;
                switch (l(iM)) {
                    case 0:
                        if (t(xf6Var, xf6Var2, i2)) {
                            zr5 zr5Var = ej6.c;
                            if (Double.doubleToLongBits(zr5Var.a(xf6Var, j)) == Double.doubleToLongBits(zr5Var.a(xf6Var2, j))) {
                                continue;
                                i2 += 3;
                            }
                        }
                        break;
                    case 1:
                        if (t(xf6Var, xf6Var2, i2)) {
                            zr5 zr5Var2 = ej6.c;
                            if (Float.floatToIntBits(zr5Var2.b(xf6Var, j)) == Float.floatToIntBits(zr5Var2.b(xf6Var2, j))) {
                                continue;
                                i2 += 3;
                            }
                        }
                        break;
                    case 2:
                        if (t(xf6Var, xf6Var2, i2) && ej6.f(xf6Var, j) == ej6.f(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(xf6Var, xf6Var2, i2) && ej6.f(xf6Var, j) == ej6.f(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(xf6Var, xf6Var2, i2) && ej6.e(xf6Var, j) == ej6.e(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(xf6Var, xf6Var2, i2) && ej6.f(xf6Var, j) == ej6.f(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(xf6Var, xf6Var2, i2) && ej6.e(xf6Var, j) == ej6.e(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (t(xf6Var, xf6Var2, i2)) {
                            zr5 zr5Var3 = ej6.c;
                            if (zr5Var3.g(xf6Var, j) == zr5Var3.g(xf6Var2, j)) {
                                continue;
                                i2 += 3;
                            }
                        }
                        break;
                    case 8:
                        if (t(xf6Var, xf6Var2, i2) && ei6.e(ej6.h(xf6Var, j), ej6.h(xf6Var2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(xf6Var, xf6Var2, i2) && ei6.e(ej6.h(xf6Var, j), ej6.h(xf6Var2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(xf6Var, xf6Var2, i2) && ei6.e(ej6.h(xf6Var, j), ej6.h(xf6Var2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(xf6Var, xf6Var2, i2) && ej6.e(xf6Var, j) == ej6.e(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(xf6Var, xf6Var2, i2) && ej6.e(xf6Var, j) == ej6.e(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(xf6Var, xf6Var2, i2) && ej6.e(xf6Var, j) == ej6.e(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(xf6Var, xf6Var2, i2) && ej6.f(xf6Var, j) == ej6.f(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(xf6Var, xf6Var2, i2) && ej6.e(xf6Var, j) == ej6.e(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(xf6Var, xf6Var2, i2) && ej6.f(xf6Var, j) == ej6.f(xf6Var2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(xf6Var, xf6Var2, i2) && ei6.e(ej6.h(xf6Var, j), ej6.h(xf6Var2, j))) {
                            continue;
                            i2 += 3;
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
                        zE = ei6.e(ej6.h(xf6Var, j), ej6.h(xf6Var2, j));
                        break;
                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                        zE = ei6.e(ej6.h(xf6Var, j), ej6.h(xf6Var2, j));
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
                        long j2 = iArr[i2 + 2] & 1048575;
                        if (ej6.e(xf6Var, j2) == ej6.e(xf6Var2, j2) && ei6.e(ej6.h(xf6Var, j), ej6.h(xf6Var2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    default:
                        continue;
                        i2 += 3;
                        break;
                }
                if (zE) {
                    i2 += 3;
                }
            } else {
                this.g.getClass();
                if (xf6Var.zzc.equals(xf6Var2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x036f  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:225:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:228:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    @Override // defpackage.ci6
    public final int e(je6 je6Var) {
        int i2;
        int i3;
        int i4;
        int iS;
        int iF;
        int iR;
        int i5;
        int iA;
        int iR2;
        int iA2;
        int iR3;
        int iH;
        int iR4;
        int size;
        int iN;
        int iR5;
        int iR6;
        int iR7;
        int iR8;
        int iR9;
        int iS2;
        int i6;
        int i7;
        int iS3;
        int iF2;
        int iR10;
        ph6 ph6Var = this;
        Unsafe unsafe = i;
        int i8 = 1048575;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int iR11 = 0;
        while (true) {
            int[] iArr = ph6Var.a;
            if (i10 >= iArr.length) {
                ph6Var.g.getClass();
                ri6 ri6Var = ((xf6) je6Var).zzc;
                int i12 = ri6Var.c;
                if (i12 == -1) {
                    ri6Var.c = 0;
                    i2 = 0;
                } else {
                    i2 = i12;
                }
                return i2 + iR11;
            }
            int iM = ph6Var.m(i10);
            int iL = l(iM);
            int i13 = iArr[i10];
            int i14 = iArr[i10 + 2];
            int i15 = i14 & i8;
            if (iL <= 17) {
                if (i15 != i9) {
                    i11 = i15 == i8 ? 0 : unsafe.getInt(je6Var, i15);
                    i9 = i15;
                }
                i3 = 1 << (i14 >>> 20);
            } else {
                i3 = 0;
            }
            int i16 = iM & i8;
            if (iL >= sf6.S.R) {
                sf6.T.getClass();
            }
            long j = i16;
            switch (iL) {
                case 0:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        iR11 = u95.r(i13 << 3, 8, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 1:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        iR11 = u95.r(i13 << 3, 4, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 2:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        i4 = i13 << 3;
                        iS = hf6.s(unsafe.getLong(je6Var, j));
                        iR11 = u95.r(i4, iS, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 3:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        i4 = i13 << 3;
                        iS = hf6.s(unsafe.getLong(je6Var, j));
                        iR11 = u95.r(i4, iS, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 4:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        i4 = i13 << 3;
                        iS = hf6.p(unsafe.getInt(je6Var, j));
                        iR11 = u95.r(i4, iS, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 5:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        iR11 = u95.r(i13 << 3, 8, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 6:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        iR11 = u95.r(i13 << 3, 4, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 7:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        iR11 = u95.r(i13 << 3, 1, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 8:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        i4 = i13 << 3;
                        Object object = unsafe.getObject(je6Var, j);
                        if (object instanceof we6) {
                            Logger logger = hf6.f;
                            iF = ((we6) object).f();
                            iR = hf6.r(iF);
                            iR11 = u95.r(i4, iR + iF, iR11);
                        } else {
                            iS = hf6.q((String) object);
                            iR11 = u95.r(i4, iS, iR11);
                        }
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 9:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        Object object2 = unsafe.getObject(je6Var, j);
                        ci6 ci6VarO = ph6Var.o(i10);
                        Class cls = ei6.a;
                        i5 = i13 << 3;
                        Logger logger2 = hf6.f;
                        iA = ((je6) object2).a(ci6VarO);
                        iR2 = hf6.r(iA);
                        iR11 = u95.r(i5, iR2 + iA, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 10:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        i4 = i13 << 3;
                        we6 we6Var = (we6) unsafe.getObject(je6Var, j);
                        Logger logger3 = hf6.f;
                        iF = we6Var.f();
                        iR = hf6.r(iF);
                        iR11 = u95.r(i4, iR + iF, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 11:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        i4 = i13 << 3;
                        iS = hf6.r(unsafe.getInt(je6Var, j));
                        iR11 = u95.r(i4, iS, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 12:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        i4 = i13 << 3;
                        iS = hf6.p(unsafe.getInt(je6Var, j));
                        iR11 = u95.r(i4, iS, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 13:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        iR11 = u95.r(i13 << 3, 4, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 14:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        iR11 = u95.r(i13 << 3, 8, iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 15:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        int i17 = unsafe.getInt(je6Var, j);
                        iR11 = u95.r((i17 >> 31) ^ (i17 + i17), hf6.r(i13 << 3), iR11);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 16:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        long j2 = unsafe.getLong(je6Var, j);
                        iR11 += hf6.s((j2 >> 63) ^ (j2 + j2)) + hf6.r(i13 << 3);
                    }
                    ph6Var = this;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 17:
                    if (ph6Var.v(je6Var, i10, i9, i11, i3)) {
                        je6 je6Var2 = (je6) unsafe.getObject(je6Var, j);
                        ci6 ci6VarO2 = ph6Var.o(i10);
                        Logger logger4 = hf6.f;
                        iA2 = je6Var2.a(ci6VarO2);
                        iR3 = hf6.r(i13 << 3);
                        iS2 = iR3 + iR3;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 18:
                    iH = ei6.h(i13, (List) unsafe.getObject(je6Var, j));
                    iR11 += iH;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iH = ei6.g(i13, (List) unsafe.getObject(je6Var, j));
                    iR11 += iH;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(je6Var, j);
                    Class cls2 = ei6.a;
                    if (list.size() == 0) {
                        iR4 = 0;
                    } else {
                        iR4 = (hf6.r(i13 << 3) * list.size()) + ei6.j(list);
                    }
                    iR11 += iR4;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(je6Var, j);
                    Class cls3 = ei6.a;
                    size = list2.size();
                    if (size == 0) {
                        iR6 = 0;
                    } else {
                        iN = ei6.n(list2);
                        iR5 = hf6.r(i13 << 3);
                        iR6 = (iR5 * size) + iN;
                    }
                    iR11 += iR6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(je6Var, j);
                    Class cls4 = ei6.a;
                    size = list3.size();
                    if (size == 0) {
                        iR6 = 0;
                    } else {
                        iN = ei6.i(list3);
                        iR5 = hf6.r(i13 << 3);
                        iR6 = (iR5 * size) + iN;
                    }
                    iR11 += iR6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 23:
                    iH = ei6.h(i13, (List) unsafe.getObject(je6Var, j));
                    iR11 += iH;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    iH = ei6.g(i13, (List) unsafe.getObject(je6Var, j));
                    iR11 += iH;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(je6Var, j);
                    Class cls5 = ei6.a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iR4 = 0;
                    } else {
                        iR4 = (hf6.r(i13 << 3) + 1) * size2;
                    }
                    iR11 += iR4;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    List list5 = (List) unsafe.getObject(je6Var, j);
                    Class cls6 = ei6.a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iR6 = 0;
                    } else {
                        boolean z = list5 instanceof sg6;
                        iR6 = hf6.r(i13 << 3) * size3;
                        if (z) {
                            sg6 sg6Var = (sg6) list5;
                            for (int i18 = 0; i18 < size3; i18++) {
                                Object objB = sg6Var.b(i18);
                                if (objB instanceof we6) {
                                    int iF3 = ((we6) objB).f();
                                    iR6 = u95.r(iF3, iF3, iR6);
                                } else {
                                    iR6 = hf6.q((String) objB) + iR6;
                                }
                            }
                        } else {
                            for (int i19 = 0; i19 < size3; i19++) {
                                Object obj = list5.get(i19);
                                if (obj instanceof we6) {
                                    int iF4 = ((we6) obj).f();
                                    iR6 = u95.r(iF4, iF4, iR6);
                                } else {
                                    iR6 = hf6.q((String) obj) + iR6;
                                }
                            }
                        }
                    }
                    iR11 += iR6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(je6Var, j);
                    ci6 ci6VarO3 = ph6Var.o(i10);
                    Class cls7 = ei6.a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iR7 = 0;
                    } else {
                        iR7 = hf6.r(i13 << 3) * size4;
                        for (int i20 = 0; i20 < size4; i20++) {
                            int iA3 = ((je6) list6.get(i20)).a(ci6VarO3);
                            iR7 = u95.r(iA3, iA3, iR7);
                        }
                    }
                    iR11 += iR7;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(je6Var, j);
                    Class cls8 = ei6.a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iR6 = 0;
                    } else {
                        iR6 = hf6.r(i13 << 3) * size5;
                        for (int i21 = 0; i21 < list7.size(); i21++) {
                            int iF5 = ((we6) list7.get(i21)).f();
                            iR6 = u95.r(iF5, iF5, iR6);
                        }
                    }
                    iR11 += iR6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(je6Var, j);
                    Class cls9 = ei6.a;
                    size = list8.size();
                    if (size == 0) {
                        iR6 = 0;
                    } else {
                        iN = ei6.m(list8);
                        iR5 = hf6.r(i13 << 3);
                        iR6 = (iR5 * size) + iN;
                    }
                    iR11 += iR6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(je6Var, j);
                    Class cls10 = ei6.a;
                    size = list9.size();
                    if (size == 0) {
                        iR6 = 0;
                    } else {
                        iN = ei6.f(list9);
                        iR5 = hf6.r(i13 << 3);
                        iR6 = (iR5 * size) + iN;
                    }
                    iR11 += iR6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 31:
                    iH = ei6.g(i13, (List) unsafe.getObject(je6Var, j));
                    iR11 += iH;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 32:
                    iH = ei6.h(i13, (List) unsafe.getObject(je6Var, j));
                    iR11 += iH;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(je6Var, j);
                    Class cls11 = ei6.a;
                    size = list10.size();
                    if (size == 0) {
                        iR6 = 0;
                    } else {
                        iN = ei6.k(list10);
                        iR5 = hf6.r(i13 << 3);
                        iR6 = (iR5 * size) + iN;
                    }
                    iR11 += iR6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(je6Var, j);
                    Class cls12 = ei6.a;
                    size = list11.size();
                    if (size == 0) {
                        iR6 = 0;
                    } else {
                        iN = ei6.l(list11);
                        iR5 = hf6.r(i13 << 3);
                        iR6 = (iR5 * size) + iN;
                    }
                    iR11 += iR6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(je6Var, j);
                    Class cls13 = ei6.a;
                    iA2 = list12.size() * 8;
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(je6Var, j);
                    Class cls14 = ei6.a;
                    iA2 = list13.size() * 4;
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 37:
                    iA2 = ei6.j((List) unsafe.getObject(je6Var, j));
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 38:
                    iA2 = ei6.n((List) unsafe.getObject(je6Var, j));
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 39:
                    iA2 = ei6.i((List) unsafe.getObject(je6Var, j));
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(je6Var, j);
                    Class cls15 = ei6.a;
                    iA2 = list14.size() * 8;
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(je6Var, j);
                    Class cls16 = ei6.a;
                    iA2 = list15.size() * 4;
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(je6Var, j);
                    Class cls17 = ei6.a;
                    iA2 = list16.size();
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 43:
                    iA2 = ei6.m((List) unsafe.getObject(je6Var, j));
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 44:
                    iA2 = ei6.f((List) unsafe.getObject(je6Var, j));
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(je6Var, j);
                    Class cls18 = ei6.a;
                    iA2 = list17.size() * 4;
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(je6Var, j);
                    Class cls19 = ei6.a;
                    iA2 = list18.size() * 8;
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 47:
                    iA2 = ei6.k((List) unsafe.getObject(je6Var, j));
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 48:
                    iA2 = ei6.l((List) unsafe.getObject(je6Var, j));
                    if (iA2 > 0) {
                        iR8 = hf6.r(iA2);
                        iR9 = hf6.r(i13 << 3);
                        iS2 = iR9 + iR8;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(je6Var, j);
                    ci6 ci6VarO4 = ph6Var.o(i10);
                    Class cls20 = ei6.a;
                    int size6 = list19.size();
                    if (size6 == 0) {
                        i6 = 0;
                    } else {
                        i6 = 0;
                        for (int i22 = 0; i22 < size6; i22++) {
                            je6 je6Var3 = (je6) list19.get(i22);
                            Logger logger5 = hf6.f;
                            int iA4 = je6Var3.a(ci6VarO4);
                            int iR12 = hf6.r(i13 << 3);
                            i6 += iR12 + iR12 + iA4;
                        }
                    }
                    iR11 += i6;
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    Object object3 = unsafe.getObject(je6Var, j);
                    int i23 = i10 / 3;
                    Object obj2 = ph6Var.b[i23 + i23];
                    if (object3 == null) {
                        throw sc0.d(obj2);
                    }
                    throw new ClassCastException();
                case 51:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        iR11 = u95.r(i13 << 3, 8, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 52:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        iR11 = u95.r(i13 << 3, 4, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 53:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        i7 = i13 << 3;
                        iS3 = hf6.s(n(je6Var, j));
                        iR11 = u95.r(i7, iS3, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 54:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        i7 = i13 << 3;
                        iS3 = hf6.s(n(je6Var, j));
                        iR11 = u95.r(i7, iS3, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 55:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        i7 = i13 << 3;
                        iS3 = hf6.p(k(je6Var, j));
                        iR11 = u95.r(i7, iS3, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 56:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        iR11 = u95.r(i13 << 3, 8, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 57:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        iR11 = u95.r(i13 << 3, 4, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 58:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        iR11 = u95.r(i13 << 3, 1, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 59:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        i7 = i13 << 3;
                        Object object4 = unsafe.getObject(je6Var, j);
                        if (object4 instanceof we6) {
                            Logger logger6 = hf6.f;
                            iF2 = ((we6) object4).f();
                            iR10 = hf6.r(iF2);
                            iR11 = u95.r(i7, iR10 + iF2, iR11);
                        } else {
                            iS3 = hf6.q((String) object4);
                            iR11 = u95.r(i7, iS3, iR11);
                        }
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 60:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        Object object5 = unsafe.getObject(je6Var, j);
                        ci6 ci6VarO5 = ph6Var.o(i10);
                        Class cls21 = ei6.a;
                        i5 = i13 << 3;
                        Logger logger7 = hf6.f;
                        iA = ((je6) object5).a(ci6VarO5);
                        iR2 = hf6.r(iA);
                        iR11 = u95.r(i5, iR2 + iA, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 61:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        i7 = i13 << 3;
                        we6 we6Var2 = (we6) unsafe.getObject(je6Var, j);
                        Logger logger8 = hf6.f;
                        iF2 = we6Var2.f();
                        iR10 = hf6.r(iF2);
                        iR11 = u95.r(i7, iR10 + iF2, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 62:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        i7 = i13 << 3;
                        iS3 = hf6.r(k(je6Var, j));
                        iR11 = u95.r(i7, iS3, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 63:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        i7 = i13 << 3;
                        iS3 = hf6.p(k(je6Var, j));
                        iR11 = u95.r(i7, iS3, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 64:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        iR11 = u95.r(i13 << 3, 4, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 65:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        iR11 = u95.r(i13 << 3, 8, iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 66:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        int iK = k(je6Var, j);
                        iR11 = u95.r((iK >> 31) ^ (iK + iK), hf6.r(i13 << 3), iR11);
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 67:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        long jN = n(je6Var, j);
                        iA2 = hf6.r(i13 << 3);
                        iS2 = hf6.s((jN >> 63) ^ (jN + jN));
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                case 68:
                    if (ph6Var.i(i13, i10, je6Var)) {
                        je6 je6Var4 = (je6) unsafe.getObject(je6Var, j);
                        ci6 ci6VarO6 = ph6Var.o(i10);
                        Logger logger9 = hf6.f;
                        iA2 = je6Var4.a(ci6VarO6);
                        iR3 = hf6.r(i13 << 3);
                        iS2 = iR3 + iR3;
                        iR11 += iS2 + iA2;
                    }
                    i10 += 3;
                    i8 = 1048575;
                    break;
                default:
                    i10 += 3;
                    i8 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
  0x00db: PHI (r1v35 int) = (r1v11 int), (r1v36 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.ci6
    public final int f(xf6 xf6Var) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i6 >= iArr.length) {
                this.g.getClass();
                xf6Var.zzc.getClass();
                return (i7 * 53) + 506991;
            }
            int iM = m(i6);
            int i8 = 1048575 & iM;
            int iL = l(iM);
            int i9 = iArr[i6];
            long j = i8;
            int i10 = 1237;
            int iHashCode = 37;
            switch (iL) {
                case 0:
                    i2 = i7 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(ej6.c.a(xf6Var, j));
                    Charset charset = ig6.a;
                    i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i3 = i7 * 53;
                    iFloatToIntBits = Float.floatToIntBits(ej6.c.b(xf6Var, j));
                    i7 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i7 * 53;
                    jDoubleToLongBits = ej6.f(xf6Var, j);
                    Charset charset2 = ig6.a;
                    i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i2 = i7 * 53;
                    jDoubleToLongBits = ej6.f(xf6Var, j);
                    Charset charset3 = ig6.a;
                    i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.e(xf6Var, j);
                    i7 = iFloatToIntBits + i3;
                    break;
                case 5:
                    i2 = i7 * 53;
                    jDoubleToLongBits = ej6.f(xf6Var, j);
                    Charset charset4 = ig6.a;
                    i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.e(xf6Var, j);
                    i7 = iFloatToIntBits + i3;
                    break;
                case 7:
                    i4 = i7 * 53;
                    boolean zG = ej6.c.g(xf6Var, j);
                    Charset charset5 = ig6.a;
                    if (zG) {
                        i10 = 1231;
                    }
                    i7 = i10 + i4;
                    break;
                case 8:
                    i3 = i7 * 53;
                    iFloatToIntBits = ((String) ej6.h(xf6Var, j)).hashCode();
                    i7 = iFloatToIntBits + i3;
                    break;
                case 9:
                    i5 = i7 * 53;
                    Object objH = ej6.h(xf6Var, j);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i7 = i5 + iHashCode;
                    break;
                case 10:
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.h(xf6Var, j).hashCode();
                    i7 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.e(xf6Var, j);
                    i7 = iFloatToIntBits + i3;
                    break;
                case 12:
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.e(xf6Var, j);
                    i7 = iFloatToIntBits + i3;
                    break;
                case 13:
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.e(xf6Var, j);
                    i7 = iFloatToIntBits + i3;
                    break;
                case 14:
                    i2 = i7 * 53;
                    jDoubleToLongBits = ej6.f(xf6Var, j);
                    Charset charset6 = ig6.a;
                    i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.e(xf6Var, j);
                    i7 = iFloatToIntBits + i3;
                    break;
                case 16:
                    i2 = i7 * 53;
                    jDoubleToLongBits = ej6.f(xf6Var, j);
                    Charset charset7 = ig6.a;
                    i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i5 = i7 * 53;
                    Object objH2 = ej6.h(xf6Var, j);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i7 = i5 + iHashCode;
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
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.h(xf6Var, j).hashCode();
                    i7 = iFloatToIntBits + i3;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    i3 = i7 * 53;
                    iFloatToIntBits = ej6.h(xf6Var, j).hashCode();
                    i7 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (i(i9, i6, xf6Var)) {
                        i2 = i7 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) ej6.h(xf6Var, j)).doubleValue());
                        Charset charset8 = ig6.a;
                        i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) ej6.h(xf6Var, j)).floatValue());
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (i(i9, i6, xf6Var)) {
                        i2 = i7 * 53;
                        jDoubleToLongBits = n(xf6Var, j);
                        Charset charset9 = ig6.a;
                        i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (i(i9, i6, xf6Var)) {
                        i2 = i7 * 53;
                        jDoubleToLongBits = n(xf6Var, j);
                        Charset charset10 = ig6.a;
                        i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = k(xf6Var, j);
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 56:
                    if (i(i9, i6, xf6Var)) {
                        i2 = i7 * 53;
                        jDoubleToLongBits = n(xf6Var, j);
                        Charset charset11 = ig6.a;
                        i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = k(xf6Var, j);
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 58:
                    if (i(i9, i6, xf6Var)) {
                        i4 = i7 * 53;
                        boolean zBooleanValue = ((Boolean) ej6.h(xf6Var, j)).booleanValue();
                        Charset charset12 = ig6.a;
                        if (zBooleanValue) {
                            i10 = 1231;
                        }
                        i7 = i10 + i4;
                    }
                    break;
                case 59:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = ((String) ej6.h(xf6Var, j)).hashCode();
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 60:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = ej6.h(xf6Var, j).hashCode();
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = ej6.h(xf6Var, j).hashCode();
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = k(xf6Var, j);
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 63:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = k(xf6Var, j);
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 64:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = k(xf6Var, j);
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 65:
                    if (i(i9, i6, xf6Var)) {
                        i2 = i7 * 53;
                        jDoubleToLongBits = n(xf6Var, j);
                        Charset charset13 = ig6.a;
                        i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = k(xf6Var, j);
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
                case 67:
                    if (i(i9, i6, xf6Var)) {
                        i2 = i7 * 53;
                        jDoubleToLongBits = n(xf6Var, j);
                        Charset charset14 = ig6.a;
                        i7 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (i(i9, i6, xf6Var)) {
                        i3 = i7 * 53;
                        iFloatToIntBits = ej6.h(xf6Var, j).hashCode();
                        i7 = iFloatToIntBits + i3;
                    }
                    break;
            }
            i6 += 3;
        }
    }

    @Override // defpackage.ci6
    public final void g(Object obj, j85 j85Var) throws am0 {
        int i2;
        ph6 ph6Var = this;
        Unsafe unsafe = i;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = ph6Var.a;
            if (i4 >= iArr.length) {
                ph6Var.g.getClass();
                ri6 ri6Var = ((xf6) obj).zzc;
                return;
            }
            int iM = ph6Var.m(i4);
            int iL = l(iM);
            int i7 = iArr[i4];
            if (iL <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (i9 != i6) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j = iM & i3;
            switch (iL) {
                case 0:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).i(i7, Double.doubleToRawLongBits(ej6.c.a(obj, j)));
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).g(i7, Float.floatToRawIntBits(ej6.c.b(obj, j)));
                    }
                    break;
                case 2:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).n(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).n(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        hf6 hf6Var = (hf6) j85Var.S;
                        hf6Var.m(i7 << 3);
                        if (i10 >= 0) {
                            hf6Var.m(i10);
                        } else {
                            hf6Var.o(i10);
                        }
                    }
                    break;
                case 5:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).i(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).g(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        boolean zG = ej6.c.g(obj, j);
                        hf6 hf6Var2 = (hf6) j85Var.S;
                        hf6Var2.m(i7 << 3);
                        hf6Var2.d(zG ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 8:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((hf6) j85Var.S).k(i7, (String) object);
                        } else {
                            ((hf6) j85Var.S).f(i7, (we6) object);
                        }
                    }
                    break;
                case 9:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        j85Var.e(i7, unsafe.getObject(obj, j), ph6Var.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).f(i7, (we6) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        int i11 = unsafe.getInt(obj, j);
                        hf6 hf6Var3 = (hf6) j85Var.S;
                        hf6Var3.m(i7 << 3);
                        hf6Var3.m(i11);
                    }
                    break;
                case 12:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        hf6 hf6Var4 = (hf6) j85Var.S;
                        hf6Var4.m(i7 << 3);
                        if (i12 >= 0) {
                            hf6Var4.m(i12);
                        } else {
                            hf6Var4.o(i12);
                        }
                    }
                    break;
                case 13:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).g(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        ((hf6) j85Var.S).i(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        int i13 = unsafe.getInt(obj, j);
                        hf6 hf6Var5 = (hf6) j85Var.S;
                        hf6Var5.m(i7 << 3);
                        hf6Var5.m((i13 >> 31) ^ (i13 + i13));
                    }
                    break;
                case 16:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((hf6) j85Var.S).n(i7, (j2 >> 63) ^ (j2 + j2));
                    }
                    break;
                case 17:
                    if (ph6Var.v(obj, i4, i6, i5, i2)) {
                        j85Var.c(i7, unsafe.getObject(obj, j), ph6Var.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    ei6.q(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    ei6.u(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    ei6.w(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    ei6.d(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 22:
                    ei6.v(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 23:
                    ei6.t(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    ei6.s(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 25:
                    ei6.p(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    int i14 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = ei6.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        hf6 hf6Var6 = (hf6) j85Var.S;
                        if (list instanceof sg6) {
                            sg6 sg6Var = (sg6) list;
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                Object objB = sg6Var.b(i15);
                                if (objB instanceof String) {
                                    hf6Var6.k(i14, (String) objB);
                                } else {
                                    hf6Var6.f(i14, (we6) objB);
                                }
                            }
                        } else {
                            for (int i16 = 0; i16 < list.size(); i16++) {
                                hf6Var6.k(i14, (String) list.get(i16));
                            }
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 27:
                    int i17 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    ci6 ci6VarO = ph6Var.o(i4);
                    Class cls2 = ei6.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i18 = 0; i18 < list2.size(); i18++) {
                            j85Var.e(i17, list2.get(i18), ci6VarO);
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 28:
                    int i19 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = ei6.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        j85Var.getClass();
                        for (int i20 = 0; i20 < list3.size(); i20++) {
                            ((hf6) j85Var.S).f(i19, (we6) list3.get(i20));
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 29:
                    ei6.c(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    ei6.r(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 31:
                    ei6.x(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 32:
                    ei6.y(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    ei6.a(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    ei6.b(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, false);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 35:
                    ei6.q(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 36:
                    ei6.u(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 37:
                    ei6.w(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 38:
                    ei6.d(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 39:
                    ei6.v(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 40:
                    ei6.t(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 41:
                    ei6.s(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 42:
                    ei6.p(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 43:
                    ei6.c(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 44:
                    ei6.r(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 45:
                    ei6.x(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 46:
                    ei6.y(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 47:
                    ei6.a(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 48:
                    ei6.b(iArr[i4], (List) unsafe.getObject(obj, j), j85Var, true);
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 49:
                    int i21 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    ci6 ci6VarO2 = ph6Var.o(i4);
                    Class cls4 = ei6.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i22 = 0; i22 < list4.size(); i22++) {
                            j85Var.c(i21, list4.get(i22), ci6VarO2);
                        }
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    if (unsafe.getObject(obj, j) != null) {
                        int i23 = i4 / 3;
                        throw sc0.d(ph6Var.b[i23 + i23]);
                    }
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
                    break;
                case 51:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).i(i7, Double.doubleToRawLongBits(((Double) ej6.h(obj, j)).doubleValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 52:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).g(i7, Float.floatToRawIntBits(((Float) ej6.h(obj, j)).floatValue()));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 53:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).n(i7, n(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 54:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).n(i7, n(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 55:
                    if (ph6Var.i(i7, i4, obj)) {
                        int iK = k(obj, j);
                        hf6 hf6Var7 = (hf6) j85Var.S;
                        hf6Var7.m(i7 << 3);
                        if (iK >= 0) {
                            hf6Var7.m(iK);
                        } else {
                            hf6Var7.o(iK);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 56:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).i(i7, n(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 57:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).g(i7, k(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 58:
                    if (ph6Var.i(i7, i4, obj)) {
                        boolean zBooleanValue = ((Boolean) ej6.h(obj, j)).booleanValue();
                        hf6 hf6Var8 = (hf6) j85Var.S;
                        hf6Var8.m(i7 << 3);
                        hf6Var8.d(zBooleanValue ? (byte) 1 : (byte) 0);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 59:
                    if (ph6Var.i(i7, i4, obj)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            ((hf6) j85Var.S).k(i7, (String) object2);
                        } else {
                            ((hf6) j85Var.S).f(i7, (we6) object2);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 60:
                    if (ph6Var.i(i7, i4, obj)) {
                        j85Var.e(i7, unsafe.getObject(obj, j), ph6Var.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 61:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).f(i7, (we6) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 62:
                    if (ph6Var.i(i7, i4, obj)) {
                        int iK2 = k(obj, j);
                        hf6 hf6Var9 = (hf6) j85Var.S;
                        hf6Var9.m(i7 << 3);
                        hf6Var9.m(iK2);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 63:
                    if (ph6Var.i(i7, i4, obj)) {
                        int iK3 = k(obj, j);
                        hf6 hf6Var10 = (hf6) j85Var.S;
                        hf6Var10.m(i7 << 3);
                        if (iK3 >= 0) {
                            hf6Var10.m(iK3);
                        } else {
                            hf6Var10.o(iK3);
                        }
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 64:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).g(i7, k(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 65:
                    if (ph6Var.i(i7, i4, obj)) {
                        ((hf6) j85Var.S).i(i7, n(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 66:
                    if (ph6Var.i(i7, i4, obj)) {
                        int iK4 = k(obj, j);
                        hf6 hf6Var11 = (hf6) j85Var.S;
                        hf6Var11.m(i7 << 3);
                        hf6Var11.m((iK4 >> 31) ^ (iK4 + iK4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 67:
                    if (ph6Var.i(i7, i4, obj)) {
                        long jN = n(obj, j);
                        ((hf6) j85Var.S).n(i7, (jN >> 63) ^ (jN + jN));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                case 68:
                    if (ph6Var.i(i7, i4, obj)) {
                        j85Var.c(i7, unsafe.getObject(obj, j), ph6Var.o(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i3 = 1048575;
                    break;
                default:
                    continue;
                    i4 += 3;
                    i3 = 1048575;
                    break;
            }
            ph6Var = this;
            i4 += 3;
            i3 = 1048575;
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        return ej6.e(obj, (long) (this.a[i3 + 2] & 1048575)) == i2;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final ci6 o(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        Object[] objArr = this.b;
        ci6 ci6Var = (ci6) objArr[i4];
        if (ci6Var != null) {
            return ci6Var;
        }
        ci6 ci6VarA = xh6.c.a((Class) objArr[i4 + 1]);
        objArr[i4] = ci6VarA;
        return ci6VarA;
    }

    public final void q(int i2, Object obj, Object obj2) {
        if (u(i2, obj2)) {
            int iM = m(i2) & 1048575;
            Unsafe unsafe = i;
            long j = iM;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i2] + " is present but null: " + obj2.toString());
            }
            ci6 ci6VarO = o(i2);
            if (!u(i2, obj)) {
                if (h(object)) {
                    xf6 xf6VarZzc = ci6VarO.zzc();
                    ci6VarO.b(xf6VarZzc, object);
                    unsafe.putObject(obj, j, xf6VarZzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!h(object2)) {
                xf6 xf6VarZzc2 = ci6VarO.zzc();
                ci6VarO.b(xf6VarZzc2, object2);
                unsafe.putObject(obj, j, xf6VarZzc2);
                object2 = xf6VarZzc2;
            }
            ci6VarO.b(object2, object);
        }
    }

    public final void r(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (i(i3, i2, obj2)) {
            int iM = m(i2) & 1048575;
            Unsafe unsafe = i;
            long j = iM;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i2] + " is present but null: " + obj2.toString());
            }
            ci6 ci6VarO = o(i2);
            if (!i(i3, i2, obj)) {
                if (h(object)) {
                    xf6 xf6VarZzc = ci6VarO.zzc();
                    ci6VarO.b(xf6VarZzc, object);
                    unsafe.putObject(obj, j, xf6VarZzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                ej6.j(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!h(object2)) {
                xf6 xf6VarZzc2 = ci6VarO.zzc();
                ci6VarO.b(xf6VarZzc2, object2);
                unsafe.putObject(obj, j, xf6VarZzc2);
                object2 = xf6VarZzc2;
            }
            ci6VarO.b(object2, object);
        }
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        ej6.j(obj, j, (1 << (i3 >>> 20)) | ej6.e(obj, j));
    }

    public final boolean t(xf6 xf6Var, xf6 xf6Var2, int i2) {
        return u(i2, xf6Var) == u(i2, xf6Var2);
    }

    public final boolean u(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j == 1048575) {
            int iM = m(i2);
            long j2 = iM & 1048575;
            switch (l(iM)) {
                case 0:
                    if (Double.doubleToRawLongBits(ej6.c.a(obj, j2)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(ej6.c.b(obj, j2)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (ej6.f(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (ej6.f(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (ej6.e(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (ej6.f(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (ej6.e(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return ej6.c.g(obj, j2);
                case 8:
                    Object objH = ej6.h(obj, j2);
                    if (objH instanceof String) {
                        if (((String) objH).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objH instanceof we6)) {
                            throw new IllegalArgumentException();
                        }
                        if (we6.T.equals(objH)) {
                            return false;
                        }
                    }
                case 9:
                    if (ej6.h(obj, j2) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (we6.T.equals(ej6.h(obj, j2))) {
                        return false;
                    }
                    break;
                case 11:
                    if (ej6.e(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (ej6.e(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (ej6.e(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (ej6.f(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (ej6.e(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (ej6.f(obj, j2) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (ej6.h(obj, j2) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i3 >>> 20)) & ej6.e(obj, j)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean v(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return u(i2, obj);
        }
        return (i4 & i5) != 0;
    }

    @Override // defpackage.ci6
    public final xf6 zzc() {
        return (xf6) ((xf6) this.c).h(4, null);
    }
}
