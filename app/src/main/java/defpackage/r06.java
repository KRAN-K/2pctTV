package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r06 implements Comparable {
    public final byte[] R;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        r06 r06Var = (r06) obj;
        byte[] bArr = this.R;
        int length = bArr.length;
        int length2 = r06Var.R.length;
        if (length != length2) {
            return length - length2;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            byte b2 = r06Var.R[i];
            if (b != b2) {
                return b - b2;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r06) {
            return Arrays.equals(this.R, ((r06) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.R);
    }

    public final String toString() {
        return z06.b(this.R);
    }
}
