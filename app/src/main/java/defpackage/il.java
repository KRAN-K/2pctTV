package defpackage;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class il {
    public final String a;
    public final Class b;
    public final it3 c;
    public final xv4 d;
    public final Size e;
    public final nm f;
    public final List g;

    public il(String str, Class cls, it3 it3Var, xv4 xv4Var, Size size, nm nmVar, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.a = str;
        this.b = cls;
        if (it3Var == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.c = it3Var;
        if (xv4Var == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.d = xv4Var;
        this.e = size;
        this.f = nmVar;
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        Size size;
        nm nmVar;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof il) {
            il ilVar = (il) obj;
            List list2 = ilVar.g;
            nm nmVar2 = ilVar.f;
            Size size2 = ilVar.e;
            if (this.a.equals(ilVar.a) && this.b.equals(ilVar.b) && this.c.equals(ilVar.c) && this.d.equals(ilVar.d) && ((size = this.e) != null ? size.equals(size2) : size2 == null) && ((nmVar = this.f) != null ? nmVar.equals(nmVar2) : nmVar2 == null) && ((list = this.g) != null ? list.equals(list2) : list2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        Size size = this.e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        nm nmVar = this.f;
        int iHashCode3 = (iHashCode2 ^ (nmVar == null ? 0 : nmVar.hashCode())) * 1000003;
        List list = this.g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "UseCaseInfo{useCaseId=" + this.a + ", useCaseType=" + this.b + ", sessionConfig=" + this.c + ", useCaseConfig=" + this.d + ", surfaceResolution=" + this.e + ", streamSpec=" + this.f + ", captureTypes=" + this.g + "}";
    }
}
