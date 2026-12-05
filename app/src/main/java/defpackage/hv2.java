package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hv2 {
    public static final im0 e = new im0(21);
    public final Object a;
    public final gv2 b;
    public final String c;
    public volatile byte[] d;

    public hv2(String str, Object obj, gv2 gv2Var) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.c = str;
        this.a = obj;
        this.b = gv2Var;
    }

    public static hv2 a(Object obj, String str) {
        return new hv2(str, obj, e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hv2) {
            return this.c.equals(((hv2) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return sc0.i(new StringBuilder("Option{key='"), this.c, "'}");
    }
}
