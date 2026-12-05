package defpackage;

import android.os.Handler;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bh5 {
    public final ExecutorService a;
    public final od5 b;
    public final Handler c;
    public pi6 d = q86.e(wv5.R);

    public bh5(Handler handler, ExecutorService executorService, od5 od5Var) {
        this.a = executorService;
        this.c = handler;
        this.b = od5Var;
    }

    public abstract ew5 a();

    public final pi6 b() {
        if (this.d.k() && !this.d.l()) {
            c();
        }
        return this.d;
    }

    public final void c() {
        this.c.removeCallbacksAndMessages(null);
        this.c.postDelayed(new ii4(this, 9), (this.b.R / 1000) * 1000);
        ExecutorService executorService = this.a;
        wv0 wv0Var = new wv0(this, 2);
        k26.i(executorService, "Executor must not be null");
        pi6 pi6Var = new pi6();
        executorService.execute(new lg1(pi6Var, wv0Var, 22));
        this.d = pi6Var;
    }
}
