package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m95 extends g2 {
    public static final Parcelable.Creator<m95> CREATOR = new jm3(26);
    public final int R;
    public final yg0 S;
    public final s95 T;

    public m95(int i, yg0 yg0Var, s95 s95Var) {
        this.R = i;
        this.S = yg0Var;
        this.T = s95Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.k(parcel, 2, this.S, i);
        a66.k(parcel, 3, this.T, i);
        a66.q(iP, parcel);
    }
}
