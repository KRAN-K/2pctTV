package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t95 extends ai1 {
    @Override // defpackage.tr
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return iInterfaceQueryLocalInterface instanceof f95 ? (f95) iInterfaceQueryLocalInterface : new f95(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", 0);
    }

    @Override // defpackage.tr
    public final g91[] getApiFeatures() {
        return p06.b;
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // defpackage.tr
    public final String getStartServiceAction() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // defpackage.tr
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // defpackage.tr
    public final boolean usesClientTelemetry() {
        return true;
    }
}
