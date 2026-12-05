package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g80 extends or1 {
    public static final Parcelable.Creator<g80> CREATOR = new i4(12);
    public final String S;
    public final boolean T;
    public final boolean U;
    public final String[] V;
    public final or1[] W;

    public g80(String str, boolean z, boolean z2, String[] strArr, or1[] or1VarArr) {
        super("CTOC");
        this.S = str;
        this.T = z;
        this.U = z2;
        this.V = strArr;
        this.W = or1VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g80.class == obj.getClass()) {
            g80 g80Var = (g80) obj;
            if (this.T == g80Var.T && this.U == g80Var.U && lw4.a(this.S, g80Var.S) && Arrays.equals(this.V, g80Var.V) && Arrays.equals(this.W, g80Var.W)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((527 + (this.T ? 1 : 0)) * 31) + (this.U ? 1 : 0)) * 31;
        String str = this.S;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.S);
        parcel.writeByte(this.T ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.U ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.V);
        or1[] or1VarArr = this.W;
        parcel.writeInt(or1VarArr.length);
        for (or1 or1Var : or1VarArr) {
            parcel.writeParcelable(or1Var, 0);
        }
    }

    public g80(Parcel parcel) {
        super("CTOC");
        String string = parcel.readString();
        int i = lw4.a;
        this.S = string;
        this.T = parcel.readByte() != 0;
        this.U = parcel.readByte() != 0;
        this.V = parcel.createStringArray();
        int i2 = parcel.readInt();
        this.W = new or1[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.W[i3] = (or1) parcel.readParcelable(or1.class.getClassLoader());
        }
    }
}
