package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class st4 extends ka3 {
    public byte[] a;
    public int b;

    @Override // defpackage.ka3
    public final Object a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.a, this.b);
        xv1.e(bArrCopyOf, "copyOf(...)");
        return new rt4(bArrCopyOf);
    }

    @Override // defpackage.ka3
    public final void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
            xv1.e(bArrCopyOf, "copyOf(...)");
            this.a = bArrCopyOf;
        }
    }

    @Override // defpackage.ka3
    public final int d() {
        return this.b;
    }
}
