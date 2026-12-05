package defpackage;

import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import android.media.AudioFocusRequest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class uz1 {
    public static /* synthetic */ void C() {
    }

    public static /* synthetic */ NotificationChannel b() {
        return new NotificationChannel("clipbox_push", "ClipBox Notifications", 4);
    }

    public static /* synthetic */ NotificationChannel c(int i, String str, String str2) {
        return new NotificationChannel(str, str2, i);
    }

    public static /* synthetic */ PictureInPictureParams.Builder e() {
        return new PictureInPictureParams.Builder();
    }

    public static /* synthetic */ RemoteAction h(Icon icon, String str, String str2, PendingIntent pendingIntent) {
        return new RemoteAction(icon, str, str2, pendingIntent);
    }

    public static /* synthetic */ AudioFocusRequest.Builder j() {
        return new AudioFocusRequest.Builder(1);
    }

    public static /* synthetic */ void p() {
    }
}
