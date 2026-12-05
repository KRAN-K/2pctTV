package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vy4 extends g2 {
    public final int R;
    public final int S;
    public final int T;
    public static final a72 U = new a72("VideoInfo", null);
    public static final Parcelable.Creator<vy4> CREATOR = new nm5(3);

    public vy4(int i, int i2, int i3) {
        this.R = i;
        this.S = i2;
        this.T = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy4)) {
            return false;
        }
        vy4 vy4Var = (vy4) obj;
        return this.S == vy4Var.S && this.R == vy4Var.R && this.T == vy4Var.T;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.S), Integer.valueOf(this.R), Integer.valueOf(this.T)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.R);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.S);
        a66.r(parcel, 4, 4);
        parcel.writeInt(this.T);
        a66.q(iP, parcel);
    }
}
