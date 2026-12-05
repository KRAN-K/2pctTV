package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gz5 extends g2 {
    public static final Parcelable.Creator<gz5> CREATOR = new nm5(9);
    public Bundle R;
    public g91[] S;
    public int T;
    public eh0 U;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.f(parcel, 1, this.R);
        a66.n(parcel, 2, this.S, i);
        int i2 = this.T;
        a66.r(parcel, 3, 4);
        parcel.writeInt(i2);
        a66.k(parcel, 4, this.U, i);
        a66.q(iP, parcel);
    }
}
