package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzaba {
    public static int zza(byte[] bArr, int i, zzaaz zzaazVar) throws zzacz {
        int iZzh = zzh(bArr, i, zzaazVar);
        int i2 = zzaazVar.zza;
        if (i2 < 0) {
            throw zzacz.zzf();
        }
        if (i2 > bArr.length - iZzh) {
            throw zzacz.zzi();
        }
        if (i2 == 0) {
            zzaazVar.zzc = zzabn.zzb;
            return iZzh;
        }
        zzaazVar.zzc = zzabn.zzs(bArr, iZzh, i2);
        return iZzh + i2;
    }

    public static int zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int zzc(zzaet zzaetVar, byte[] bArr, int i, int i2, int i3, zzaaz zzaazVar) throws IOException {
        Object objZze = zzaetVar.zze();
        int iZzl = zzl(objZze, zzaetVar, bArr, i, i2, i3, zzaazVar);
        zzaetVar.zzf(objZze);
        zzaazVar.zzc = objZze;
        return iZzl;
    }

    public static int zzd(zzaet zzaetVar, byte[] bArr, int i, int i2, zzaaz zzaazVar) throws IOException {
        Object objZze = zzaetVar.zze();
        int iZzm = zzm(objZze, zzaetVar, bArr, i, i2, zzaazVar);
        zzaetVar.zzf(objZze);
        zzaazVar.zzc = objZze;
        return iZzm;
    }

    public static int zze(zzaet zzaetVar, int i, byte[] bArr, int i2, int i3, zzacw zzacwVar, zzaaz zzaazVar) throws IOException {
        int iZzd = zzd(zzaetVar, bArr, i2, i3, zzaazVar);
        zzacwVar.add(zzaazVar.zzc);
        while (iZzd < i3) {
            int iZzh = zzh(bArr, iZzd, zzaazVar);
            if (i != zzaazVar.zza) {
                break;
            }
            iZzd = zzd(zzaetVar, bArr, iZzh, i3, zzaazVar);
            zzacwVar.add(zzaazVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i, zzacw zzacwVar, zzaaz zzaazVar) throws IOException {
        zzacr zzacrVar = (zzacr) zzacwVar;
        int iZzh = zzh(bArr, i, zzaazVar);
        int i2 = zzaazVar.zza + iZzh;
        while (iZzh < i2) {
            iZzh = zzh(bArr, iZzh, zzaazVar);
            zzacrVar.zzg(zzaazVar.zza);
        }
        if (iZzh == i2) {
            return iZzh;
        }
        throw zzacz.zzi();
    }

    public static int zzg(int i, byte[] bArr, int i2, int i3, zzafl zzaflVar, zzaaz zzaazVar) throws zzacz {
        if ((i >>> 3) == 0) {
            throw zzacz.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzk = zzk(bArr, i2, zzaazVar);
            zzaflVar.zzj(i, Long.valueOf(zzaazVar.zzb));
            return iZzk;
        }
        if (i4 == 1) {
            zzaflVar.zzj(i, Long.valueOf(zzn(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzh = zzh(bArr, i2, zzaazVar);
            int i5 = zzaazVar.zza;
            if (i5 < 0) {
                throw zzacz.zzf();
            }
            if (i5 > bArr.length - iZzh) {
                throw zzacz.zzi();
            }
            if (i5 == 0) {
                zzaflVar.zzj(i, zzabn.zzb);
            } else {
                zzaflVar.zzj(i, zzabn.zzs(bArr, iZzh, i5));
            }
            return iZzh + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzacz.zzc();
            }
            zzaflVar.zzj(i, Integer.valueOf(zzb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzafl zzaflVarZzf = zzafl.zzf();
        int i7 = 0;
        while (i2 < i3) {
            int iZzh2 = zzh(bArr, i2, zzaazVar);
            i7 = zzaazVar.zza;
            if (i7 == i6) {
                i2 = iZzh2;
                break;
            }
            i2 = zzg(i7, bArr, iZzh2, i3, zzaflVarZzf, zzaazVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzacz.zzg();
        }
        zzaflVar.zzj(i, zzaflVarZzf);
        return i2;
    }

    public static int zzh(byte[] bArr, int i, zzaaz zzaazVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzi(b, bArr, i2, zzaazVar);
        }
        zzaazVar.zza = b;
        return i2;
    }

    public static int zzi(int i, byte[] bArr, int i2, zzaaz zzaazVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzaazVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzaazVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzaazVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzaazVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzaazVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int zzj(int i, byte[] bArr, int i2, int i3, zzacw zzacwVar, zzaaz zzaazVar) {
        zzacr zzacrVar = (zzacr) zzacwVar;
        int iZzh = zzh(bArr, i2, zzaazVar);
        zzacrVar.zzg(zzaazVar.zza);
        while (iZzh < i3) {
            int iZzh2 = zzh(bArr, iZzh, zzaazVar);
            if (i != zzaazVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzaazVar);
            zzacrVar.zzg(zzaazVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i, zzaaz zzaazVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzaazVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzaazVar.zzb = j2;
        return i3;
    }

    public static int zzl(Object obj, zzaet zzaetVar, byte[] bArr, int i, int i2, int i3, zzaaz zzaazVar) throws IOException {
        int iZzc = ((zzaec) zzaetVar).zzc(obj, bArr, i, i2, i3, zzaazVar);
        zzaazVar.zzc = obj;
        return iZzc;
    }

    public static int zzm(Object obj, zzaet zzaetVar, byte[] bArr, int i, int i2, zzaaz zzaazVar) throws IOException {
        int iZzi = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzi = zzi(i3, bArr, iZzi, zzaazVar);
            i3 = zzaazVar.zza;
        }
        int i4 = iZzi;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzacz.zzi();
        }
        int i5 = i4 + i3;
        zzaetVar.zzi(obj, bArr, i4, i5, zzaazVar);
        zzaazVar.zzc = obj;
        return i5;
    }

    public static long zzn(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }
}
