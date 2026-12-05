package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ct2 implements h02 {
    public final Object b;

    public ct2(Object obj) {
        j26.c(obj, "Argument must not be null");
        this.b = obj;
    }

    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(h02.a));
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        if (obj instanceof ct2) {
            return this.b.equals(((ct2) obj).b);
        }
        return false;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
