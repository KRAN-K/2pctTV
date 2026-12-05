package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tl {
    public final k54 a;
    public final k54 b;
    public final ArrayList c;

    public tl(k54 k54Var, k54 k54Var2, ArrayList arrayList) {
        if (k54Var == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.a = k54Var;
        if (k54Var2 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.b = k54Var2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tl)) {
            return false;
        }
        tl tlVar = (tl) obj;
        return this.a.equals(tlVar.a) && this.b.equals(tlVar.b) && this.c.equals(tlVar.c);
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "In{primarySurfaceEdge=" + this.a + ", secondarySurfaceEdge=" + this.b + ", outConfigs=" + this.c + "}";
    }
}
