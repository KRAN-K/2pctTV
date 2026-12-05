package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ki0 {
    public final Uri a;
    public final boolean b;

    public ki0(Uri uri, boolean z) {
        this.a = uri;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ki0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        xv1.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        ki0 ki0Var = (ki0) obj;
        return xv1.a(this.a, ki0Var.a) && this.b == ki0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
