package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yc2 extends g2 {
    public final MediaInfo R;
    public final od2 S;
    public final Boolean T;
    public final long U;
    public final double V;
    public final long[] W;
    public String X;
    public final tw1 Y;
    public final String Z;
    public final String a0;
    public final String b0;
    public final String c0;
    public final long d0;
    public static final a72 e0 = new a72("MediaLoadRequestData", null);
    public static final Parcelable.Creator<yc2> CREATOR = new w95(21);

    public yc2(MediaInfo mediaInfo, od2 od2Var, Boolean bool, long j, double d, long[] jArr, tw1 tw1Var, String str, String str2, String str3, String str4, long j2) {
        this.R = mediaInfo;
        this.S = od2Var;
        this.T = bool;
        this.U = j;
        this.V = d;
        this.W = jArr;
        this.Y = tw1Var;
        this.Z = str;
        this.a0 = str2;
        this.b0 = str3;
        this.c0 = str4;
        this.d0 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc2)) {
            return false;
        }
        yc2 yc2Var = (yc2) obj;
        return rz1.a(this.Y, yc2Var.Y) && ga5.a(this.R, yc2Var.R) && ga5.a(this.S, yc2Var.S) && ga5.a(this.T, yc2Var.T) && this.U == yc2Var.U && this.V == yc2Var.V && Arrays.equals(this.W, yc2Var.W) && ga5.a(this.Z, yc2Var.Z) && ga5.a(this.a0, yc2Var.a0) && ga5.a(this.b0, yc2Var.b0) && ga5.a(this.c0, yc2Var.c0) && this.d0 == yc2Var.d0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S, this.T, Long.valueOf(this.U), Double.valueOf(this.V), this.W, String.valueOf(this.Y), this.Z, this.a0, this.b0, this.c0, Long.valueOf(this.d0)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        tw1 tw1Var = this.Y;
        this.X = tw1Var == null ? null : tw1Var.toString();
        int iP = a66.p(20293, parcel);
        a66.k(parcel, 2, this.R, i);
        a66.k(parcel, 3, this.S, i);
        a66.e(parcel, 4, this.T);
        a66.r(parcel, 5, 8);
        parcel.writeLong(this.U);
        a66.r(parcel, 6, 8);
        parcel.writeDouble(this.V);
        a66.j(parcel, 7, this.W);
        a66.l(parcel, 8, this.X);
        a66.l(parcel, 9, this.Z);
        a66.l(parcel, 10, this.a0);
        a66.l(parcel, 11, this.b0);
        a66.l(parcel, 12, this.c0);
        a66.r(parcel, 13, 8);
        parcel.writeLong(this.d0);
        a66.q(iP, parcel);
    }
}
