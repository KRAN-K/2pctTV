package com.google.ads.interactivemedia.v3.internal;

import defpackage.u95;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzafl {
    private static final zzafl zza = new zzafl(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzafl(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzafl zzc() {
        return zza;
    }

    public static zzafl zze(zzafl zzaflVar, zzafl zzaflVar2) {
        int i = zzaflVar.zzb + zzaflVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzaflVar.zzc, i);
        System.arraycopy(zzaflVar2.zzc, 0, iArrCopyOf, zzaflVar.zzb, zzaflVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzaflVar.zzd, i);
        System.arraycopy(zzaflVar2.zzd, 0, objArrCopyOf, zzaflVar.zzb, zzaflVar2.zzb);
        return new zzafl(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzafl zzf() {
        return new zzafl(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzafl)) {
            return false;
        }
        zzafl zzaflVar = (zzafl) obj;
        int i = this.zzb;
        if (i == zzaflVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzaflVar.zzc;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzaflVar.zzd;
            int i3 = this.zzb;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int zza() {
        int iZzw;
        int iZzx;
        int iZzw2;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzw3 = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        zzabn zzabnVar = (zzabn) this.zzd[i2];
                        int iZzw4 = zzabw.zzw(i6);
                        int iZzd = zzabnVar.zzd();
                        iZzw3 = zzabw.zzw(iZzd) + iZzd + iZzw4 + iZzw3;
                    } else if (i5 == 3) {
                        int iZzw5 = zzabw.zzw(i4 << 3);
                        iZzw = iZzw5 + iZzw5;
                        iZzx = ((zzafl) this.zzd[i2]).zza();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(zzacz.zza());
                        }
                        ((Integer) this.zzd[i2]).getClass();
                        iZzw2 = zzabw.zzw(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.zzd[i2]).getClass();
                    iZzw2 = zzabw.zzw(i4 << 3) + 8;
                }
                iZzw3 = iZzw2 + iZzw3;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.zzd[i2]).longValue();
                iZzw = zzabw.zzw(i7);
                iZzx = zzabw.zzx(jLongValue);
            }
            iZzw3 = iZzx + iZzw + iZzw3;
        }
        this.zze = iZzw3;
        return iZzw3;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            int i3 = this.zzc[i2] >>> 3;
            zzabn zzabnVar = (zzabn) this.zzd[i2];
            int iZzw = zzabw.zzw(8);
            int iZzw2 = zzabw.zzw(i3) + zzabw.zzw(16);
            int iZzw3 = zzabw.zzw(24);
            int iZzd = zzabnVar.zzd();
            iA += iZzw + iZzw + iZzw2 + u95.a(iZzd, iZzd, iZzw3);
        }
        this.zze = iA;
        return iA;
    }

    public final zzafl zzd(zzafl zzaflVar) {
        if (zzaflVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzaflVar.zzb;
        zzm(i);
        System.arraycopy(zzaflVar.zzc, 0, this.zzc, this.zzb, zzaflVar.zzb);
        System.arraycopy(zzaflVar.zzd, 0, this.zzd, this.zzb, zzaflVar.zzb);
        this.zzb = i;
        return this;
    }

    public final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzaeb.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    public final void zzj(int i, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    public final void zzk(zzagc zzagcVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzagcVar.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzagc zzagcVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzagcVar.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzagcVar.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzagcVar.zzd(i4, (zzabn) obj);
                } else if (i3 == 3) {
                    zzagcVar.zzF(i4);
                    ((zzafl) obj).zzl(zzagcVar);
                    zzagcVar.zzh(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(zzacz.zza());
                    }
                    zzagcVar.zzk(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    private zzafl() {
        this(0, new int[8], new Object[8], true);
    }
}
