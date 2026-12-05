package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class x16 {
    public static final ly2 a() {
        ly2 ly2Var = new ly2();
        ly2Var.a = l5.a;
        return ly2Var;
    }

    public static void b(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbK = sc0.k(i, i2, "fromIndex: ", ", toIndex: ", ", size: ");
            sbK.append(i3);
            throw new IndexOutOfBoundsException(sbK.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(t00.k(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
