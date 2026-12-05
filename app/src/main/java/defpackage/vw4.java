package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vw4 extends g2 {
    public static final Parcelable.Creator<vw4> CREATOR = new nm5(2);
    public final String R;
    public final String S;

    public vw4(String str, String str2) {
        this.R = str;
        this.S = str2;
    }

    public final tw1 d() {
        tw1 tw1Var = new tw1();
        try {
            String str = this.R;
            if (str != null) {
                tw1Var.y(str, "adTagUrl");
            }
            String str2 = this.S;
            if (str2 != null) {
                tw1Var.y(str2, "adsResponse");
            }
        } catch (sw1 unused) {
        }
        return tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw4)) {
            return false;
        }
        vw4 vw4Var = (vw4) obj;
        return z50.d(this.R, vw4Var.R) && z50.d(this.S, vw4Var.S);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.l(parcel, 3, this.S);
        a66.q(iP, parcel);
    }
}
