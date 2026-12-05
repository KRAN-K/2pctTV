package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v50 extends g2 {
    public final String R;
    public final String S;
    public final fg5 T;
    public final ss2 U;
    public final boolean V;
    public final boolean W;
    public static final a72 X = new a72("CastMediaOptions", null);
    public static final Parcelable.Creator<v50> CREATOR = new w95(0);

    public v50(String str, String str2, IBinder iBinder, ss2 ss2Var, boolean z, boolean z2) {
        fg5 fg5Var;
        this.R = str;
        this.S = str2;
        if (iBinder == null) {
            fg5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            fg5Var = iInterfaceQueryLocalInterface instanceof fg5 ? (fg5) iInterfaceQueryLocalInterface : new fg5(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", 2);
        }
        this.T = fg5Var;
        this.U = ss2Var;
        this.V = z;
        this.W = z2;
    }

    public final void d() {
        fg5 fg5Var = this.T;
        if (fg5Var != null) {
            try {
                Parcel parcelB0 = fg5Var.B0(2, fg5Var.A0());
                zq1 zq1VarB0 = ft2.B0(parcelB0.readStrongBinder());
                parcelB0.recycle();
                if (ft2.C0(zq1VarB0) == null) {
                } else {
                    throw new ClassCastException();
                }
            } catch (RemoteException unused) {
                X.b("Unable to call %s on %s.", "getWrappedClientObject", fg5.class.getSimpleName());
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.l(parcel, 3, this.S);
        fg5 fg5Var = this.T;
        a66.h(parcel, 4, fg5Var == null ? null : fg5Var.f);
        a66.k(parcel, 5, this.U, i);
        a66.r(parcel, 6, 4);
        parcel.writeInt(this.V ? 1 : 0);
        a66.r(parcel, 7, 4);
        parcel.writeInt(this.W ? 1 : 0);
        a66.q(iP, parcel);
    }
}
