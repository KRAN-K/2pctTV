package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gm4 {
    public final String a;
    public final int b;

    public gm4(String str) {
        this.a = str;
        this.b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gm4)) {
            return false;
        }
        gm4 gm4Var = (gm4) obj;
        return xv1.a(this.a, gm4Var.a) && this.b == gm4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Feed(kind=" + this.a + ", id=" + this.b + ")";
    }

    public gm4(String str, int i) {
        this.a = str;
        this.b = i;
    }
}
