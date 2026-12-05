package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gu implements fl3 {
    public static final hv2 S = hv2.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final hv2 T = new hv2("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, hv2.e);
    public final b96 R;

    public gu(b96 b96Var) {
        this.R = b96Var;
    }

    @Override // defpackage.j31
    public final boolean l(Object obj, File file, lv2 lv2Var) throws Throwable {
        boolean z;
        b96 b96Var = this.R;
        Bitmap bitmap = (Bitmap) ((al3) obj).get();
        hv2 hv2Var = T;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) lv2Var.c(hv2Var);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = x62.a;
        SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) lv2Var.c(S)).intValue();
        OutputStream pxVar = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        pxVar = new px(fileOutputStream, b96Var);
                        bitmap.compress(compressFormat, iIntValue, pxVar);
                        pxVar.close();
                        try {
                            pxVar.close();
                        } catch (IOException unused) {
                        }
                        z = true;
                    } catch (IOException unused2) {
                        pxVar = fileOutputStream;
                        Log.isLoggable("BitmapEncoder", 3);
                        if (pxVar != null) {
                            try {
                                pxVar.close();
                            } catch (IOException unused3) {
                            }
                        }
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        pxVar = fileOutputStream;
                        if (pxVar != null) {
                            try {
                                pxVar.close();
                            } catch (IOException unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused5) {
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Objects.toString(compressFormat);
                jw4.c(bitmap);
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(lv2Var.c(hv2Var));
                bitmap.hasAlpha();
            }
            return z;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // defpackage.fl3
    public final int n(lv2 lv2Var) {
        return 2;
    }
}
