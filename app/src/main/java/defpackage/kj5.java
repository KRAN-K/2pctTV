package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class kj5 {
    public static final y11 a;
    public static final y11 b;

    static {
        int i = 4;
        a = new y11("NULL", i);
        b = new y11("UNINITIALIZED", i);
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
