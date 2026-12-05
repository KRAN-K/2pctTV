package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface ny0 {
    static void b(ny0 ny0Var, ny0 ny0Var2) {
        if (ny0Var == ny0Var2) {
            return;
        }
        if (ny0Var2 != null) {
            ny0Var2.e(null);
        }
        if (ny0Var != null) {
            ny0Var.d(null);
        }
    }

    UUID a();

    boolean c();

    void d(qy0 qy0Var);

    void e(qy0 qy0Var);

    boolean f(String str);

    dl0 g();

    my0 getError();

    int getState();
}
