package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p80 extends n80 {
    static {
        new p80((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p80)) {
            return false;
        }
        if (isEmpty() && ((p80) obj).isEmpty()) {
            return true;
        }
        p80 p80Var = (p80) obj;
        return this.R == p80Var.R && this.S == p80Var.S;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.R * 31) + this.S;
    }

    public final boolean isEmpty() {
        return xv1.g(this.R, this.S) > 0;
    }

    public final String toString() {
        return this.R + ".." + this.S;
    }
}
