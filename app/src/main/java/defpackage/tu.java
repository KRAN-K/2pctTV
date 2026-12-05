package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tu extends ka3 {
    public boolean[] a;
    public int b;

    @Override // defpackage.ka3
    public final Object a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.a, this.b);
        xv1.e(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @Override // defpackage.ka3
    public final void b(int i) {
        boolean[] zArr = this.a;
        if (zArr.length < i) {
            int length = zArr.length * 2;
            if (i < length) {
                i = length;
            }
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, i);
            xv1.e(zArrCopyOf, "copyOf(...)");
            this.a = zArrCopyOf;
        }
    }

    @Override // defpackage.ka3
    public final int d() {
        return this.b;
    }
}
