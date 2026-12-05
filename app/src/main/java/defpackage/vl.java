package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vl {
    public final String a;
    public final Integer b;
    public final f31 c;
    public final long d;
    public final long e;
    public final Map f;

    public vl(String str, Integer num, f31 f31Var, long j, long j2, HashMap map) {
        this.a = str;
        this.b = num;
        this.c = f31Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final jl2 c() {
        jl2 jl2Var = new jl2();
        String str = this.a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        jl2Var.a = str;
        jl2Var.b = this.b;
        f31 f31Var = this.c;
        if (f31Var == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        jl2Var.c = f31Var;
        jl2Var.d = Long.valueOf(this.d);
        jl2Var.e = Long.valueOf(this.e);
        jl2Var.f = new HashMap(this.f);
        return jl2Var;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof vl) {
            vl vlVar = (vl) obj;
            Integer num2 = vlVar.b;
            if (this.a.equals(vlVar.a) && ((num = this.b) != null ? num.equals(num2) : num2 == null) && this.c.equals(vlVar.c) && this.d == vlVar.d && this.e == vlVar.e && this.f.equals(vlVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
