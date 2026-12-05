package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class qx0 {
    public static /* bridge */ /* synthetic */ ColorStateListDrawable f(Drawable drawable) {
        return (ColorStateListDrawable) drawable;
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint h() {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
    }

    public static /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint i(int i, int i2, int i3) {
        return new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, i3);
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint j(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* synthetic */ MediaSession k(Context context) {
        return new MediaSession(context, "CastMediaSession", null);
    }

    public static /* synthetic */ MediaSession l(Context context, Bundle bundle, String str) {
        return new MediaSession(context, str, bundle);
    }

    public static /* synthetic */ SurfaceControl.Transaction n() {
        return new SurfaceControl.Transaction();
    }

    public static /* synthetic */ void q() {
    }
}
