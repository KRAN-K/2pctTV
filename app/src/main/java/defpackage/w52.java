package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w52 extends Handler implements Runnable {
    public final int R;
    public final x52 S;
    public final long T;
    public u52 U;
    public IOException V;
    public int W;
    public Thread X;
    public boolean Y;
    public volatile boolean Z;
    public final /* synthetic */ a62 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w52(a62 a62Var, Looper looper, x52 x52Var, u52 u52Var, int i, long j) {
        super(looper);
        this.a0 = a62Var;
        this.S = x52Var;
        this.U = u52Var;
        this.R = i;
        this.T = j;
    }

    public final void a(boolean z) {
        this.Z = z;
        this.V = null;
        if (hasMessages(1)) {
            this.Y = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.Y = true;
                    this.S.cancelLoad();
                    Thread thread = this.X;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.a0.b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            u52 u52Var = this.U;
            u52Var.getClass();
            u52Var.onLoadCanceled(this.S, jElapsedRealtime, jElapsedRealtime - this.T, true);
            this.U = null;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.Z) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            this.V = null;
            a62 a62Var = this.a0;
            ExecutorService executorService = a62Var.a;
            w52 w52Var = a62Var.b;
            w52Var.getClass();
            executorService.execute(w52Var);
            return;
        }
        if (i == 4) {
            throw ((Error) message.obj);
        }
        this.a0.b = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.T;
        u52 u52Var = this.U;
        u52Var.getClass();
        if (this.Y) {
            u52Var.onLoadCanceled(this.S, jElapsedRealtime, j, false);
            return;
        }
        int i2 = message.what;
        if (i2 == 2) {
            try {
                u52Var.onLoadCompleted(this.S, jElapsedRealtime, j);
                return;
            } catch (RuntimeException e) {
                qi5.e("LoadTask", "Unexpected exception handling load completed", e);
                this.a0.c = new z52(e);
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.V = iOException;
        int i3 = this.W + 1;
        this.W = i3;
        v52 v52VarOnLoadError = u52Var.onLoadError(this.S, jElapsedRealtime, j, iOException, i3);
        int i4 = v52VarOnLoadError.a;
        if (i4 == 3) {
            this.a0.c = this.V;
            return;
        }
        if (i4 != 2) {
            if (i4 == 1) {
                this.W = 1;
            }
            long jMin = v52VarOnLoadError.b;
            if (jMin == -9223372036854775807L) {
                jMin = Math.min((this.W - 1) * 1000, 5000);
            }
            a62 a62Var2 = this.a0;
            r26.g(a62Var2.b == null);
            a62Var2.b = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(1, jMin);
            } else {
                this.V = null;
                a62Var2.a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.Y;
                this.X = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(this.S.getClass().getSimpleName()));
                try {
                    this.S.load();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.X = null;
                Thread.interrupted();
            }
            if (this.Z) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e) {
            if (this.Z) {
                return;
            }
            obtainMessage(3, e).sendToTarget();
        } catch (Exception e2) {
            if (this.Z) {
                return;
            }
            qi5.e("LoadTask", "Unexpected exception loading stream", e2);
            obtainMessage(3, new z52(e2)).sendToTarget();
        } catch (OutOfMemoryError e3) {
            if (this.Z) {
                return;
            }
            qi5.e("LoadTask", "OutOfMemory error loading stream", e3);
            obtainMessage(3, new z52(e3)).sendToTarget();
        } catch (Error e4) {
            if (!this.Z) {
                qi5.e("LoadTask", "Unexpected error loading stream", e4);
                obtainMessage(4, e4).sendToTarget();
            }
            throw e4;
        }
    }
}
