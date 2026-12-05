package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class se2 {
    public final Object a;
    public final int b;

    public se2(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = 1;
        } else {
            if (!(obj instanceof tf2)) {
                throw new IllegalArgumentException();
            }
            this.b = 2;
        }
    }
}
