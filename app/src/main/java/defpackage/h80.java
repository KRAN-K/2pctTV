package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h80 extends ka3 {
    public char[] a;
    public int b;

    @Override // defpackage.ka3
    public final Object a() {
        char[] cArrCopyOf = Arrays.copyOf(this.a, this.b);
        xv1.e(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @Override // defpackage.ka3
    public final void b(int i) {
        char[] cArr = this.a;
        if (cArr.length < i) {
            int length = cArr.length * 2;
            if (i < length) {
                i = length;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i);
            xv1.e(cArrCopyOf, "copyOf(...)");
            this.a = cArrCopyOf;
        }
    }

    @Override // defpackage.ka3
    public final int d() {
        return this.b;
    }
}
