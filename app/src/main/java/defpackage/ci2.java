package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ci2 {
    public static final boolean b = Log.isLoggable("MediaSessionManager", 3);
    public static final Object c = new Object();
    public static volatile ci2 d;
    public wh2 a;

    public static ci2 a(PlayerActivity playerActivity) {
        ci2 ci2Var;
        if (playerActivity == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        synchronized (c) {
            try {
                if (d == null) {
                    Context applicationContext = playerActivity.getApplicationContext();
                    ci2 ci2Var2 = new ci2();
                    if (Build.VERSION.SDK_INT >= 28) {
                        yh2 yh2Var = new yh2(applicationContext);
                        ci2Var2.a = yh2Var;
                    } else {
                        ci2Var2.a = new wh2(applicationContext);
                    }
                    d = ci2Var2;
                }
                ci2Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ci2Var;
    }
}
