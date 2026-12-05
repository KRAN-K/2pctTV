package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.internal.BinderWrapper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ni6 extends ai1 {
    public static final a72 k0 = new a72("CastClientImpl", null);
    public static final Object l0 = new Object();
    public static final Object m0 = new Object();
    public bg R;
    public final CastDevice S;
    public final bk6 T;
    public final HashMap U;
    public final long V;
    public final Bundle W;
    public lh6 X;
    public String Y;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public double c0;
    public qf5 d0;
    public int e0;
    public int f0;
    public String g0;
    public String h0;
    public Bundle i0;
    public final HashMap j0;

    public ni6(Context context, Looper looper, mb0 mb0Var, CastDevice castDevice, long j, bk6 bk6Var, Bundle bundle, hi1 hi1Var, ii1 ii1Var) {
        super(context, looper, 10, mb0Var, hi1Var, ii1Var);
        this.S = castDevice;
        this.T = bk6Var;
        this.V = j;
        this.W = bundle;
        this.U = new HashMap();
        new AtomicLong(0L);
        this.j0 = new HashMap();
        this.e0 = -1;
        this.f0 = -1;
        this.R = null;
        this.Y = null;
        this.c0 = 0.0d;
        d();
        this.Z = false;
        this.d0 = null;
        d();
    }

    public static void b(ni6 ni6Var, long j) {
        synchronized (ni6Var.j0) {
            try {
                if (ni6Var.j0.remove(Long.valueOf(j)) != null) {
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        k0.a("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.U) {
            this.U.clear();
        }
    }

    @Override // defpackage.tr
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return iInterfaceQueryLocalInterface instanceof md5 ? (md5) iInterfaceQueryLocalInterface : new md5(iBinder);
    }

    public final void d() {
        CastDevice castDevice = this.S;
        k26.i(castDevice, "device should not be null");
        if (castDevice.e(2048) || !castDevice.e(4) || castDevice.e(1)) {
            return;
        }
        "Chromecast Audio".equals(castDevice.V);
    }

    @Override // defpackage.tr, defpackage.hc
    public final void disconnect() {
        Object[] objArr = {this.X, Boolean.valueOf(isConnected())};
        a72 a72Var = k0;
        a72Var.a("disconnect(); ServiceListener=%s, isConnected=%b", objArr);
        lh6 lh6Var = this.X;
        ni6 ni6Var = null;
        this.X = null;
        if (lh6Var != null) {
            ni6 ni6Var2 = (ni6) lh6Var.f.getAndSet(null);
            if (ni6Var2 != null) {
                ni6Var2.e0 = -1;
                ni6Var2.f0 = -1;
                ni6Var2.R = null;
                ni6Var2.Y = null;
                ni6Var2.c0 = 0.0d;
                ni6Var2.d();
                ni6Var2.Z = false;
                ni6Var2.d0 = null;
                ni6Var = ni6Var2;
            }
            if (ni6Var != null) {
                c();
                try {
                    try {
                        md5 md5Var = (md5) getService();
                        md5Var.D0(1, md5Var.A0());
                    } catch (RemoteException | IllegalStateException unused) {
                        a72Var.b("Error while disconnecting the controller interface", new Object[0]);
                    }
                    return;
                } finally {
                    super.disconnect();
                }
            }
        }
        a72Var.a("already disposed, so short-circuiting", new Object[0]);
    }

    @Override // defpackage.tr
    public final Bundle getConnectionHint() {
        Bundle bundle = this.i0;
        if (bundle == null) {
            return super.getConnectionHint();
        }
        this.i0 = null;
        return bundle;
    }

    @Override // defpackage.tr
    public final Bundle getGetServiceRequestExtraArgs() {
        Bundle bundle = new Bundle();
        k0.a("getRemoteService(): mLastApplicationId=%s, mLastSessionId=%s", this.g0, this.h0);
        CastDevice castDevice = this.S;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.V);
        Bundle bundle2 = this.W;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        lh6 lh6Var = new lh6(this);
        this.X = lh6Var;
        bundle.putParcelable("listener", new BinderWrapper(lh6Var));
        String str = this.g0;
        if (str != null) {
            bundle.putString("last_application_id", str);
            String str2 = this.h0;
            if (str2 != null) {
                bundle.putString("last_session_id", str2);
            }
        }
        return bundle;
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // defpackage.tr
    public final String getStartServiceAction() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // defpackage.tr
    public final void onConnectionFailed(yg0 yg0Var) {
        super.onConnectionFailed(yg0Var);
        c();
    }

    @Override // defpackage.tr
    public final void onPostInitHandler(int i, IBinder iBinder, Bundle bundle, int i2) {
        k0.a("in onPostInitHandler; statusCode=%d", Integer.valueOf(i));
        if (i == 0 || i == 2300) {
            this.a0 = true;
            this.b0 = true;
        }
        if (i == 2300) {
            Bundle bundle2 = new Bundle();
            this.i0 = bundle2;
            bundle2.putBoolean("com.google.android.gms.cast.EXTRA_APP_NO_LONGER_RUNNING", true);
            i = 0;
        }
        super.onPostInitHandler(i, iBinder, bundle, i2);
    }
}
