package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;
import defpackage.t00;
import defpackage.u95;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzyb implements zzuv {
    private final zzvw zza;
    private final zztq zzb;
    private final zzvy zzc;
    private final zzxi zzd;
    private final List zze;

    public zzyb(zzvw zzvwVar, zztq zztqVar, zzvy zzvyVar, zzxi zzxiVar, List list) {
        this.zza = zzvwVar;
        this.zzb = zztqVar;
        this.zzc = zzvyVar;
        this.zzd = zzxiVar;
        this.zze = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ void zzb(Object obj, AccessibleObject accessibleObject) {
        if (true == Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!zzwq.zza(accessibleObject, obj)) {
            throw new zzud(zzaab.zze(accessibleObject, true).concat(" is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:113:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x01cd A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[LOOP:2: B:93:0x019f->B:127:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:0x0123  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    /* JADX WARN: Code duplicated, block: B:73:0x013a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x0150  */
    /* JADX WARN: Code duplicated, block: B:80:0x0164  */
    /* JADX WARN: Code duplicated, block: B:82:0x0170  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    /* JADX WARN: Code duplicated, block: B:85:0x0178 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x0187  */
    /* JADX WARN: Code duplicated, block: B:92:0x019b  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.ads.interactivemedia.v3.internal.zzuu] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [com.google.ads.interactivemedia.v3.internal.zzuu] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.google.ads.interactivemedia.v3.internal.zzuu] */
    private final zzxz zzc(zztx zztxVar, zzaao zzaaoVar, Class cls, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Method method;
        boolean z3;
        zzux zzuxVar;
        String strZza;
        String[] strArrZzb;
        int length;
        List<String> list;
        List listSingletonList;
        zzaao zzaaoVarZzb;
        Class clsZzc;
        boolean z4;
        int modifiers;
        zzuw zzuwVar;
        int i;
        zztx zztxVar2;
        Object objZzb;
        ?? Zza;
        ?? zzyhVar;
        boolean z5;
        zzxv zzxvVar;
        boolean z6;
        boolean z7;
        zzxx zzxxVar;
        zzxx zzxxVar2;
        Method methodZzh;
        if (cls.isInterface()) {
            return zzxz.zza;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        zzaao zzaaoVarZzb2 = zzaaoVar;
        boolean z8 = z;
        Class clsZzc2 = cls;
        while (clsZzc2 != Object.class) {
            Field[] declaredFields = clsZzc2.getDeclaredFields();
            boolean z9 = true;
            boolean z10 = false;
            if (clsZzc2 != cls && declaredFields.length > 0) {
                int iZze = zzwq.zze(this.zze, clsZzc2);
                if (iZze == 4) {
                    throw new zzud(cd2.B("ReflectionAccessFilter does not permit using reflection for ", String.valueOf(clsZzc2), " (supertype of ", String.valueOf(cls), "). Register a TypeAdapter for this type or adjust the access filter."));
                }
                z8 = iZze == 3;
            }
            int length2 = declaredFields.length;
            int i2 = 0;
            while (i2 < length2) {
                Field field = declaredFields[i2];
                boolean zZze = this.zze(field, z9);
                boolean zZze2 = this.zze(field, z10);
                if (zZze) {
                    if (z2) {
                        th = null;
                        method = null;
                        z3 = zZze2;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        z3 = z10 ? 1 : 0;
                        th = null;
                        method = null;
                    } else {
                        th = null;
                        methodZzh = zzaab.zzh(clsZzc2, field);
                        if (!z8) {
                            zzaab.zzi(methodZzh);
                        }
                        if (methodZzh.getAnnotation(zzux.class) == null && field.getAnnotation(zzux.class) == null) {
                            throw new zzud(cd2.p("@SerializedName on ", zzaab.zze(methodZzh, z10), " is not supported"));
                        }
                        z3 = zZze2;
                        method = methodZzh;
                    }
                    if (!z8 && method == null) {
                        zzaab.zzi(field);
                    }
                    Type typeZze = zzvc.zze(zzaaoVarZzb2.zzd(), clsZzc2, field.getGenericType());
                    zzuxVar = (zzux) field.getAnnotation(zzux.class);
                    if (zzuxVar == null) {
                        switch (((Enum) this.zzb).ordinal()) {
                            case 0:
                                listSingletonList = Collections.singletonList(field.getName());
                                break;
                            case 1:
                                throw th;
                            case 2:
                                throw th;
                            case 3:
                                throw th;
                            case 4:
                                throw th;
                            case 5:
                                throw th;
                            case 6:
                                throw th;
                            default:
                                throw th;
                        }
                    } else {
                        strZza = zzuxVar.zza();
                        strArrZzb = zzuxVar.zzb();
                        length = strArrZzb.length;
                        if (length == 0) {
                            listSingletonList = Collections.singletonList(strZza);
                        } else {
                            ArrayList arrayList = new ArrayList(length + 1);
                            arrayList.add(strZza);
                            Collections.addAll(arrayList, strArrZzb);
                            list = arrayList;
                            z10 = false;
                        }
                        String str = (String) list.get(z10 ? 1 : 0);
                        zzaaoVarZzb = zzaao.zzb(typeZze);
                        clsZzc = zzaaoVarZzb.zzc();
                        if (clsZzc == null && clsZzc.isPrimitive()) {
                            z4 = true;
                        } else {
                            z4 = z10 ? 1 : 0;
                        }
                        modifiers = field.getModifiers();
                        if (!Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
                            z10 = true;
                        }
                        zzuwVar = (zzuw) field.getAnnotation(zzuw.class);
                        if (zzuwVar != null) {
                            i = length2;
                            zztxVar2 = zztxVar;
                            objZzb = this.zzd.zzb(this.zza, zztxVar, zzaaoVarZzb, zzuwVar, false);
                        } else {
                            i = length2;
                            zztxVar2 = zztxVar;
                            objZzb = th;
                        }
                        if (objZzb == null) {
                            Zza = zztxVar2.zza(zzaaoVarZzb);
                        } else {
                            Zza = objZzb;
                        }
                        if (zZze || objZzb != null) {
                            zzyhVar = Zza;
                        } else {
                            zzyhVar = new zzyh(zztxVar2, Zza, zzaaoVarZzb.zzd());
                        }
                        z5 = z8;
                        Method method2 = method;
                        z6 = z10 ? 1 : 0;
                        z7 = true;
                        zzxvVar = new zzxv(this, str, field, z5, method2, zzyhVar, Zza, z4, z10);
                        if (z3) {
                            for (String str2 : list) {
                                zzxxVar2 = (zzxx) linkedHashMap.put(str2, zzxvVar);
                                if (zzxxVar2 == null) {
                                    throw zzd(cls, str2, zzxxVar2.zzh, field);
                                }
                            }
                        }
                        if (zZze && (zzxxVar = (zzxx) linkedHashMap2.put(str, zzxvVar)) != null) {
                            throw zzd(cls, str, zzxxVar.zzh, field);
                        }
                    }
                    list = listSingletonList;
                    String str3 = (String) list.get(z10 ? 1 : 0);
                    zzaaoVarZzb = zzaao.zzb(typeZze);
                    clsZzc = zzaaoVarZzb.zzc();
                    if (clsZzc == null) {
                        z4 = z10 ? 1 : 0;
                    } else {
                        z4 = z10 ? 1 : 0;
                    }
                    modifiers = field.getModifiers();
                    if (!Modifier.isStatic(modifiers)) {
                    }
                    zzuwVar = (zzuw) field.getAnnotation(zzuw.class);
                    if (zzuwVar != null) {
                        i = length2;
                        zztxVar2 = zztxVar;
                        objZzb = this.zzd.zzb(this.zza, zztxVar, zzaaoVarZzb, zzuwVar, false);
                    } else {
                        i = length2;
                        zztxVar2 = zztxVar;
                        objZzb = th;
                    }
                    if (objZzb == null) {
                        Zza = zztxVar2.zza(zzaaoVarZzb);
                    } else {
                        Zza = objZzb;
                    }
                    if (zZze) {
                        zzyhVar = Zza;
                    } else {
                        zzyhVar = Zza;
                    }
                    z5 = z8;
                    Method method3 = method;
                    z6 = z10 ? 1 : 0;
                    z7 = true;
                    zzxvVar = new zzxv(this, str3, field, z5, method3, zzyhVar, Zza, z4, z10);
                    if (z3) {
                        while (r1.hasNext()) {
                            zzxxVar2 = (zzxx) linkedHashMap.put(str2, zzxvVar);
                            if (zzxxVar2 == null) {
                                throw zzd(cls, str2, zzxxVar2.zzh, field);
                            }
                        }
                    }
                    if (zZze) {
                        continue;
                    }
                } else if (zZze2) {
                    zZze2 = z9;
                    if (z2) {
                        th = null;
                        method = null;
                        z3 = zZze2;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        z3 = z10 ? 1 : 0;
                        th = null;
                        method = null;
                    } else {
                        th = null;
                        methodZzh = zzaab.zzh(clsZzc2, field);
                        if (!z8) {
                            zzaab.zzi(methodZzh);
                        }
                        if (methodZzh.getAnnotation(zzux.class) == null) {
                        }
                        z3 = zZze2;
                        method = methodZzh;
                    }
                    if (!z8) {
                        zzaab.zzi(field);
                    }
                    Type typeZze2 = zzvc.zze(zzaaoVarZzb2.zzd(), clsZzc2, field.getGenericType());
                    zzuxVar = (zzux) field.getAnnotation(zzux.class);
                    if (zzuxVar == null) {
                        switch (((Enum) this.zzb).ordinal()) {
                            case 0:
                                listSingletonList = Collections.singletonList(field.getName());
                                break;
                            case 1:
                                throw th;
                            case 2:
                                throw th;
                            case 3:
                                throw th;
                            case 4:
                                throw th;
                            case 5:
                                throw th;
                            case 6:
                                throw th;
                            default:
                                throw th;
                        }
                    } else {
                        strZza = zzuxVar.zza();
                        strArrZzb = zzuxVar.zzb();
                        length = strArrZzb.length;
                        if (length == 0) {
                            listSingletonList = Collections.singletonList(strZza);
                        } else {
                            ArrayList arrayList2 = new ArrayList(length + 1);
                            arrayList2.add(strZza);
                            Collections.addAll(arrayList2, strArrZzb);
                            list = arrayList2;
                            z10 = false;
                        }
                        String str4 = (String) list.get(z10 ? 1 : 0);
                        zzaaoVarZzb = zzaao.zzb(typeZze2);
                        clsZzc = zzaaoVarZzb.zzc();
                        if (clsZzc == null) {
                            z4 = z10 ? 1 : 0;
                        } else {
                            z4 = z10 ? 1 : 0;
                        }
                        modifiers = field.getModifiers();
                        if (!Modifier.isStatic(modifiers)) {
                        }
                        zzuwVar = (zzuw) field.getAnnotation(zzuw.class);
                        if (zzuwVar != null) {
                            i = length2;
                            zztxVar2 = zztxVar;
                            objZzb = this.zzd.zzb(this.zza, zztxVar, zzaaoVarZzb, zzuwVar, false);
                        } else {
                            i = length2;
                            zztxVar2 = zztxVar;
                            objZzb = th;
                        }
                        if (objZzb == null) {
                            Zza = zztxVar2.zza(zzaaoVarZzb);
                        } else {
                            Zza = objZzb;
                        }
                        if (zZze) {
                            zzyhVar = Zza;
                        } else {
                            zzyhVar = Zza;
                        }
                        z5 = z8;
                        Method method4 = method;
                        z6 = z10 ? 1 : 0;
                        z7 = true;
                        zzxvVar = new zzxv(this, str4, field, z5, method4, zzyhVar, Zza, z4, z10);
                        if (z3) {
                            while (r1.hasNext()) {
                                zzxxVar2 = (zzxx) linkedHashMap.put(str2, zzxvVar);
                                if (zzxxVar2 == null) {
                                    throw zzd(cls, str2, zzxxVar2.zzh, field);
                                }
                            }
                        }
                        if (zZze) {
                            continue;
                        }
                    }
                    list = listSingletonList;
                    String str5 = (String) list.get(z10 ? 1 : 0);
                    zzaaoVarZzb = zzaao.zzb(typeZze2);
                    clsZzc = zzaaoVarZzb.zzc();
                    if (clsZzc == null) {
                        z4 = z10 ? 1 : 0;
                    } else {
                        z4 = z10 ? 1 : 0;
                    }
                    modifiers = field.getModifiers();
                    if (!Modifier.isStatic(modifiers)) {
                    }
                    zzuwVar = (zzuw) field.getAnnotation(zzuw.class);
                    if (zzuwVar != null) {
                        i = length2;
                        zztxVar2 = zztxVar;
                        objZzb = this.zzd.zzb(this.zza, zztxVar, zzaaoVarZzb, zzuwVar, false);
                    } else {
                        i = length2;
                        zztxVar2 = zztxVar;
                        objZzb = th;
                    }
                    if (objZzb == null) {
                        Zza = zztxVar2.zza(zzaaoVarZzb);
                    } else {
                        Zza = objZzb;
                    }
                    if (zZze) {
                        zzyhVar = Zza;
                    } else {
                        zzyhVar = Zza;
                    }
                    z5 = z8;
                    Method method5 = method;
                    z6 = z10 ? 1 : 0;
                    z7 = true;
                    zzxvVar = new zzxv(this, str5, field, z5, method5, zzyhVar, Zza, z4, z10);
                    if (z3) {
                        while (r1.hasNext()) {
                            zzxxVar2 = (zzxx) linkedHashMap.put(str2, zzxvVar);
                            if (zzxxVar2 == null) {
                                throw zzd(cls, str2, zzxxVar2.zzh, field);
                            }
                        }
                    }
                    if (zZze) {
                        continue;
                    }
                } else {
                    z5 = z8;
                    i = length2;
                    i2 = i2;
                    z7 = z9;
                    z6 = z10 ? 1 : 0;
                }
                i2++;
                this = this;
                z8 = z5;
                z9 = z7;
                z10 = z6;
                length2 = i;
            }
            zzaaoVarZzb2 = zzaao.zzb(zzvc.zze(zzaaoVarZzb2.zzd(), clsZzc2, clsZzc2.getGenericSuperclass()));
            clsZzc2 = zzaaoVarZzb2.zzc();
            z8 = z8;
        }
        return new zzxz(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    private static IllegalArgumentException zzd(Class cls, String str, Field field, Field field2) {
        String name = cls.getName();
        throw new IllegalArgumentException(u95.g(t00.t("Class ", name, " declares multiple JSON fields named '", str, "'; conflict is caused by fields "), zzaab.zzd(field), " and ", zzaab.zzd(field2), "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#duplicate-fields"));
    }

    private final boolean zze(Field field, boolean z) {
        return !this.zzc.zzd(field, z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuv
    public final zzuu zza(zztx zztxVar, zzaao zzaaoVar) {
        Class clsZzc = zzaaoVar.zzc();
        if (!Object.class.isAssignableFrom(clsZzc)) {
            return null;
        }
        if (zzaab.zzj(clsZzc)) {
            return new zzxu(this);
        }
        int iZze = zzwq.zze(this.zze, clsZzc);
        if (iZze == 4) {
            throw new zzud(cd2.p("ReflectionAccessFilter does not permit using reflection for ", String.valueOf(clsZzc), ". Register a TypeAdapter for this type or adjust the access filter."));
        }
        boolean z = iZze == 3;
        return zzaab.zzk(clsZzc) ? new zzya(clsZzc, zzc(zztxVar, zzaaoVar, clsZzc, z, true), z) : new zzxy(this.zza.zza(zzaaoVar), zzc(zztxVar, zzaaoVar, clsZzc, z, false));
    }
}
