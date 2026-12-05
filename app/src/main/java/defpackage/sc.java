package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sc {
    public final int a;
    public final mc b;
    public final fc c;
    public final String d;

    public sc(mc mcVar, fc fcVar, String str) {
        this.b = mcVar;
        this.c = fcVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{mcVar, fcVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sc)) {
            return false;
        }
        sc scVar = (sc) obj;
        return ga5.a(this.b, scVar.b) && ga5.a(this.c, scVar.c) && ga5.a(this.d, scVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
