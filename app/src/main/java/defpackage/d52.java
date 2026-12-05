package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d52 {
    public final Object a;
    public ka b = new ka(4);
    public boolean c;
    public boolean d;

    public d52(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d52.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((d52) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
