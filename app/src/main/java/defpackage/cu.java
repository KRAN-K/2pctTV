package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cu implements Cloneable {
    public static final int[] T = new int[0];
    public int S = 0;
    public int[] R = T;

    public final void a(boolean z) {
        c(this.S + 1);
        if (z) {
            int[] iArr = this.R;
            int i = this.S;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.S++;
    }

    public final void b(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i3 = this.S;
        c(i3 + i2);
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            if (((1 << i4) & i) != 0) {
                int[] iArr = this.R;
                int i5 = i3 / 32;
                iArr[i5] = iArr[i5] | (1 << (i3 & 31));
            }
            i3++;
        }
        this.S = i3;
    }

    public final void c(int i) {
        if (i > this.R.length * 32) {
            int[] iArr = new int[(((int) Math.ceil(i / 0.75f)) + 31) / 32];
            int[] iArr2 = this.R;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.R = iArr;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.R.clone();
        int i = this.S;
        cu cuVar = new cu();
        cuVar.R = iArr;
        cuVar.S = i;
        return cuVar;
    }

    public final boolean e(int i) {
        return ((1 << (i & 31)) & this.R[i / 32]) != 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cu)) {
            return false;
        }
        cu cuVar = (cu) obj;
        return this.S == cuVar.S && Arrays.equals(this.R, cuVar.R);
    }

    public final int g() {
        return (this.S + 7) / 8;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.R) + (this.S * 31);
    }

    public final String toString() {
        int i = this.S;
        StringBuilder sb = new StringBuilder((i / 8) + i + 1);
        for (int i2 = 0; i2 < this.S; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(e(i2) ? 'X' : '.');
        }
        return sb.toString();
    }
}
