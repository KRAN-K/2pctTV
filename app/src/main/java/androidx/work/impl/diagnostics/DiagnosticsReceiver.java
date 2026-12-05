package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.g65;
import defpackage.xu2;
import defpackage.yu2;
import defpackage.z62;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = z62.e("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        z62.d().getClass();
        try {
            g65.e(context).b((yu2) new xu2(0, DiagnosticsWorker.class).a());
        } catch (IllegalStateException e) {
            z62.d().b(a, "WorkManager is not initialized", e);
        }
    }
}
