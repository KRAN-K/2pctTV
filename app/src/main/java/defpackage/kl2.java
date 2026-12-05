package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kl2 extends g2 {
    public static final Parcelable.Creator<kl2> CREATOR = new jm3(27);
    public final int R;
    public final int S;
    public final int T;
    public final long U;
    public final long V;
    public final String W;
    public final String X;
    public final int Y;
    public final int Z;

    public kl2(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.R = i;
        this.S = i2;
        this.T = i3;
        this.U = j;
        this.V = j2;
        this.W = str;
        this.X = str2;
        this.Y = i4;
        this.Z = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.T);
        a66.r(parcel, 4, 8);
        parcel.writeLong(this.U);
        a66.r(parcel, 5, 8);
        parcel.writeLong(this.V);
        a66.l(parcel, 6, this.W);
        a66.l(parcel, 7, this.X);
        a66.r(parcel, 8, 4);
        parcel.writeInt(this.Y);
        a66.r(parcel, 9, 4);
        parcel.writeInt(this.Z);
        a66.q(iP, parcel);
    }
}
