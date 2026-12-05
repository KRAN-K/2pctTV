package defpackage;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c73 {
    public static final c73 d;
    public final String a;
    public final b73 b;
    public final Object c;

    static {
        d = lw4.a < 31 ? new c73("") : new c73(b73.b, "");
    }

    public c73(String str) {
        r26.g(lw4.a < 31);
        this.a = str;
        this.b = null;
        this.c = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c73)) {
            return false;
        }
        c73 c73Var = (c73) obj;
        return Objects.equals(this.a, c73Var.a) && Objects.equals(this.b, c73Var.b) && Objects.equals(this.c, c73Var.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public c73(LogSessionId logSessionId, String str) {
        this(new b73(logSessionId), str);
    }

    public c73(b73 b73Var, String str) {
        this.b = b73Var;
        this.a = str;
        this.c = new Object();
    }
}
