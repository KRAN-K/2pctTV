package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bn1 implements Parcelable {
    public static final Parcelable.Creator<bn1> CREATOR = new i4(24);
    public final int R;
    public final int S;
    public final String T;
    public final String U;
    public final String V;
    public final String W;

    public bn1(int i, String str, String str2, String str3, String str4, int i2) {
        this.R = i;
        this.S = i2;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bn1.class == obj.getClass()) {
            bn1 bn1Var = (bn1) obj;
            if (this.R == bn1Var.R && this.S == bn1Var.S && TextUtils.equals(this.T, bn1Var.T) && TextUtils.equals(this.U, bn1Var.U) && TextUtils.equals(this.V, bn1Var.V) && TextUtils.equals(this.W, bn1Var.W)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((this.R * 31) + this.S) * 31;
        String str = this.T;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.U;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.V;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.W;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        parcel.writeString(this.W);
    }

    public bn1(Parcel parcel) {
        this.R = parcel.readInt();
        this.S = parcel.readInt();
        this.T = parcel.readString();
        this.U = parcel.readString();
        this.V = parcel.readString();
        this.W = parcel.readString();
    }
}
