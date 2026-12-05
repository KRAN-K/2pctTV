package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dj5 extends g2 {
    public static final Parcelable.Creator<dj5> CREATOR = new w95(29);
    public final String R;
    public final int S;

    public dj5(String str, int i) {
        this.R = str;
        this.S = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 1, this.R);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S);
        a66.q(iP, parcel);
    }
}
