package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wc2 extends g2 {
    public final long R;
    public final long S;
    public final boolean T;
    public final boolean U;
    public static final a72 V = new a72("MediaLiveSeekableRange", null);
    public static final Parcelable.Creator<wc2> CREATOR = new w95(17);

    public wc2(long j, long j2, boolean z, boolean z2) {
        this.R = Math.max(j, 0L);
        this.S = Math.max(j2, 0L);
        this.T = z;
        this.U = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc2)) {
            return false;
        }
        wc2 wc2Var = (wc2) obj;
        return this.R == wc2Var.R && this.S == wc2Var.S && this.T == wc2Var.T && this.U == wc2Var.U;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.R), Long.valueOf(this.S), Boolean.valueOf(this.T), Boolean.valueOf(this.U)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 2, 8);
        parcel.writeLong(this.R);
        a66.r(parcel, 3, 8);
        parcel.writeLong(this.S);
        a66.r(parcel, 4, 4);
        parcel.writeInt(this.T ? 1 : 0);
        a66.r(parcel, 5, 4);
        parcel.writeInt(this.U ? 1 : 0);
        a66.q(iP, parcel);
    }
}
