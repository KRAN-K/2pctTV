package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hu4 extends ka3 {
    public short[] a;
    public int b;

    @Override // defpackage.ka3
    public final Object a() {
        short[] sArrCopyOf = Arrays.copyOf(this.a, this.b);
        xv1.e(sArrCopyOf, "copyOf(...)");
        return new gu4(sArrCopyOf);
    }

    @Override // defpackage.ka3
    public final void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i);
            xv1.e(sArrCopyOf, "copyOf(...)");
            this.a = sArrCopyOf;
        }
    }

    @Override // defpackage.ka3
    public final int d() {
        return this.b;
    }
}
