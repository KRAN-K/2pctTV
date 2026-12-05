package defpackage;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l54 implements Closeable {
    public final Surface S;
    public final int T;
    public final Size U;
    public final float[] V;
    public si0 W;
    public Executor X;
    public final zz a0;
    public wz b0;
    public final Object R = new Object();
    public boolean Y = false;
    public boolean Z = false;

    public l54(Surface surface, int i, Size size, qm qmVar, qm qmVar2) {
        float[] fArr = new float[16];
        this.V = fArr;
        this.S = surface;
        this.T = i;
        this.U = size;
        a(fArr, new float[16], qmVar);
        a(new float[16], new float[16], qmVar2);
        this.a0 = f56.a(new li2(this, 16));
    }

    public static void a(float[] fArr, float[] fArr2, qm qmVar) {
        Matrix.setIdentityM(fArr, 0);
        if (qmVar == null) {
            return;
        }
        Size size = qmVar.a;
        boolean z = qmVar.e;
        int i = qmVar.d;
        ak5.b(fArr);
        ak5.a(fArr, i);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeE = qj4.e(size, i);
        float f = 0;
        android.graphics.Matrix matrixA = qj4.a(new RectF(f, f, size.getWidth(), size.getHeight()), new RectF(f, f, sizeE.getWidth(), sizeE.getHeight()), i, z);
        RectF rectF = new RectF(qmVar.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeE.getWidth();
        float height = ((sizeE.getHeight() - rectF.height()) - rectF.top) / sizeE.getHeight();
        float fWidth = rectF.width() / sizeE.getWidth();
        float fHeight = rectF.height() / sizeE.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        x20 x20Var = qmVar.c;
        Matrix.setIdentityM(fArr2, 0);
        ak5.b(fArr2);
        if (x20Var != null) {
            n26.f("Camera has no transform.", x20Var.l());
            ak5.a(fArr2, x20Var.n().a());
            if (x20Var.n().e() == 0) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.R) {
            try {
                if (!this.Z) {
                    this.Z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b0.a(null);
    }

    public final Surface d(zj1 zj1Var, si0 si0Var) {
        boolean z;
        synchronized (this.R) {
            this.X = zj1Var;
            this.W = si0Var;
            z = this.Y;
        }
        if (z) {
            f();
        }
        return this.S;
    }

    public final void f() {
        Executor executor;
        si0 si0Var;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.R) {
            try {
                if (this.X == null || (si0Var = this.W) == null) {
                    this.Y = true;
                } else if (!this.Z) {
                    atomicReference.set(si0Var);
                    executor = this.X;
                    this.Y = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new my3(this, atomicReference, 2));
            } catch (RejectedExecutionException unused) {
                ej5.f(3, ej5.g("SurfaceOutputImpl"));
            }
        }
    }
}
