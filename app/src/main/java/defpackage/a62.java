package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a62 implements b62 {
    public static final v52 d = new v52(0, -9223372036854775807L);
    public static final v52 e = new v52(2, -9223372036854775807L);
    public static final v52 f = new v52(3, -9223372036854775807L);
    public final ExecutorService a;
    public w52 b;
    public IOException c;

    public a62(String str) {
        String strConcat = "ExoPlayer:Loader:".concat(str);
        int i = lw4.a;
        this.a = Executors.newSingleThreadExecutor(new zf0(strConcat, 1));
    }

    @Override // defpackage.b62
    public final void a() throws IOException {
        IOException iOException = this.c;
        if (iOException != null) {
            throw iOException;
        }
        w52 w52Var = this.b;
        if (w52Var != null) {
            int i = w52Var.R;
            IOException iOException2 = w52Var.V;
            if (iOException2 != null && w52Var.W > i) {
                throw iOException2;
            }
        }
    }

    public final void b() {
        w52 w52Var = this.b;
        r26.h(w52Var);
        w52Var.a(false);
    }

    public final boolean c() {
        return this.c != null;
    }

    public final boolean d() {
        return this.b != null;
    }

    public final void e(y52 y52Var) {
        w52 w52Var = this.b;
        if (w52Var != null) {
            w52Var.a(true);
        }
        ExecutorService executorService = this.a;
        if (y52Var != null) {
            executorService.execute(new s4(y52Var, 17));
        }
        executorService.shutdown();
    }

    public final long f(x52 x52Var, u52 u52Var, int i) {
        Looper looperMyLooper = Looper.myLooper();
        r26.h(looperMyLooper);
        this.c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        w52 w52Var = new w52(this, looperMyLooper, x52Var, u52Var, i, jElapsedRealtime);
        r26.g(this.b == null);
        this.b = w52Var;
        w52Var.V = null;
        this.a.execute(w52Var);
        return jElapsedRealtime;
    }
}
