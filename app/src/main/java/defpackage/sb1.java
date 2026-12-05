package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sb1 implements m11 {
    public final Context R;
    public final qc0 S;
    public final hl0 T;
    public final Object U = new Object();
    public Handler V;
    public ThreadPoolExecutor W;
    public ThreadPoolExecutor X;
    public ea6 Y;

    public sb1(Context context, qc0 qc0Var) {
        n26.e(context, "Context cannot be null");
        this.R = context.getApplicationContext();
        this.S = qc0Var;
        this.T = tb1.d;
    }

    @Override // defpackage.m11
    public final void a(ea6 ea6Var) {
        synchronized (this.U) {
            this.Y = ea6Var;
        }
        synchronized (this.U) {
            try {
                if (this.Y == null) {
                    return;
                }
                if (this.W == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new zf0("emojiCompat", 0));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.X = threadPoolExecutor;
                    this.W = threadPoolExecutor;
                }
                this.W.execute(new dp0(this, 17));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.U) {
            try {
                this.Y = null;
                Handler handler = this.V;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.V = null;
                ThreadPoolExecutor threadPoolExecutor = this.X;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.W = null;
                this.X = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final cc1 c() {
        try {
            hl0 hl0Var = this.T;
            Context context = this.R;
            qc0 qc0Var = this.S;
            hl0Var.getClass();
            jf4 jf4VarC = yh5.c(context, qc0Var);
            int i = jf4VarC.S;
            if (i != 0) {
                throw new RuntimeException(t00.o("fetchFonts failed (", i, ")"));
            }
            cc1[] cc1VarArr = (cc1[]) jf4VarC.T;
            if (cc1VarArr == null || cc1VarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return cc1VarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
