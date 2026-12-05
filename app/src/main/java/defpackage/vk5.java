package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vk5 implements Parcelable {
    public static final Parcelable.Creator<vk5> CREATOR = new w95(18);
    public final int R;
    public final int S;
    public final String T;
    public final String U;
    public final String V;

    public vk5(int i, int i2, String str, String str2, String str3) {
        this.R = i;
        this.S = i2;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof vk5) {
            vk5 vk5Var = (vk5) obj;
            String str4 = vk5Var.V;
            String str5 = vk5Var.U;
            String str6 = vk5Var.T;
            if (this.R == vk5Var.R && this.S == vk5Var.S && ((str = this.T) != null ? str.equals(str6) : str6 == null) && ((str2 = this.U) != null ? str2.equals(str5) : str5 == null) && ((str3 = this.V) != null ? str3.equals(str4) : str4 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((this.R ^ 1000003) * 1000003) ^ this.S;
        String str = this.T;
        int iHashCode = ((i * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.U;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.V;
        return iHashCode2 ^ (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbK = sc0.k(this.R, this.S, "IconClickFallbackImage{width=", ", height=", ", altText=");
        sc0.u(sbK, this.T, ", creativeType=", this.U, ", staticResourceUri=");
        return sc0.i(sbK, this.V, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        String str = this.T;
        if (str == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str);
        }
        String str2 = this.U;
        if (str2 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str2);
        }
        String str3 = this.V;
        if (str3 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeString(str3);
        }
    }
}
