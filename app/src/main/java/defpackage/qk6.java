package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qk6 extends kk6 {
    public final xk6 R = new xk6();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof qk6) && ((qk6) obj).R.equals(this.R);
        }
        return true;
    }

    public final kk6 g(String str) {
        return (kk6) this.R.get(str);
    }

    public final int hashCode() {
        return this.R.hashCode();
    }
}
