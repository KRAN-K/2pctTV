package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kr1 implements yk2 {
    public static final Parcelable.Creator<kr1> CREATOR = new i4(26);
    public final byte[] R;
    public final String S;
    public final String T;

    public kr1(byte[] bArr, String str, String str2) {
        this.R = bArr;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.yk2
    public final void b(zc2 zc2Var) {
        String str = this.S;
        if (str != null) {
            zc2Var.a = str;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kr1.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.R, ((kr1) obj).R);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.R);
    }

    public final String toString() {
        return sc0.h(t00.t("ICY: title=\"", this.S, "\", url=\"", this.T, "\", rawMetadata.length=\""), this.R.length, "\"");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.R);
        parcel.writeString(this.S);
        parcel.writeString(this.T);
    }

    public kr1(Parcel parcel) {
        byte[] bArrCreateByteArray = parcel.createByteArray();
        bArrCreateByteArray.getClass();
        this.R = bArrCreateByteArray;
        this.S = parcel.readString();
        this.T = parcel.readString();
    }
}
