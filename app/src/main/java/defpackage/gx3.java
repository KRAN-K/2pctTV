package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gx3 {
    public final /* synthetic */ int a;
    public final jx2 b;
    public int c;

    public gx3(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new jx2(8);
                break;
            default:
                this.b = new jx2(8);
                break;
        }
    }

    public final long a(mq0 mq0Var) {
        switch (this.a) {
            case 0:
                jx2 jx2Var = this.b;
                int i = 0;
                mq0Var.j(jx2Var.a, 0, 1, false);
                int i2 = jx2Var.a[0] & 255;
                if (i2 == 0) {
                    return Long.MIN_VALUE;
                }
                int i3 = 128;
                int i4 = 0;
                while ((i2 & i3) == 0) {
                    i3 >>= 1;
                    i4++;
                }
                int i5 = i2 & (~i3);
                mq0Var.j(jx2Var.a, 1, i4, false);
                while (i < i4) {
                    i++;
                    i5 = (jx2Var.a[i] & 255) + (i5 << 8);
                }
                this.c = i4 + 1 + this.c;
                return i5;
            default:
                jx2 jx2Var2 = this.b;
                int i6 = 0;
                mq0Var.j(jx2Var2.a, 0, 1, false);
                int i7 = jx2Var2.a[0] & 255;
                if (i7 == 0) {
                    return Long.MIN_VALUE;
                }
                int i8 = 128;
                int i9 = 0;
                while ((i7 & i8) == 0) {
                    i8 >>= 1;
                    i9++;
                }
                int i10 = i7 & (~i8);
                mq0Var.j(jx2Var2.a, 1, i9, false);
                while (i6 < i9) {
                    i6++;
                    i10 = (jx2Var2.a[i6] & 255) + (i10 << 8);
                }
                this.c = i9 + 1 + this.c;
                return i10;
        }
    }
}
