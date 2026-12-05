package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xk5 extends h85 {
    public tr f;
    public final int g;

    public xk5(tr trVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 2);
        this.f = trVar;
        this.g = i;
    }

    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        int i2 = this.g;
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) cj5.a(parcel, Bundle.CREATOR);
            cj5.b(parcel);
            k26.i(this.f, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f.onPostInitHandler(i3, strongBinder, bundle, i2);
            this.f = null;
        } else if (i == 2) {
            parcel.readInt();
            cj5.b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            gz5 gz5Var = (gz5) cj5.a(parcel, gz5.CREATOR);
            cj5.b(parcel);
            tr trVar = this.f;
            k26.i(trVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            k26.h(gz5Var);
            tr.zzj(trVar, gz5Var);
            Bundle bundle2 = gz5Var.R;
            k26.i(this.f, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f.onPostInitHandler(i4, strongBinder2, bundle2, i2);
            this.f = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
