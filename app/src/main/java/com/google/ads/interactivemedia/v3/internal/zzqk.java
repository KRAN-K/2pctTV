package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzqk<E> extends zzqb<E> implements Set<E> {

    @CheckForNull
    private transient zzqf zza;

    private static zzqk zzh(int i, Object... objArr) {
        if (i == 0) {
            return zzrd.zza;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzri(obj);
        }
        int iZzj = zzj(i);
        Object[] objArr2 = new Object[iZzj];
        int i2 = iZzj - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            zzqv.zza(obj2, i5);
            int iHashCode = obj2.hashCode();
            int iZzb = zzpz.zzb(iHashCode);
            while (true) {
                int i6 = iZzb & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iZzb++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new zzri(obj4);
        }
        if (zzj(i4) < iZzj / 2) {
            return zzh(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new zzrd(objArr, i3, objArr2, i2, i4);
    }

    public static int zzj(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            zzpd.zzd(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static zzqk zzl(Collection collection) {
        if ((collection instanceof zzqk) && !(collection instanceof SortedSet)) {
            zzqk zzqkVar = (zzqk) collection;
            if (!zzqkVar.zzf()) {
                return zzqkVar;
            }
        }
        Object[] array = collection.toArray();
        return zzh(array.length, array);
    }

    public static zzqk zzm(Object obj) {
        return new zzri(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzqk) && zzi() && ((zzqk) obj).zzi() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzrh.zza(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqb
    public zzqf zzd() {
        zzqf zzqfVar = this.zza;
        if (zzqfVar != null) {
            return zzqfVar;
        }
        zzqf zzqfVarZzk = zzk();
        this.zza = zzqfVarZzk;
        return zzqfVarZzk;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqb, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public abstract zzrl iterator();

    public boolean zzi() {
        return false;
    }

    public zzqf zzk() {
        Object[] array = toArray();
        int i = zzqf.zzd;
        return zzqf.zzj(array, array.length);
    }
}
