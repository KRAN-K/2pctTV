package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bs1 implements ys1 {
    public l7 R;
    public volatile int S;
    public volatile int T;
    public volatile boolean V;
    public volatile boolean W;
    public ExecutorService X;
    public m40 Y;
    public ImageWriter Z;
    public ByteBuffer e0;
    public ByteBuffer f0;
    public ByteBuffer g0;
    public ByteBuffer h0;
    public volatile int U = 1;
    public Rect a0 = new Rect();
    public Rect b0 = new Rect();
    public Matrix c0 = new Matrix();
    public Matrix d0 = new Matrix();
    public final Object i0 = new Object();
    public boolean j0 = true;

    public abstract ws1 a(zs1 zs1Var);

    public final s42 b(final ws1 ws1Var) throws Throwable {
        Object obj;
        final ExecutorService executorService;
        final l7 l7Var;
        boolean z;
        m40 m40Var;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        fs1 fs1Var;
        fs1 fs1VarE;
        int i = this.V ? this.S : 0;
        Object obj2 = this.i0;
        synchronized (obj2) {
            try {
                try {
                    executorService = this.X;
                    l7Var = this.R;
                    z = this.V && i != this.T;
                    if (z) {
                        g(ws1Var, i);
                    }
                    if (this.V) {
                        d(ws1Var);
                    }
                    try {
                        m40Var = this.Y;
                        try {
                            imageWriter = this.Z;
                            byteBuffer = this.e0;
                            try {
                                byteBuffer2 = this.f0;
                                byteBuffer3 = this.g0;
                                byteBuffer4 = this.h0;
                            } catch (Throwable th) {
                                th = th;
                                obj = obj2;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        obj = obj2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    obj = obj2;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        if (l7Var == null || executorService == null || !this.j0) {
            return new gt1(new ke0("No analyzer or executor currently set."), 1);
        }
        if (m40Var == null) {
            fs1Var = null;
        } else {
            if (this.U == 2) {
                fs1VarE = ImageProcessingUtil.b(ws1Var, m40Var, byteBuffer, i, this.W);
            } else {
                if (this.U == 1) {
                    if (this.W) {
                        ImageProcessingUtil.a(ws1Var);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        fs1VarE = ImageProcessingUtil.e(ws1Var, m40Var, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i);
                    }
                }
                fs1Var = null;
            }
            fs1Var = fs1VarE;
        }
        boolean z2 = fs1Var == null;
        final ws1 ws1Var2 = z2 ? ws1Var : fs1Var;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.i0) {
            if (z && !z2) {
                try {
                    f(ws1Var.getWidth(), ws1Var.getHeight(), ws1Var2.getWidth(), ws1Var2.getHeight());
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            this.T = i;
            rect.set(this.b0);
            matrix.set(this.d0);
        }
        return f56.a(new xz() { // from class: zr1
            @Override // defpackage.xz
            public final Object D(wz wzVar) {
                executorService.execute(new as1(this.R, ws1Var, matrix, ws1Var2, rect, l7Var, wzVar));
                return "analyzeImage";
            }
        });
    }

    public abstract void c();

    public final void d(ws1 ws1Var) {
        if (this.U != 1) {
            if (this.U == 2 && this.e0 == null) {
                this.e0 = ByteBuffer.allocateDirect(ws1Var.getHeight() * ws1Var.getWidth() * 4);
                return;
            }
            return;
        }
        if (this.f0 == null) {
            this.f0 = ByteBuffer.allocateDirect(ws1Var.getHeight() * ws1Var.getWidth());
        }
        this.f0.position(0);
        if (this.g0 == null) {
            this.g0 = ByteBuffer.allocateDirect((ws1Var.getHeight() * ws1Var.getWidth()) / 4);
        }
        this.g0.position(0);
        if (this.h0 == null) {
            this.h0 = ByteBuffer.allocateDirect((ws1Var.getHeight() * ws1Var.getWidth()) / 4);
        }
        this.h0.position(0);
    }

    public abstract void e(ws1 ws1Var);

    public final void f(int i, int i2, int i3, int i4) {
        int i5 = this.S;
        Matrix matrix = new Matrix();
        if (i5 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            RectF rectF2 = qj4.a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i5);
            RectF rectF3 = new RectF(0.0f, 0.0f, i3, i4);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.a0);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.b0 = rect;
        this.d0.setConcat(this.c0, matrix);
    }

    public final void g(ws1 ws1Var, int i) {
        m40 m40Var = this.Y;
        if (m40Var == null) {
            return;
        }
        m40Var.e();
        int width = ws1Var.getWidth();
        int height = ws1Var.getHeight();
        int i2 = this.Y.i();
        int iM = this.Y.M();
        boolean z = i == 90 || i == 270;
        int i3 = z ? height : width;
        if (!z) {
            width = height;
        }
        this.Y = new m40(xv1.h(i3, width, i2, iM));
        if (this.U == 1) {
            ImageWriter imageWriter = this.Z;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.Z = ImageWriter.newInstance(this.Y.getSurface(), this.Y.M());
        }
    }

    @Override // defpackage.ys1
    public final void h(zs1 zs1Var) {
        try {
            ws1 ws1VarA = a(zs1Var);
            if (ws1VarA != null) {
                e(ws1VarA);
            }
        } catch (IllegalStateException e) {
            ej5.c("ImageAnalysisAnalyzer", "Failed to acquire image.", e);
        }
    }
}
