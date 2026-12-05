package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bi1 {
    public static final Object a = new Object();
    public static wd6 b;
    public static HandlerThread c;

    public static wd6 a(Context context) {
        synchronized (a) {
            try {
                if (b == null) {
                    b = new wd6(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    public final void b(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        r56 r56Var = new r56(str, str2, z);
        wd6 wd6Var = (wd6) this;
        k26.i(serviceConnection, "ServiceConnection must not be null");
        synchronized (wd6Var.d) {
            try {
                o76 o76Var = (o76) wd6Var.d.get(r56Var);
                if (o76Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(r56Var.toString()));
                }
                if (!o76Var.R.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(r56Var.toString()));
                }
                o76Var.R.remove(serviceConnection);
                if (o76Var.R.isEmpty()) {
                    wd6Var.f.sendMessageDelayed(wd6Var.f.obtainMessage(0, r56Var), wd6Var.h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract boolean c(r56 r56Var, jn5 jn5Var, String str, Executor executor);
}
