package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fc2 {
    public static final String b;
    public final Uri a;

    static {
        int i = lw4.a;
        b = Integer.toString(0, 36);
    }

    public fc2(qd1 qd1Var) {
        this.a = (Uri) qd1Var.S;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc2) || !this.a.equals(((fc2) obj).a)) {
            return false;
        }
        int i = lw4.a;
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
