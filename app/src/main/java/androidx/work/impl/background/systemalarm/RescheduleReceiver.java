package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.g65;
import defpackage.z62;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = z62.e("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        z62 z62VarD = z62.d();
        Objects.toString(intent);
        z62VarD.getClass();
        try {
            g65 g65VarE = g65.e(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            synchronized (g65.o) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = g65VarE.k;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    g65VarE.k = pendingResultGoAsync;
                    if (g65VarE.j) {
                        pendingResultGoAsync.finish();
                        g65VarE.k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (IllegalStateException e) {
            z62.d().b(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
