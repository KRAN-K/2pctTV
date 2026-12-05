package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c46 {
    public final String a;
    public final x36 b;
    public final String c;
    public final v36 d;

    public /* synthetic */ c46(i65 i65Var) {
        this.a = (String) i65Var.a;
        this.b = (x36) i65Var.b;
        this.c = (String) i65Var.c;
        this.d = (v36) i65Var.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c46)) {
            return false;
        }
        c46 c46Var = (c46) obj;
        return ga5.a(this.a, c46Var.a) && ga5.a(null, null) && ga5.a(this.b, c46Var.b) && ga5.a(null, null) && ga5.a(this.c, c46Var.c) && ga5.a(this.d, c46Var.d) && ga5.a(null, null) && ga5.a(null, null) && ga5.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, null, this.b, null, this.c, this.d, null, null, null});
    }
}
