package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gu5 extends ai1 {
    @Override // defpackage.tr
    public final IInterface createServiceInterface(IBinder iBinder) {
        int i = rt5.f;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.signalsdk.ISignalSdkService");
        return iInterfaceQueryLocalInterface instanceof ut5 ? (ut5) iInterfaceQueryLocalInterface : new pt5(iBinder, "com.google.android.gms.ads.signalsdk.ISignalSdkService", 3);
    }

    @Override // defpackage.tr
    public final g91[] getApiFeatures() {
        return z06.b;
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return 17108000;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.ads.signalsdk.ISignalSdkService";
    }

    @Override // defpackage.tr
    public final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.SDK_SIGNAL";
    }
}
