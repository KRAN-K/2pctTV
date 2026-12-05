package com.google.ads.interactivemedia.v3.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzpy extends AbstractMap implements Serializable, zzpl {
    transient Object[] zza;
    transient Object[] zzb;
    transient int zzc;
    transient int zzd;
    private transient int[] zze;
    private transient int[] zzf;
    private transient int[] zzg;
    private transient int[] zzh;
    private transient int zzi;
    private transient int zzj;
    private transient int[] zzk;
    private transient int[] zzl;
    private transient Set zzm;
    private transient Set zzn;
    private transient Set zzo;

    @CheckForNull
    private transient zzpl zzp;

    private zzpy(int i) {
        int iZza = zzpz.zza(2, 1.0d);
        this.zzc = 0;
        this.zza = new Object[2];
        this.zzb = new Object[2];
        this.zze = zzy(iZza);
        this.zzf = zzy(iZza);
        this.zzg = zzy(2);
        this.zzh = zzy(2);
        this.zzi = -2;
        this.zzj = -2;
        this.zzk = zzy(2);
        this.zzl = zzy(2);
    }

    public static zzpy zzf(int i) {
        return new zzpy(2);
    }

    private final int zzo(int i) {
        return i & (this.zze.length - 1);
    }

    private final void zzp(int i, int i2) {
        zzpd.zzc(i != -1);
        int iZzo = zzo(i2);
        int[] iArr = this.zze;
        int i3 = iArr[iZzo];
        if (i3 == i) {
            int[] iArr2 = this.zzg;
            iArr[iZzo] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.zzg[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key ".concat(String.valueOf(this.zza[i])));
            }
            if (i3 == i) {
                int[] iArr3 = this.zzg;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.zzg[i3];
        }
    }

    private final void zzq(int i, int i2) {
        zzpd.zzc(i != -1);
        int iZzo = zzo(i2);
        int[] iArr = this.zzf;
        int i3 = iArr[iZzo];
        if (i3 == i) {
            int[] iArr2 = this.zzh;
            iArr[iZzo] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.zzh[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value ".concat(String.valueOf(this.zzb[i])));
            }
            if (i3 == i) {
                int[] iArr3 = this.zzh;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.zzh[i3];
        }
    }

    private final void zzr(int i) {
        int length = this.zzg.length;
        if (length < i) {
            int iZza = zzqa.zza(length, i);
            this.zza = Arrays.copyOf(this.zza, iZza);
            this.zzb = Arrays.copyOf(this.zzb, iZza);
            this.zzg = zzz(this.zzg, iZza);
            this.zzh = zzz(this.zzh, iZza);
            this.zzk = zzz(this.zzk, iZza);
            this.zzl = zzz(this.zzl, iZza);
        }
        if (this.zze.length < i) {
            int iZza2 = zzpz.zza(i, 1.0d);
            this.zze = zzy(iZza2);
            this.zzf = zzy(iZza2);
            for (int i2 = 0; i2 < this.zzc; i2++) {
                int iZzo = zzo(zzpz.zzc(this.zza[i2]));
                int[] iArr = this.zzg;
                int[] iArr2 = this.zze;
                iArr[i2] = iArr2[iZzo];
                iArr2[iZzo] = i2;
                int iZzo2 = zzo(zzpz.zzc(this.zzb[i2]));
                int[] iArr3 = this.zzh;
                int[] iArr4 = this.zzf;
                iArr3[i2] = iArr4[iZzo2];
                iArr4[iZzo2] = i2;
            }
        }
    }

    private final void zzs(int i, int i2) {
        zzpd.zzc(i != -1);
        int iZzo = zzo(i2);
        int[] iArr = this.zzg;
        int[] iArr2 = this.zze;
        iArr[i] = iArr2[iZzo];
        iArr2[iZzo] = i;
    }

    private final void zzt(int i, int i2) {
        zzpd.zzc(i != -1);
        int iZzo = zzo(i2);
        int[] iArr = this.zzh;
        int[] iArr2 = this.zzf;
        iArr[i] = iArr2[iZzo];
        iArr2[iZzo] = i;
    }

    private final void zzu(int i, int i2, int i3) {
        int i4;
        int i5;
        zzpd.zzc(i != -1);
        zzp(i, i2);
        zzq(i, i3);
        zzx(this.zzk[i], this.zzl[i]);
        int i6 = this.zzc - 1;
        if (i6 != i) {
            int i7 = this.zzk[i6];
            int i8 = this.zzl[i6];
            zzx(i7, i);
            zzx(i, i8);
            Object[] objArr = this.zza;
            Object obj = objArr[i6];
            Object[] objArr2 = this.zzb;
            Object obj2 = objArr2[i6];
            objArr[i] = obj;
            objArr2[i] = obj2;
            int iZzo = zzo(zzpz.zzc(obj));
            int[] iArr = this.zze;
            int i9 = iArr[iZzo];
            if (i9 == i6) {
                iArr[iZzo] = i;
            } else {
                int i10 = this.zzg[i9];
                while (true) {
                    i4 = i9;
                    i9 = i10;
                    if (i9 == i6) {
                        break;
                    } else {
                        i10 = this.zzg[i9];
                    }
                }
                this.zzg[i4] = i;
            }
            int[] iArr2 = this.zzg;
            iArr2[i] = iArr2[i6];
            iArr2[i6] = -1;
            int iZzo2 = zzo(zzpz.zzc(obj2));
            int[] iArr3 = this.zzf;
            int i11 = iArr3[iZzo2];
            if (i11 == i6) {
                iArr3[iZzo2] = i;
            } else {
                int i12 = this.zzh[i11];
                while (true) {
                    i5 = i11;
                    i11 = i12;
                    if (i11 == i6) {
                        break;
                    } else {
                        i12 = this.zzh[i11];
                    }
                }
                this.zzh[i5] = i;
            }
            int[] iArr4 = this.zzh;
            iArr4[i] = iArr4[i6];
            iArr4[i6] = -1;
        }
        Object[] objArr3 = this.zza;
        int i13 = this.zzc - 1;
        objArr3[i13] = null;
        this.zzb[i13] = null;
        this.zzc = i13;
        this.zzd++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzv(int i, Object obj, boolean z) {
        zzpd.zzc(i != -1);
        int iZzc = zzc(obj, zzpz.zzc(obj));
        int i2 = this.zzj;
        if (iZzc != -1) {
            throw new IllegalArgumentException("Key already present in map: ".concat(String.valueOf(obj)));
        }
        if (i2 == i) {
            i2 = this.zzk[i];
        } else if (i2 == this.zzc) {
            i2 = iZzc;
        }
        if (i == -2) {
            iZzc = this.zzl[-2];
        } else if (this.zzc != -2) {
            iZzc = -2;
        }
        zzx(this.zzk[i], this.zzl[i]);
        zzp(i, zzpz.zzc(this.zza[i]));
        this.zza[i] = obj;
        zzs(i, zzpz.zzc(obj));
        zzx(i2, i);
        zzx(i, iZzc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzw(int i, Object obj, boolean z) {
        zzpd.zzc(i != -1);
        int iZzc = zzpz.zzc(obj);
        if (zzd(obj, iZzc) != -1) {
            throw new IllegalArgumentException("Value already present in map: ".concat(String.valueOf(obj)));
        }
        zzq(i, zzpz.zzc(this.zzb[i]));
        this.zzb[i] = obj;
        zzt(i, iZzc);
    }

    private final void zzx(int i, int i2) {
        if (i == -2) {
            this.zzi = i2;
        } else {
            this.zzl[i] = i2;
        }
        if (i2 == -2) {
            this.zzj = i;
        } else {
            this.zzk[i2] = i;
        }
    }

    private static int[] zzy(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private static int[] zzz(int[] iArr, int i) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        Arrays.fill(iArrCopyOf, length, i, -1);
        return iArrCopyOf;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.zza, 0, this.zzc, (Object) null);
        Arrays.fill(this.zzb, 0, this.zzc, (Object) null);
        Arrays.fill(this.zze, -1);
        Arrays.fill(this.zzf, -1);
        Arrays.fill(this.zzg, 0, this.zzc, -1);
        Arrays.fill(this.zzh, 0, this.zzc, -1);
        Arrays.fill(this.zzk, 0, this.zzc, -1);
        Arrays.fill(this.zzl, 0, this.zzc, -1);
        this.zzc = 0;
        this.zzi = -2;
        this.zzj = -2;
        this.zzd++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        return zzc(obj, zzpz.zzc(obj)) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        return zzd(obj, zzpz.zzc(obj)) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zzo;
        if (set != null) {
            return set;
        }
        zzpr zzprVar = new zzpr(this);
        this.zzo = zzprVar;
        return zzprVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object obj) {
        int iZzc = zzc(obj, zzpz.zzc(obj));
        if (iZzc == -1) {
            return null;
        }
        return this.zzb[iZzc];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.zzm;
        if (set != null) {
            return set;
        }
        zzpu zzpuVar = new zzpu(this);
        this.zzm = zzpuVar;
        return zzpuVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object put(Object obj, Object obj2) {
        return zzg(obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object remove(@CheckForNull Object obj) {
        int iZzc = zzpz.zzc(obj);
        int iZzc2 = zzc(obj, iZzc);
        if (iZzc2 == -1) {
            return null;
        }
        Object obj2 = this.zzb[iZzc2];
        zzl(iZzc2, iZzc);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzc;
    }

    public final int zzb(@CheckForNull Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[zzo(i)];
        while (i2 != -1) {
            if (zzox.zza(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }

    public final int zzc(@CheckForNull Object obj, int i) {
        return zzb(obj, i, this.zze, this.zzg, this.zza);
    }

    public final int zzd(@CheckForNull Object obj, int i) {
        return zzb(obj, i, this.zzf, this.zzh, this.zzb);
    }

    public final zzpl zze() {
        zzpl zzplVar = this.zzp;
        if (zzplVar != null) {
            return zzplVar;
        }
        zzps zzpsVar = new zzps(this);
        this.zzp = zzpsVar;
        return zzpsVar;
    }

    @CheckForNull
    public final Object zzg(Object obj, Object obj2, boolean z) {
        int iZzc = zzpz.zzc(obj);
        int iZzc2 = zzc(obj, iZzc);
        if (iZzc2 != -1) {
            Object obj3 = this.zzb[iZzc2];
            if (zzox.zza(obj3, obj2)) {
                return obj2;
            }
            zzw(iZzc2, obj2, false);
            return obj3;
        }
        int iZzc3 = zzpz.zzc(obj2);
        zzpd.zze(zzd(obj2, iZzc3) == -1, "Value already present: %s", obj2);
        zzr(this.zzc + 1);
        Object[] objArr = this.zza;
        int i = this.zzc;
        objArr[i] = obj;
        this.zzb[i] = obj2;
        zzs(i, iZzc);
        zzt(this.zzc, iZzc3);
        zzx(this.zzj, this.zzc);
        zzx(this.zzc, -2);
        this.zzc++;
        this.zzd++;
        return null;
    }

    @CheckForNull
    public final Object zzh(Object obj, Object obj2, boolean z) {
        int iZzc = zzpz.zzc(obj);
        int iZzd = zzd(obj, iZzc);
        if (iZzd != -1) {
            Object obj3 = this.zza[iZzd];
            if (zzox.zza(obj3, obj2)) {
                return obj2;
            }
            zzv(iZzd, obj2, false);
            return obj3;
        }
        int i = this.zzj;
        int iZzc2 = zzpz.zzc(obj2);
        zzpd.zze(zzc(obj2, iZzc2) == -1, "Key already present: %s", obj2);
        zzr(this.zzc + 1);
        Object[] objArr = this.zza;
        int i2 = this.zzc;
        objArr[i2] = obj2;
        this.zzb[i2] = obj;
        zzs(i2, iZzc2);
        zzt(this.zzc, iZzc);
        int i3 = i == -2 ? this.zzi : this.zzl[i];
        zzx(i, this.zzc);
        zzx(this.zzc, i3);
        this.zzc++;
        this.zzd++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final Set values() {
        Set set = this.zzn;
        if (set != null) {
            return set;
        }
        zzpv zzpvVar = new zzpv(this);
        this.zzn = zzpvVar;
        return zzpvVar;
    }

    public final void zzl(int i, int i2) {
        zzu(i, i2, zzpz.zzc(this.zzb[i]));
    }

    public final void zzm(int i, int i2) {
        zzu(i, zzpz.zzc(this.zza[i]), i2);
    }
}
