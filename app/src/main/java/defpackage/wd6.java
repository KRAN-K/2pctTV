package defpackage;

import android.content.Context;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wd6 extends bi1 {
    public final HashMap d = new HashMap();
    public final Context e;
    public volatile ui3 f;
    public final fh0 g;
    public final long h;
    public final long i;

    public wd6(Context context, Looper looper) {
        jh1 jh1Var = new jh1(this, 2);
        this.e = context.getApplicationContext();
        ui3 ui3Var = new ui3(looper, jh1Var);
        Looper.getMainLooper();
        this.f = ui3Var;
        this.g = fh0.a();
        this.h = 5000L;
        this.i = 300000L;
    }

    @Override // defpackage.bi1
    public final boolean c(r56 r56Var, jn5 jn5Var, String str, Executor executor) {
        boolean z;
        synchronized (this.d) {
            try {
                o76 o76Var = (o76) this.d.get(r56Var);
                if (executor == null) {
                    executor = null;
                }
                if (o76Var == null) {
                    o76Var = new o76(this, r56Var);
                    o76Var.R.put(jn5Var, jn5Var);
                    o76Var.a(str, executor);
                    this.d.put(r56Var, o76Var);
                } else {
                    this.f.removeMessages(0, r56Var);
                    if (o76Var.R.containsKey(jn5Var)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(r56Var.toString()));
                    }
                    o76Var.R.put(jn5Var, jn5Var);
                    int i = o76Var.S;
                    if (i == 1) {
                        jn5Var.onServiceConnected(o76Var.W, o76Var.U);
                    } else if (i == 2) {
                        o76Var.a(str, executor);
                    }
                }
                z = o76Var.T;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
