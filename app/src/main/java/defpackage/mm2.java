package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mm2 extends g2 {
    public static final Parcelable.Creator<mm2> CREATOR = new jm3(22);
    public final int R;
    public final boolean S;

    public mm2(int i, boolean z) {
        this.R = i;
        this.S = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S ? 1 : 0);
        a66.q(iP, parcel);
    }
}
