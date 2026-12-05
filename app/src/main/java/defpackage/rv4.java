package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rv4 extends or1 {
    public static final Parcelable.Creator<rv4> CREATOR = new jm3(13);
    public final String S;
    public final String T;

    public rv4(String str, String str2, String str3) {
        super(str);
        this.S = str2;
        this.T = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rv4.class == obj.getClass()) {
            rv4 rv4Var = (rv4) obj;
            if (this.R.equals(rv4Var.R) && lw4.a(this.S, rv4Var.S) && lw4.a(this.T, rv4Var.T)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = sc0.c(527, 31, this.R);
        String str = this.S;
        int iHashCode = (iC + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.T;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // defpackage.or1
    public final String toString() {
        return this.R + ": url=" + this.T;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        parcel.writeString(this.T);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public rv4(Parcel parcel) {
        String string = parcel.readString();
        int i = lw4.a;
        super(string);
        this.S = parcel.readString();
        this.T = parcel.readString();
    }
}
