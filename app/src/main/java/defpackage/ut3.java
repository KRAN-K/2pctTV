package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ut3 extends g2 {
    public static final Parcelable.Creator<ut3> CREATOR = new nm5(0);
    public final yc2 R;
    public String S;
    public final tw1 T;

    public ut3(yc2 yc2Var, tw1 tw1Var) {
        this.R = yc2Var;
        this.T = tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut3)) {
            return false;
        }
        ut3 ut3Var = (ut3) obj;
        if (rz1.a(this.T, ut3Var.T)) {
            return ga5.a(this.R, ut3Var.R);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, String.valueOf(this.T)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        tw1 tw1Var = this.T;
        this.S = tw1Var == null ? null : tw1Var.toString();
        int iP = a66.p(20293, parcel);
        a66.k(parcel, 2, this.R, i);
        a66.l(parcel, 3, this.S);
        a66.q(iP, parcel);
    }
}
