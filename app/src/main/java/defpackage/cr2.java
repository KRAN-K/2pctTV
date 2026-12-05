package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cr2 extends g2 {
    public static final Parcelable.Creator<cr2> CREATOR = new nm5(15);
    public final String R;
    public final int S;
    public final String T;

    public cr2(String str, int i, String str2) {
        this.R = str;
        this.S = i;
        this.T = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.S);
        a66.l(parcel, 4, this.T);
        a66.q(iP, parcel);
    }
}
