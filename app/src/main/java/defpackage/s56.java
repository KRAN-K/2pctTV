package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s56 extends Binder implements IInterface {
    public final /* synthetic */ i94 e;

    public s56(i94 i94Var) {
        this.e = i94Var;
        attachInterface(this, "com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            return true;
        }
        if (i != 1) {
            return false;
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        int i3 = aj5.a;
        Status statusCreateFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
        dj5 dj5VarCreateFromParcel = parcel.readInt() == 0 ? null : dj5.CREATOR.createFromParcel(parcel);
        ag agVar = dj5VarCreateFromParcel != null ? new ag(dj5VarCreateFromParcel.R, dj5VarCreateFromParcel.S) : null;
        int i4 = statusCreateFromParcel.R;
        i94 i94Var = this.e;
        if (i4 <= 0) {
            i94Var.b(agVar);
            return true;
        }
        i94Var.a(j26.d(statusCreateFromParcel));
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
