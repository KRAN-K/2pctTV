package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o76 implements ServiceConnection {
    public final HashMap R = new HashMap();
    public int S = 2;
    public boolean T;
    public IBinder U;
    public final r56 V;
    public ComponentName W;
    public final /* synthetic */ wd6 X;

    public o76(wd6 wd6Var, r56 r56Var) {
        this.X = wd6Var;
        this.V = r56Var;
    }

    public final void a(String str, Executor executor) throws Throwable {
        this.S = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            wd6 wd6Var = this.X;
            fh0 fh0Var = wd6Var.g;
            Context context = wd6Var.e;
            try {
                boolean zC = fh0Var.c(context, str, this.V.a(context), this, 4225, executor);
                this.T = zC;
                if (zC) {
                    this.X.f.sendMessageDelayed(this.X.f.obtainMessage(1, this.V), this.X.i);
                } else {
                    this.S = 2;
                    try {
                        wd6 wd6Var2 = this.X;
                        wd6Var2.g.b(wd6Var2.e, this);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                StrictMode.setVmPolicy(vmPolicy);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                StrictMode.setVmPolicy(vmPolicy);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.X.d) {
            try {
                this.X.f.removeMessages(1, this.V);
                this.U = iBinder;
                this.W = componentName;
                Iterator it = this.R.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.S = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.X.d) {
            try {
                this.X.f.removeMessages(1, this.V);
                this.U = null;
                this.W = componentName;
                Iterator it = this.R.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.S = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
