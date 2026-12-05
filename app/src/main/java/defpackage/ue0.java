package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ue0 implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public final long R = SystemClock.uptimeMillis() + ((long) ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
    public Runnable S;
    public boolean T;
    public final /* synthetic */ zc U;

    public ue0(zc zcVar) {
        this.U = zcVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        xv1.f(runnable, "runnable");
        this.S = runnable;
        View decorView = this.U.getWindow().getDecorView();
        xv1.e(decorView, "window.decorView");
        if (!this.T) {
            decorView.postOnAnimation(new d3(this, 23));
        } else if (xv1.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.S;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.R) {
                this.T = false;
                this.U.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.S = null;
        af1 af1Var = (af1) this.U.X.getValue();
        synchronized (af1Var.b) {
            z = af1Var.c;
        }
        if (z) {
            this.T = false;
            this.U.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.U.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
