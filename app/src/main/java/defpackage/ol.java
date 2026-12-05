package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ol extends jb0 {
    public final el a;

    public ol(el elVar) {
        this.a = elVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jb0)) {
            return false;
        }
        jb0 jb0Var = (jb0) obj;
        Object obj2 = ib0.R;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ol) jb0Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((ib0.R.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + ib0.R + ", androidClientInfo=" + this.a + "}";
    }
}
