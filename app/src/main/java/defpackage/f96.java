package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class f96 {
    public static Boolean a;
    public static Boolean b;
    public static Boolean c;
    public static Boolean d;
    public static Boolean e;
    public static Boolean f;
    public static Boolean g;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f == null) {
            f = Boolean.valueOf(Build.VERSION.SDK_INT >= 26 && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        return f.booleanValue();
    }

    public static boolean b(Resources resources) {
        boolean z = false;
        if (resources == null) {
            return false;
        }
        if (d == null) {
            Configuration configuration = resources.getConfiguration();
            if ((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600) {
                z = true;
            }
            d = Boolean.valueOf(z);
        }
        return d.booleanValue();
    }

    public static boolean c(Context context) {
        Resources resources = context.getResources();
        if (resources == null) {
            return false;
        }
        if (b == null) {
            b = Boolean.valueOf((resources.getConfiguration().screenLayout & 15) > 3 || b(resources));
        }
        return b.booleanValue();
    }

    public static boolean d(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (g == null) {
            g = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.tv") || packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback"));
        }
        return g.booleanValue();
    }

    public static boolean e(Bitmap bitmap) {
        Object objA;
        try {
            int height = bitmap.getHeight() * 64;
            int width = bitmap.getWidth();
            boolean z = true;
            if (width < 1) {
                width = 1;
            }
            int iD = q46.d(height / width, 1, 64);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, 64, iD, true);
            xv1.e(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            int i = iD * 64;
            int[] iArr = new int[i];
            bitmapCreateScaledBitmap.getPixels(iArr, 0, 64, 0, 0, 64, iD);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            double d2 = 0.0d;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = iArr[i3];
                if ((i4 >>> 24) >= 128) {
                    i2++;
                    d2 = (((((double) (i4 & 255)) * 0.0722d) + ((((double) ((i4 >> 8) & 255)) * 0.7152d) + (((double) ((i4 >> 16) & 255)) * 0.2126d))) / 255.0d) + d2;
                }
            }
            if (i2 < i / 40 || d2 / ((double) i2) < 0.3d) {
                z = false;
            }
            objA = Boolean.valueOf(z);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        return ((Boolean) objA).booleanValue();
    }
}
