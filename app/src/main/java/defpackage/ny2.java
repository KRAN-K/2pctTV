package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ny2 implements yk2 {
    public static final Parcelable.Creator<ny2> CREATOR = new v92(22);
    public final int R;
    public final String S;
    public final String T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final byte[] Y;

    public ny2(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.R = i;
        this.S = str;
        this.T = str2;
        this.U = i2;
        this.V = i3;
        this.W = i4;
        this.X = i5;
        this.Y = bArr;
    }

    public static ny2 d(jx2 jx2Var) {
        int iG = jx2Var.g();
        String strN = nl2.n(jx2Var.s(jx2Var.g(), v80.a));
        String strS = jx2Var.s(jx2Var.g(), v80.c);
        int iG2 = jx2Var.g();
        int iG3 = jx2Var.g();
        int iG4 = jx2Var.g();
        int iG5 = jx2Var.g();
        int iG6 = jx2Var.g();
        byte[] bArr = new byte[iG6];
        jx2Var.e(0, bArr, iG6);
        return new ny2(iG, strN, strS, iG2, iG3, iG4, iG5, bArr);
    }

    @Override // defpackage.yk2
    public final void b(zc2 zc2Var) {
        zc2Var.a(this.R, this.Y);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ny2.class == obj.getClass()) {
            ny2 ny2Var = (ny2) obj;
            if (this.R == ny2Var.R && this.S.equals(ny2Var.S) && this.T.equals(ny2Var.T) && this.U == ny2Var.U && this.V == ny2Var.V && this.W == ny2Var.W && this.X == ny2Var.X && Arrays.equals(this.Y, ny2Var.Y)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.Y) + ((((((((sc0.c(sc0.c((527 + this.R) * 31, 31, this.S), 31, this.T) + this.U) * 31) + this.V) * 31) + this.W) * 31) + this.X) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.S + ", description=" + this.T;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeString(this.S);
        parcel.writeString(this.T);
        parcel.writeInt(this.U);
        parcel.writeInt(this.V);
        parcel.writeInt(this.W);
        parcel.writeInt(this.X);
        parcel.writeByteArray(this.Y);
    }

    public ny2(Parcel parcel) {
        this.R = parcel.readInt();
        String string = parcel.readString();
        int i = lw4.a;
        this.S = string;
        this.T = parcel.readString();
        this.U = parcel.readInt();
        this.V = parcel.readInt();
        this.W = parcel.readInt();
        this.X = parcel.readInt();
        this.Y = parcel.createByteArray();
    }
}
