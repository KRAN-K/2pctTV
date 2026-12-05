package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p94 extends g2 {
    public static final Parcelable.Creator<p94> CREATOR = new jm3(17);
    public final int R;
    public List S;

    public p94(int i, List list) {
        this.R = i;
        this.S = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.o(parcel, 2, this.S);
        a66.q(iP, parcel);
    }
}
