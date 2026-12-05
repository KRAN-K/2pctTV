package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zc5 {
    public static boolean a(Object obj, ka0 ka0Var) throws tb5 {
        yc3 yc3Var = (yc3) ka0Var.d;
        int i = ka0Var.a;
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            ka0Var.w(0);
            ((yc5) obj).c(i2 << 3, Long.valueOf(yc3Var.j()));
            return true;
        }
        if (i3 == 1) {
            ka0Var.w(1);
            ((yc5) obj).c((i2 << 3) | 1, Long.valueOf(yc3Var.i()));
            return true;
        }
        if (i3 == 2) {
            ((yc5) obj).c((i2 << 3) | 2, ka0Var.y());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw tb5.a();
            }
            ka0Var.w(5);
            ((yc5) obj).c((i2 << 3) | 5, Integer.valueOf(yc3Var.f()));
            return true;
        }
        yc5 yc5VarB = yc5.b();
        int i4 = i2 << 3;
        int i5 = i4 | 4;
        while (ka0Var.x() != Integer.MAX_VALUE && a(yc5VarB, ka0Var)) {
        }
        if (i5 != ka0Var.a) {
            throw new tb5("Protocol message end-group tag did not match expected tag.");
        }
        yc5VarB.e = false;
        ((yc5) obj).c(i4 | 3, yc5VarB);
        return true;
    }
}
