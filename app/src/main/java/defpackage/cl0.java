package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cl0 extends g2 {
    public static final Parcelable.Creator<cl0> CREATOR = new w95(7);
    public final String R;
    public final String S;

    public cl0(String str, String str2) {
        this.R = str;
        this.S = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl0)) {
            return false;
        }
        cl0 cl0Var = (cl0) obj;
        return ga5.a(this.R, cl0Var.R) && ga5.a(this.S, cl0Var.S);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 1, this.R);
        a66.l(parcel, 2, this.S);
        a66.q(iP, parcel);
    }
}
