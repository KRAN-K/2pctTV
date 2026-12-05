package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mu5 extends tr {
    public final int R;

    public mu5(Context context, Looper looper, qc0 qc0Var, qc0 qc0Var2) {
        super(context, looper, qc0Var, qc0Var2);
        this.R = 9200000;
    }

    @Override // defpackage.tr
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return iInterfaceQueryLocalInterface instanceof tu5 ? (tu5) iInterfaceQueryLocalInterface : new tu5(iBinder, "com.google.android.gms.gass.internal.IGassService", 3);
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return this.R;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // defpackage.tr
    public final String getStartServiceAction() {
        return "com.google.android.gms.gass.START";
    }
}
