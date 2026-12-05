package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vy2 extends Surface {
    public static int U;
    public static boolean V;
    public final boolean R;
    public final uy2 S;
    public boolean T;

    public vy2(uy2 uy2Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.S = uy2Var;
        this.R = z;
    }

    public static synchronized boolean d(Context context) {
        String strEglQueryString;
        int i;
        try {
            if (!V) {
                int i2 = lw4.a;
                if (i2 >= 24 && ((i2 >= 26 || !("samsung".equals(lw4.c) || "XT1650".equals(lw4.d))) && ((i2 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content")))) {
                    String strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                    i = strEglQueryString2 != null && strEglQueryString2.contains("EGL_KHR_surfaceless_context") ? 1 : 2;
                } else {
                    i = 0;
                }
                U = i;
                V = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return U != 0;
    }

    public static vy2 e(Context context, boolean z) {
        boolean z2 = false;
        r26.g(!z || d(context));
        uy2 uy2Var = new uy2("ExoPlayer:PlaceholderSurface");
        int i = z ? U : 0;
        uy2Var.start();
        Handler handler = new Handler(uy2Var.getLooper(), uy2Var);
        uy2Var.S = handler;
        uy2Var.R = new p01(handler);
        synchronized (uy2Var) {
            uy2Var.S.obtainMessage(1, i, 0).sendToTarget();
            while (uy2Var.V == null && uy2Var.U == null && uy2Var.T == null) {
                try {
                    uy2Var.wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        RuntimeException runtimeException = uy2Var.U;
        if (runtimeException != null) {
            throw runtimeException;
        }
        Error error = uy2Var.T;
        if (error != null) {
            throw error;
        }
        vy2 vy2Var = uy2Var.V;
        vy2Var.getClass();
        return vy2Var;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.S) {
            try {
                if (!this.T) {
                    uy2 uy2Var = this.S;
                    uy2Var.S.getClass();
                    uy2Var.S.sendEmptyMessage(2);
                    this.T = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
