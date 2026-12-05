package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yi3 extends hf2 implements ServiceConnection {
    public static final /* synthetic */ int h0 = 0;
    public final ComponentName Z;
    public final ui3 a0;
    public final ArrayList b0;
    public boolean c0;
    public boolean d0;
    public si3 e0;
    public boolean f0;
    public li2 g0;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public yi3(Context context, ComponentName componentName) {
        super(context, new b11(componentName, 15));
        this.b0 = new ArrayList();
        this.Z = componentName;
        this.a0 = new ui3();
    }

    @Override // defpackage.hf2
    public final ff2 c(String str) {
        if (str == null) {
            throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
        }
        if2 if2Var = this.X;
        if (if2Var == null) {
            return null;
        }
        List list = if2Var.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((oe2) list.get(i)).d().equals(str)) {
                wi3 wi3Var = new wi3(this, str);
                this.b0.add(wi3Var);
                if (this.f0) {
                    wi3Var.b(this.e0);
                }
                m();
                return wi3Var;
            }
        }
        return null;
    }

    @Override // defpackage.hf2
    public final gf2 d(String str) {
        if (str != null) {
            return j(str, null);
        }
        throw new IllegalArgumentException("routeId cannot be null");
    }

    @Override // defpackage.hf2
    public final gf2 e(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return j(str, str2);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    @Override // defpackage.hf2
    public final void f(qe2 qe2Var) {
        if (this.f0) {
            si3 si3Var = this.e0;
            int i = si3Var.d;
            si3Var.d = i + 1;
            si3Var.b(10, i, 0, qe2Var != null ? qe2Var.a : null, null);
        }
        m();
    }

    public final void i() {
        if (this.d0) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.Z);
        try {
            this.d0 = this.R.bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
        } catch (SecurityException unused) {
        }
    }

    public final xi3 j(String str, String str2) {
        if2 if2Var = this.X;
        if (if2Var == null) {
            return null;
        }
        List list = if2Var.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((oe2) list.get(i)).d().equals(str)) {
                xi3 xi3Var = new xi3(this, str, str2);
                this.b0.add(xi3Var);
                if (this.f0) {
                    xi3Var.b(this.e0);
                }
                m();
                return xi3Var;
            }
        }
        return null;
    }

    public final void k() {
        if (this.e0 != null) {
            g(null);
            this.f0 = false;
            ArrayList arrayList = this.b0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ti3) arrayList.get(i)).c();
            }
            si3 si3Var = this.e0;
            si3Var.b(2, 0, 0, null, null);
            si3Var.b.b.clear();
            si3Var.a.getBinder().unlinkToDeath(si3Var, 0);
            si3Var.i.a0.post(new ri3(si3Var, 0));
            this.e0 = null;
        }
    }

    public final void l() {
        if (this.d0) {
            this.d0 = false;
            k();
            try {
                this.R.unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e);
            }
        }
    }

    public final void m() {
        if (!this.c0 || (this.V == null && this.b0.isEmpty())) {
            l();
        } else {
            i();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.d0) {
            k();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        si3 si3Var = new si3(this, messenger);
                        int i = si3Var.d;
                        si3Var.d = i + 1;
                        si3Var.g = i;
                        if (si3Var.b(1, i, 4, null, null)) {
                            try {
                                si3Var.a.getBinder().linkToDeath(si3Var, 0);
                                this.e0 = si3Var;
                                return;
                            } catch (RemoteException unused) {
                                si3Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        k();
    }

    public final String toString() {
        return "Service connection " + this.Z.flattenToShortString();
    }
}
