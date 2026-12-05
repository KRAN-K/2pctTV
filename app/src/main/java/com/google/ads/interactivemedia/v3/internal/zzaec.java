package com.google.ads.interactivemedia.v3.internal;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import defpackage.t00;
import defpackage.u95;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzaec<T> implements zzaet<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzafu.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzadz zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzadn zzm;
    private final zzafk zzn;
    private final zzacc zzo;
    private final zzaef zzp;
    private final zzadu zzq;

    private zzaec(int[] iArr, Object[] objArr, int i, int i2, zzadz zzadzVar, int i3, boolean z, int[] iArr2, int i4, int i5, zzaef zzaefVar, zzadn zzadnVar, zzafk zzafkVar, zzacc zzaccVar, zzadu zzaduVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzadzVar instanceof zzacq;
        boolean z2 = false;
        if (zzaccVar != null && zzaccVar.zzj(zzadzVar)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i4;
        this.zzl = i5;
        this.zzp = zzaefVar;
        this.zzm = zzadnVar;
        this.zzn = zzafkVar;
        this.zzo = zzaccVar;
        this.zzg = zzadzVar;
        this.zzq = zzaduVar;
    }

    private final Object zzA(Object obj, int i) {
        zzaet zzaetVarZzx = zzx(i);
        int iZzu = zzu(i) & 1048575;
        if (!zzN(obj, i)) {
            return zzaetVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzaetVarZzx.zze();
        if (object != null) {
            zzaetVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i, int i2) {
        zzaet zzaetVarZzx = zzx(i2);
        if (!zzR(obj, i, i2)) {
            return zzaetVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i2) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzaetVarZzx.zze();
        if (object != null) {
            zzaetVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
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

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i) {
        if (zzN(obj2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzaet zzaetVarZzx = zzx(i);
            if (!zzN(obj, i)) {
                if (zzQ(object)) {
                    Object objZze = zzaetVarZzx.zze();
                    zzaetVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzH(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzaetVarZzx.zze();
                zzaetVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzaetVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzR(obj2, i2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzaet zzaetVarZzx = zzx(i);
            if (!zzR(obj, i2, i)) {
                if (zzQ(object)) {
                    Object objZze = zzaetVarZzx.zze();
                    zzaetVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzI(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzaetVarZzx.zze();
                zzaetVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzaetVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i, zzael zzaelVar) throws IOException {
        long j = i & 1048575;
        if (zzM(i)) {
            zzafu.zzs(obj, j, zzaelVar.zzs());
        } else if (this.zzi) {
            zzafu.zzs(obj, j, zzaelVar.zzr());
        } else {
            zzafu.zzs(obj, j, zzaelVar.zzp());
        }
    }

    private final void zzH(Object obj, int i) {
        int iZzr = zzr(i);
        long j = 1048575 & iZzr;
        if (j == 1048575) {
            return;
        }
        zzafu.zzq(obj, j, (1 << (iZzr >>> 20)) | zzafu.zzc(obj, j));
    }

    private final void zzI(Object obj, int i, int i2) {
        zzafu.zzq(obj, zzr(i2) & 1048575, i);
    }

    private final void zzJ(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzu(i) & 1048575, obj2);
        zzH(obj, i);
    }

    private final void zzK(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzI(obj, i, i2);
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        return zzN(obj, i) == zzN(obj2, i);
    }

    private static boolean zzM(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i) {
        int iZzr = zzr(i);
        long j = iZzr & 1048575;
        if (j != 1048575) {
            return (zzafu.zzc(obj, j) & (1 << (iZzr >>> 20))) != 0;
        }
        int iZzu = zzu(i);
        long j2 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzafu.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzafu.zzb(obj, j2)) != 0;
            case 2:
                return zzafu.zzd(obj, j2) != 0;
            case 3:
                return zzafu.zzd(obj, j2) != 0;
            case 4:
                return zzafu.zzc(obj, j2) != 0;
            case 5:
                return zzafu.zzd(obj, j2) != 0;
            case 6:
                return zzafu.zzc(obj, j2) != 0;
            case 7:
                return zzafu.zzw(obj, j2);
            case 8:
                Object objZzf = zzafu.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzabn) {
                    return !zzabn.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzafu.zzf(obj, j2) != null;
            case 10:
                return !zzabn.zzb.equals(zzafu.zzf(obj, j2));
            case 11:
                return zzafu.zzc(obj, j2) != 0;
            case 12:
                return zzafu.zzc(obj, j2) != 0;
            case 13:
                return zzafu.zzc(obj, j2) != 0;
            case 14:
                return zzafu.zzd(obj, j2) != 0;
            case 15:
                return zzafu.zzc(obj, j2) != 0;
            case 16:
                return zzafu.zzd(obj, j2) != 0;
            case 17:
                return zzafu.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzN(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzP(Object obj, int i, zzaet zzaetVar) {
        return zzaetVar.zzl(zzafu.zzf(obj, i & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzacq) {
            return ((zzacq) obj).zzaO();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i, int i2) {
        return zzafu.zzc(obj, (long) (zzr(i2) & 1048575)) == i;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzafu.zzf(obj, j)).booleanValue();
    }

    private static final void zzT(int i, Object obj, zzagc zzagcVar) throws IOException {
        if (obj instanceof String) {
            zzagcVar.zzG(i, (String) obj);
        } else {
            zzagcVar.zzd(i, (zzabn) obj);
        }
    }

    public static zzafl zzd(Object obj) {
        zzacq zzacqVar = (zzacq) obj;
        zzafl zzaflVar = zzacqVar.zzc;
        if (zzaflVar != zzafl.zzc()) {
            return zzaflVar;
        }
        zzafl zzaflVarZzf = zzafl.zzf();
        zzacqVar.zzc = zzaflVarZzf;
        return zzaflVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0268  */
    /* JADX WARN: Code duplicated, block: B:127:0x026e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0284  */
    /* JADX WARN: Code duplicated, block: B:131:0x0287  */
    /* JADX WARN: Code duplicated, block: B:171:0x0351  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ae  */
    public static zzaec zzm(Class cls, zzadw zzadwVar, zzaef zzaefVar, zzadn zzadnVar, zzafk zzafkVar, zzacc zzaccVar, zzadu zzaduVar) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int i20;
        int iObjectFieldOffset2;
        int i21;
        int iObjectFieldOffset3;
        Field fieldZzC;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldZzC2;
        int i27;
        Object obj2;
        Field fieldZzC3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        if (!(zzadwVar instanceof zzaek)) {
            throw null;
        }
        zzaek zzaekVar = (zzaek) zzadwVar;
        String strZzd = zzaekVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (strZzd.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt2 = strZzd.charAt(i);
        if (iCharAt2 >= 55296) {
            int i34 = iCharAt2 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = strZzd.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt2 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt2 == 0) {
            i4 = 0;
            iCharAt = 0;
            i3 = 0;
            i5 = 0;
            i2 = 0;
            i6 = 0;
            iArr = zza;
            i7 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt3 = strZzd.charAt(i33);
            if (iCharAt3 >= 55296) {
                int i37 = iCharAt3 & 8191;
                int i38 = 13;
                while (true) {
                    i15 = i36 + 1;
                    cCharAt8 = strZzd.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i15;
                }
                iCharAt3 = i37 | (cCharAt8 << i38);
                i36 = i15;
            }
            int i39 = i36 + 1;
            int iCharAt4 = strZzd.charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    cCharAt7 = strZzd.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                iCharAt4 = i40 | (cCharAt7 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int iCharAt5 = strZzd.charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    cCharAt6 = strZzd.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                iCharAt5 = i43 | (cCharAt6 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int iCharAt6 = strZzd.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    cCharAt5 = strZzd.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                iCharAt6 = i46 | (cCharAt5 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            iCharAt = strZzd.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    cCharAt4 = strZzd.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                iCharAt = i49 | (cCharAt4 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            int iCharAt7 = strZzd.charAt(i48);
            if (iCharAt7 >= 55296) {
                int i52 = iCharAt7 & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    cCharAt3 = strZzd.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                iCharAt7 = i52 | (cCharAt3 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            int iCharAt8 = strZzd.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    cCharAt2 = strZzd.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                iCharAt8 = i55 | (cCharAt2 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            int iCharAt9 = strZzd.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i8 = i57 + 1;
                    cCharAt = strZzd.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i8;
                }
                iCharAt9 = i58 | (cCharAt << i59);
                i57 = i8;
            }
            i2 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i60 = iCharAt7;
            i3 = iCharAt5;
            i4 = i60;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = iCharAt9;
            i7 = iCharAt3;
            i33 = i57;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzaekVar.zze();
        Class<?> cls2 = zzaekVar.zza().getClass();
        int i61 = i6 + i4;
        int i62 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i62];
        int i63 = 0;
        int i64 = 0;
        int i65 = i6;
        int i66 = i61;
        while (i33 < length) {
            int i67 = i33 + 1;
            int iCharAt10 = strZzd.charAt(i33);
            if (iCharAt10 >= c) {
                int i68 = iCharAt10 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i30 = i69 + 1;
                    cCharAt12 = strZzd.charAt(i69);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i68 |= (cCharAt12 & 8191) << i70;
                    i70 += 13;
                    i69 = i30;
                }
                iCharAt10 = i68 | (cCharAt12 << i70);
                i16 = i30;
            } else {
                i16 = i67;
            }
            int i71 = i16 + 1;
            int iCharAt11 = strZzd.charAt(i16);
            if (iCharAt11 >= c) {
                int i72 = iCharAt11 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i29 = i73 + 1;
                    cCharAt11 = strZzd.charAt(i73);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i74;
                    i74 += 13;
                    i73 = i29;
                }
                iCharAt11 = i72 | (cCharAt11 << i74);
                i17 = i29;
            } else {
                i17 = i71;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i64;
                i63++;
            }
            int i75 = iCharAt11 & 255;
            int i76 = iCharAt11 & 2048;
            zzaek zzaekVar2 = zzaekVar;
            if (i75 >= 51) {
                int i77 = i17 + 1;
                int iCharAt12 = strZzd.charAt(i17);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i78 = iCharAt12 & 8191;
                    int i79 = i77;
                    int i80 = 13;
                    while (true) {
                        i28 = i79 + 1;
                        cCharAt10 = strZzd.charAt(i79);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i78 |= (cCharAt10 & 8191) << i80;
                        i80 += 13;
                        i79 = i28;
                        c2 = 55296;
                    }
                    iCharAt12 = i78 | (cCharAt10 << i80);
                    i24 = i28;
                } else {
                    i24 = i77;
                }
                int i81 = i24;
                int i82 = i75 - 51;
                if (i82 == 9 || i82 == 17) {
                    i25 = i2 + 1;
                    int i83 = i64 / 3;
                    objArr[i83 + i83 + 1] = objArrZze[i2];
                } else {
                    if (i82 == 12) {
                        if (zzaekVar2.zzc() == 1 || i76 != 0) {
                            i25 = i2 + 1;
                            int i84 = i64 / 3;
                            objArr[i84 + i84 + 1] = objArrZze[i2];
                        } else {
                            i76 = 0;
                        }
                    }
                    i26 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i26];
                    if (obj instanceof Field) {
                        fieldZzC2 = (Field) obj;
                    } else {
                        fieldZzC2 = zzC(cls2, (String) obj);
                        objArrZze[i26] = fieldZzC2;
                    }
                    int i85 = iCharAt10;
                    int i86 = i76;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC2);
                    i27 = i26 + 1;
                    obj2 = objArrZze[i27];
                    if (obj2 instanceof Field) {
                        fieldZzC3 = (Field) obj2;
                    } else {
                        fieldZzC3 = zzC(cls2, (String) obj2);
                        objArrZze[i27] = fieldZzC3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC3);
                    strZzd = strZzd;
                    i20 = i81;
                    i76 = i86;
                    i21 = 0;
                    i18 = i85;
                }
                i2 = i25;
                i26 = iCharAt12 + iCharAt12;
                obj = objArrZze[i26];
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i26] = fieldZzC2;
                }
                int i87 = iCharAt10;
                int i88 = i76;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC2);
                i27 = i26 + 1;
                obj2 = objArrZze[i27];
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i27] = fieldZzC3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC3);
                strZzd = strZzd;
                i20 = i81;
                i76 = i88;
                i21 = 0;
                i18 = i87;
            } else {
                i18 = iCharAt10;
                int i89 = i2 + 1;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i2]);
                if (i75 == 9 || i75 == 17) {
                    int i90 = i64 / 3;
                    objArr[i90 + i90 + 1] = fieldZzC4.getType();
                } else {
                    if (i75 != 27) {
                        if (i75 == 49) {
                            i23 = i2 + 2;
                            i22 = 1;
                        } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                            i18 = i18;
                            if (zzaekVar2.zzc() == 1 || i76 != 0) {
                                i23 = i2 + 2;
                                int i91 = i64 / 3;
                                objArr[i91 + i91 + 1] = objArrZze[i89];
                                i19 = i23;
                            } else {
                                i19 = i89;
                                i76 = 0;
                            }
                        } else if (i75 == 50) {
                            i19 = i2 + 2;
                            int i92 = i65 + 1;
                            iArr[i65] = i64;
                            int i93 = i64 / 3;
                            int i94 = i93 + i93;
                            objArr[i94] = objArrZze[i89];
                            if (i76 != 0) {
                                objArr[i94 + 1] = objArrZze[i19];
                                i19 = i2 + 3;
                                i65 = i92;
                                i18 = i18;
                            } else {
                                i65 = i92;
                                i76 = 0;
                                i18 = i18;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                        iCharAt11 = iCharAt11;
                        if ((iCharAt11 & 4096) != 0 || i75 > 17) {
                            i20 = i17;
                            iObjectFieldOffset2 = 1048575;
                            i21 = 0;
                        } else {
                            int i95 = i17 + 1;
                            int iCharAt13 = strZzd.charAt(i17);
                            if (iCharAt13 >= 55296) {
                                int i96 = iCharAt13 & 8191;
                                int i97 = 13;
                                while (true) {
                                    i20 = i95 + 1;
                                    cCharAt9 = strZzd.charAt(i95);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i96 |= (cCharAt9 & 8191) << i97;
                                    i97 += 13;
                                    i95 = i20;
                                }
                                iCharAt13 = i96 | (cCharAt9 << i97);
                            } else {
                                i20 = i95;
                            }
                            int i98 = (iCharAt13 / 32) + i7 + i7;
                            Object obj3 = objArrZze[i98];
                            if (obj3 instanceof Field) {
                                fieldZzC = (Field) obj3;
                            } else {
                                fieldZzC = zzC(cls2, (String) obj3);
                                objArrZze[i98] = fieldZzC;
                            }
                            i21 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC);
                        }
                        if (i75 >= 18 && i75 <= 49) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                        iObjectFieldOffset3 = iObjectFieldOffset;
                        i2 = i19;
                    } else {
                        i22 = 1;
                        i23 = i2 + 2;
                    }
                    int i99 = i64 / 3;
                    objArr[i99 + i99 + i22] = objArrZze[i89];
                    i19 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                    iCharAt11 = iCharAt11;
                    if ((iCharAt11 & 4096) != 0) {
                        i20 = i17;
                        iObjectFieldOffset2 = 1048575;
                        i21 = 0;
                    } else {
                        i20 = i17;
                        iObjectFieldOffset2 = 1048575;
                        i21 = 0;
                    }
                    if (i75 >= 18) {
                        iArr[i66] = iObjectFieldOffset;
                        i66++;
                    }
                    iObjectFieldOffset3 = iObjectFieldOffset;
                    i2 = i19;
                }
                i19 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                iCharAt11 = iCharAt11;
                if ((iCharAt11 & 4096) != 0) {
                    i20 = i17;
                    iObjectFieldOffset2 = 1048575;
                    i21 = 0;
                } else {
                    i20 = i17;
                    iObjectFieldOffset2 = 1048575;
                    i21 = 0;
                }
                if (i75 >= 18) {
                    iArr[i66] = iObjectFieldOffset;
                    i66++;
                }
                iObjectFieldOffset3 = iObjectFieldOffset;
                i2 = i19;
            }
            int i100 = i64 + 1;
            iArr3[i64] = i18;
            int i101 = i64 + 2;
            iArr3[i100] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i76 != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | iObjectFieldOffset3;
            i64 += 3;
            iArr3[i101] = (i21 << 20) | iObjectFieldOffset2;
            i33 = i20;
            zzaekVar = zzaekVar2;
            strZzd = strZzd;
            length = length;
            c = 55296;
        }
        zzaek zzaekVar3 = zzaekVar;
        return new zzaec(iArr3, objArr, i3, i5, zzaekVar3.zza(), zzaekVar3.zzc(), false, iArr, i6, i61, zzaefVar, zzadnVar, zzafkVar, zzaccVar, zzaduVar);
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzafu.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzafu.zzf(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzafu.zzf(obj, j)).intValue();
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzs(i, 0);
    }

    private final int zzr(int i) {
        return this.zzc[i + 2];
    }

    private final int zzs(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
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

    private static int zzt(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzu(int i) {
        return this.zzc[i + 1];
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzafu.zzf(obj, j)).longValue();
    }

    private final zzacu zzw(int i) {
        int i2 = i / 3;
        return (zzacu) this.zzd[i2 + i2 + 1];
    }

    private final zzaet zzx(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzaet zzaetVar = (zzaet) objArr[i3];
        if (zzaetVar != null) {
            return zzaetVar;
        }
        zzaet zzaetVarZzb = zzaei.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzaetVarZzb;
        return zzaetVarZzb;
    }

    private final Object zzy(Object obj, int i, Object obj2, zzafk zzafkVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzf = zzafu.zzf(obj, zzu(i) & 1048575);
        if (objZzf == null || zzw(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x03df  */
    /* JADX WARN: Code duplicated, block: B:206:0x0522  */
    /* JADX WARN: Code duplicated, block: B:90:0x0211  */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final int zza(Object obj) {
        int i;
        int iZzw;
        int iZzx;
        int iZzw2;
        int iZzd;
        int iZzw3;
        int iZzh;
        int iZzw4;
        int size;
        int iZzl;
        int iZzw5;
        int iZzd2;
        boolean z;
        int iZzb;
        int iZzv;
        int iZzw6;
        int iZzw7;
        int size2;
        int iZzk;
        int iZzw8;
        int size3;
        int iZzi;
        int iZzw9;
        int i2;
        int iZze;
        int iZzw10;
        int iZzw11;
        int iZzw12;
        int iZzx2;
        zzaec<T> zzaecVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        int iA = 0;
        while (i5 < zzaecVar.zzc.length) {
            int iZzu = zzaecVar.zzu(i5);
            int iZzt = zzt(iZzu);
            int[] iArr = zzaecVar.zzc;
            int i7 = iArr[i5];
            int i8 = iArr[i5 + 2];
            int i9 = i8 & i3;
            if (iZzt <= 17) {
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj2, i9);
                    i4 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            int i10 = iZzu & i3;
            if (iZzt >= zzach.zzJ.zza()) {
                zzach.zzW.zza();
            }
            long j = i10;
            switch (iZzt) {
                case 0:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA = u95.a(i7 << 3, 8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 1:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA = u95.a(i7 << 3, 4, iA);
                    }
                    zzaecVar = this;
                    obj2 = obj;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 2:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        iZzw = zzabw.zzw(i7 << 3);
                        iZzx = zzabw.zzx(j2);
                        iA += iZzx + iZzw;
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 3:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        iZzw = zzabw.zzw(i7 << 3);
                        iZzx = zzabw.zzx(j3);
                        iA += iZzx + iZzw;
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 4:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        iZzw = zzabw.zzw(i7 << 3);
                        iZzx = zzabw.zzx(j4);
                        iA += iZzx + iZzw;
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 5:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA = u95.a(i7 << 3, 8, iA);
                    }
                    zzaecVar = this;
                    obj2 = obj;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 6:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA = u95.a(i7 << 3, 4, iA);
                    }
                    zzaecVar = this;
                    obj2 = obj;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 7:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA = u95.a(i7 << 3, 1, iA);
                    }
                    zzaecVar = this;
                    obj2 = obj;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 8:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzabn) {
                            iZzw2 = zzabw.zzw(i11);
                            iZzd = ((zzabn) object).zzd();
                            iZzw3 = zzabw.zzw(iZzd);
                            iA += iZzw3 + iZzd + iZzw2;
                        } else {
                            iZzw = zzabw.zzw(i11);
                            iZzx = zzabw.zzv((String) object);
                            iA += iZzx + iZzw;
                        }
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 9:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iZzh = zzaev.zzh(i7, unsafe.getObject(obj2, j), zzaecVar.zzx(i5));
                        iA += iZzh;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 10:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        zzabn zzabnVar = (zzabn) unsafe.getObject(obj2, j);
                        iZzw2 = zzabw.zzw(i7 << 3);
                        iZzd = zzabnVar.zzd();
                        iZzw3 = zzabw.zzw(iZzd);
                        iA += iZzw3 + iZzd + iZzw2;
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 11:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA = u95.a(unsafe.getInt(obj2, j), zzabw.zzw(i7 << 3), iA);
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 12:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        iZzw = zzabw.zzw(i7 << 3);
                        iZzx = zzabw.zzx(j5);
                        iA += iZzx + iZzw;
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 13:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA = u95.a(i7 << 3, 4, iA);
                    }
                    zzaecVar = this;
                    obj2 = obj;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 14:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA = u95.a(i7 << 3, 8, iA);
                    }
                    zzaecVar = this;
                    obj2 = obj;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 15:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        int i12 = unsafe.getInt(obj2, j);
                        iA = u95.a((i12 >> 31) ^ (i12 + i12), zzabw.zzw(i7 << 3), iA);
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 16:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        iZzw = zzabw.zzw(i7 << 3);
                        iZzx = zzabw.zzx((j6 >> 63) ^ (j6 + j6));
                        iA += iZzx + iZzw;
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 17:
                    if (zzaecVar.zzO(obj2, i5, i4, i6, i)) {
                        iA += zzabw.zzt(i7, (zzadz) unsafe.getObject(obj2, j), zzaecVar.zzx(i5));
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 18:
                    iZzh = zzaev.zzd(i7, (List) unsafe.getObject(obj2, j), false);
                    iA += iZzh;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iZzh = zzaev.zzb(i7, (List) unsafe.getObject(obj2, j), false);
                    iA += iZzh;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j);
                    int i13 = zzaev.zza;
                    if (list.size() == 0) {
                        iZzw4 = 0;
                    } else {
                        iZzw4 = (zzabw.zzw(i7 << 3) * list.size()) + zzaev.zzg(list);
                    }
                    iA += iZzw4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j);
                    int i14 = zzaev.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzw4 = 0;
                    } else {
                        iZzl = zzaev.zzl(list2);
                        iZzw5 = zzabw.zzw(i7 << 3);
                        iZzw4 = (iZzw5 * size) + iZzl;
                    }
                    iA += iZzw4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j);
                    int i15 = zzaev.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzw4 = 0;
                    } else {
                        iZzl = zzaev.zzf(list3);
                        iZzw5 = zzabw.zzw(i7 << 3);
                        iZzw4 = (iZzw5 * size) + iZzl;
                    }
                    iA += iZzw4;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 23:
                    iZzd2 = zzaev.zzd(i7, (List) unsafe.getObject(obj2, j), false);
                    iA += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    z = false;
                    iZzb = zzaev.zzb(i7, (List) unsafe.getObject(obj2, j), false);
                    iA += iZzb;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j);
                    int i16 = zzaev.zza;
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzd2 = size4 * (zzabw.zzw(i7 << 3) + 1);
                    }
                    iA += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    List list5 = (List) unsafe.getObject(obj2, j);
                    int i17 = zzaev.zza;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iZzv = 0;
                    } else {
                        int iZzw13 = zzabw.zzw(i7 << 3) * size5;
                        if (list5 instanceof zzadh) {
                            zzadh zzadhVar = (zzadh) list5;
                            iZzv = iZzw13;
                            for (int i18 = 0; i18 < size5; i18++) {
                                Object objZzf = zzadhVar.zzf(i18);
                                if (objZzf instanceof zzabn) {
                                    int iZzd3 = ((zzabn) objZzf).zzd();
                                    iZzv = u95.a(iZzd3, iZzd3, iZzv);
                                } else {
                                    iZzv = zzabw.zzv((String) objZzf) + iZzv;
                                }
                            }
                        } else {
                            iZzv = iZzw13;
                            for (int i19 = 0; i19 < size5; i19++) {
                                Object obj3 = list5.get(i19);
                                if (obj3 instanceof zzabn) {
                                    int iZzd4 = ((zzabn) obj3).zzd();
                                    iZzv = u95.a(iZzd4, iZzd4, iZzv);
                                } else {
                                    iZzv = zzabw.zzv((String) obj3) + iZzv;
                                }
                            }
                        }
                    }
                    iA += iZzv;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zzaet zzaetVarZzx = zzaecVar.zzx(i5);
                    int i20 = zzaev.zza;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iZzw6 = 0;
                    } else {
                        iZzw6 = zzabw.zzw(i7 << 3) * size6;
                        for (int i21 = 0; i21 < size6; i21++) {
                            Object obj4 = list6.get(i21);
                            if (obj4 instanceof zzadf) {
                                int iZza = ((zzadf) obj4).zza();
                                iZzw6 = u95.a(iZza, iZza, iZzw6);
                            } else {
                                iZzw6 = zzabw.zzu((zzadz) obj4, zzaetVarZzx) + iZzw6;
                            }
                        }
                    }
                    iA += iZzw6;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j);
                    int i22 = zzaev.zza;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iZzw7 = 0;
                    } else {
                        iZzw7 = zzabw.zzw(i7 << 3) * size7;
                        for (int i23 = 0; i23 < list7.size(); i23++) {
                            int iZzd5 = ((zzabn) list7.get(i23)).zzd();
                            iZzw7 = u95.a(iZzd5, iZzd5, iZzw7);
                        }
                    }
                    iA += iZzw7;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j);
                    int i24 = zzaev.zza;
                    size2 = list8.size();
                    if (size2 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzk = zzaev.zzk(list8);
                        iZzw8 = zzabw.zzw(i7 << 3);
                        iZzd2 = iZzk + (iZzw8 * size2);
                    }
                    iA += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j);
                    int i25 = zzaev.zza;
                    size2 = list9.size();
                    if (size2 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzk = zzaev.zza(list9);
                        iZzw8 = zzabw.zzw(i7 << 3);
                        iZzd2 = iZzk + (iZzw8 * size2);
                    }
                    iA += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 31:
                    iZzd2 = zzaev.zzb(i7, (List) unsafe.getObject(obj2, j), false);
                    iA += iZzd2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 32:
                    z = false;
                    iZzb = zzaev.zzd(i7, (List) unsafe.getObject(obj2, j), false);
                    iA += iZzb;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j);
                    int i26 = zzaev.zza;
                    size3 = list10.size();
                    if (size3 == 0) {
                        i2 = 0;
                    } else {
                        iZzi = zzaev.zzi(list10);
                        iZzw9 = zzabw.zzw(i7 << 3);
                        i2 = (iZzw9 * size3) + iZzi;
                    }
                    iA += i2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j);
                    int i27 = zzaev.zza;
                    size3 = list11.size();
                    if (size3 == 0) {
                        i2 = 0;
                    } else {
                        iZzi = zzaev.zzj(list11);
                        iZzw9 = zzabw.zzw(i7 << 3);
                        i2 = (iZzw9 * size3) + iZzi;
                    }
                    iA += i2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 35:
                    iZze = zzaev.zze((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 36:
                    iZze = zzaev.zzc((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 37:
                    iZze = zzaev.zzg((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 38:
                    iZze = zzaev.zzl((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 39:
                    iZze = zzaev.zzf((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 40:
                    iZze = zzaev.zze((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 41:
                    iZze = zzaev.zzc((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j);
                    int i28 = zzaev.zza;
                    iZze = list12.size();
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 43:
                    iZze = zzaev.zzk((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 44:
                    iZze = zzaev.zza((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 45:
                    iZze = zzaev.zzc((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 46:
                    iZze = zzaev.zze((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 47:
                    iZze = zzaev.zzi((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 48:
                    iZze = zzaev.zzj((List) unsafe.getObject(obj2, j));
                    if (iZze > 0) {
                        iZzw10 = zzabw.zzw(i7 << 3);
                        iZzw11 = zzabw.zzw(iZze);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    zzaet zzaetVarZzx2 = zzaecVar.zzx(i5);
                    int i29 = zzaev.zza;
                    int size8 = list13.size();
                    if (size8 == 0) {
                        i2 = 0;
                    } else {
                        int iZzt2 = 0;
                        for (int i30 = 0; i30 < size8; i30++) {
                            iZzt2 += zzabw.zzt(i7, (zzadz) list13.get(i30), zzaetVarZzx2);
                        }
                        i2 = iZzt2;
                    }
                    iA += i2;
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    zzadt zzadtVar = (zzadt) unsafe.getObject(obj2, j);
                    if (!zzadtVar.isEmpty()) {
                        Iterator it = zzadtVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 51:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA = u95.a(i7 << 3, 8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 52:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA = u95.a(i7 << 3, 4, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 53:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        long jZzv = zzv(obj2, j);
                        iZzw12 = zzabw.zzw(i7 << 3);
                        iZzx2 = zzabw.zzx(jZzv);
                        iA += iZzx2 + iZzw12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 54:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        long jZzv2 = zzv(obj2, j);
                        iZzw12 = zzabw.zzw(i7 << 3);
                        iZzx2 = zzabw.zzx(jZzv2);
                        iA += iZzx2 + iZzw12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 55:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        long jZzp = zzp(obj2, j);
                        iZzw12 = zzabw.zzw(i7 << 3);
                        iZzx2 = zzabw.zzx(jZzp);
                        iA += iZzx2 + iZzw12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 56:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA = u95.a(i7 << 3, 8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 57:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA = u95.a(i7 << 3, 4, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 58:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA = u95.a(i7 << 3, 1, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 59:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        int i31 = i7 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        if (object2 instanceof zzabn) {
                            iZze = zzabw.zzw(i31);
                            iZzw10 = ((zzabn) object2).zzd();
                            iZzw11 = zzabw.zzw(iZzw10);
                            iA += iZzw11 + iZzw10 + iZze;
                        } else {
                            iZzw12 = zzabw.zzw(i31);
                            iZzx2 = zzabw.zzv((String) object2);
                            iA += iZzx2 + iZzw12;
                        }
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 60:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iZzd2 = zzaev.zzh(i7, unsafe.getObject(obj2, j), zzaecVar.zzx(i5));
                        iA += iZzd2;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 61:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        zzabn zzabnVar2 = (zzabn) unsafe.getObject(obj2, j);
                        iZze = zzabw.zzw(i7 << 3);
                        iZzw10 = zzabnVar2.zzd();
                        iZzw11 = zzabw.zzw(iZzw10);
                        iA += iZzw11 + iZzw10 + iZze;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 62:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA = u95.a(zzp(obj2, j), zzabw.zzw(i7 << 3), iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 63:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        long jZzp2 = zzp(obj2, j);
                        iZzw12 = zzabw.zzw(i7 << 3);
                        iZzx2 = zzabw.zzx(jZzp2);
                        iA += iZzx2 + iZzw12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 64:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA = u95.a(i7 << 3, 4, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 65:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA = u95.a(i7 << 3, 8, iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 66:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        int iZzp = zzp(obj2, j);
                        iA = u95.a((iZzp >> 31) ^ (iZzp + iZzp), zzabw.zzw(i7 << 3), iA);
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 67:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        long jZzv3 = zzv(obj2, j);
                        iZzw12 = zzabw.zzw(i7 << 3);
                        iZzx2 = zzabw.zzx((jZzv3 >> 63) ^ (jZzv3 + jZzv3));
                        iA += iZzx2 + iZzw12;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                case 68:
                    if (zzaecVar.zzR(obj2, i7, i5)) {
                        iA += zzabw.zzt(i7, (zzadz) unsafe.getObject(obj2, j), zzaecVar.zzx(i5));
                    }
                    i5 += 3;
                    i3 = 1048575;
                    break;
                default:
                    i5 += 3;
                    i3 = 1048575;
                    break;
            }
        }
        int iZzb2 = 0;
        zzafk zzafkVar = zzaecVar.zzn;
        int iZza2 = iA + zzafkVar.zza(zzafkVar.zzd(obj2));
        if (!zzaecVar.zzh) {
            return iZza2;
        }
        zzacg zzacgVarZzb = zzaecVar.zzo.zzb(obj2);
        for (int i32 = 0; i32 < zzacgVarZzb.zza.zzb(); i32++) {
            Map.Entry entryZzg = zzacgVarZzb.zza.zzg(i32);
            iZzb2 += zzacg.zzb((zzacf) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzacgVarZzb.zza.zzc()) {
            iZzb2 += zzacg.zzb((zzacf) entry2.getKey(), entry2.getValue());
        }
        return iZza2 + iZzb2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int iZzc;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < this.zzc.length; i5 += 3) {
            int iZzu = zzu(i5);
            int[] iArr = this.zzc;
            int i6 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i7 = iArr[i5];
            long j = i6;
            int iHashCode = 37;
            switch (iZzt) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzafu.zza(obj, j));
                    byte[] bArr = zzacx.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 1:
                    i2 = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzafu.zzb(obj, j));
                    i4 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzafu.zzd(obj, j);
                    byte[] bArr2 = zzacx.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzafu.zzd(obj, j);
                    byte[] bArr3 = zzacx.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 4:
                    i = i4 * 53;
                    iZzc = zzafu.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzafu.zzd(obj, j);
                    byte[] bArr4 = zzacx.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 6:
                    i = i4 * 53;
                    iZzc = zzafu.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 7:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzacx.zza(zzafu.zzw(obj, j));
                    i4 = iFloatToIntBits + i2;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iFloatToIntBits = ((String) zzafu.zzf(obj, j)).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 9:
                    i3 = i4 * 53;
                    Object objZzf = zzafu.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i4 = i3 + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzafu.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i = i4 * 53;
                    iZzc = zzafu.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 12:
                    i = i4 * 53;
                    iZzc = zzafu.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 13:
                    i = i4 * 53;
                    iZzc = zzafu.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzafu.zzd(obj, j);
                    byte[] bArr5 = zzacx.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 15:
                    i = i4 * 53;
                    iZzc = zzafu.zzc(obj, j);
                    i4 = i + iZzc;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzafu.zzd(obj, j);
                    byte[] bArr6 = zzacx.zzd;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iZzc;
                    break;
                case 17:
                    i3 = i4 * 53;
                    Object objZzf2 = zzafu.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i4 = i3 + iHashCode;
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
                    i2 = i4 * 53;
                    iFloatToIntBits = zzafu.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    i2 = i4 * 53;
                    iFloatToIntBits = zzafu.zzf(obj, j).hashCode();
                    i4 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j));
                        byte[] bArr7 = zzacx.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 52:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j));
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr8 = zzacx.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 54:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr9 = zzacx.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 55:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 56:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr10 = zzacx.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 57:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 58:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzacx.zza(zzS(obj, j));
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 59:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = ((String) zzafu.zzf(obj, j)).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 60:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzafu.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzafu.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 63:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 64:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 65:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr11 = zzacx.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 66:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        iZzc = zzp(obj, j);
                        i4 = i + iZzc;
                    }
                    break;
                case 67:
                    if (zzR(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr12 = zzacx.zzd;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iZzc;
                    }
                    break;
                case 68:
                    if (zzR(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = zzafu.zzf(obj, j).hashCode();
                        i4 = iFloatToIntBits + i2;
                    }
                    break;
            }
        }
        int iHashCode2 = this.zzn.zzd(obj).hashCode() + (i4 * 53);
        return this.zzh ? (iHashCode2 * 53) + this.zzo.zzb(obj).zza.hashCode() : iHashCode2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34461. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzc(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, com.google.ads.interactivemedia.v3.internal.zzaaz r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.zzaec.zzc(java.lang.Object, byte[], int, int, int, com.google.ads.interactivemedia.v3.internal.zzaaz):int");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final Object zze() {
        return ((zzacq) this.zzg).zzaA();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[SYNTHETIC] */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzacq) {
                zzacq zzacqVar = (zzacq) obj;
                zzacqVar.zzaM(Integer.MAX_VALUE);
                zzacqVar.zza = 0;
                zzacqVar.zzaK();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzu = zzu(i);
                int i2 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j = i2;
                if (iZzt != 9) {
                    if (iZzt != 60 && iZzt != 68) {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i)) {
                                    zzx(i).zzf(zzb.getObject(obj, j));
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
                                this.zzm.zzb(obj, j);
                                break;
                            case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzadt) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, this.zzc[i], i)) {
                        zzx(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzN(obj, i)) {
                    zzx(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzn.zzm(obj);
            if (this.zzh) {
                this.zzo.zzf(obj);
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            int i2 = 1048575 & iZzu;
            int[] iArr = this.zzc;
            int iZzt = zzt(iZzu);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i)) {
                        zzafu.zzo(obj, j, zzafu.zza(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i)) {
                        zzafu.zzp(obj, j, zzafu.zzb(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i)) {
                        zzafu.zzr(obj, j, zzafu.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i)) {
                        zzafu.zzr(obj, j, zzafu.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i)) {
                        zzafu.zzq(obj, j, zzafu.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i)) {
                        zzafu.zzr(obj, j, zzafu.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i)) {
                        zzafu.zzq(obj, j, zzafu.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i)) {
                        zzafu.zzm(obj, j, zzafu.zzw(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i)) {
                        zzafu.zzs(obj, j, zzafu.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i);
                    break;
                case 10:
                    if (zzN(obj2, i)) {
                        zzafu.zzs(obj, j, zzafu.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i)) {
                        zzafu.zzq(obj, j, zzafu.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i)) {
                        zzafu.zzq(obj, j, zzafu.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i)) {
                        zzafu.zzq(obj, j, zzafu.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i)) {
                        zzafu.zzr(obj, j, zzafu.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i)) {
                        zzafu.zzq(obj, j, zzafu.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i)) {
                        zzafu.zzr(obj, j, zzafu.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i);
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
                    this.zzm.zzc(obj, obj2, j);
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    int i4 = zzaev.zza;
                    zzafu.zzs(obj, j, zzadu.zzb(zzafu.zzf(obj, j), zzafu.zzf(obj2, j)));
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
                    if (zzR(obj2, i3, i)) {
                        zzafu.zzs(obj, j, zzafu.zzf(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 60:
                    zzF(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i3, i)) {
                        zzafu.zzs(obj, j, zzafu.zzf(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i);
                    break;
            }
        }
        zzaev.zzr(this.zzn, obj, obj2);
        if (this.zzh) {
            zzaev.zzq(this.zzo, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x076d A[Catch: all -> 0x0798, TryCatch #3 {all -> 0x0798, blocks: (B:20:0x0051, B:76:0x0127, B:180:0x0768, B:182:0x076d, B:183:0x0772, B:77:0x0139, B:78:0x0151, B:79:0x0169, B:80:0x0181, B:81:0x0199, B:83:0x01a9, B:86:0x01b0, B:87:0x01b6, B:88:0x01c4, B:89:0x01dc, B:90:0x01f0, B:91:0x0208, B:92:0x0216, B:93:0x022e, B:94:0x0246, B:95:0x025e, B:96:0x0276, B:97:0x028e, B:98:0x02a6, B:99:0x02be, B:100:0x02d6, B:102:0x02ec, B:104:0x02f2, B:106:0x030d, B:107:0x0311, B:105:0x0302, B:108:0x0312, B:109:0x032a, B:110:0x033e, B:111:0x0352, B:112:0x0366, B:113:0x037a, B:122:0x03ad, B:123:0x03bb, B:124:0x03cf, B:125:0x03e3, B:126:0x03f7, B:127:0x040b, B:128:0x041f, B:129:0x0433, B:130:0x0447, B:131:0x045b, B:132:0x046f, B:133:0x0483, B:134:0x0497, B:135:0x04ab, B:140:0x04d2, B:141:0x04e0, B:142:0x04f4, B:143:0x050c, B:145:0x0518, B:146:0x052a, B:147:0x053c, B:148:0x0550, B:149:0x0564, B:150:0x0578, B:151:0x058c, B:152:0x05a0, B:153:0x05b4, B:154:0x05c8, B:155:0x05dc, B:156:0x05f4, B:157:0x0609, B:158:0x061e, B:159:0x0633, B:160:0x0648, B:162:0x0658, B:165:0x065f, B:166:0x0665, B:167:0x0670, B:168:0x0685, B:169:0x069a, B:170:0x06b2, B:171:0x06c0, B:172:0x06d5, B:173:0x06ea, B:174:0x06ff, B:175:0x0714, B:176:0x0729, B:177:0x073e, B:178:0x0753), top: B:210:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x077f A[LOOP:5: B:186:0x077b->B:188:0x077f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x0791  */
    /* JADX WARN: Code duplicated, block: B:192:0x0795  */
    /* JADX WARN: Code duplicated, block: B:200:0x07a6 A[LOOP:1: B:198:0x07a2->B:200:0x07a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:203:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:230:0x0778 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:? A[RETURN, SYNTHETIC] */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final void zzh(Object obj, zzael zzaelVar, zzacb zzacbVar) throws Throwable {
        Object obj2;
        int i;
        Object objZzy;
        Object obj3;
        zzacc zzaccVar;
        zzacb zzacbVar2;
        zzafk zzafkVar;
        Object obj4;
        zzafk zzafkVar2;
        zzaec<T> zzaecVar;
        Object obj5;
        zzafk zzafkVar3;
        int i2;
        Object objZzy2;
        Object objZzo;
        zzaec<T> zzaecVar2 = this;
        zzacb zzacbVar3 = zzacbVar;
        zzacbVar3.getClass();
        zzD(obj);
        zzafk zzafkVar4 = zzaecVar2.zzn;
        zzacc zzaccVar2 = zzaecVar2.zzo;
        Object objZzc = null;
        zzacg zzacgVarZzc = null;
        while (true) {
            try {
                int iZzc = zzaelVar.zzc();
                int iZzq = zzaecVar2.zzq(iZzc);
                if (iZzq >= 0) {
                    zzaccVar = zzaccVar2;
                    zzacbVar2 = zzacbVar3;
                    zzafkVar = zzafkVar4;
                    obj4 = obj;
                    try {
                        int iZzu = zzaecVar2.zzu(iZzq);
                        try {
                            try {
                                switch (zzt(iZzu)) {
                                    case 0:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzo(obj4, iZzu & 1048575, zzaelVar.zza());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 1:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzp(obj4, iZzu & 1048575, zzaelVar.zzb());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 2:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzr(obj4, iZzu & 1048575, zzaelVar.zzl());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 3:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzr(obj4, iZzu & 1048575, zzaelVar.zzo());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 4:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzq(obj4, iZzu & 1048575, zzaelVar.zzg());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 5:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzr(obj4, iZzu & 1048575, zzaelVar.zzk());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 6:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzq(obj4, iZzu & 1048575, zzaelVar.zzf());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 7:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzm(obj4, iZzu & 1048575, zzaelVar.zzN());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 8:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaecVar.zzG(obj4, iZzu, zzaelVar);
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 9:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzadz zzadzVar = (zzadz) zzaecVar.zzA(obj4, iZzq);
                                        zzaelVar.zzu(zzadzVar, zzaecVar.zzx(iZzq), zzacbVar2);
                                        zzaecVar.zzJ(obj4, iZzq, zzadzVar);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 10:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, zzaelVar.zzp());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 11:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzq(obj4, iZzu & 1048575, zzaelVar.zzj());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 12:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        int iZze = zzaelVar.zze();
                                        zzacu zzacuVarZzw = zzaecVar.zzw(iZzq);
                                        if (zzacuVarZzw == null || zzacuVarZzw.zza(iZze)) {
                                            zzafu.zzq(obj4, iZzu & 1048575, iZze);
                                            zzaecVar.zzH(obj4, iZzq);
                                        } else {
                                            objZzc = zzaev.zzp(obj4, iZzc, iZze, objZzc, zzafkVar4);
                                        }
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 13:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzq(obj4, iZzu & 1048575, zzaelVar.zzh());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 14:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzr(obj4, iZzu & 1048575, zzaelVar.zzm());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 15:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzq(obj4, iZzu & 1048575, zzaelVar.zzi());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 16:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzr(obj4, iZzu & 1048575, zzaelVar.zzn());
                                        zzaecVar.zzH(obj4, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 17:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzadz zzadzVar2 = (zzadz) zzaecVar.zzA(obj4, iZzq);
                                        zzaelVar.zzt(zzadzVar2, zzaecVar.zzx(iZzq), zzacbVar2);
                                        zzaecVar.zzJ(obj4, iZzq, zzadzVar2);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 18:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzx(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzB(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 20:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzE(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 21:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzM(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 22:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzD(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 23:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzA(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzz(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 25:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzv(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        if (zzM(iZzu)) {
                                            ((zzabs) zzaelVar).zzK(zzaecVar.zzm.zza(obj4, iZzu & 1048575), true);
                                        } else {
                                            ((zzabs) zzaelVar).zzK(zzaecVar.zzm.zza(obj4, iZzu & 1048575), false);
                                        }
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 27:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzF(zzaecVar.zzm.zza(obj4, iZzu & 1048575), zzaecVar.zzx(iZzq), zzacbVar2);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 28:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzw(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 29:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzL(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 30:
                                        zzaecVar = zzaecVar2;
                                        List listZza = zzaecVar.zzm.zza(obj4, iZzu & 1048575);
                                        zzaelVar.zzy(listZza);
                                        objZzo = zzaev.zzo(obj4, iZzc, listZza, zzaecVar.zzw(iZzq), objZzc, zzafkVar);
                                        zzafkVar4 = zzafkVar;
                                        objZzc = objZzo;
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 31:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzG(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 32:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzH(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 33:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzI(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 34:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzJ(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 35:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzx(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 36:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzB(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 37:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzE(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 38:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzM(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 39:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzD(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 40:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzA(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 41:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzz(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 42:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzv(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 43:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzL(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 44:
                                        zzaecVar = zzaecVar2;
                                        obj5 = obj4;
                                        List listZza2 = zzaecVar.zzm.zza(obj5, iZzu & 1048575);
                                        zzaelVar.zzy(listZza2);
                                        zzacu zzacuVarZzw2 = zzaecVar.zzw(iZzq);
                                        Object obj6 = objZzc;
                                        try {
                                            objZzo = zzaev.zzo(obj5, iZzc, listZza2, zzacuVarZzw2, obj6, zzafkVar);
                                            zzafkVar4 = zzafkVar;
                                            objZzc = objZzo;
                                        } catch (zzacy unused) {
                                            zzafkVar2 = zzafkVar;
                                            objZzc = obj6;
                                            zzafkVar4 = zzafkVar2;
                                            zzafkVar4.zzs(zzaelVar);
                                            if (objZzc == null) {
                                                objZzc = zzafkVar4.zzc(obj5);
                                            }
                                            if (!zzafkVar4.zzr(objZzc, zzaelVar)) {
                                                i2 = zzaecVar.zzk;
                                                objZzy2 = objZzc;
                                                while (i2 < zzaecVar.zzl) {
                                                    Object obj7 = obj5;
                                                    objZzy2 = zzaecVar.zzy(obj7, zzaecVar.zzj[i2], objZzy2, zzafkVar4, obj);
                                                    i2++;
                                                    obj5 = obj7;
                                                }
                                                obj2 = obj5;
                                                if (objZzy2 != null) {
                                                    zzafkVar4.zzn(obj2, objZzy2);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            zzafkVar3 = zzafkVar;
                                            objZzc = obj6;
                                            zzafkVar4 = zzafkVar3;
                                            obj2 = obj5;
                                            zzaecVar2 = zzaecVar;
                                            i = zzaecVar2.zzk;
                                            objZzy = objZzc;
                                            while (i < zzaecVar2.zzl) {
                                                objZzy = zzaecVar2.zzy(obj2, zzaecVar2.zzj[i], objZzy, zzafkVar4, obj);
                                                i++;
                                                zzaecVar2 = this;
                                            }
                                            obj3 = obj2;
                                            if (objZzy != null) {
                                                zzafkVar4.zzn(obj3, objZzy);
                                            }
                                            throw th;
                                        }
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 45:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzG(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 46:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzH(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 47:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzI(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 48:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzJ(zzaecVar.zzm.zza(obj4, iZzu & 1048575));
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 49:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaelVar.zzC(zzaecVar.zzm.zza(obj4, iZzu & 1048575), zzaecVar.zzx(iZzq), zzacbVar2);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                                        zzaecVar = zzaecVar2;
                                        obj5 = obj4;
                                        zzafkVar4 = zzafkVar;
                                        Object objZzz = zzaecVar.zzz(iZzq);
                                        long jZzu = zzaecVar.zzu(iZzq) & 1048575;
                                        Object objZzf = zzafu.zzf(obj5, jZzu);
                                        if (objZzf == null) {
                                            objZzf = zzadt.zza().zzb();
                                            zzafu.zzs(obj5, jZzu, objZzf);
                                        } else if (zzadu.zza(objZzf)) {
                                            Object objZzb = zzadt.zza().zzb();
                                            zzadu.zzb(objZzb, objZzf);
                                            zzafu.zzs(obj5, jZzu, objZzb);
                                            objZzf = objZzb;
                                        }
                                        throw null;
                                    case 51:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Double.valueOf(zzaelVar.zza()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 52:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Float.valueOf(zzaelVar.zzb()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 53:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Long.valueOf(zzaelVar.zzl()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 54:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Long.valueOf(zzaelVar.zzo()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 55:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzaelVar.zzg()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 56:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Long.valueOf(zzaelVar.zzk()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 57:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzaelVar.zzf()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 58:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Boolean.valueOf(zzaelVar.zzN()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 59:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzaecVar.zzG(obj4, iZzu, zzaelVar);
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 60:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzadz zzadzVar3 = (zzadz) zzaecVar.zzB(obj4, iZzc, iZzq);
                                        zzaelVar.zzu(zzadzVar3, zzaecVar.zzx(iZzq), zzacbVar2);
                                        zzaecVar.zzK(obj4, iZzc, iZzq, zzadzVar3);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 61:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, zzaelVar.zzp());
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 62:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzaelVar.zzj()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 63:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        int iZze2 = zzaelVar.zze();
                                        zzacu zzacuVarZzw3 = zzaecVar.zzw(iZzq);
                                        if (zzacuVarZzw3 == null || zzacuVarZzw3.zza(iZze2)) {
                                            zzafu.zzs(obj4, iZzu & 1048575, Integer.valueOf(iZze2));
                                            zzaecVar.zzI(obj4, iZzc, iZzq);
                                        } else {
                                            objZzc = zzaev.zzp(obj4, iZzc, iZze2, objZzc, zzafkVar4);
                                        }
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 64:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzaelVar.zzh()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 65:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Long.valueOf(zzaelVar.zzm()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 66:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Integer.valueOf(zzaelVar.zzi()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 67:
                                        zzaecVar = zzaecVar2;
                                        zzafkVar4 = zzafkVar;
                                        zzafu.zzs(obj4, iZzu & 1048575, Long.valueOf(zzaelVar.zzn()));
                                        zzaecVar.zzI(obj4, iZzc, iZzq);
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    case 68:
                                        zzaecVar = zzaecVar2;
                                        obj5 = obj4;
                                        zzafkVar4 = zzafkVar;
                                        try {
                                            zzadz zzadzVar4 = (zzadz) zzaecVar.zzB(obj5, iZzc, iZzq);
                                            zzaelVar.zzt(zzadzVar4, zzaecVar.zzx(iZzq), zzacbVar2);
                                            zzaecVar.zzK(obj5, iZzc, iZzq, zzadzVar4);
                                        } catch (zzacy unused2) {
                                            zzafkVar4.zzs(zzaelVar);
                                            if (objZzc == null) {
                                                objZzc = zzafkVar4.zzc(obj5);
                                            }
                                            if (!zzafkVar4.zzr(objZzc, zzaelVar)) {
                                                i2 = zzaecVar.zzk;
                                                objZzy2 = objZzc;
                                                while (i2 < zzaecVar.zzl) {
                                                    Object obj8 = obj5;
                                                    objZzy2 = zzaecVar.zzy(obj8, zzaecVar.zzj[i2], objZzy2, zzafkVar4, obj);
                                                    i2++;
                                                    obj5 = obj8;
                                                }
                                                obj2 = obj5;
                                                if (objZzy2 != null) {
                                                    zzafkVar4.zzn(obj2, objZzy2);
                                                }
                                            }
                                        }
                                        zzaecVar2 = zzaecVar;
                                        zzacbVar3 = zzacbVar2;
                                        zzaccVar2 = zzaccVar;
                                        break;
                                    default:
                                        if (objZzc == null) {
                                            objZzc = zzafkVar.zzc(obj4);
                                        }
                                        if (!zzafkVar.zzr(objZzc, zzaelVar)) {
                                            int i3 = zzaecVar2.zzk;
                                            objZzy2 = objZzc;
                                            while (i3 < zzaecVar2.zzl) {
                                                Object obj9 = obj4;
                                                zzafk zzafkVar5 = zzafkVar;
                                                objZzy2 = zzaecVar2.zzy(obj9, zzaecVar2.zzj[i3], objZzy2, zzafkVar5, obj);
                                                i3++;
                                                obj4 = obj9;
                                                zzaecVar2 = zzaecVar2;
                                                zzafkVar = zzafkVar5;
                                            }
                                            zzafk zzafkVar6 = zzafkVar;
                                            zzaecVar = zzaecVar2;
                                            obj5 = obj4;
                                            zzafkVar4 = zzafkVar6;
                                            obj2 = obj5;
                                        } else {
                                            zzaecVar = zzaecVar2;
                                            zzafkVar4 = zzafkVar;
                                            zzaecVar2 = zzaecVar;
                                            zzacbVar3 = zzacbVar2;
                                            zzaccVar2 = zzaccVar;
                                        }
                                        break;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                zzafkVar3 = zzafkVar;
                                zzaecVar = zzaecVar2;
                                obj5 = obj4;
                            }
                        } catch (zzacy unused3) {
                            zzafkVar2 = zzafkVar;
                            zzaecVar = zzaecVar2;
                            obj5 = obj4;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj2 = obj4;
                        zzafkVar4 = zzafkVar;
                        i = zzaecVar2.zzk;
                        objZzy = objZzc;
                        while (i < zzaecVar2.zzl) {
                            objZzy = zzaecVar2.zzy(obj2, zzaecVar2.zzj[i], objZzy, zzafkVar4, obj);
                            i++;
                            zzaecVar2 = this;
                        }
                        obj3 = obj2;
                        if (objZzy != null) {
                            zzafkVar4.zzn(obj3, objZzy);
                        }
                        throw th;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    int i4 = zzaecVar2.zzk;
                    objZzy2 = objZzc;
                    while (i4 < zzaecVar2.zzl) {
                        objZzy2 = zzaecVar2.zzy(obj, zzaecVar2.zzj[i4], objZzy2, zzafkVar4, obj);
                        i4++;
                        zzaecVar2 = zzaecVar2;
                    }
                    obj2 = obj;
                } else {
                    zzaecVar = zzaecVar2;
                    obj5 = obj;
                    try {
                        Object objZzd = !zzaecVar.zzh ? null : zzaccVar2.zzd(zzacbVar3, zzaecVar.zzg, iZzc);
                        if (objZzd != null) {
                            if (zzacgVarZzc == null) {
                                try {
                                    zzacgVarZzc = zzaccVar2.zzc(obj5);
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj2 = obj5;
                                }
                            }
                            zzacg zzacgVar = zzacgVarZzc;
                            zzafk zzafkVar7 = zzafkVar4;
                            try {
                                objZzc = zzaccVar2.zze(obj5, zzaelVar, objZzd, zzacbVar3, zzacgVar, objZzc, zzafkVar7);
                                zzacgVarZzc = zzacgVar;
                                zzafkVar4 = zzafkVar7;
                                zzaccVar = zzaccVar2;
                                zzacbVar2 = zzacbVar3;
                                zzaecVar2 = zzaecVar;
                                zzacbVar3 = zzacbVar2;
                                zzaccVar2 = zzaccVar;
                            } catch (Throwable th5) {
                                th = th5;
                                obj2 = obj5;
                                zzafkVar4 = zzafkVar7;
                            }
                        } else {
                            zzaccVar = zzaccVar2;
                            obj2 = obj5;
                            zzacbVar2 = zzacbVar3;
                            try {
                                zzafkVar4.zzs(zzaelVar);
                                if (objZzc == null) {
                                    try {
                                        objZzc = zzafkVar4.zzc(obj2);
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                }
                                if (zzafkVar4.zzr(objZzc, zzaelVar)) {
                                    zzaecVar2 = zzaecVar;
                                    zzafkVar4 = zzafkVar4;
                                    zzacbVar3 = zzacbVar2;
                                    zzaccVar2 = zzaccVar;
                                } else {
                                    int i5 = zzaecVar.zzk;
                                    objZzy2 = objZzc;
                                    while (i5 < zzaecVar.zzl) {
                                        zzaec<T> zzaecVar3 = zzaecVar;
                                        objZzy2 = zzaecVar3.zzy(obj2, zzaecVar.zzj[i5], objZzy2, zzafkVar4, obj);
                                        i5++;
                                        zzafkVar4 = zzafkVar4;
                                        zzaecVar = zzaecVar3;
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                zzaecVar2 = zzaecVar;
                                zzafkVar = zzafkVar4;
                                zzafkVar4 = zzafkVar;
                                i = zzaecVar2.zzk;
                                objZzy = objZzc;
                                while (i < zzaecVar2.zzl) {
                                    objZzy = zzaecVar2.zzy(obj2, zzaecVar2.zzj[i], objZzy, zzafkVar4, obj);
                                    i++;
                                    zzaecVar2 = this;
                                }
                                obj3 = obj2;
                                if (objZzy != null) {
                                    zzafkVar4.zzn(obj3, objZzy);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        zzafk zzafkVar8 = zzafkVar4;
                        obj4 = obj5;
                        zzaecVar2 = zzaecVar;
                        zzafkVar = zzafkVar8;
                        obj2 = obj4;
                        zzafkVar4 = zzafkVar;
                        i = zzaecVar2.zzk;
                        objZzy = objZzc;
                        while (i < zzaecVar2.zzl) {
                            objZzy = zzaecVar2.zzy(obj2, zzaecVar2.zzj[i], objZzy, zzafkVar4, obj);
                            i++;
                            zzaecVar2 = this;
                        }
                        obj3 = obj2;
                        if (objZzy != null) {
                            zzafkVar4.zzn(obj3, objZzy);
                        }
                        throw th;
                    }
                    zzaecVar2 = zzaecVar;
                }
            } catch (Throwable th9) {
                th = th9;
                obj2 = obj;
            }
            i = zzaecVar2.zzk;
            objZzy = objZzc;
            while (i < zzaecVar2.zzl) {
                objZzy = zzaecVar2.zzy(obj2, zzaecVar2.zzj[i], objZzy, zzafkVar4, obj);
                i++;
                zzaecVar2 = this;
            }
            obj3 = obj2;
            if (objZzy != null) {
                zzafkVar4.zzn(obj3, objZzy);
            }
            throw th;
        }
        if (objZzy2 != null) {
            zzafkVar4.zzn(obj2, objZzy2);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzaaz zzaazVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzaazVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final void zzj(Object obj, zzagc zzagcVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        int i4;
        zzaec<T> zzaecVar = this;
        if (zzaecVar.zzh) {
            zzacg zzacgVarZzb = zzaecVar.zzo.zzb(obj);
            if (zzacgVarZzb.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzacgVarZzb.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = zzaecVar.zzc;
        Unsafe unsafe = zzb;
        int i5 = 0;
        int i6 = 1048575;
        int i7 = 0;
        while (i5 < iArr.length) {
            int iZzu = zzaecVar.zzu(i5);
            int[] iArr2 = zzaecVar.zzc;
            int iZzt = zzt(iZzu);
            int i8 = iArr2[i5];
            if (iZzt <= 17) {
                int i9 = iArr2[i5 + 2];
                int i10 = i9 & 1048575;
                if (i10 != i6) {
                    i = 1;
                    i7 = i10 == 1048575 ? 0 : unsafe.getInt(obj, i10);
                    i6 = i10;
                } else {
                    i = 1;
                }
                i2 = i6;
                i3 = i7;
                i4 = i << (i9 >>> 20);
            } else {
                i = 1;
                i2 = i6;
                i3 = i7;
                i4 = 0;
            }
            while (entry != null && zzaecVar.zzo.zza(entry) <= i8) {
                zzaecVar.zzo.zzi(zzagcVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzf(i8, zzafu.zza(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 1:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzo(i8, zzafu.zzb(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 2:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzt(i8, unsafe.getLong(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 3:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzK(i8, unsafe.getLong(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 4:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzr(i8, unsafe.getInt(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 5:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzm(i8, unsafe.getLong(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 6:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzk(i8, unsafe.getInt(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 7:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzb(i8, zzafu.zzw(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 8:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzT(i8, unsafe.getObject(obj, j), zzagcVar);
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 9:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzv(i8, unsafe.getObject(obj, j), zzaecVar.zzx(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 10:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzd(i8, (zzabn) unsafe.getObject(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 11:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzI(i8, unsafe.getInt(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 12:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzi(i8, unsafe.getInt(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 13:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzx(i8, unsafe.getInt(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 14:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzz(i8, unsafe.getLong(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 15:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzB(i8, unsafe.getInt(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 16:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzD(i8, unsafe.getLong(obj, j));
                    }
                    zzaecVar = this;
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 17:
                    if (zzaecVar.zzO(obj, i5, i2, i3, i4)) {
                        zzagcVar.zzq(i8, unsafe.getObject(obj, j), zzaecVar.zzx(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 18:
                    zzaev.zzu(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    zzaev.zzy(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 20:
                    zzaev.zzA(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 21:
                    zzaev.zzG(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 22:
                    zzaev.zzz(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 23:
                    zzaev.zzx(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    zzaev.zzw(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 25:
                    zzaev.zzt(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    int i11 = zzaecVar.zzc[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zzaev.zza;
                    if (list != null && !list.isEmpty()) {
                        zzagcVar.zzH(i11, list);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 27:
                    int i13 = zzaecVar.zzc[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzaet zzaetVarZzx = zzaecVar.zzx(i5);
                    int i14 = zzaev.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            ((zzabx) zzagcVar).zzv(i13, list2.get(i15), zzaetVarZzx);
                        }
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 28:
                    int i16 = zzaecVar.zzc[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zzaev.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzagcVar.zze(i16, list3);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 29:
                    zzaev.zzF(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 30:
                    zzaev.zzv(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 31:
                    zzaev.zzB(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 32:
                    zzaev.zzC(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 33:
                    zzaev.zzD(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 34:
                    zzaev.zzE(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, false);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 35:
                    zzaev.zzu(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 36:
                    zzaev.zzy(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 37:
                    zzaev.zzA(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 38:
                    zzaev.zzG(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 39:
                    zzaev.zzz(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 40:
                    zzaev.zzx(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 41:
                    zzaev.zzw(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 42:
                    zzaev.zzt(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 43:
                    zzaev.zzF(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 44:
                    zzaev.zzv(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 45:
                    zzaev.zzB(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 46:
                    zzaev.zzC(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 47:
                    zzaev.zzD(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 48:
                    zzaev.zzE(zzaecVar.zzc[i5], (List) unsafe.getObject(obj, j), zzagcVar, i);
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 49:
                    int i18 = zzaecVar.zzc[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzaet zzaetVarZzx2 = zzaecVar.zzx(i5);
                    int i19 = zzaev.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            ((zzabx) zzagcVar).zzq(i18, list4.get(i20), zzaetVarZzx2);
                        }
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 51:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzf(i8, zzn(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 52:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzo(i8, zzo(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 53:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzt(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 54:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzK(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 55:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzr(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 56:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzm(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 57:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzk(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 58:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzb(i8, zzS(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 59:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzT(i8, unsafe.getObject(obj, j), zzagcVar);
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 60:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzv(i8, unsafe.getObject(obj, j), zzaecVar.zzx(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 61:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzd(i8, (zzabn) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 62:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzI(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 63:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzi(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 64:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzx(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 65:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzz(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 66:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzB(i8, zzp(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 67:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzD(i8, zzv(obj, j));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                case 68:
                    if (zzaecVar.zzR(obj, i8, i5)) {
                        zzagcVar.zzq(i8, unsafe.getObject(obj, j), zzaecVar.zzx(i5));
                    }
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
                default:
                    i5 += 3;
                    i7 = i3;
                    i6 = i2;
                    entry = entry;
                    break;
            }
        }
        while (entry != null) {
            zzaecVar.zzo.zzi(zzagcVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        zzafk zzafkVar = zzaecVar.zzn;
        zzafkVar.zzq(zzafkVar.zzd(obj), zzagcVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzH;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            long j = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i) || Double.doubleToLongBits(zzafu.zza(obj, j)) != Double.doubleToLongBits(zzafu.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i) || Float.floatToIntBits(zzafu.zzb(obj, j)) != Float.floatToIntBits(zzafu.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i) || zzafu.zzd(obj, j) != zzafu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i) || zzafu.zzd(obj, j) != zzafu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i) || zzafu.zzc(obj, j) != zzafu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i) || zzafu.zzd(obj, j) != zzafu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i) || zzafu.zzc(obj, j) != zzafu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i) || zzafu.zzw(obj, j) != zzafu.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i) || !zzaev.zzH(zzafu.zzf(obj, j), zzafu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i) || !zzaev.zzH(zzafu.zzf(obj, j), zzafu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i) || !zzaev.zzH(zzafu.zzf(obj, j), zzafu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i) || zzafu.zzc(obj, j) != zzafu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i) || zzafu.zzc(obj, j) != zzafu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i) || zzafu.zzc(obj, j) != zzafu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i) || zzafu.zzd(obj, j) != zzafu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i) || zzafu.zzc(obj, j) != zzafu.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i) || zzafu.zzd(obj, j) != zzafu.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i) || !zzaev.zzH(zzafu.zzf(obj, j), zzafu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zZzH = zzaev.zzH(zzafu.zzf(obj, j), zzafu.zzf(obj2, j));
                    break;
                case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                    zZzH = zzaev.zzH(zzafu.zzf(obj, j), zzafu.zzf(obj2, j));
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
                    long jZzr = zzr(i) & 1048575;
                    if (zzafu.zzc(obj, jZzr) != zzafu.zzc(obj2, jZzr) || !zzaev.zzH(zzafu.zzf(obj, j), zzafu.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzH) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzo.zzb(obj).equals(this.zzo.zzb(obj2));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6 A[SYNTHETIC] */
    @Override // com.google.ads.interactivemedia.v3.internal.zzaet
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        List list;
        zzaet zzaetVarZzx;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i4];
            int i8 = iArr2[i7];
            int iZzu = zzu(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i6;
                i2 = i5;
            }
            Object obj2 = obj;
            if ((268435456 & iZzu) != 0 && !zzO(obj2, i7, i, i2, i11)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzO(obj2, i7, i, i2, i11) && !zzP(obj2, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzafu.zzf(obj2, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzaetVarZzx = zzx(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzaetVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzR(obj2, i8, i7) && !zzP(obj2, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzafu.zzf(obj2, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzaetVarZzx = zzx(i7);
                    while (i3 < list.size()) {
                        if (!zzaetVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzadt) zzafu.zzf(obj2, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i4++;
            obj = obj2;
            i6 = i;
            i5 = i2;
        }
        return !this.zzh || this.zzo.zzb(obj).zzj();
    }
}
