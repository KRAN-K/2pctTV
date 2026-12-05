package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ql extends zk0 {
    public final Context a;
    public final xb0 b;
    public final xb0 c;
    public final String d;

    public ql(Context context, xb0 xb0Var, xb0 xb0Var2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (xb0Var == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = xb0Var;
        if (xb0Var2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = xb0Var2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zk0) {
            ql qlVar = (ql) ((zk0) obj);
            if (this.a.equals(qlVar.a) && this.b.equals(qlVar.b) && this.c.equals(qlVar.c) && this.d.equals(qlVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return sc0.i(sb, this.d, "}");
    }
}
