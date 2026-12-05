package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bh1 extends or1 {
    public static final Parcelable.Creator<bh1> CREATOR = new i4(21);
    public final String S;
    public final String T;
    public final String U;
    public final byte[] V;

    public bh1(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.S = str;
        this.T = str2;
        this.U = str3;
        this.V = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bh1.class == obj.getClass()) {
            bh1 bh1Var = (bh1) obj;
            if (lw4.a(this.S, bh1Var.S) && lw4.a(this.T, bh1Var.T) && lw4.a(this.U, bh1Var.U) && Arrays.equals(this.V, bh1Var.V)) {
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
        return Arrays.hashCode(this.V) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // defpackage.or1
    public final String toString() {
        return this.R + ": mimeType=" + this.S + ", filename=" + this.T + ", description=" + this.U;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.S);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        parcel.writeByteArray(this.V);
    }

    public bh1(Parcel parcel) {
        super("GEOB");
        String string = parcel.readString();
        int i = lw4.a;
        this.S = string;
        this.T = parcel.readString();
        this.U = parcel.readString();
        this.V = parcel.createByteArray();
    }
}
