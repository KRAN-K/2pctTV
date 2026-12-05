package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dm3 implements Serializable {
    public final Throwable R;

    public dm3(Throwable th) {
        xv1.f(th, "exception");
        this.R = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dm3) {
            return xv1.a(this.R, ((dm3) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return this.R.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.R + ')';
    }
}
