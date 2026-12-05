package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u6 extends g2 {
    public final long R;
    public final long S;
    public final String T;
    public final String U;
    public final long V;
    public static final a72 W = new a72("AdBreakStatus", null);
    public static final Parcelable.Creator<u6> CREATOR = new w95(19);

    public u6(long j, long j2, String str, String str2, long j3) {
        this.R = j;
        this.S = j2;
        this.T = str;
        this.U = str2;
        this.V = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6)) {
            return false;
        }
        u6 u6Var = (u6) obj;
        return this.R == u6Var.R && this.S == u6Var.S && z50.d(this.T, u6Var.T) && z50.d(this.U, u6Var.U) && this.V == u6Var.V;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.R), Long.valueOf(this.S), this.T, this.U, Long.valueOf(this.V)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 2, 8);
        parcel.writeLong(this.R);
        a66.r(parcel, 3, 8);
        parcel.writeLong(this.S);
        a66.l(parcel, 4, this.T);
        a66.l(parcel, 5, this.U);
        a66.r(parcel, 6, 8);
        parcel.writeLong(this.V);
        a66.q(iP, parcel);
    }
}
