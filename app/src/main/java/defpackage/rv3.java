package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rv3 extends ai1 implements hc {
    public final boolean R;
    public final mb0 S;
    public final Bundle T;
    public final Integer U;

    public rv3(Context context, Looper looper, mb0 mb0Var, Bundle bundle, hi1 hi1Var, ii1 ii1Var) {
        super(context, looper, 44, mb0Var, hi1Var, ii1Var);
        this.R = true;
        this.S = mb0Var;
        this.T = bundle;
        this.U = mb0Var.g;
    }

    @Override // defpackage.tr
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g95 ? (g95) iInterfaceQueryLocalInterface : new g95(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // defpackage.tr
    public final Bundle getGetServiceRequestExtraArgs() {
        mb0 mb0Var = this.S;
        boolean zEquals = getContext().getPackageName().equals(mb0Var.d);
        Bundle bundle = this.T;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", mb0Var.d);
        }
        return bundle;
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // defpackage.tr
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // defpackage.tr, defpackage.hc
    public final boolean requiresSignIn() {
        return this.R;
    }
}
