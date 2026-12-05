package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class av2 {
    public Thread c;
    public EGLConfig g;
    public Surface i;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final HashMap b = new HashMap();
    public EGLDisplay d = EGL14.EGL_NO_DISPLAY;
    public EGLContext e = EGL14.EGL_NO_CONTEXT;
    public int[] f = sg1.a;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public Map j = Collections.EMPTY_MAP;
    public qg1 k = null;
    public pg1 l = pg1.R;
    public int m = -1;

    public final void a(e01 e01Var, r74 r74Var) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.d, iArr, 0, iArr, 1)) {
            this.d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (r74Var != null) {
            String str = iArr[0] + "." + iArr[1];
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            r74Var.T = str;
        }
        int i = e01Var.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.d, new int[]{12324, i, 12323, i, 12322, i, 12321, e01Var.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, e01Var.a() ? 64 : 4, 12610, e01Var.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, e01Var.a() ? 3 : 2, 12344}, 0);
        sg1.a("eglCreateContext");
        this.g = eGLConfig;
        this.e = eGLContextEglCreateContext;
        EGL14.eglQueryContext(this.d, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    public final hm b(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.d;
            EGLConfig eGLConfig = this.g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceH = sg1.h(eGLDisplay, eGLConfig, surface, this.f);
            EGLDisplay eGLDisplay2 = this.d;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceH, 12375, iArr, 0);
            int i = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceH, 12374, iArr2, 0);
            Size size = new Size(i, iArr2[0]);
            return new hm(eGLSurfaceH, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e) {
            e.getMessage();
            ej5.i("OpenGlRenderer");
            return null;
        }
    }

    public final void c() {
        EGLDisplay eGLDisplay = this.d;
        EGLConfig eGLConfig = this.g;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = sg1.a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        sg1.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface == null) {
            throw new IllegalStateException("surface was null");
        }
        this.h = eGLSurfaceEglCreatePbufferSurface;
    }

    public final rw2 d(e01 e01Var) {
        sg1.d(this.a, false);
        try {
            a(e01Var, null);
            c();
            f(this.h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new rw2(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e) {
            e.getMessage();
            ej5.i("OpenGlRenderer");
            return new rw2("", "");
        } finally {
            h();
        }
    }

    public xl e(e01 e01Var) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = this.a;
        sg1.d(atomicBoolean, false);
        r74 r74Var = new r74(6, false);
        r74Var.S = "0.0";
        r74Var.T = "0.0";
        r74Var.U = "";
        r74Var.V = "";
        try {
            if (e01Var.a()) {
                rw2 rw2VarD = d(e01Var);
                String str = (String) rw2VarD.a;
                str.getClass();
                String str2 = (String) rw2VarD.b;
                str2.getClass();
                if (!str.contains("GL_EXT_YUV_target")) {
                    ej5.h("OpenGlRenderer");
                    e01Var = e01.d;
                }
                int[] iArr = sg1.a;
                if (e01Var.a == 3) {
                    if (str2.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                        iArr = sg1.b;
                    } else {
                        ej5.h("GLUtils");
                    }
                }
                this.f = iArr;
                r74Var.U = str;
                r74Var.V = str2;
            }
            a(e01Var, r74Var);
            c();
            f(this.h);
            String strI = sg1.i();
            if (strI == null) {
                throw new NullPointerException("Null glVersion");
            }
            r74Var.S = strI;
            this.j = sg1.f(e01Var);
            int iG = sg1.g();
            this.m = iG;
            k(iG);
            this.c = Thread.currentThread();
            atomicBoolean.set(true);
            String strP = ((String) r74Var.S) == null ? " glVersion" : "";
            if (((String) r74Var.T) == null) {
                strP = strP.concat(" eglVersion");
            }
            if (((String) r74Var.U) == null) {
                strP = t00.p(strP, " glExtensions");
            }
            if (((String) r74Var.V) == null) {
                strP = t00.p(strP, " eglExtensions");
            }
            if (strP.isEmpty()) {
                return new xl((String) r74Var.S, (String) r74Var.T, (String) r74Var.U, (String) r74Var.V);
            }
            throw new IllegalStateException("Missing required properties:".concat(strP));
        } catch (IllegalArgumentException e) {
            e = e;
            h();
            throw e;
        } catch (IllegalStateException e2) {
            e = e2;
            h();
            throw e;
        }
    }

    public final void f(EGLSurface eGLSurface) {
        this.d.getClass();
        this.e.getClass();
        if (!EGL14.eglMakeCurrent(this.d, eGLSurface, eGLSurface, this.e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public final void g(Surface surface) {
        sg1.d(this.a, true);
        sg1.c(this.c);
        HashMap map = this.b;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, sg1.j);
    }

    public final void h() {
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((qg1) it.next()).a);
        }
        this.j = Collections.EMPTY_MAP;
        this.k = null;
        if (!Objects.equals(this.d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap map = this.b;
            for (hm hmVar : map.values()) {
                if (!Objects.equals(hmVar.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.d, hmVar.a)) {
                    try {
                        sg1.a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        ej5.c("GLUtils", e.toString(), e);
                    }
                }
            }
            map.clear();
            if (!Objects.equals(this.h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.d, this.h);
                this.h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.d, this.e);
                this.e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.d);
            this.d = EGL14.EGL_NO_DISPLAY;
        }
        this.g = null;
        this.m = -1;
        this.l = pg1.R;
        this.i = null;
        this.c = null;
    }

    public final void i(Surface surface, boolean z) {
        if (this.i == surface) {
            this.i = null;
            f(this.h);
        }
        HashMap map = this.b;
        hm hmVar = z ? (hm) map.remove(surface) : (hm) map.put(surface, sg1.j);
        if (hmVar == null || hmVar == sg1.j) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.d, hmVar.a);
        } catch (RuntimeException e) {
            e.getMessage();
            ej5.i("OpenGlRenderer");
        }
    }

    public final void j(long j, float[] fArr, Surface surface) {
        sg1.d(this.a, true);
        sg1.c(this.c);
        HashMap map = this.b;
        n26.f("The surface is not registered.", map.containsKey(surface));
        hm hmVarB = (hm) map.get(surface);
        Objects.requireNonNull(hmVarB);
        if (hmVarB == sg1.j) {
            hmVarB = b(surface);
            if (hmVarB == null) {
                return;
            } else {
                map.put(surface, hmVarB);
            }
        }
        int i = hmVarB.c;
        int i2 = hmVarB.b;
        EGLSurface eGLSurface = hmVarB.a;
        if (surface != this.i) {
            f(eGLSurface);
            this.i = surface;
            GLES20.glViewport(0, 0, i2, i);
            GLES20.glScissor(0, 0, i2, i);
        }
        qg1 qg1Var = this.k;
        qg1Var.getClass();
        if (qg1Var instanceof rg1) {
            GLES20.glUniformMatrix4fv(((rg1) qg1Var).f, 1, false, fArr, 0);
            sg1.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        sg1.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.d, eGLSurface, j);
        if (EGL14.eglSwapBuffers(this.d, eGLSurface)) {
            return;
        }
        Integer.toHexString(EGL14.eglGetError());
        ej5.h("OpenGlRenderer");
        i(surface, false);
    }

    public final void k(int i) {
        qg1 qg1Var = (qg1) this.j.get(this.l);
        if (qg1Var == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.l);
        }
        if (this.k != qg1Var) {
            this.k = qg1Var;
            qg1Var.b();
            Objects.toString(this.l);
            Objects.toString(this.k);
        }
        GLES20.glActiveTexture(33984);
        sg1.b("glActiveTexture");
        GLES20.glBindTexture(36197, i);
        sg1.b("glBindTexture");
    }
}
