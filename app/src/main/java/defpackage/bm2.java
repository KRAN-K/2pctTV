package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bm2 extends or1 {
    public static final Parcelable.Creator<bm2> CREATOR = new v92(13);
    public final int S;
    public final int T;
    public final int U;
    public final int[] V;
    public final int[] W;

    public bm2(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.S = i;
        this.T = i2;
        this.U = i3;
        this.V = iArr;
        this.W = iArr2;
    }

    @Override // defpackage.or1, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bm2.class == obj.getClass()) {
            bm2 bm2Var = (bm2) obj;
            if (this.S == bm2Var.S && this.T == bm2Var.T && this.U == bm2Var.U && Arrays.equals(this.V, bm2Var.V) && Arrays.equals(this.W, bm2Var.W)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.W) + ((Arrays.hashCode(this.V) + ((((((527 + this.S) * 31) + this.T) * 31) + this.U) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U);
        parcel.writeIntArray(this.V);
        parcel.writeIntArray(this.W);
    }

    public bm2(Parcel parcel) {
        super("MLLT");
        this.S = parcel.readInt();
        this.T = parcel.readInt();
        this.U = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        int i = lw4.a;
        this.V = iArrCreateIntArray;
        this.W = parcel.createIntArray();
    }
}
