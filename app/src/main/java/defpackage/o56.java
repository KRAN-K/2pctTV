package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class o56 {
    public static final dm3 a(Throwable th) {
        xv1.f(th, "exception");
        return new dm3(th);
    }

    public static int b(int i, int i2, boolean z) {
        int i3 = z ? ((i2 - i) + 360) % 360 : (i2 + i) % 360;
        if (ej5.f(2, ej5.g("CameraOrientationUtil"))) {
            ej5.a("CameraOrientationUtil");
        }
        return i3;
    }

    public static int c(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return 180;
        }
        if (i == 3) {
            return 270;
        }
        throw new IllegalArgumentException(cd2.l(i, "Unsupported surface rotation: "));
    }

    public static final void d(Object obj) {
        if (obj instanceof dm3) {
            throw ((dm3) obj).R;
        }
    }
}
