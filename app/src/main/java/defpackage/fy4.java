package defpackage;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fy4 implements dl3 {
    public static final hv2 d = new hv2("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new oy());
    public static final hv2 e = new hv2("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new ze1(28));
    public static final n34 f = new n34();
    public final ey4 a;
    public final ju b;
    public final n34 c = f;

    public fy4(ju juVar, ey4 ey4Var) {
        this.b = juVar;
        this.a = ey4Var;
    }

    public static Bitmap c(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, jx0 jx0Var) {
        Bitmap scaledFrameAtTime = null;
        if (Build.VERSION.SDK_INT >= 27 && i2 != Integer.MIN_VALUE && i3 != Integer.MIN_VALUE && jx0Var != jx0.c) {
            try {
                int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                int i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                if (i6 == 90 || i6 == 270) {
                    i5 = i4;
                    i4 = i5;
                }
                float fA = jx0Var.a(i4, i5, i2, i3);
                scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fA), Math.round(fA * i5));
            } catch (Throwable unused) {
                Log.isLoggable("VideoDecoder", 3);
            }
        }
        return scaledFrameAtTime == null ? mediaMetadataRetriever.getFrameAtTime(j, i) : scaledFrameAtTime;
    }

    @Override // defpackage.dl3
    public final boolean a(Object obj, lv2 lv2Var) {
        return true;
    }

    @Override // defpackage.dl3
    public final al3 b(Object obj, int i, int i2, lv2 lv2Var) throws IOException {
        long jLongValue = ((Long) lv2Var.c(d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException(cd2.n(jLongValue, "Requested frame must be non-negative, or DEFAULT_FRAME, given: "));
        }
        Integer num = (Integer) lv2Var.c(e);
        if (num == null) {
            num = 2;
        }
        jx0 jx0Var = (jx0) lv2Var.c(jx0.e);
        if (jx0Var == null) {
            jx0Var = jx0.d;
        }
        jx0 jx0Var2 = jx0Var;
        this.c.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                this.a.h(mediaMetadataRetriever, obj);
                Bitmap bitmapC = c(mediaMetadataRetriever, jLongValue, num.intValue(), i, i2, jx0Var2);
                mediaMetadataRetriever.release();
                return ku.e(this.b, bitmapC);
            } catch (RuntimeException e2) {
                throw new IOException(e2);
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }
}
