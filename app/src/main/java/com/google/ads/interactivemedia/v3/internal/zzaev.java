package com.google.ads.interactivemedia.v3.internal;

import defpackage.u95;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzaev {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzafk zzc;
    private static final zzafk zzd;

    static {
        Class<?> cls;
        Class<?> cls2;
        zzafk zzafkVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zzafkVar = (zzafk) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        zzc = zzafkVar;
        zzd = new zzafm();
    }

    public static void zzA(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzu(i, list, z);
    }

    public static void zzB(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzy(i, list, z);
    }

    public static void zzC(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzA(i, list, z);
    }

    public static void zzD(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzC(i, list, z);
    }

    public static void zzE(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzE(i, list, z);
    }

    public static void zzF(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzJ(i, list, z);
    }

    public static void zzG(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzL(i, list, z);
    }

    public static boolean zzH(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int zza(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzacr)) {
            int iZzx = 0;
            while (i < size) {
                iZzx += zzabw.zzx(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzx;
        }
        zzacr zzacrVar = (zzacr) list;
        int iZzx2 = 0;
        while (i < size) {
            iZzx2 += zzabw.zzx(zzacrVar.zze(i));
            i++;
        }
        return iZzx2;
    }

    public static int zzb(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzabw.zzw(i << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzabw.zzw(i << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzacr)) {
            int iZzx = 0;
            while (i < size) {
                iZzx += zzabw.zzx(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzx;
        }
        zzacr zzacrVar = (zzacr) list;
        int iZzx2 = 0;
        while (i < size) {
            iZzx2 += zzabw.zzx(zzacrVar.zze(i));
            i++;
        }
        return iZzx2;
    }

    public static int zzg(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzado)) {
            int iZzx = 0;
            while (i < size) {
                iZzx += zzabw.zzx(((Long) list.get(i)).longValue());
                i++;
            }
            return iZzx;
        }
        zzado zzadoVar = (zzado) list;
        int iZzx2 = 0;
        while (i < size) {
            iZzx2 += zzabw.zzx(zzadoVar.zze(i));
            i++;
        }
        return iZzx2;
    }

    public static int zzh(int i, Object obj, zzaet zzaetVar) {
        int i2 = i << 3;
        if (!(obj instanceof zzadf)) {
            return zzabw.zzu((zzadz) obj, zzaetVar) + zzabw.zzw(i2);
        }
        int iZzw = zzabw.zzw(i2);
        int iZza = ((zzadf) obj).zza();
        return u95.a(iZza, iZza, iZzw);
    }

    public static int zzi(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzacr)) {
            int iZzw = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iZzw += zzabw.zzw((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iZzw;
        }
        zzacr zzacrVar = (zzacr) list;
        int iZzw2 = 0;
        while (i < size) {
            int iZze = zzacrVar.zze(i);
            iZzw2 += zzabw.zzw((iZze >> 31) ^ (iZze + iZze));
            i++;
        }
        return iZzw2;
    }

    public static int zzj(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzado)) {
            int iZzx = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZzx += zzabw.zzx((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iZzx;
        }
        zzado zzadoVar = (zzado) list;
        int iZzx2 = 0;
        while (i < size) {
            long jZze = zzadoVar.zze(i);
            iZzx2 += zzabw.zzx((jZze >> 63) ^ (jZze + jZze));
            i++;
        }
        return iZzx2;
    }

    public static int zzk(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzacr)) {
            int iZzw = 0;
            while (i < size) {
                iZzw += zzabw.zzw(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZzw;
        }
        zzacr zzacrVar = (zzacr) list;
        int iZzw2 = 0;
        while (i < size) {
            iZzw2 += zzabw.zzw(zzacrVar.zze(i));
            i++;
        }
        return iZzw2;
    }

    public static int zzl(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzado)) {
            int iZzx = 0;
            while (i < size) {
                iZzx += zzabw.zzx(((Long) list.get(i)).longValue());
                i++;
            }
            return iZzx;
        }
        zzado zzadoVar = (zzado) list;
        int iZzx2 = 0;
        while (i < size) {
            iZzx2 += zzabw.zzx(zzadoVar.zze(i));
            i++;
        }
        return iZzx2;
    }

    public static zzafk zzm() {
        return zzc;
    }

    public static zzafk zzn() {
        return zzd;
    }

    public static Object zzo(Object obj, int i, List list, zzacu zzacuVar, Object obj2, zzafk zzafkVar) {
        if (zzacuVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzacuVar.zza(iIntValue)) {
                    obj2 = zzp(obj, i, iIntValue, obj2, zzafkVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (zzacuVar.zza(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = zzp(obj, i, iIntValue2, obj2, zzafkVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Object zzp(Object obj, int i, int i2, Object obj2, zzafk zzafkVar) {
        if (obj2 == null) {
            obj2 = zzafkVar.zzc(obj);
        }
        zzafkVar.zzl(obj2, i, i2);
        return obj2;
    }

    public static void zzq(zzacc zzaccVar, Object obj, Object obj2) {
        zzacg zzacgVarZzb = zzaccVar.zzb(obj2);
        if (zzacgVarZzb.zza.isEmpty()) {
            return;
        }
        zzaccVar.zzc(obj).zzh(zzacgVarZzb);
    }

    public static void zzr(zzafk zzafkVar, Object obj, Object obj2) {
        zzafkVar.zzo(obj, zzafkVar.zze(zzafkVar.zzd(obj), zzafkVar.zzd(obj2)));
    }

    public static void zzs(Class cls) {
        Class cls2;
        if (!zzacq.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzt(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzc(i, list, z);
    }

    public static void zzu(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzg(i, list, z);
    }

    public static void zzv(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzj(i, list, z);
    }

    public static void zzw(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzl(i, list, z);
    }

    public static void zzx(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzn(i, list, z);
    }

    public static void zzy(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzp(i, list, z);
    }

    public static void zzz(int i, List list, zzagc zzagcVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzagcVar.zzs(i, list, z);
    }
}
