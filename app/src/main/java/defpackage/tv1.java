package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tv1 extends or1 {
    public static final Parcelable.Creator<tv1> CREATOR = new i4(28);
    public final String S;
    public final String T;
    public final String U;

    public tv1(String str, String str2, String str3) {
        super("----");
        this.S = str;
        this.T = str2;
        this.U = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tv1.class == obj.getClass()) {
            tv1 tv1Var = (tv1) obj;
            if (lw4.a(this.T, tv1Var.T) && lw4.a(this.S, tv1Var.S) && lw4.a(this.U, tv1Var.U)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.S;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.T;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.U;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // defpackage.or1
    public final String toString() {
        return this.R + ": domain=" + this.S + ", description=" + this.T;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        parcel.writeString(this.U);
    }

    public tv1(Parcel parcel) {
        super("----");
        String string = parcel.readString();
        int i = lw4.a;
        this.S = string;
        this.T = parcel.readString();
        this.U = parcel.readString();
    }
}
