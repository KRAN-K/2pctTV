package defpackage;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.LruCache;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lx3 {
    public static final lx3 a = new lx3();
    public static final LruCache b = new LruCache(12);

    public static Bitmap b(lx3 lx3Var, Bitmap bitmap, int i, float f, int i2) {
        if (Build.VERSION.SDK_INT >= 26 && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        }
        int width = bitmap.getWidth() / 4;
        if (width < 1) {
            width = 1;
        }
        int height = bitmap.getHeight() / 4;
        if (height < 1) {
            height = 1;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        xv1.e(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        int[] iArr = new int[2];
        Paint paint = new Paint();
        float f2 = f / 4.0f;
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        paint.setMaskFilter(new BlurMaskFilter(f2, BlurMaskFilter.Blur.NORMAL));
        Bitmap bitmapExtractAlpha = bitmapCreateScaledBitmap.extractAlpha(paint, iArr);
        xv1.e(bitmapExtractAlpha, "extractAlpha(...)");
        int i3 = i * 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth() + i3, bitmap.getHeight() + i3 + i2, Bitmap.Config.ARGB_8888);
        xv1.e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint2 = new Paint(2);
        paint2.setColor(-16777216);
        paint2.setAlpha(150);
        int i4 = (iArr[0] * 4) + i;
        int i5 = (iArr[1] * 4) + i2 + i;
        for (int i6 = 0; i6 < 1; i6++) {
            canvas.drawBitmap(bitmapExtractAlpha, (Rect) null, new Rect(i4, i5, (bitmapExtractAlpha.getWidth() * 4) + i4, (bitmapExtractAlpha.getHeight() * 4) + i5), paint2);
        }
        float f3 = i;
        canvas.drawBitmap(bitmap, f3, f3, (Paint) null);
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        bitmapExtractAlpha.recycle();
        return bitmapCreateBitmap;
    }

    public final void a(ImageView imageView, Bitmap bitmap) {
        Object objA;
        float f = imageView.getResources().getDisplayMetrics().density;
        int maxWidth = imageView.getMaxWidth();
        float maxWidth2 = (1 > maxWidth || maxWidth >= 100000) ? Float.MAX_VALUE : imageView.getMaxWidth() / bitmap.getWidth();
        int maxHeight = imageView.getMaxHeight();
        float fMin = Math.min(maxWidth2, (1 > maxHeight || maxHeight >= 100000) ? Float.MAX_VALUE : imageView.getMaxHeight() / bitmap.getHeight());
        Float fValueOf = Float.valueOf(fMin);
        float f2 = 0.0f;
        if (fMin == Float.MAX_VALUE || fMin <= 0.0f) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
        LruCache lruCache = b;
        Bitmap bitmap2 = (Bitmap) lruCache.get(bitmap);
        if (bitmap2 == null) {
            int i = (int) ((6.0f * f) / fFloatValue);
            if (i < 1) {
                i = 1;
            }
            try {
                objA = b(this, bitmap, i, (4.0f * f) / fFloatValue, (int) ((1.0f * f) / fFloatValue));
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            bitmap2 = (Bitmap) objA;
            if (bitmap2 != null) {
                lruCache.put(bitmap, bitmap2);
            } else {
                bitmap2 = null;
            }
        }
        if (bitmap2 != null) {
            bitmap = bitmap2;
        }
        imageView.setImageBitmap(bitmap);
        boolean z = imageView.getLayoutDirection() == 0;
        if (bitmap2 != null && z) {
            f2 = (-6.0f) * f;
        }
        imageView.setTranslationX(f2);
        ViewParent parent = imageView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setClipToPadding(false);
    }
}
