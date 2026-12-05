package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class en3 extends f1 implements RandomAccess {
    public final Object[] R;
    public final int S;
    public int T;
    public int U;

    public en3(Object[] objArr, int i) {
        this.R = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(cd2.l(i, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i <= objArr.length) {
            this.S = objArr.length;
            this.U = i;
        } else {
            StringBuilder sbL = sc0.l(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbL.append(objArr.length);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
    }

    @Override // defpackage.z
    public final int d() {
        return this.U;
    }

    public final void e(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(cd2.l(i, "n shouldn't be negative but it is ").toString());
        }
        if (i > this.U) {
            StringBuilder sbL = sc0.l(i, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbL.append(this.U);
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        if (i > 0) {
            int i2 = this.T;
            int i3 = this.S;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.R;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.T = i4;
            this.U -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int iD = d();
        if (i < 0 || i >= iD) {
            throw new IndexOutOfBoundsException(t00.k(i, iD, "index: ", ", size: "));
        }
        return this.R[(this.T + i) % this.S];
    }

    @Override // defpackage.f1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new dn3(this);
    }

    @Override // defpackage.z, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // defpackage.z, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        xv1.f(objArr, "array");
        int length = objArr.length;
        int i = this.U;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
            xv1.e(objArr, "copyOf(...)");
        }
        int i2 = this.U;
        int i3 = this.T;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.R;
            if (i5 >= i2 || i3 >= this.S) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
