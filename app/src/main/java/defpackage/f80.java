package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class f80 extends or1 {
    public static final Parcelable.Creator<f80> CREATOR = new i4(11);
    public final String S;
    public final int T;
    public final int U;
    public final long V;
    public final long W;
    public final or1[] X;

    public f80(String str, int i, int i2, long j, long j2, or1[] or1VarArr) {
        super("CHAP");
        this.S = str;
        this.T = i;
        this.U = i2;
        this.V = j;
        this.W = j2;
        this.X = or1VarArr;
    }

    @Override // defpackage.or1, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f80.class == obj.getClass()) {
            f80 f80Var = (f80) obj;
            if (this.T == f80Var.T && this.U == f80Var.U && this.V == f80Var.V && this.W == f80Var.W && lw4.a(this.S, f80Var.S) && Arrays.equals(this.X, f80Var.X)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((((((527 + this.T) * 31) + this.U) * 31) + ((int) this.V)) * 31) + ((int) this.W)) * 31;
        String str = this.S;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.S);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U);
        parcel.writeLong(this.V);
        parcel.writeLong(this.W);
        or1[] or1VarArr = this.X;
        parcel.writeInt(or1VarArr.length);
        for (or1 or1Var : or1VarArr) {
            parcel.writeParcelable(or1Var, 0);
        }
    }

    public f80(Parcel parcel) {
        super("CHAP");
        String string = parcel.readString();
        int i = lw4.a;
        this.S = string;
        this.T = parcel.readInt();
        this.U = parcel.readInt();
        this.V = parcel.readLong();
        this.W = parcel.readLong();
        int i2 = parcel.readInt();
        this.X = new or1[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.X[i3] = (or1) parcel.readParcelable(or1.class.getClassLoader());
        }
    }
}
