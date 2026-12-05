package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class o86 {
    public static volatile boolean a;
    public static ym0 b;

    public static void a(Status status, Object obj, i94 i94Var) {
        if (status.R <= 0) {
            i94Var.a.p(obj);
        } else {
            i94Var.c(j26.d(status));
        }
    }
}
