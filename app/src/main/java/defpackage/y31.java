package defpackage;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y31 implements h02 {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final h02 g;
    public final Map h;
    public final lv2 i;
    public int j;

    public y31(Object obj, h02 h02Var, int i, int i2, Map map, Class cls, Class cls2, lv2 lv2Var) {
        j26.c(obj, "Argument must not be null");
        this.b = obj;
        this.g = h02Var;
        this.c = i;
        this.d = i2;
        j26.c(map, "Argument must not be null");
        this.h = map;
        j26.c(cls, "Resource class must not be null");
        this.e = cls;
        j26.c(cls2, "Transcode class must not be null");
        this.f = cls2;
        j26.c(lv2Var, "Argument must not be null");
        this.i = lv2Var;
    }

    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        if (obj instanceof y31) {
            y31 y31Var = (y31) obj;
            if (this.b.equals(y31Var.b) && this.g.equals(y31Var.g) && this.d == y31Var.d && this.c == y31Var.c && this.h.equals(y31Var.h) && this.e.equals(y31Var.e) && this.f.equals(y31Var.f) && this.i.equals(y31Var.i)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = ((((this.g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = this.h.hashCode() + (iHashCode2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.i.b.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
