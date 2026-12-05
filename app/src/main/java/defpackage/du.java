package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class du implements Cloneable {
    public int R;
    public int S;
    public int T;
    public int[] U;

    public du(int i, int i2) {
        if (i < 1 || i2 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.R = i;
        this.S = i2;
        int i3 = (i + 31) / 32;
        this.T = i3;
        this.U = new int[i3 * i2];
    }

    public final void a(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.T);
        int[] iArr = this.U;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    public final boolean b(int i, int i2) {
        return ((this.U[(i / 32) + (i2 * this.T)] >>> (i & 31)) & 1) != 0;
    }

    public final void c(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.T);
        int[] iArr = this.U;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public final Object clone() {
        int i = this.R;
        int i2 = this.S;
        int i3 = this.T;
        int[] iArr = (int[]) this.U.clone();
        du duVar = new du();
        duVar.R = i;
        duVar.S = i2;
        duVar.T = i3;
        duVar.U = iArr;
        return duVar;
    }

    public final void e(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i4 < 1 || i3 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.S || i5 > this.R) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i2 < i6) {
            int i7 = this.T * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.U;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof du)) {
            return false;
        }
        du duVar = (du) obj;
        return this.R == duVar.R && this.S == duVar.S && this.T == duVar.T && Arrays.equals(this.U, duVar.U);
    }

    public final int hashCode() {
        int i = this.R;
        return Arrays.hashCode(this.U) + (((((((i * 31) + i) * 31) + this.S) * 31) + this.T) * 31);
    }

    public final String toString() {
        int i = this.S;
        int i2 = this.R;
        StringBuilder sb = new StringBuilder((i2 + 1) * i);
        for (int i3 = 0; i3 < i; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                sb.append(b(i4, i3) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
