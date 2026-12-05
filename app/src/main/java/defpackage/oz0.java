package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oz0 implements SurfaceTexture.OnFrameAvailableListener {
    public final lz0 R;
    public final HandlerThread S;
    public final zj1 T;
    public final Handler U;
    public int V;
    public boolean W;
    public final AtomicBoolean X;
    public final LinkedHashMap Y;
    public SurfaceTexture Z;
    public SurfaceTexture a0;

    public oz0(e01 e01Var, v01 v01Var, v01 v01Var2) {
        Map map = Collections.EMPTY_MAP;
        this.V = 0;
        this.W = false;
        this.X = new AtomicBoolean(false);
        this.Y = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.S = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.U = handler;
        this.T = new zj1(handler);
        this.R = new lz0(v01Var, v01Var2);
        try {
            try {
                f56.a(new w40(this, e01Var)).get();
            } catch (InterruptedException | ExecutionException e) {
                e = e;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e2) {
            d();
            throw e2;
        }
    }

    public final void a() {
        if (this.W && this.V == 0) {
            LinkedHashMap linkedHashMap = this.Y;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((l54) it.next()).close();
            }
            linkedHashMap.clear();
            lz0 lz0Var = this.R;
            if (lz0Var.a.getAndSet(false)) {
                sg1.c(lz0Var.c);
                lz0Var.h();
            }
            lz0Var.n = -1;
            lz0Var.o = -1;
            this.S.quit();
        }
    }

    public final void b(Runnable runnable, Runnable runnable2) {
        try {
            this.T.execute(new q7(this, runnable2, runnable, 14));
        } catch (RejectedExecutionException unused) {
            ej5.i("DualSurfaceProcessor");
            runnable2.run();
        }
    }

    public final void c(r54 r54Var) {
        if (this.X.get()) {
            r54Var.c();
        } else {
            b(new g(this, r54Var, 29), new fs0(r54Var, 0));
        }
    }

    public final void d() {
        if (this.X.getAndSet(true)) {
            return;
        }
        b(new dp0(this, 13), new z8(1));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.X.get() || (surfaceTexture2 = this.Z) == null || this.a0 == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.a0.updateTexImage();
        for (Map.Entry entry : this.Y.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            l54 l54Var = (l54) entry.getKey();
            if (l54Var.T == 34) {
                try {
                    this.R.l(surfaceTexture.getTimestamp(), surface, l54Var, this.Z, this.a0);
                } catch (RuntimeException e) {
                    ej5.c("DualSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            }
        }
    }
}
