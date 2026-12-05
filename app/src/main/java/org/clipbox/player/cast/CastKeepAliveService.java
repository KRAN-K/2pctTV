package org.clipbox.player.cast;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import defpackage.c24;
import defpackage.fr2;
import defpackage.mr2;
import defpackage.r2;
import defpackage.ur2;
import defpackage.uz1;
import defpackage.xv1;
import defpackage.ys3;
import defpackage.zs3;
import java.lang.ref.WeakReference;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CastKeepAliveService extends Service {
    public static volatile boolean T = false;
    public static volatile String U = "";
    public static volatile String V = "";
    public static volatile Bitmap W = null;
    public static volatile boolean X = true;
    public PowerManager.WakeLock R;
    public WifiManager.WifiLock S;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        PowerManager.WakeLock wakeLock;
        WifiManager.WifiLock wifiLock;
        super.onDestroy();
        try {
            WifiManager.WifiLock wifiLock2 = this.S;
            if (wifiLock2 != null && wifiLock2.isHeld() && (wifiLock = this.S) != null) {
                wifiLock.release();
            }
        } catch (Throwable unused) {
        }
        try {
            PowerManager.WakeLock wakeLock2 = this.R;
            if (wakeLock2 != null && wakeLock2.isHeld() && (wakeLock = this.R) != null) {
                wakeLock.release();
            }
        } catch (Throwable unused2) {
        }
        this.S = null;
        this.R = null;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0158 -> B:89:0x015b). Please report as a decompilation issue!!! */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        WifiManager.WifiLock wifiLock;
        PowerManager.WakeLock wakeLock;
        PlayerActivity playerActivity;
        Object systemService = getSystemService("notification");
        xv1.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26 && notificationManager.getNotificationChannel("cast_keepalive") == null) {
            uz1.p();
            NotificationChannel notificationChannelD = r2.d(getString(R.string.cast_keepalive_title));
            notificationChannelD.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannelD);
        }
        PendingIntent activity = null;
        try {
            WeakReference weakReference = PlayerActivity.h9;
            if (weakReference == null || (playerActivity = (PlayerActivity) weakReference.get()) == null || playerActivity.isFinishing() || playerActivity.isDestroyed()) {
                Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
                if (launchIntentForPackage != null) {
                    activity = PendingIntent.getActivity(this, 0, launchIntentForPackage, 201326592);
                }
            } else {
                Intent intent2 = new Intent(this, (Class<?>) PlayerActivity.class);
                intent2.addFlags(872415232);
                intent2.putExtra("extra_reopen", true);
                activity = PendingIntent.getActivity(this, 3, intent2, 201326592);
            }
        } catch (Throwable unused) {
        }
        boolean z = X;
        mr2 mr2Var = new mr2(this, "cast_keepalive");
        String string = U;
        if (c24.J(string)) {
            string = getString(R.string.cast_keepalive_title);
            xv1.e(string, "getString(...)");
        }
        mr2Var.e = mr2.b(string);
        String string2 = V;
        if (c24.J(string2)) {
            string2 = getString(R.string.cast_keepalive_text);
            xv1.e(string2, "getString(...)");
        }
        mr2Var.f = mr2.b(string2);
        mr2Var.x.icon = R.drawable.ic_cast;
        mr2Var.c(2, true);
        mr2Var.i = -1;
        mr2Var.t = 1;
        mr2Var.g = activity;
        if (T) {
            Bitmap bitmap = W;
            if (bitmap != null) {
                mr2Var.d(bitmap);
            }
            mr2Var.b.add(new fr2(z ? R.drawable.ic_pause : R.drawable.ic_play, getString(z ? R.string.cast_pause : R.string.cast_play), PendingIntent.getBroadcast(this, 1, new Intent("org.clipbox.player.cast.PLAYPAUSE").setPackage(getPackageName()), 201326592)));
            mr2Var.b.add(new fr2(R.drawable.ic_stop, getString(R.string.cast_stop_button), PendingIntent.getBroadcast(this, 2, new Intent("org.clipbox.player.cast.STOP").setPackage(getPackageName()), 201326592)));
            ur2 ur2Var = new ur2();
            ur2Var.a = new int[]{0, 1};
            mr2Var.e(ur2Var);
        }
        Notification notificationA = mr2Var.a();
        xv1.e(notificationA, "build(...)");
        try {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 < 29) {
                startForeground(4711, notificationA);
            } else if (i3 >= 34) {
                zs3.a(this, 4711, notificationA, 2);
            } else if (i3 >= 29) {
                ys3.a(this, 4711, notificationA, 2);
            } else {
                startForeground(4711, notificationA);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        try {
            if (this.R == null) {
                Object systemService2 = getSystemService("power");
                xv1.d(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                this.R = ((PowerManager) systemService2).newWakeLock(1, "clipbox:castKeepAlive");
            }
            PowerManager.WakeLock wakeLock2 = this.R;
            if (wakeLock2 != null && !wakeLock2.isHeld() && (wakeLock = this.R) != null) {
                wakeLock.acquire(21600000L);
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
        try {
            if (this.S == null) {
                Object systemService3 = getApplicationContext().getSystemService("wifi");
                xv1.d(systemService3, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                this.S = ((WifiManager) systemService3).createWifiLock(Build.VERSION.SDK_INT >= 29 ? 4 : 3, "clipbox:castKeepAliveWifi");
            }
            WifiManager.WifiLock wifiLock2 = this.S;
            if (wifiLock2 != null && !wifiLock2.isHeld() && (wifiLock = this.S) != null) {
                wifiLock.acquire();
            }
        } catch (Throwable th3) {
            th3.getMessage();
        }
        return 2;
    }
}
