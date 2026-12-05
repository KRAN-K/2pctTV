package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hf5 extends g2 {
    public static final Parcelable.Creator<hf5> CREATOR = new w95(8);
    public final float R;
    public final float S;
    public final float T;

    public hf5(float f, float f2, float f3) {
        this.R = f;
        this.S = f2;
        this.T = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf5)) {
            return false;
        }
        hf5 hf5Var = (hf5) obj;
        return this.R == hf5Var.R && this.S == hf5Var.S && this.T == hf5Var.T;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.R), Float.valueOf(this.S), Float.valueOf(this.T)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 2, 4);
        parcel.writeFloat(this.R);
        a66.r(parcel, 3, 4);
        parcel.writeFloat(this.S);
        a66.r(parcel, 4, 4);
        parcel.writeFloat(this.T);
        a66.q(iP, parcel);
    }
}
