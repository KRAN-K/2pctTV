package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cu4 extends ka3 {
    public long[] a;
    public int b;

    @Override // defpackage.ka3
    public final Object a() {
        long[] jArrCopyOf = Arrays.copyOf(this.a, this.b);
        xv1.e(jArrCopyOf, "copyOf(...)");
        return new bu4(jArrCopyOf);
    }

    @Override // defpackage.ka3
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i);
            xv1.e(jArrCopyOf, "copyOf(...)");
            this.a = jArrCopyOf;
        }
    }

    @Override // defpackage.ka3
    public final int d() {
        return this.b;
    }
}
