package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xb6 {
    public static final xb6 b = new xb6(Collections.unmodifiableMap(new HashMap()));
    public final Map a;

    public /* synthetic */ xb6(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xb6) {
            return this.a.equals(((xb6) obj).a);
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
