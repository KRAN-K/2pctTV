package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ao4 {
    public static Bitmap b;
    public static Bitmap c;
    public static volatile Bitmap f;
    public static Bitmap i;
    public static Bitmap j;
    public static Bitmap k;
    public static final ao4 a = new ao4();
    public static final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public static final HashMap e = new HashMap();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final Handler h = new Handler(Looper.getMainLooper());

    public static void a(bf1 bf1Var) {
        xv1.f(bf1Var, "l");
        d.add(bf1Var);
    }

    public static Bitmap b(Bitmap bitmap, float f2) {
        int height = (int) ((bitmap.getHeight() / bitmap.getWidth()) * 480);
        int i2 = height < 1 ? 1 : height;
        Bitmap bitmapCopy = Bitmap.createScaledBitmap(bitmap, 480, i2, true).copy(Bitmap.Config.ARGB_8888, true);
        if (bitmapCopy == null) {
            return bitmap;
        }
        int i3 = i2 * 480;
        int[] iArr = new int[i3];
        int i4 = i2;
        bitmapCopy.getPixels(iArr, 0, 480, 0, 0, 480, i4);
        int[] iArr2 = new int[i3];
        int iD = q46.d((int) (10 * f2), 0, 40);
        int i5 = iD <= 0 ? 0 : 3;
        for (int i6 = 0; i6 < i5; i6++) {
            int[] iArr3 = iArr;
            int[] iArr4 = iArr2;
            d(iArr3, iArr4, 480, i4, iD, true);
            iArr = iArr3;
            iArr2 = iArr4;
            d(iArr2, iArr, 480, i4, iD, false);
        }
        bitmapCopy.recycle();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, 480, i4, config);
        xv1.e(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), config);
        xv1.e(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.35f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        bitmapCreateBitmap.recycle();
        return bitmapCreateBitmap2;
    }

    public static Bitmap c(ao4 ao4Var, Bitmap bitmap) {
        Object objA;
        try {
            j93 j93Var = j93.a;
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            objA = Float.valueOf(j93.o0(r66.c()));
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object objValueOf = Float.valueOf(0.87f);
        if (objA instanceof dm3) {
            objA = objValueOf;
        }
        return b(bitmap, ((Number) objA).floatValue());
    }

    public static void d(int[] iArr, int[] iArr2, int i2, int i3, int i4, boolean z) {
        int i5 = z ? i2 : i3;
        int i6 = z ? i3 : i2;
        int i7 = 1;
        int i8 = (i4 * 2) + 1;
        int i9 = 0;
        while (i9 < i6) {
            int i10 = z ? i9 * i2 : i9;
            int i11 = z ? i7 : i2;
            int i12 = -i4;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            if (i12 <= i4) {
                while (true) {
                    int i16 = iArr[(q46.d(i12, 0, i5 - 1) * i11) + i10];
                    i13 += (i16 >> 16) & 255;
                    i14 += (i16 >> 8) & 255;
                    i15 += i16 & 255;
                    if (i12 == i4) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            int i17 = 0;
            while (i17 < i5) {
                iArr2[(i17 * i11) + i10] = ((i13 / i8) << 16) | (-16777216) | ((i14 / i8) << 8) | (i15 / i8);
                int i18 = i5 - 1;
                int i19 = iArr[(q46.d(i17 - i4, 0, i18) * i11) + i10];
                int i20 = iArr[(q46.d(i17 + i4 + i7, 0, i18) * i11) + i10];
                i13 += ((i20 >> 16) & 255) - ((i19 >> 16) & 255);
                i14 += ((i20 >> 8) & 255) - ((i19 >> 8) & 255);
                i15 += (i20 & 255) - (i19 & 255);
                i17++;
                i7 = 1;
            }
            i9++;
            i7 = 1;
        }
    }

    public static Bitmap e() {
        Object objA;
        try {
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            objA = r66.c();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Bitmap bitmap = null;
        if (objA instanceof dm3) {
            objA = null;
        }
        ClipBoxApplication clipBoxApplication2 = (ClipBoxApplication) objA;
        if (clipBoxApplication2 != null) {
            j93 j93Var = j93.a;
            String strN0 = j93.n0(clipBoxApplication2);
            if (!strN0.equals("art")) {
                HashMap map = e;
                Object objC = map.get(strN0);
                if (objC == null) {
                    objC = c(a, g(480, 270, strN0));
                    map.put(strN0, objC);
                }
                bitmap = (Bitmap) objC;
            }
        }
        return bitmap == null ? b : bitmap;
    }

    public static void f(Bitmap bitmap, int i2, int i3, Rect rect, RectF rectF) {
        xv1.f(bitmap, "bmp");
        xv1.f(rect, "dest");
        xv1.f(rectF, "out");
        if (i2 <= 0 || i3 <= 0 || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            rectF.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
            return;
        }
        float f2 = i2;
        float f3 = i3;
        float fMax = Math.max(f2 / bitmap.getWidth(), f3 / bitmap.getHeight());
        float width = (f2 - (bitmap.getWidth() * fMax)) / 2.0f;
        float height = (f3 - (bitmap.getHeight() * fMax)) / 2.0f;
        rectF.set(q46.c((rect.left - width) / fMax, 0.0f, bitmap.getWidth()), q46.c((rect.top - height) / fMax, 0.0f, bitmap.getHeight()), q46.c((rect.right - width) / fMax, 0.0f, bitmap.getWidth()), q46.c((rect.bottom - height) / fMax, 0.0f, bitmap.getHeight()));
        float f4 = rectF.right;
        float f5 = rectF.left;
        if (f4 - f5 < 1.0f) {
            rectF.right = f5 + 1.0f;
        }
        float f6 = rectF.bottom;
        float f7 = rectF.top;
        if (f6 - f7 < 1.0f) {
            rectF.bottom = f7 + 1.0f;
        }
    }

    public static Bitmap g(int i2, int i3, String str) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        xv1.e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        qw2 qw2Var = xv1.a(str, "sunset") ? new qw2(-14020583, jc0.v(new qw2(new float[]{0.15f, 0.65f, 0.85f}, -2608068), new qw2(new float[]{0.85f, 0.15f, 0.8f}, -878024), new qw2(new float[]{0.55f, 1.0f, 0.7f}, -5753218))) : xv1.a(str, "ocean") ? new qw2(-16112592, jc0.v(new qw2(new float[]{0.12f, 0.3f, 0.85f}, -15227730), new qw2(new float[]{0.88f, 0.85f, 0.8f}, -13851044), new qw2(new float[]{0.6f, 0.02f, 0.7f}, -15049008))) : new qw2(-15722945, jc0.v(new qw2(new float[]{0.18f, 0.25f, 0.85f}, -12692776), new qw2(new float[]{0.88f, 0.55f, 0.85f}, -7454244), new qw2(new float[]{0.45f, 1.0f, 0.75f}, -14717758)));
        int iIntValue = ((Number) qw2Var.R).intValue();
        List<qw2> list = (List) qw2Var.S;
        canvas.drawColor(iIntValue);
        Paint paint = new Paint(1);
        for (qw2 qw2Var2 : list) {
            float[] fArr = (float[]) qw2Var2.R;
            int iIntValue2 = ((Number) qw2Var2.S).intValue();
            float f2 = fArr[0] * i2;
            float f3 = fArr[1] * i3;
            float fMax = fArr[2] * Math.max(i2, i3);
            paint.setShader(new RadialGradient(f2, f3, fMax, new int[]{iIntValue2, 16777215 & iIntValue2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawCircle(f2, f3, fMax, paint);
        }
        return bitmapCreateBitmap;
    }

    public static void i(bf1 bf1Var) {
        xv1.f(bf1Var, "l");
        d.remove(bf1Var);
    }

    public static void j(Bitmap bitmap) {
        if (c == bitmap || f == bitmap) {
            return;
        }
        f = bitmap;
        g.execute(new j73(bitmap, 18));
    }

    public static Bitmap k(Bitmap bitmap, int i2, int i3) {
        Object objA;
        int i4 = i2 < 8 ? 8 : i2;
        try {
            float height = bitmap.getHeight();
            int width = bitmap.getWidth();
            if (width < 1) {
                width = 1;
            }
            int i5 = (int) ((height / width) * i4);
            int i6 = i5 < 1 ? 1 : i5;
            Bitmap bitmapCopy = Bitmap.createScaledBitmap(bitmap, i4, i6, true).copy(Bitmap.Config.ARGB_8888, true);
            if (bitmapCopy == null) {
                objA = null;
            } else {
                int i7 = i4 * i6;
                int[] iArr = new int[i7];
                int i8 = i6;
                int i9 = i4;
                bitmapCopy.getPixels(iArr, 0, i9, 0, 0, i9, i8);
                int[] iArr2 = new int[i7];
                for (int i10 = 0; i10 < 3; i10++) {
                    int[] iArr3 = iArr;
                    int[] iArr4 = iArr2;
                    d(iArr3, iArr4, i9, i8, q46.d(i3, 1, 40), true);
                    iArr = iArr3;
                    iArr2 = iArr4;
                    d(iArr2, iArr, i9, i8, q46.d(i3, 1, 40), false);
                }
                bitmapCopy.recycle();
                objA = Bitmap.createBitmap(iArr, i9, i8, Bitmap.Config.ARGB_8888);
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (Bitmap) (objA instanceof dm3 ? null : objA);
    }

    public final void h() {
        Object objA;
        e.clear();
        Bitmap bitmap = k;
        if (bitmap != null) {
            try {
                objA = c(this, bitmap);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            Bitmap bitmap2 = (Bitmap) objA;
            if (bitmap2 != null) {
                b = bitmap2;
            }
        }
        Iterator it = d.iterator();
        while (it.hasNext()) {
            ((bf1) it.next()).invoke();
        }
    }
}
