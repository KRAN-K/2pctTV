package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hs0 implements SurfaceTexture.OnFrameAvailableListener {
    public final av2 R;
    public final HandlerThread S;
    public final zj1 T;
    public final Handler U;
    public final AtomicBoolean V;
    public final float[] W;
    public final float[] X;
    public final LinkedHashMap Y;
    public int Z;
    public boolean a0;
    public final ArrayList b0;

    public hs0(e01 e01Var) {
        Map map = Collections.EMPTY_MAP;
        this.V = new AtomicBoolean(false);
        this.W = new float[16];
        this.X = new float[16];
        this.Y = new LinkedHashMap();
        this.Z = 0;
        this.a0 = false;
        this.b0 = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.S = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.U = handler;
        this.T = new zj1(handler);
        this.R = new av2();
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
            e();
            throw e2;
        }
    }

    public final void a() {
        if (this.a0 && this.Z == 0) {
            LinkedHashMap linkedHashMap = this.Y;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((l54) it.next()).close();
            }
            ArrayList arrayList = this.b0;
            if (arrayList.size() > 0) {
                ((rl) arrayList.get(0)).getClass();
                new Exception("Failed to snapshot: DefaultSurfaceProcessor is released.");
                throw null;
            }
            linkedHashMap.clear();
            av2 av2Var = this.R;
            if (av2Var.a.getAndSet(false)) {
                sg1.c(av2Var.c);
                av2Var.h();
            }
            this.S.quit();
        }
    }

    public final void b(Runnable runnable, Runnable runnable2) {
        try {
            this.T.execute(new q7(this, runnable2, runnable, 12));
        } catch (RejectedExecutionException unused) {
            ej5.i("DefaultSurfaceProcessor");
            runnable2.run();
        }
    }

    public final void c(Exception exc) {
        ArrayList arrayList = this.b0;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            ((rl) arrayList.get(0)).getClass();
            throw null;
        }
    }

    public final Bitmap d(Size size, float[] fArr, int i) {
        float[] fArr2 = (float[]) fArr.clone();
        ak5.a(fArr2, i);
        ak5.b(fArr2);
        Size sizeE = qj4.e(size, i);
        av2 av2Var = this.R;
        av2Var.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeE.getHeight() * sizeE.getWidth() * 4);
        n26.a("ByteBuffer capacity is not equal to width * height * 4.", byteBufferAllocateDirect.capacity() == (sizeE.getHeight() * sizeE.getWidth()) * 4);
        n26.a("ByteBuffer is not direct.", byteBufferAllocateDirect.isDirect());
        int[] iArr = sg1.a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        sg1.b("glGenTextures");
        int i2 = iArr2[0];
        GLES20.glActiveTexture(33985);
        sg1.b("glActiveTexture");
        GLES20.glBindTexture(3553, i2);
        sg1.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeE.getWidth(), sizeE.getHeight(), 0, 6407, 5121, null);
        sg1.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        sg1.b("glGenFramebuffers");
        int i3 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i3);
        sg1.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        sg1.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        sg1.b("glActiveTexture");
        GLES20.glBindTexture(36197, av2Var.m);
        sg1.b("glBindTexture");
        av2Var.i = null;
        GLES20.glViewport(0, 0, sizeE.getWidth(), sizeE.getHeight());
        GLES20.glScissor(0, 0, sizeE.getWidth(), sizeE.getHeight());
        qg1 qg1Var = av2Var.k;
        qg1Var.getClass();
        if (qg1Var instanceof rg1) {
            GLES20.glUniformMatrix4fv(((rg1) qg1Var).f, 1, false, fArr2, 0);
            sg1.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        sg1.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeE.getWidth(), sizeE.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        sg1.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        sg1.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
        sg1.b("glDeleteFramebuffers");
        int i4 = av2Var.m;
        GLES20.glActiveTexture(33984);
        sg1.b("glActiveTexture");
        GLES20.glBindTexture(36197, i4);
        sg1.b("glBindTexture");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeE.getWidth(), sizeE.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.c(bitmapCreateBitmap, byteBufferAllocateDirect, sizeE.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void e() {
        if (this.V.getAndSet(true)) {
            return;
        }
        b(new dp0(this, 4), new z8(1));
    }

    public final void f(vk4 vk4Var) {
        ArrayList arrayList = this.b0;
        if (arrayList.isEmpty()) {
            return;
        }
        if (vk4Var == null) {
            c(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    byteArrayOutputStream.close();
                    return;
                }
                ((rl) it.next()).getClass();
                Bitmap bitmapD = d((Size) vk4Var.S, (float[]) vk4Var.T, 0);
                byteArrayOutputStream.reset();
                bitmapD.compress(Bitmap.CompressFormat.JPEG, 0, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Surface surface = (Surface) vk4Var.R;
                Objects.requireNonNull(byteArray);
                ImageProcessingUtil.f(byteArray, surface);
                throw null;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            c(e);
        }
        c(e);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.V.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.W;
        surfaceTexture.getTransformMatrix(fArr);
        vk4 vk4Var = null;
        for (Map.Entry entry : this.Y.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            l54 l54Var = (l54) entry.getKey();
            float[] fArr2 = l54Var.V;
            float[] fArr3 = this.X;
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
            int i = l54Var.T;
            if (i == 34) {
                try {
                    this.R.j(surfaceTexture.getTimestamp(), fArr3, surface);
                } catch (RuntimeException e) {
                    ej5.c("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            } else {
                n26.f("Unsupported format: " + i, i == 256);
                n26.f("Only one JPEG output is supported.", vk4Var == null);
                vk4Var = new vk4(surface, l54Var.U, (float[]) fArr3.clone());
            }
        }
        try {
            f(vk4Var);
        } catch (RuntimeException e2) {
            c(e2);
        }
    }
}
