package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class km2 extends g2 {
    public static final Parcelable.Creator<km2> CREATOR = new jm3(16);
    public final boolean R;
    public final int S;

    public km2(int i, boolean z) {
        this.R = z;
        this.S = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R ? 1 : 0);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S);
        a66.q(iP, parcel);
    }
}
