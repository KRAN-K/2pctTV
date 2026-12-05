package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fb1 extends ka3 {
    public float[] a;
    public int b;

    @Override // defpackage.ka3
    public final Object a() {
        float[] fArrCopyOf = Arrays.copyOf(this.a, this.b);
        xv1.e(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @Override // defpackage.ka3
    public final void b(int i) {
        float[] fArr = this.a;
        if (fArr.length < i) {
            int length = fArr.length * 2;
            if (i < length) {
                i = length;
            }
            float[] fArrCopyOf = Arrays.copyOf(fArr, i);
            xv1.e(fArrCopyOf, "copyOf(...)");
            this.a = fArrCopyOf;
        }
    }

    @Override // defpackage.ka3
    public final int d() {
        return this.b;
    }
}
