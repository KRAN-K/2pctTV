package defpackage;

import android.content.ComponentName;
import android.media.session.MediaSession;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class rh2 {
    public static void a(zg2 zg2Var, ComponentName componentName) {
        MediaSession mediaSession = zg2Var.a.a;
        mediaSession.getClass();
        mediaSession.setMediaButtonBroadcastReceiver(componentName);
    }
}
