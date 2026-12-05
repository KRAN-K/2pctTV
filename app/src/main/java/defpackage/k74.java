package defpackage;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k74 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Notification S;
    public final /* synthetic */ int T;
    public final /* synthetic */ SystemForegroundService U;

    public k74(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.U = systemForegroundService;
        this.R = i;
        this.S = notification;
        this.T = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = Build.VERSION.SDK_INT;
        int i2 = this.T;
        Notification notification = this.S;
        int i3 = this.R;
        SystemForegroundService systemForegroundService = this.U;
        if (i >= 31) {
            m74.a(systemForegroundService, i3, notification, i2);
        } else if (i >= 29) {
            l74.a(systemForegroundService, i3, notification, i2);
        } else {
            systemForegroundService.startForeground(i3, notification);
        }
    }
}
