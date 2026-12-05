package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b22 {
    public final String a;

    public b22(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b22) {
            return this.a.equals(((b22) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return sc0.i(new StringBuilder("StringHeaderFactory{value='"), this.a, "'}");
    }
}
