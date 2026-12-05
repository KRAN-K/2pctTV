package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qp5 extends aa5 {
    public final IBinder g;
    public final /* synthetic */ tr h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp5(tr trVar, int i, IBinder iBinder, Bundle bundle) {
        super(trVar, i, bundle);
        this.h = trVar;
        this.g = iBinder;
    }

    @Override // defpackage.aa5
    public final void a(yg0 yg0Var) {
        tr trVar = this.h;
        if (trVar.zzx != null) {
            trVar.zzx.onConnectionFailed(yg0Var);
        }
        trVar.onConnectionFailed(yg0Var);
    }

    @Override // defpackage.aa5
    public final boolean b() {
        IBinder iBinder = this.g;
        try {
            k26.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            tr trVar = this.h;
            if (!trVar.getServiceDescriptor().equals(interfaceDescriptor)) {
                trVar.getServiceDescriptor();
                return false;
            }
            IInterface iInterfaceCreateServiceInterface = trVar.createServiceInterface(iBinder);
            if (iInterfaceCreateServiceInterface != null && (tr.zzn(trVar, 2, 4, iInterfaceCreateServiceInterface) || tr.zzn(trVar, 3, 4, iInterfaceCreateServiceInterface))) {
                trVar.zzB = null;
                Bundle connectionHint = trVar.getConnectionHint();
                if (trVar.zzw == null) {
                    return true;
                }
                trVar.zzw.onConnected(connectionHint);
                return true;
            }
            return false;
        } catch (RemoteException unused) {
        }
    }
}
