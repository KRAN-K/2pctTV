package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p95 extends ai1 {
    public final r94 R;

    public p95(Context context, Looper looper, mb0 mb0Var, r94 r94Var, sg0 sg0Var, nu2 nu2Var) {
        super(context, looper, 270, mb0Var, sg0Var, nu2Var);
        this.R = r94Var;
    }

    @Override // defpackage.tr
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof k95 ? (k95) iInterfaceQueryLocalInterface : new k95(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // defpackage.tr
    public final g91[] getApiFeatures() {
        return o06.b;
    }

    @Override // defpackage.tr
    public final Bundle getGetServiceRequestExtraArgs() {
        r94 r94Var = this.R;
        r94Var.getClass();
        Bundle bundle = new Bundle();
        String str = r94Var.b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return 203400000;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // defpackage.tr
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // defpackage.tr
    public final boolean getUseDynamicLookup() {
        return true;
    }
}
