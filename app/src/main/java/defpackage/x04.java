package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x04 implements Comparable, Parcelable {
    public static final Parcelable.Creator<x04> CREATOR = new jm3(9);
    public static final String U;
    public static final String V;
    public static final String W;
    public final int R;
    public final int S;
    public final int T;

    static {
        int i = lw4.a;
        U = Integer.toString(0, 36);
        V = Integer.toString(1, 36);
        W = Integer.toString(2, 36);
    }

    public x04(int i, int i2, int i3) {
        this.R = i;
        this.S = i2;
        this.T = i3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        x04 x04Var = (x04) obj;
        int i = this.R - x04Var.R;
        if (i != 0) {
            return i;
        }
        int i2 = this.S - x04Var.S;
        return i2 == 0 ? this.T - x04Var.T : i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && x04.class == obj.getClass()) {
            x04 x04Var = (x04) obj;
            if (this.R == x04Var.R && this.S == x04Var.S && this.T == x04Var.T) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.R * 31) + this.S) * 31) + this.T;
    }

    public final String toString() {
        return this.R + "." + this.S + "." + this.T;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
    }

    public x04(Parcel parcel) {
        this.R = parcel.readInt();
        this.S = parcel.readInt();
        this.T = parcel.readInt();
    }
}
