package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class im3 {
    public final float a;
    public final float b;

    public im3(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(im3 im3Var, im3 im3Var2) {
        float f = im3Var.a;
        float f2 = im3Var.b;
        double d = f - im3Var2.a;
        double d2 = f2 - im3Var2.b;
        return (float) Math.sqrt((d2 * d2) + (d * d));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof im3) {
            im3 im3Var = (im3) obj;
            if (this.a == im3Var.a && this.b == im3Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
