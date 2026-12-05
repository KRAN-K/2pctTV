package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class la5 extends g2 {
    public static final Parcelable.Creator<la5> CREATOR = new w95(5);
    public double R;
    public boolean S;
    public int T;
    public bg U;
    public int V;
    public qf5 W;
    public double X;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof la5)) {
            return false;
        }
        la5 la5Var = (la5) obj;
        if (this.R == la5Var.R && this.S == la5Var.S && this.T == la5Var.T && z50.d(this.U, la5Var.U) && this.V == la5Var.V) {
            qf5 qf5Var = this.W;
            if (z50.d(qf5Var, qf5Var) && this.X == la5Var.X) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Double.valueOf(this.R), Boolean.valueOf(this.S), Integer.valueOf(this.T), this.U, Integer.valueOf(this.V), this.W, Double.valueOf(this.X)});
    }

    public final String toString() {
        return String.format(Locale.ROOT, "volume=%f", Double.valueOf(this.R));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        double d = this.R;
        a66.r(parcel, 2, 8);
        parcel.writeDouble(d);
        boolean z = this.S;
        a66.r(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        int i2 = this.T;
        a66.r(parcel, 4, 4);
        parcel.writeInt(i2);
        a66.k(parcel, 5, this.U, i);
        int i3 = this.V;
        a66.r(parcel, 6, 4);
        parcel.writeInt(i3);
        a66.k(parcel, 7, this.W, i);
        double d2 = this.X;
        a66.r(parcel, 8, 8);
        parcel.writeDouble(d2);
        a66.q(iP, parcel);
    }
}
