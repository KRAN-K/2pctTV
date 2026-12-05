package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.Log;
import java.nio.Buffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ny3 implements GLSurfaceView.Renderer, qv2 {
    public final hp3 R;
    public final float[] U;
    public final float[] V;
    public final float[] W;
    public float X;
    public float Y;
    public final /* synthetic */ oy3 b0;
    public final float[] S = new float[16];
    public final float[] T = new float[16];
    public final float[] Z = new float[16];
    public final float[] a0 = new float[16];

    public ny3(oy3 oy3Var, hp3 hp3Var) {
        this.b0 = oy3Var;
        float[] fArr = new float[16];
        this.U = fArr;
        float[] fArr2 = new float[16];
        this.V = fArr2;
        float[] fArr3 = new float[16];
        this.W = fArr3;
        this.R = hp3Var;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.Y = 3.1415927f;
    }

    @Override // defpackage.qv2
    public final synchronized void a(float[] fArr, float f) {
        float[] fArr2 = this.U;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f2 = -f;
        this.Y = f2;
        Matrix.setRotateM(this.V, 0, -this.X, (float) Math.cos(f2), (float) Math.sin(this.Y), 0.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        float[] fArr;
        Object objD;
        synchronized (this) {
            Matrix.multiplyMM(this.a0, 0, this.U, 0, this.W, 0);
            Matrix.multiplyMM(this.Z, 0, this.V, 0, this.a0, 0);
        }
        Matrix.multiplyMM(this.T, 0, this.S, 0, this.Z, 0);
        hp3 hp3Var = this.R;
        float[] fArr2 = this.T;
        GLES20.glClear(16384);
        try {
            mc6.b();
        } catch (ph1 e) {
            qi5.e("SceneRenderer", "Failed to draw a frame", e);
        }
        if (hp3Var.R.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture = hp3Var.a0;
            surfaceTexture.getClass();
            surfaceTexture.updateTexImage();
            try {
                mc6.b();
            } catch (ph1 e2) {
                qi5.e("SceneRenderer", "Failed to draw a frame", e2);
            }
            if (hp3Var.S.compareAndSet(true, false)) {
                Matrix.setIdentityM(hp3Var.X, 0);
            }
            long timestamp = hp3Var.a0.getTimestamp();
            di diVar = hp3Var.V;
            synchronized (diVar) {
                objD = diVar.d(timestamp, false);
            }
            Long l = (Long) objD;
            if (l != null) {
                qa1 qa1Var = hp3Var.U;
                float[] fArr3 = hp3Var.X;
                float[] fArr4 = (float[]) ((di) qa1Var.e).f(l.longValue());
                if (fArr4 != null) {
                    float[] fArr5 = (float[]) qa1Var.d;
                    float f = fArr4[0];
                    float f2 = -fArr4[1];
                    float f3 = -fArr4[2];
                    float length = Matrix.length(f, f2, f3);
                    if (length != 0.0f) {
                        Matrix.setRotateM(fArr5, 0, (float) Math.toDegrees(length), f / length, f2 / length, f3 / length);
                    } else {
                        Matrix.setIdentityM(fArr5, 0);
                    }
                    if (!qa1Var.c) {
                        qa1.h((float[]) qa1Var.b, (float[]) qa1Var.d);
                        qa1Var.c = true;
                    }
                    Matrix.multiplyMM(fArr3, 0, (float[]) qa1Var.b, 0, (float[]) qa1Var.d, 0);
                }
            }
            xc3 xc3Var = (xc3) hp3Var.W.f(timestamp);
            if (xc3Var != null) {
                yc3 yc3Var = hp3Var.T;
                yc3Var.getClass();
                if (yc3.c(xc3Var)) {
                    yc3Var.a = xc3Var.c;
                    di diVar2 = xc3Var.a.a[0];
                    di diVar3 = new di();
                    float[] fArr6 = (float[]) diVar2.c;
                    diVar3.a = fArr6.length / 3;
                    diVar3.c = mc6.d(fArr6);
                    diVar3.d = mc6.d((float[]) diVar2.d);
                    int i = diVar2.b;
                    if (i == 1) {
                        diVar3.b = 5;
                    } else if (i != 2) {
                        diVar3.b = 4;
                    } else {
                        diVar3.b = 6;
                    }
                    yc3Var.g = diVar3;
                    if (!xc3Var.d) {
                        di diVar4 = xc3Var.b.a[0];
                        float[] fArr7 = (float[]) diVar4.c;
                        int length2 = fArr7.length;
                        mc6.d(fArr7);
                        mc6.d((float[]) diVar4.d);
                    }
                }
            }
        }
        Matrix.multiplyMM(hp3Var.Y, 0, fArr2, 0, hp3Var.X, 0);
        yc3 yc3Var2 = hp3Var.T;
        int i2 = hp3Var.Z;
        float[] fArr8 = hp3Var.Y;
        di diVar5 = (di) yc3Var2.g;
        if (diVar5 == null) {
            return;
        }
        int i3 = yc3Var2.a;
        if (i3 == 1) {
            fArr = yc3.j;
        } else {
            fArr = i3 == 2 ? yc3.k : yc3.i;
        }
        GLES20.glUniformMatrix3fv(yc3Var2.c, 1, false, fArr, 0);
        GLES20.glUniformMatrix4fv(yc3Var2.b, 1, false, fArr8, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i2);
        GLES20.glUniform1i(yc3Var2.f, 0);
        try {
            mc6.b();
        } catch (ph1 e3) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e3);
        }
        GLES20.glVertexAttribPointer(yc3Var2.d, 3, 5126, false, 12, (Buffer) diVar5.c);
        try {
            mc6.b();
        } catch (ph1 e4) {
            Log.e("ProjectionRenderer", "Failed to load position data", e4);
        }
        GLES20.glVertexAttribPointer(yc3Var2.e, 2, 5126, false, 8, (Buffer) diVar5.d);
        try {
            mc6.b();
        } catch (ph1 e5) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e5);
        }
        GLES20.glDrawArrays(diVar5.b, 0, diVar5.a);
        try {
            mc6.b();
        } catch (ph1 e6) {
            Log.e("ProjectionRenderer", "Failed to render", e6);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        float f = i / i2;
        Matrix.perspectiveM(this.S, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        oy3 oy3Var = this.b0;
        oy3Var.V.post(new my3(oy3Var, this.R.c(), 0));
    }
}
