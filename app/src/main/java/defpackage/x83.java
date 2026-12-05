package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x83 {
    public static final x83 a = new x83();
    public static final v83 b = new v83(24576, 0);
    public static final a61 c;

    static {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(8);
        xv1.e(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        c = new a61(executorServiceNewFixedThreadPool);
    }

    public static Bitmap a(int i, byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i2 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        while (i > 0) {
            int i3 = i2 * 2;
            if (options.outWidth / i3 < i) {
                break;
            }
            i2 = i3;
        }
        while (Math.max(options.outWidth, options.outHeight) / i2 > 2048) {
            i2 *= 2;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i2;
        options2.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeByteArray(bArr, 0, length, options2);
    }

    public static Bitmap b(String str) {
        xv1.f(str, "url");
        return (Bitmap) b.get(str);
    }

    public static boolean c(String str) {
        xv1.f(str, "url");
        return b.get(str) != null;
    }

    public static void d(String str, Bitmap bitmap) {
        xv1.f(str, "url");
        b.put(str, bitmap);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, sj0 sj0Var) {
        w83 w83Var;
        x83 x83Var;
        if (sj0Var instanceof w83) {
            w83Var = (w83) sj0Var;
            int i = w83Var.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                w83Var.V = i - Integer.MIN_VALUE;
            } else {
                w83Var = new w83(this, sj0Var);
            }
        } else {
            w83Var = new w83(this, sj0Var);
        }
        Object objG = w83Var.T;
        tk0 tk0Var = tk0.R;
        int i2 = w83Var.V;
        pu4 pu4Var = pu4.a;
        if (i2 == 0) {
            o56.d(objG);
            if (!c(str)) {
                ip ipVar = new ip(str, null, 9);
                w83Var.R = this;
                w83Var.S = str;
                w83Var.V = 1;
                objG = l46.g(c, ipVar, w83Var);
                if (objG == tk0Var) {
                    return tk0Var;
                }
                x83Var = this;
            }
            return pu4Var;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = w83Var.S;
        x83Var = w83Var.R;
        o56.d(objG);
        Bitmap bitmap = (Bitmap) objG;
        if (bitmap != null) {
            x83Var.getClass();
            d(str, bitmap);
        }
        return pu4Var;
    }
}
