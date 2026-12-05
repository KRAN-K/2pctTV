package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l85 {
    public final sc a;
    public final g91 b;

    public /* synthetic */ l85(sc scVar, g91 g91Var) {
        this.a = scVar;
        this.b = g91Var;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof l85)) {
            l85 l85Var = (l85) obj;
            if (ga5.a(this.a, l85Var.a) && ga5.a(this.b, l85Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        k65 k65Var = new k65(this);
        k65Var.c(this.a, "key");
        k65Var.c(this.b, "feature");
        return k65Var.toString();
    }
}
