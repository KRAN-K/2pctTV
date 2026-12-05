package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gs5 {
    public static final a72 i = new a72("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final ot3 a;
    public final th5 b;
    public final sc5 c;
    public Long e;
    public pk4 g;
    public int h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public gs5(Context context, n95 n95Var, ot3 ot3Var, th5 th5Var, sc5 sc5Var) {
        this.a = ot3Var;
        this.b = th5Var;
        this.c = sc5Var;
    }

    public final void a(p46 p46Var, int i2) {
        this.f.execute(new af(this, p46Var, i2, 6));
    }
}
