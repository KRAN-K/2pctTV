package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s95 extends g2 {
    public static final Parcelable.Creator<s95> CREATOR = new jm3(29);
    public final int R;
    public final IBinder S;
    public final yg0 T;
    public final boolean U;
    public final boolean V;

    public s95(int i, IBinder iBinder, yg0 yg0Var, boolean z, boolean z2) {
        this.R = i;
        this.S = iBinder;
        this.T = yg0Var;
        this.U = z;
        this.V = z2;
    }

    public final boolean equals(Object obj) {
        Object oi6Var;
        if (obj == null) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof s95)) {
                return false;
            }
            s95 s95Var = (s95) obj;
            if (!this.T.equals(s95Var.T)) {
                return false;
            }
            Object oi6Var2 = null;
            IBinder iBinder = this.S;
            if (iBinder == null) {
                oi6Var = null;
            } else {
                int i = v2.f;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                oi6Var = iInterfaceQueryLocalInterface instanceof gq1 ? (gq1) iInterfaceQueryLocalInterface : new oi6(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            IBinder iBinder2 = s95Var.S;
            if (iBinder2 != null) {
                int i2 = v2.f;
                IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                oi6Var2 = iInterfaceQueryLocalInterface2 instanceof gq1 ? (gq1) iInterfaceQueryLocalInterface2 : new oi6(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            if (!ga5.a(oi6Var, oi6Var2)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.h(parcel, 2, this.S);
        a66.k(parcel, 3, this.T, i);
        a66.r(parcel, 4, 4);
        parcel.writeInt(this.U ? 1 : 0);
        a66.r(parcel, 5, 4);
        parcel.writeInt(this.V ? 1 : 0);
        a66.q(iP, parcel);
    }
}
