package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kz implements Parcelable {
    public static final Parcelable.Creator<kz> CREATOR = new i4(10);
    public final om2 R;
    public final om2 S;
    public final nn0 T;
    public final om2 U;
    public final int V;
    public final int W;
    public final int X;

    public kz(om2 om2Var, om2 om2Var2, nn0 nn0Var, om2 om2Var3, int i) {
        Objects.requireNonNull(om2Var, "start cannot be null");
        Objects.requireNonNull(om2Var2, "end cannot be null");
        Objects.requireNonNull(nn0Var, "validator cannot be null");
        this.R = om2Var;
        this.S = om2Var2;
        this.U = om2Var3;
        this.V = i;
        this.T = nn0Var;
        if (om2Var3 != null && om2Var.R.compareTo(om2Var3.R) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (om2Var3 != null && om2Var3.R.compareTo(om2Var2.R) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > ew4.c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.X = om2Var.g(om2Var2) + 1;
        this.W = (om2Var2.T - om2Var.T) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz)) {
            return false;
        }
        kz kzVar = (kz) obj;
        return this.R.equals(kzVar.R) && this.S.equals(kzVar.S) && Objects.equals(this.U, kzVar.U) && this.V == kzVar.V && this.T.equals(kzVar.T);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S, this.U, Integer.valueOf(this.V), this.T});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.R, 0);
        parcel.writeParcelable(this.S, 0);
        parcel.writeParcelable(this.U, 0);
        parcel.writeParcelable(this.T, 0);
        parcel.writeInt(this.V);
    }
}
