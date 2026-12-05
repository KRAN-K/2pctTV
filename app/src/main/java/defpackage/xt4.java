package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xt4 extends ka3 {
    public int[] a;
    public int b;

    @Override // defpackage.ka3
    public final Object a() {
        int[] iArrCopyOf = Arrays.copyOf(this.a, this.b);
        xv1.e(iArrCopyOf, "copyOf(...)");
        return new wt4(iArrCopyOf);
    }

    @Override // defpackage.ka3
    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i);
            xv1.e(iArrCopyOf, "copyOf(...)");
            this.a = iArrCopyOf;
        }
    }

    @Override // defpackage.ka3
    public final int d() {
        return this.b;
    }
}
