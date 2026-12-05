package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sj {
    public static final sj d = new rj().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public sj(rj rjVar) {
        this.a = rjVar.a;
        this.b = rjVar.b;
        this.c = rjVar.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sj.class != obj.getClass()) {
            return false;
        }
        sj sjVar = (sj) obj;
        return this.a == sjVar.a && this.b == sjVar.b && this.c == sjVar.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
