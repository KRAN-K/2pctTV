package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class x42 {
    public final Context R;
    public final WorkerParameters S;
    public volatile int T = -256;
    public boolean U;

    public x42(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.R = context;
        this.S = workerParameters;
    }

    public s42 b() {
        eu3 eu3Var = new eu3();
        eu3Var.j(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return eu3Var;
    }

    public abstract eu3 d();

    public final void e(int i) {
        this.T = i;
        c();
    }

    public void c() {
    }
}
