package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sp0 implements gh0 {
    public final Context R;
    public final sp5 S;
    public boolean T;
    public boolean U;
    public final td V = new td(this, 4);

    public sp0(Context context, sp5 sp5Var) {
        this.R = context.getApplicationContext();
        this.S = sp5Var;
    }

    public static boolean k(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        j26.c(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
            return true;
        }
    }

    @Override // defpackage.b32
    public final void e() {
        if (this.U) {
            this.R.unregisterReceiver(this.V);
            this.U = false;
        }
    }

    @Override // defpackage.b32
    public final void j() {
        if (this.U) {
            return;
        }
        Context context = this.R;
        this.T = k(context);
        try {
            context.registerReceiver(this.V, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.U = true;
        } catch (SecurityException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
        }
    }

    @Override // defpackage.b32
    public final void d() {
    }
}
