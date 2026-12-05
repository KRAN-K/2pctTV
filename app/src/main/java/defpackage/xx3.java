package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xx3 implements Cloneable {
    public static final Object U = new Object();
    public int[] R;
    public Object[] S;
    public int T;

    public xx3() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.R = new int[i4];
        this.S = new Object[i4];
    }

    public final void a(int i, Object obj) {
        int i2 = this.T;
        if (i2 != 0 && i <= this.R[i2 - 1]) {
            c(i, obj);
            return;
        }
        if (i2 >= this.R.length) {
            int i3 = (i2 + 1) * 4;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 4;
            int[] iArr = new int[i6];
            Object[] objArr = new Object[i6];
            int[] iArr2 = this.R;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.S;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.R = iArr;
            this.S = objArr;
        }
        this.R[i2] = i;
        this.S[i2] = obj;
        this.T = i2 + 1;
    }

    public final Object b(int i, Integer num) {
        Object obj;
        int iB = ex2.b(this.T, i, this.R);
        return (iB < 0 || (obj = this.S[iB]) == U) ? num : obj;
    }

    public final void c(int i, Object obj) {
        int iB = ex2.b(this.T, i, this.R);
        if (iB >= 0) {
            this.S[iB] = obj;
            return;
        }
        int i2 = ~iB;
        int i3 = this.T;
        if (i2 < i3) {
            Object[] objArr = this.S;
            if (objArr[i2] == U) {
                this.R[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.R.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            int[] iArr = new int[i7];
            Object[] objArr2 = new Object[i7];
            int[] iArr2 = this.R;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.S;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.R = iArr;
            this.S = objArr2;
        }
        int i8 = this.T - i2;
        if (i8 != 0) {
            int[] iArr3 = this.R;
            int i9 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i9, i8);
            Object[] objArr4 = this.S;
            System.arraycopy(objArr4, i2, objArr4, i9, this.T - i2);
        }
        this.R[i2] = i;
        this.S[i2] = obj;
        this.T++;
    }

    public final Object clone() {
        try {
            xx3 xx3Var = (xx3) super.clone();
            xx3Var.R = (int[]) this.R.clone();
            xx3Var.S = (Object[]) this.S.clone();
            return xx3Var;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final String toString() {
        int i = this.T;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.T; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(this.R[i2]);
            sb.append('=');
            Object obj = this.S[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
