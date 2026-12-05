package defpackage;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class th1 extends Thread {
    public final /* synthetic */ int R = 2;
    public final /* synthetic */ Object S;

    /* JADX WARN: Multi-variable type inference failed */
    public th1(bf1 bf1Var) {
        this.S = (u02) bf1Var;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [bf1, u02] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                Process.setThreadPriority(9);
                if (((uh1) this.S).b) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                    return;
                } catch (Throwable th) {
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                        return;
                    }
                    return;
                }
            case 1:
                do {
                    try {
                    } catch (InterruptedException e) {
                        throw new IllegalStateException(e);
                    }
                    break;
                } while (((xv3) this.S).j());
                return;
            default:
                ((u02) this.S).invoke();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(xv3 xv3Var) {
        super("ExoPlayer:SimpleDecoder");
        this.S = xv3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(uh1 uh1Var, Runnable runnable, String str) {
        super(runnable, str);
        this.S = uh1Var;
    }
}
