package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ok6 extends g2 {
    public static final Parcelable.Creator<ok6> CREATOR = new w95(4);
    public final int R;
    public final boolean S;
    public final boolean T;

    public ok6(int i, boolean z, boolean z2) {
        this.R = i;
        this.S = z;
        this.T = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ok6)) {
            return false;
        }
        ok6 ok6Var = (ok6) obj;
        return this.R == ok6Var.R && this.S == ok6Var.S && this.T == ok6Var.T;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.R), Boolean.valueOf(this.S), Boolean.valueOf(this.T)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.R);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.S ? 1 : 0);
        a66.r(parcel, 4, 4);
        parcel.writeInt(this.T ? 1 : 0);
        a66.q(iP, parcel);
    }
}
