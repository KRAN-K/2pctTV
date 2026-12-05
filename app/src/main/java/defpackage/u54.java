package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u54 extends ia3 {
    public SurfaceView e;
    public final t54 f;

    public u54(FrameLayout frameLayout, ca3 ca3Var) {
        super(frameLayout, ca3Var);
        this.f = new t54(this);
    }

    @Override // defpackage.ia3
    public final View c() {
        return this.e;
    }

    @Override // defpackage.ia3
    public final Bitmap d() {
        SurfaceView surfaceView = this.e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.e.getWidth(), this.e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        PixelCopy.request(this.e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: s54
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                if (i == 0) {
                    ej5.a("SurfaceViewImpl");
                } else {
                    ej5.b("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i);
                }
                semaphore.release();
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                ej5.b("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e) {
            ej5.c("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // defpackage.ia3
    public final void g(r54 r54Var, w40 w40Var) {
        SurfaceView surfaceView = this.e;
        boolean zEquals = Objects.equals((Size) this.b, r54Var.b);
        if (surfaceView == null || !zEquals) {
            Size size = r54Var.b;
            this.b = size;
            FrameLayout frameLayout = (FrameLayout) this.c;
            size.getClass();
            SurfaceView surfaceView2 = new SurfaceView(frameLayout.getContext());
            this.e = surfaceView2;
            surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(((Size) this.b).getWidth(), ((Size) this.b).getHeight()));
            frameLayout.removeAllViews();
            frameLayout.addView(this.e);
            this.e.getHolder().addCallback(this.f);
        }
        Executor executorC = yf3.c(this.e.getContext());
        j73 j73Var = new j73(w40Var, 12);
        zk3 zk3Var = r54Var.j.c;
        if (zk3Var != null) {
            zk3Var.a(j73Var, executorC);
        }
        this.e.post(new rk3(this, r54Var, w40Var, 4));
    }

    @Override // defpackage.ia3
    public final s42 i() {
        return gt1.T;
    }

    @Override // defpackage.ia3
    public final void e() {
    }

    @Override // defpackage.ia3
    public final void f() {
    }
}
