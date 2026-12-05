package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class om0 implements h02 {
    public final h02 b;
    public final h02 c;

    public om0(h02 h02Var, h02 h02Var2) {
        this.b = h02Var;
        this.c = h02Var2;
    }

    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        if (obj instanceof om0) {
            om0 om0Var = (om0) obj;
            if (this.b.equals(om0Var.b) && this.c.equals(om0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }
}
