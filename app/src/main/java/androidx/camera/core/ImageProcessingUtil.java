package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import defpackage.ej5;
import defpackage.fs1;
import defpackage.vs1;
import defpackage.ws1;
import defpackage.zs1;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(ws1 ws1Var) {
        if (!d(ws1Var)) {
            ej5.b("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return;
        }
        int width = ws1Var.getWidth();
        int height = ws1Var.getHeight();
        int iX = ws1Var.e()[0].x();
        int iX2 = ws1Var.e()[1].x();
        int iX3 = ws1Var.e()[2].x();
        int iW = ws1Var.e()[0].w();
        int iW2 = ws1Var.e()[1].w();
        if (nativeShiftPixel(ws1Var.e()[0].v(), iX, ws1Var.e()[1].v(), iX2, ws1Var.e()[2].v(), iX3, iW, iW2, width, height, iW, iW2, iW2) != 0) {
            ej5.b("ImageProcessingUtil", "One pixel shift for YUV failure");
        }
    }

    public static fs1 b(ws1 ws1Var, zs1 zs1Var, ByteBuffer byteBuffer, int i, boolean z) {
        if (!d(ws1Var)) {
            ej5.b("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        System.currentTimeMillis();
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            ej5.b("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        Surface surface = zs1Var.getSurface();
        int width = ws1Var.getWidth();
        int height = ws1Var.getHeight();
        int iX = ws1Var.e()[0].x();
        int iX2 = ws1Var.e()[1].x();
        int iX3 = ws1Var.e()[2].x();
        int iW = ws1Var.e()[0].w();
        int iW2 = ws1Var.e()[1].w();
        if (nativeConvertAndroid420ToABGR(ws1Var.e()[0].v(), iX, ws1Var.e()[1].v(), iX2, ws1Var.e()[2].v(), iX3, iW, iW2, surface, byteBuffer, width, height, z ? iW : 0, z ? iW2 : 0, z ? iW2 : 0, i) != 0) {
            ej5.b("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            System.currentTimeMillis();
            ej5.a("ImageProcessingUtil");
            a++;
        }
        ws1 ws1VarH = zs1Var.h();
        if (ws1VarH == null) {
            ej5.b("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        fs1 fs1Var = new fs1(ws1VarH);
        fs1Var.a(new vs1(ws1VarH, ws1Var, 0));
        return fs1Var;
    }

    public static void c(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean d(ws1 ws1Var) {
        return ws1Var.getFormat() == 35 && ws1Var.e().length == 3;
    }

    public static fs1 e(ws1 ws1Var, zs1 zs1Var, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        String str;
        if (!d(ws1Var)) {
            ej5.b("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            ej5.b("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i > 0) {
            int width = ws1Var.getWidth();
            int height = ws1Var.getHeight();
            int iX = ws1Var.e()[0].x();
            int iX2 = ws1Var.e()[1].x();
            int iX3 = ws1Var.e()[2].x();
            int iW = ws1Var.e()[1].w();
            Image imageDequeueInputImage = imageWriter.dequeueInputImage();
            if (imageDequeueInputImage != null && nativeRotateYUV(ws1Var.e()[0].v(), iX, ws1Var.e()[1].v(), iX2, ws1Var.e()[2].v(), iX3, iW, imageDequeueInputImage.getPlanes()[0].getBuffer(), imageDequeueInputImage.getPlanes()[0].getRowStride(), imageDequeueInputImage.getPlanes()[0].getPixelStride(), imageDequeueInputImage.getPlanes()[1].getBuffer(), imageDequeueInputImage.getPlanes()[1].getRowStride(), imageDequeueInputImage.getPlanes()[1].getPixelStride(), imageDequeueInputImage.getPlanes()[2].getBuffer(), imageDequeueInputImage.getPlanes()[2].getRowStride(), imageDequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i) == 0) {
                imageWriter.queueInputImage(imageDequeueInputImage);
                ws1 ws1VarH = zs1Var.h();
                if (ws1VarH == null) {
                    ej5.b("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
                    return null;
                }
                fs1 fs1Var = new fs1(ws1VarH);
                fs1Var.a(new vs1(ws1VarH, ws1Var, 1));
                return fs1Var;
            }
            str = "ImageProcessingUtil";
        } else {
            str = "ImageProcessingUtil";
        }
        ej5.b(str, "rotate YUV failure");
        return null;
    }

    public static void f(byte[] bArr, Surface surface) {
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            ej5.b("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        }
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, ByteBuffer byteBuffer4, int i5, int i6, ByteBuffer byteBuffer5, int i7, int i8, ByteBuffer byteBuffer6, int i9, int i10, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i11, int i12, int i13);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
