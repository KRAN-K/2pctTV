package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tc extends or1 {
    public static final Parcelable.Creator<tc> CREATOR = new i4(2);
    public final String S;
    public final String T;
    public final int U;
    public final byte[] V;

    public tc(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.S = str;
        this.T = str2;
        this.U = i;
        this.V = bArr;
    }

    @Override // defpackage.yk2
    public final void b(zc2 zc2Var) {
        zc2Var.a(this.U, this.V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tc.class == obj.getClass()) {
            tc tcVar = (tc) obj;
            if (this.U == tcVar.U && lw4.a(this.S, tcVar.S) && lw4.a(this.T, tcVar.T) && Arrays.equals(this.V, tcVar.V)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (527 + this.U) * 31;
        String str = this.S;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.T;
        return Arrays.hashCode(this.V) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // defpackage.or1
    public final String toString() {
        return this.R + ": mimeType=" + this.S + ", description=" + this.T;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.S);
        parcel.writeString(this.T);
        parcel.writeInt(this.U);
        parcel.writeByteArray(this.V);
    }

    public tc(Parcel parcel) {
        super("APIC");
        String string = parcel.readString();
        int i = lw4.a;
        this.S = string;
        this.T = parcel.readString();
        this.U = parcel.readInt();
        this.V = parcel.createByteArray();
    }
}
