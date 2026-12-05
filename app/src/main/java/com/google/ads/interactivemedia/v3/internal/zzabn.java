package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;
import defpackage.sc0;
import defpackage.t00;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzabn implements Iterable, Serializable {
    private static final Comparator zza;
    public static final zzabn zzb = new zzabk(zzacx.zzd);
    private static final zzabm zzd;
    private int zzc = 0;

    static {
        int i = zzaay.zza;
        zzd = new zzabm(null);
        zza = new zzabe();
    }

    private static zzabn zzc(Iterator it, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(t00.o("length (", i, ") must be >= 1"));
        }
        if (i == 1) {
            return (zzabn) it.next();
        }
        int i2 = i >>> 1;
        zzabn zzabnVarZzc = zzc(it, i2);
        zzabn zzabnVarZzc2 = zzc(it, i - i2);
        if (Integer.MAX_VALUE - zzabnVarZzc.zzd() >= zzabnVarZzc2.zzd()) {
            return zzaes.zzz(zzabnVarZzc, zzabnVarZzc2);
        }
        throw new IllegalArgumentException(t00.k(zzabnVarZzc.zzd(), zzabnVarZzc2.zzd(), "ByteString would be too long: ", "+"));
    }

    public static int zzp(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(t00.o("Beginning index: ", i, " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(t00.k(i2, i3, "End index: ", " >= "));
    }

    public static zzabn zzs(byte[] bArr, int i, int i2) {
        zzp(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new zzabk(bArr2);
    }

    public static zzabn zzt(InputStream inputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        int iMin = 256;
        while (true) {
            byte[] bArr = new byte[iMin];
            int i = 0;
            while (i < iMin) {
                int i2 = inputStream.read(bArr, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            zzabn zzabnVarZzs = i == 0 ? null : zzs(bArr, 0, i);
            if (zzabnVarZzs == null) {
                break;
            }
            arrayList.add(zzabnVarZzs);
            iMin = Math.min(iMin + iMin, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? zzb : zzc(arrayList.iterator(), size);
    }

    public static void zzv(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i >= 0) {
                throw new ArrayIndexOutOfBoundsException(t00.k(i, i2, "Index > length: ", ", "));
            }
            throw new ArrayIndexOutOfBoundsException(cd2.l(i, "Index < 0: "));
        }
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzi = this.zzc;
        if (iZzi == 0) {
            int iZzd = zzd();
            iZzi = zzi(iZzd, 0, iZzd);
            if (iZzi == 0) {
                iZzi = 1;
            }
            this.zzc = iZzi;
        }
        return iZzi;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        return sc0.i(sc0.m("<ByteString@", Integer.toHexString(System.identityHashCode(this)), " size=", " contents=\"", zzd()), zzd() <= 50 ? zzafi.zza(this) : zzafi.zza(zzk(0, 47)).concat("..."), "\">");
    }

    public abstract byte zza(int i);

    public abstract byte zzb(int i);

    public abstract int zzd();

    public abstract void zze(byte[] bArr, int i, int i2, int i3);

    public abstract int zzf();

    public abstract boolean zzh();

    public abstract int zzi(int i, int i2, int i3);

    public abstract int zzj(int i, int i2, int i3);

    public abstract zzabn zzk(int i, int i2);

    public abstract zzabr zzl();

    public abstract String zzm(Charset charset);

    public abstract void zzn(zzabc zzabcVar) throws IOException;

    public abstract boolean zzo();

    public final int zzq() {
        return this.zzc;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public zzabh iterator() {
        return new zzabd(this);
    }

    public final String zzu(Charset charset) {
        return zzd() == 0 ? "" : zzm(charset);
    }

    @Deprecated
    public final void zzw(byte[] bArr, int i, int i2, int i3) {
        zzp(0, i3, zzd());
        zzp(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            zze(bArr, 0, i2, i3);
        }
    }

    public final byte[] zzx() {
        int iZzd = zzd();
        if (iZzd == 0) {
            return zzacx.zzd;
        }
        byte[] bArr = new byte[iZzd];
        zze(bArr, 0, 0, iZzd);
        return bArr;
    }
}
