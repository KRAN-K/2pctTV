package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class wt1 extends mt1 implements Set {
    public static final /* synthetic */ int T = 0;
    public transient st1 S;

    public static int k(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static wt1 l(int i, Object... objArr) {
        if (i == 0) {
            return jj3.a0;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new jw3(obj);
        }
        int iK = k(i);
        Object[] objArr2 = new Object[iK];
        int i2 = iK - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                throw new NullPointerException(cd2.l(i5, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iD = xc6.d(iHashCode);
            while (true) {
                int i6 = iD & i2;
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
                iD++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new jw3(obj4);
        }
        if (k(i4) < iK / 2) {
            return l(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new jj3(objArr, i3, objArr2, i2, i4);
    }

    public static wt1 m(Collection collection) {
        if ((collection instanceof wt1) && !(collection instanceof SortedSet)) {
            wt1 wt1Var = (wt1) collection;
            if (!wt1Var.i()) {
                return wt1Var;
            }
        }
        Object[] array = collection.toArray();
        return l(array.length, array);
    }

    @Override // defpackage.mt1
    public st1 d() {
        st1 st1Var = this.S;
        if (st1Var != null) {
            return st1Var;
        }
        st1 st1VarN = n();
        this.S = st1VarN;
        return st1VarN;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof wt1) && (this instanceof jj3) && (((wt1) obj) instanceof jj3) && hashCode() != obj.hashCode()) {
            return false;
        }
        return s66.b(obj, this);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return s66.d(this);
    }

    public st1 n() {
        Object[] array = toArray(mt1.R);
        qt1 qt1Var = st1.S;
        return st1.k(array.length, array);
    }
}
