package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ob3 {
    public static final LruCache a = new LruCache(12);

    public static Bitmap a(Context context, xb3 xb3Var) {
        Object objA;
        xv1.f(xb3Var, "p");
        int i = xb3Var.a;
        String str = xb3Var.c;
        if (c(str)) {
            String strD = d(i, str);
            LruCache lruCache = a;
            Bitmap bitmap = (Bitmap) lruCache.get(strD);
            if (bitmap != null) {
                return bitmap;
            }
            File fileB = b(context, i, str);
            if (fileB.exists()) {
                try {
                    objA = BitmapFactory.decodeFile(fileB.getPath());
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                Bitmap bitmap2 = (Bitmap) objA;
                if (bitmap2 == null) {
                    return null;
                }
                lruCache.put(strD, bitmap2);
                return bitmap2;
            }
        }
        return null;
    }

    public static File b(Context context, int i, String str) {
        return new File(new File(context.getApplicationContext().getFilesDir(), "profile_photos"), t00.p(d(i, str), ".jpg"));
    }

    public static boolean c(String str) {
        return str != null && k24.u(str, "photo-", false);
    }

    public static String d(int i, String str) {
        return t00.l(i, "_", str);
    }

    public static void e(Context context, int i, String str, byte[] bArr) throws IOException {
        File file = new File(context.getApplicationContext().getFilesDir(), "profile_photos");
        file.mkdirs();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                xv1.e(name, "getName(...)");
                if (k24.u(name, i + "_", false)) {
                    arrayList.add(file2);
                }
            }
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((File) obj).delete();
            }
        }
        File fileB = b(context, i, str);
        File file3 = new File(file, t00.p(fileB.getName(), ".part"));
        ka1.g(file3, bArr);
        file3.renameTo(fileB);
        a.remove(d(i, str));
    }
}
