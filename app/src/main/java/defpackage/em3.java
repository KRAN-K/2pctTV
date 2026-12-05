package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class em3 implements Serializable {
    public final Object R;

    public static final Throwable a(Object obj) {
        if (obj instanceof dm3) {
            return ((dm3) obj).R;
        }
        return null;
    }

    public static final boolean b(Object obj) {
        return obj instanceof dm3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof em3) {
            return xv1.a(this.R, ((em3) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.R;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.R;
        if (obj instanceof dm3) {
            return obj.toString();
        }
        return "Success(" + obj + ')';
    }
}
