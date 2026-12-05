package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fl {
    public final pm a;
    public final int b;
    public final Size c;
    public final e01 d;
    public final List e;
    public final gg0 f;
    public final Range g;

    public fl(pm pmVar, int i, Size size, e01 e01Var, List list, gg0 gg0Var, Range range) {
        if (pmVar == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.a = pmVar;
        this.b = i;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        if (e01Var == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.d = e01Var;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.e = list;
        this.f = gg0Var;
        this.g = range;
    }

    public final boolean equals(Object obj) {
        gg0 gg0Var;
        Range range;
        if (obj == this) {
            return true;
        }
        if (obj instanceof fl) {
            fl flVar = (fl) obj;
            Range range2 = flVar.g;
            gg0 gg0Var2 = flVar.f;
            if (this.a.equals(flVar.a) && this.b == flVar.b && this.c.equals(flVar.c) && this.d.equals(flVar.d) && this.e.equals(flVar.e) && ((gg0Var = this.f) != null ? gg0Var.equals(gg0Var2) : gg0Var2 == null) && ((range = this.g) != null ? range.equals(range2) : range2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        gg0 gg0Var = this.f;
        int iHashCode2 = (iHashCode ^ (gg0Var == null ? 0 : gg0Var.hashCode())) * 1000003;
        Range range = this.g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.a + ", imageFormat=" + this.b + ", size=" + this.c + ", dynamicRange=" + this.d + ", captureTypes=" + this.e + ", implementationOptions=" + this.f + ", targetFrameRate=" + this.g + "}";
    }
}
