package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h72 implements Cloneable {
    public static final Object V = new Object();
    public boolean R = false;
    public long[] S;
    public Object[] T;
    public int U;

    public h72() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.S = new long[i4];
        this.T = new Object[i4];
    }

    public final void a() {
        int i = this.U;
        Object[] objArr = this.T;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.U = 0;
        this.R = false;
    }

    public final void b() {
        int i = this.U;
        long[] jArr = this.S;
        Object[] objArr = this.T;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != V) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.R = false;
        this.U = i2;
    }

    public final Object c(long j, Long l) {
        Object obj;
        int iC = ex2.c(this.S, this.U, j);
        return (iC < 0 || (obj = this.T[iC]) == V) ? l : obj;
    }

    public final Object clone() {
        try {
            h72 h72Var = (h72) super.clone();
            h72Var.S = (long[]) this.S.clone();
            h72Var.T = (Object[]) this.T.clone();
            return h72Var;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final void e(Object obj, long j) {
        int iC = ex2.c(this.S, this.U, j);
        if (iC >= 0) {
            this.T[iC] = obj;
            return;
        }
        int i = ~iC;
        int i2 = this.U;
        if (i < i2) {
            Object[] objArr = this.T;
            if (objArr[i] == V) {
                this.S[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.R && i2 >= this.S.length) {
            b();
            i = ~ex2.c(this.S, this.U, j);
        }
        int i3 = this.U;
        if (i3 >= this.S.length) {
            int i4 = (i3 + 1) * 8;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 8;
            long[] jArr = new long[i7];
            Object[] objArr2 = new Object[i7];
            long[] jArr2 = this.S;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.T;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.S = jArr;
            this.T = objArr2;
        }
        int i8 = this.U - i;
        if (i8 != 0) {
            long[] jArr3 = this.S;
            int i9 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i9, i8);
            Object[] objArr4 = this.T;
            System.arraycopy(objArr4, i, objArr4, i9, this.U - i);
        }
        this.S[i] = j;
        this.T[i] = obj;
        this.U++;
    }

    public final int g() {
        if (this.R) {
            b();
        }
        return this.U;
    }

    public final Object h(int i) {
        if (this.R) {
            b();
        }
        return this.T[i];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.U * 28);
        sb.append('{');
        for (int i = 0; i < this.U; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            if (this.R) {
                b();
            }
            sb.append(this.S[i]);
            sb.append('=');
            Object objH = h(i);
            if (objH != this) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
