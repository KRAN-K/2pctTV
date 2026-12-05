package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class c36 {
    public static Bitmap a(int i, byte[] bArr) throws IOException {
        int i2 = 0;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, i, null);
        if (bitmapDecodeByteArray == null) {
            throw nx2.a(new IllegalStateException(), "Could not decode image data");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            i61 i61Var = new i61(byteArrayInputStream);
            byteArrayInputStream.close();
            switch (i61Var.c(1, "Orientation")) {
                case 3:
                case 4:
                    i2 = 180;
                    break;
                case 5:
                case 8:
                    i2 = 270;
                    break;
                case 6:
                case 7:
                    i2 = 90;
                    break;
            }
            if (i2 == 0) {
                return bitmapDecodeByteArray;
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(i2);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static ed3 b(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return ed3.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return ed3.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return ed3.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return ed3.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return ed3.SPDY_3;
        }
        if (str.equals("quic")) {
            return ed3.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }
}
