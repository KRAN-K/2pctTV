package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jw1 implements Executor {
    public static volatile jw1 T;
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ jw1(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.R) {
            case 0:
                ((ExecutorService) this.S).execute(runnable);
                return;
            case 1:
                Handler handler = (Handler) this.S;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 2:
                ((ui3) this.S).post(runnable);
                return;
            case 3:
                ((Handler) ((i65) this.S).c).post(runnable);
                return;
            default:
                ((ui3) this.S).post(runnable);
                return;
        }
    }

    public jw1(Looper looper) {
        this.R = 2;
        this.S = new ui3(looper, 5);
    }

    public jw1(int i) {
        this.R = i;
        switch (i) {
            case 4:
                this.S = new ui3(Looper.getMainLooper(), 3);
                break;
            default:
                this.S = Executors.newFixedThreadPool(2, new t20(2));
                break;
        }
    }
}
