package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lz0 extends av2 {
    public int n = -1;
    public int o = -1;
    public final v01 p;
    public final v01 q;

    public lz0(v01 v01Var, v01 v01Var2) {
        this.p = v01Var;
        this.q = v01Var2;
    }

    @Override // defpackage.av2
    public final xl e(e01 e01Var) {
        Map map = Collections.EMPTY_MAP;
        xl xlVarE = super.e(e01Var);
        this.n = sg1.g();
        this.o = sg1.g();
        return xlVarE;
    }

    public final void l(long j, Surface surface, l54 l54Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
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
        hm hmVar = hmVarB;
        EGLSurface eGLSurface = hmVar.a;
        if (surface != this.i) {
            f(eGLSurface);
            this.i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        m(hmVar, l54Var, surfaceTexture, this.p, this.n);
        m(hmVar, l54Var, surfaceTexture2, this.q, this.o);
        EGLExt.eglPresentationTimeANDROID(this.d, eGLSurface, j);
        if (EGL14.eglSwapBuffers(this.d, eGLSurface)) {
            return;
        }
        Integer.toHexString(EGL14.eglGetError());
        ej5.h("DualOpenGlRenderer");
        i(surface, false);
    }

    public final void m(hm hmVar, l54 l54Var, SurfaceTexture surfaceTexture, v01 v01Var, int i) {
        k(i);
        int i2 = hmVar.b;
        int i3 = hmVar.c;
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glScissor(0, 0, i2, i3);
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, fArr, 0, l54Var.V, 0);
        qg1 qg1Var = this.k;
        qg1Var.getClass();
        if (qg1Var instanceof rg1) {
            GLES20.glUniformMatrix4fv(((rg1) qg1Var).f, 1, false, fArr2, 0);
            sg1.b("glUniformMatrix4fv");
        }
        v01Var.getClass();
        Size size = new Size((int) (i2 * 1.0f), (int) (i3 * 1.0f));
        Size size2 = new Size(i2, i3);
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        Matrix.scaleM(fArr3, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        Matrix.translateM(fArr4, 0, 0.0f, 0.0f, 0.0f);
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        GLES20.glUniformMatrix4fv(qg1Var.b, 1, false, fArr5, 0);
        sg1.b("glUniformMatrix4fv");
        GLES20.glUniform1f(qg1Var.c, 1.0f);
        sg1.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        sg1.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
