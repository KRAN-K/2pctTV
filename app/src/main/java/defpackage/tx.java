package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tx {
    public static final ut2 a;

    static {
        tt2 tt2Var = new tt2();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2Var.b(15L, timeUnit);
        tt2Var.e(15L, timeUnit);
        a = new ut2(tt2Var);
    }
}
