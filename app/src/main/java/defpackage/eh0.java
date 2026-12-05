package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eh0 extends g2 {
    public static final Parcelable.Creator<eh0> CREATOR = new nm5(10);
    public final in3 R;
    public final boolean S;
    public final boolean T;
    public final int[] U;
    public final int V;
    public final int[] W;

    public eh0(in3 in3Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.R = in3Var;
        this.S = z;
        this.T = z2;
        this.U = iArr;
        this.V = i;
        this.W = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.k(parcel, 1, this.R, i);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S ? 1 : 0);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.T ? 1 : 0);
        a66.i(parcel, 4, this.U);
        a66.r(parcel, 5, 4);
        parcel.writeInt(this.V);
        a66.i(parcel, 6, this.W);
        a66.q(iP, parcel);
    }
}
