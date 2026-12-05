package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.concurrent.atomic.AtomicReference;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ha3 extends FrameLayout {
    public ea3 R;
    public ia3 S;
    public final up3 T;
    public final ca3 U;
    public boolean V;
    public final bo2 W;
    public final AtomicReference a0;
    public final ja3 b0;
    public v20 c0;
    public final da3 d0;
    public final wv e0;
    public final qd1 f0;

    public ha3(ScanQrActivity scanQrActivity) {
        super(scanQrActivity, null, 0, 0);
        this.R = ea3.PERFORMANCE;
        ca3 ca3Var = new ca3();
        ca3Var.h = fa3.FILL_CENTER;
        this.U = ca3Var;
        this.V = true;
        this.W = new bo2(ga3.R);
        this.a0 = new AtomicReference();
        this.b0 = new ja3(ca3Var);
        this.d0 = new da3(this);
        this.e0 = new wv(this, 5);
        this.f0 = new qd1(this, 21);
        a96.a();
        Resources.Theme theme = scanQrActivity.getTheme();
        int[] iArr = cf3.a;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
        zz4.l(this, scanQrActivity, iArr, null, typedArrayObtainStyledAttributes, 0);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(1, ca3Var.h.R);
            for (fa3 fa3Var : fa3.values()) {
                if (fa3Var.R == integer) {
                    setScaleType(fa3Var);
                    int integer2 = typedArrayObtainStyledAttributes.getInteger(0, 0);
                    for (ea3 ea3Var : ea3.values()) {
                        if (ea3Var.R == integer2) {
                            setImplementationMode(ea3Var);
                            typedArrayObtainStyledAttributes.recycle();
                            new t14(scanQrActivity, new ki2(24));
                            if (getBackground() == null) {
                                setBackgroundColor(hj0.a(getContext(), R.color.black));
                            }
                            up3 up3Var = new up3(scanQrActivity, null, 0, 0);
                            up3Var.setBackgroundColor(-1);
                            up3Var.setAlpha(0.0f);
                            up3Var.setElevation(Float.MAX_VALUE);
                            this.T = up3Var;
                            up3Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(r54 r54Var, ea3 ea3Var) {
        boolean zEquals = r54Var.d.n().f().equals("androidx.camera.camera2.legacy");
        boolean z = (uu0.a.h(SurfaceViewStretchedQuirk.class) == null && uu0.a.h(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (Build.VERSION.SDK_INT > 24 && !zEquals && !z) {
            int iOrdinal = ea3Var.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal != 1) {
                throw new IllegalArgumentException("Invalid implementation mode: " + ea3Var);
            }
        }
        return true;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private is1 getScreenFlashInternal() {
        return this.T.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i;
    }

    private void setScreenFlashUiInfo(is1 is1Var) {
        ej5.a("PreviewView");
    }

    public final void a() {
        Rect rect;
        Display display;
        v20 v20Var;
        a96.a();
        if (this.S != null) {
            if (this.V && (display = getDisplay()) != null && (v20Var = this.c0) != null) {
                ca3 ca3Var = this.U;
                int iG = v20Var.g(display.getRotation());
                int rotation = display.getRotation();
                if (ca3Var.g) {
                    ca3Var.c = iG;
                    ca3Var.e = rotation;
                }
            }
            this.S.h();
        }
        ja3 ja3Var = this.b0;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        ja3Var.getClass();
        a96.a();
        synchronized (ja3Var) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = ja3Var.b) != null) {
                    ja3Var.a.a(size, layoutDirection, rect);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap getBitmap() {
        a96.a();
        ia3 ia3Var = this.S;
        if (ia3Var == null) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) ia3Var.c;
        Bitmap bitmapD = ia3Var.d();
        if (bitmapD == null) {
            return null;
        }
        ca3 ca3Var = (ca3) ia3Var.d;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        if (!ca3Var.f()) {
            return bitmapD;
        }
        Matrix matrixD = ca3Var.d();
        RectF rectFE = ca3Var.e(size, layoutDirection);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmapD.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixD);
        matrix.postScale(rectFE.width() / ca3Var.a.getWidth(), rectFE.height() / ca3Var.a.getHeight());
        matrix.postTranslate(rectFE.left, rectFE.top);
        canvas.drawBitmap(bitmapD, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public l20 getController() {
        a96.a();
        return null;
    }

    public ea3 getImplementationMode() {
        a96.a();
        return this.R;
    }

    public hl2 getMeteringPointFactory() {
        a96.a();
        return this.b0;
    }

    public bw2 getOutputTransform() {
        Matrix matrixC;
        ca3 ca3Var = this.U;
        a96.a();
        try {
            matrixC = ca3Var.c(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixC = null;
        }
        Rect rect = ca3Var.b;
        if (matrixC == null || rect == null) {
            ej5.a("PreviewView");
            return null;
        }
        RectF rectF = qj4.a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(qj4.a, rectF2, Matrix.ScaleToFit.FILL);
        matrixC.preConcat(matrix);
        if (this.S instanceof ta4) {
            matrixC.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            ej5.h("PreviewView");
        }
        new Size(rect.width(), rect.height());
        return new bw2();
    }

    public k52 getPreviewStreamState() {
        return this.W;
    }

    public fa3 getScaleType() {
        a96.a();
        return this.U.h;
    }

    public is1 getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        a96.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        ca3 ca3Var = this.U;
        if (!ca3Var.f()) {
            return null;
        }
        Matrix matrix = new Matrix(ca3Var.d);
        matrix.postConcat(ca3Var.c(size, layoutDirection));
        return matrix;
    }

    public x93 getSurfaceProvider() {
        a96.a();
        return this.f0;
    }

    public e15 getViewPort() {
        a96.a();
        if (getDisplay() == null) {
            return null;
        }
        getDisplay().getRotation();
        a96.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        new Rational(getWidth(), getHeight());
        getViewPortScaleType();
        getLayoutDirection();
        return new e15();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.d0, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.e0);
        ia3 ia3Var = this.S;
        if (ia3Var != null) {
            ia3Var.e();
        }
        a96.a();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.e0);
        ia3 ia3Var = this.S;
        if (ia3Var != null) {
            ia3Var.f();
        }
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.d0);
    }

    public void setController(l20 l20Var) {
        a96.a();
        a96.a();
        getViewPort();
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(ea3 ea3Var) {
        a96.a();
        this.R = ea3Var;
    }

    public void setScaleType(fa3 fa3Var) {
        a96.a();
        this.U.h = fa3Var;
        a();
        a96.a();
        getViewPort();
    }

    public void setScreenFlashOverlayColor(int i) {
        this.T.setBackgroundColor(i);
    }

    public void setScreenFlashWindow(Window window) {
        a96.a();
        this.T.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }
}
