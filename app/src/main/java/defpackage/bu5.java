package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bu5 {
    public static final bu5 c = new bu5(false, tc5.j(0, new Object[4]));
    public final boolean a;
    public final tc5 b;

    static {
        Object[] objArrCopyOf = new Object[4];
        sk5 sk5Var = new sk5();
        int length = objArrCopyOf.length;
        if (length < 1) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, bv2.f(length, 1));
        }
        objArrCopyOf[0] = sk5Var;
        tc5.j(1 + 0, objArrCopyOf);
        tc5.j(0, new Object[4]);
    }

    public /* synthetic */ bu5(boolean z, he5 he5Var) {
        this.a = z;
        this.b = he5Var;
    }
}
