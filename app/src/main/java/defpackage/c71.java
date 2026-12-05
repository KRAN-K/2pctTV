package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class c71 {
    public static c73 a(Context context, g71 g71Var, boolean z, String str) {
        MediaMetricsManager mediaMetricsManagerC = gd2.c(context.getSystemService("media_metrics"));
        hd2 hd2Var = mediaMetricsManagerC == null ? null : new hd2(context, mediaMetricsManagerC.createPlaybackSession());
        if (hd2Var == null) {
            qi5.g("MediaMetricsService unavailable.");
            return new c73(LogSessionId.LOG_SESSION_ID_NONE, str);
        }
        if (z) {
            ap0 ap0Var = g71Var.j0;
            ap0Var.getClass();
            ap0Var.W.a(hd2Var);
        }
        return new c73(hd2Var.c.getSessionId(), str);
    }
}
