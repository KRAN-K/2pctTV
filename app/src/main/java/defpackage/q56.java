package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q56 extends ai1 {
    @Override // defpackage.tr
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return iInterfaceQueryLocalInterface instanceof zd5 ? (zd5) iInterfaceQueryLocalInterface : new zd5(iBinder, "com.google.android.gms.cast.internal.ICastService", 2);
    }

    @Override // defpackage.tr
    public final g91[] getApiFeatures() {
        return u06.e;
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.cast.internal.ICastService";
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
