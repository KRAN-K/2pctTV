package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class in3 extends g2 {
    public static final Parcelable.Creator<in3> CREATOR = new w95(6);
    public final int R;
    public final boolean S;
    public final boolean T;
    public final int U;
    public final int V;

    public in3(int i, int i2, int i3, boolean z, boolean z2) {
        this.R = i;
        this.S = z;
        this.T = z2;
        this.U = i2;
        this.V = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S ? 1 : 0);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.T ? 1 : 0);
        a66.r(parcel, 4, 4);
        parcel.writeInt(this.U);
        a66.r(parcel, 5, 4);
        parcel.writeInt(this.V);
        a66.q(iP, parcel);
    }
}
