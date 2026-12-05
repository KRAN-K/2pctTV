package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dx0 extends ka3 {
    public double[] a;
    public int b;

    @Override // defpackage.ka3
    public final Object a() {
        double[] dArrCopyOf = Arrays.copyOf(this.a, this.b);
        xv1.e(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @Override // defpackage.ka3
    public final void b(int i) {
        double[] dArr = this.a;
        if (dArr.length < i) {
            int length = dArr.length * 2;
            if (i < length) {
                i = length;
            }
            double[] dArrCopyOf = Arrays.copyOf(dArr, i);
            xv1.e(dArrCopyOf, "copyOf(...)");
            this.a = dArrCopyOf;
        }
    }

    @Override // defpackage.ka3
    public final int d() {
        return this.b;
    }
}
