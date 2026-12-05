package defpackage;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class m74 {
    public static void a(Service service, int i, Notification notification, int i2) {
        try {
            service.startForeground(i, notification, i2);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            z62 z62VarD = z62.d();
            int i3 = SystemForegroundService.W;
            z62VarD.getClass();
        } catch (SecurityException unused2) {
            z62 z62VarD2 = z62.d();
            int i4 = SystemForegroundService.W;
            z62VarD2.getClass();
        }
    }
}
