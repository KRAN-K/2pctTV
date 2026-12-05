package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ed5 extends fd5 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ed5(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // defpackage.fd5
    public final double a(Object obj, long j) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(k(obj, j));
    }

    @Override // defpackage.fd5
    public final float b(Object obj, long j) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(j(obj, j));
    }

    @Override // defpackage.fd5
    public final void c(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!gd5.g) {
                    gd5.d(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    gd5.c(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!gd5.g) {
                    gd5.d(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    gd5.c(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.fd5
    public final void d(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!gd5.g) {
                    gd5.d(obj, j, b);
                } else {
                    gd5.c(obj, j, b);
                }
                break;
            default:
                if (!gd5.g) {
                    gd5.d(obj, j, b);
                } else {
                    gd5.c(obj, j, b);
                }
                break;
        }
    }

    @Override // defpackage.fd5
    public final void e(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                o(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.fd5
    public final void f(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                n(j, obj, Float.floatToIntBits(f));
                break;
            default:
                n(j, obj, Float.floatToIntBits(f));
                break;
        }
    }

    @Override // defpackage.fd5
    public final boolean g(Object obj, long j) {
        switch (this.b) {
            case 0:
                return gd5.g ? gd5.j(obj, j) : gd5.k(obj, j);
            default:
                return gd5.g ? gd5.j(obj, j) : gd5.k(obj, j);
        }
    }
}
