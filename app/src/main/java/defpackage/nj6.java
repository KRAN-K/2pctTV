package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nj6 extends ai1 {
    public static final a72 V = new a72("CastClientImplCxless", null);
    public final CastDevice R;
    public final long S;
    public final Bundle T;
    public final String U;

    public nj6(Context context, Looper looper, mb0 mb0Var, CastDevice castDevice, long j, Bundle bundle, String str, hi1 hi1Var, ii1 ii1Var) {
        super(context, looper, 10, mb0Var, hi1Var, ii1Var);
        this.R = castDevice;
        this.S = j;
        this.T = bundle;
        this.U = str;
    }

    @Override // defpackage.tr
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return iInterfaceQueryLocalInterface instanceof md5 ? (md5) iInterfaceQueryLocalInterface : new md5(iBinder);
    }

    @Override // defpackage.tr, defpackage.hc
    public final void disconnect() {
        try {
            try {
                md5 md5Var = (md5) getService();
                md5Var.D0(1, md5Var.A0());
            } catch (RemoteException | IllegalStateException unused) {
                V.b("Error while disconnecting the controller interface", new Object[0]);
            }
        } finally {
            super.disconnect();
        }
    }

    @Override // defpackage.tr
    public final g91[] getApiFeatures() {
        return u06.e;
    }

    @Override // defpackage.tr
    public final Bundle getGetServiceRequestExtraArgs() {
        Bundle bundle = new Bundle();
        V.a("getRemoteService()", new Object[0]);
        CastDevice castDevice = this.R;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.S);
        bundle.putString("connectionless_client_record_id", this.U);
        Bundle bundle2 = this.T;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        return bundle;
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return 19390000;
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
    public final boolean usesClientTelemetry() {
        return true;
    }
}
