package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tr5 extends zr5 {
    @Override // defpackage.zr5
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.zr5
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // defpackage.zr5
    public final void c(Object obj, long j, boolean z) {
        if (cs5.g) {
            cs5.c(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            cs5.d(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.zr5
    public final void d(Object obj, long j, byte b) {
        if (cs5.g) {
            cs5.c(obj, j, b);
        } else {
            cs5.d(obj, j, b);
        }
    }

    @Override // defpackage.zr5
    public final void e(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.zr5
    public final void f(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.zr5
    public final boolean g(Object obj, long j) {
        return cs5.g ? cs5.m(obj, j) : cs5.n(obj, j);
    }
}
