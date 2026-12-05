package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class va3 extends or1 {
    public static final Parcelable.Creator<va3> CREATOR = new v92(26);
    public final String S;
    public final byte[] T;

    public va3(String str, byte[] bArr) {
        super("PRIV");
        this.S = str;
        this.T = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && va3.class == obj.getClass()) {
            va3 va3Var = (va3) obj;
            if (lw4.a(this.S, va3Var.S) && Arrays.equals(this.T, va3Var.T)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.S;
        return Arrays.hashCode(this.T) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.or1
    public final String toString() {
        return this.R + ": owner=" + this.S;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.S);
        parcel.writeByteArray(this.T);
    }

    public va3(Parcel parcel) {
        super("PRIV");
        String string = parcel.readString();
        int i = lw4.a;
        this.S = string;
        this.T = parcel.createByteArray();
    }
}
