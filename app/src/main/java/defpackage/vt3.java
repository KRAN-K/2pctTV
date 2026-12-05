package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vt3 {
    public static final String b;
    public static final String c;
    public final wt3 a;

    static {
        uc2.a("media3.session");
        int i = lw4.a;
        b = Integer.toString(0, 36);
        c = Integer.toString(1, 36);
    }

    public vt3(int i, String str, yi2 yi2Var) {
        Bundle bundle = Bundle.EMPTY;
        this.a = new wt3(i, str, yi2Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vt3) {
            return this.a.equals(((vt3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
