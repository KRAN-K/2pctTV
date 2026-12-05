package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l95 extends g2 {
    public static final Parcelable.Creator<l95> CREATOR = new jm3(25);
    public final int R;
    public final r95 S;

    public l95(int i, r95 r95Var) {
        this.R = i;
        this.S = r95Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.k(parcel, 2, this.S, i);
        a66.q(iP, parcel);
    }
}
