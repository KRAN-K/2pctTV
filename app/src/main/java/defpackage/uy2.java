package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uy2 extends HandlerThread implements Handler.Callback {
    public p01 R;
    public Handler S;
    public Error T;
    public RuntimeException U;
    public vy2 V;

    public final void a(int i) throws ph1 {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        this.R.getClass();
        p01 p01Var = this.R;
        int[] iArr = p01Var.S;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        mc6.c("eglGetDisplay failed", eGLDisplayEglGetDisplay != null);
        int[] iArr2 = new int[2];
        mc6.c("eglInitialize failed", EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr2, 0, iArr2, 1));
        p01Var.T = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, p01.X, 0, eGLConfigArr, 0, 1, iArr3, 0);
        boolean z = zEglChooseConfig && iArr3[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr3[0]), eGLConfigArr[0]};
        int i2 = lw4.a;
        mc6.c(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(p01Var.T, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        mc6.c("eglCreateContext failed", eGLContextEglCreateContext != null);
        p01Var.U = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = p01Var.T;
        if (i == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            mc6.c("eglCreatePbufferSurface failed", eGLSurfaceEglCreatePbufferSurface != null);
        }
        mc6.c("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
        p01Var.V = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr, 0);
        mc6.b();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        p01Var.W = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(p01Var);
        SurfaceTexture surfaceTexture2 = this.R.W;
        surfaceTexture2.getClass();
        this.V = new vy2(this, surfaceTexture2, i != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        this.R.getClass();
        p01 p01Var = this.R;
        p01Var.R.removeCallbacks(p01Var);
        try {
            SurfaceTexture surfaceTexture = p01Var.W;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, p01Var.S, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = p01Var.T;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = p01Var.T;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = p01Var.V;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(p01Var.T, p01Var.V);
            }
            EGLContext eGLContext = p01Var.U;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(p01Var.T, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = p01Var.T;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(p01Var.T);
            }
            p01Var.T = null;
            p01Var.U = null;
            p01Var.V = null;
            p01Var.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        try {
            if (i == 1) {
                try {
                    a(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                    return true;
                } catch (Error e) {
                    qi5.e("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                    this.T = e;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e2) {
                    qi5.e("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                    this.U = e2;
                    synchronized (this) {
                        notify();
                    }
                } catch (ph1 e3) {
                    qi5.e("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                    this.U = new IllegalStateException(e3);
                    synchronized (this) {
                        notify();
                    }
                }
            } else if (i == 2) {
                try {
                    b();
                    quit();
                    return true;
                } catch (Throwable th) {
                    try {
                        qi5.e("PlaceholderSurface", "Failed to release placeholder surface", th);
                        return true;
                    } finally {
                        quit();
                    }
                }
            }
            return true;
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
    }
}
