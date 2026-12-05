package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y95 extends g2 {
    public static final Parcelable.Creator<y95> CREATOR = new w95(10);
    public final String R;

    public y95(String str) {
        this.R = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y95) {
            return z50.d(this.R, ((y95) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.q(iP, parcel);
    }
}
