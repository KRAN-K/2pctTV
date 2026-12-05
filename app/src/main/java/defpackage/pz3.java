package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pz3 implements Parcelable {
    public static final Parcelable.Creator<pz3> CREATOR = new jm3(7);
    public int R;
    public int S;
    public int[] T;
    public boolean U;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.R + ", mGapDir=" + this.S + ", mHasUnwantedGapAfter=" + this.U + ", mGapPerSpan=" + Arrays.toString(this.T) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeInt(this.U ? 1 : 0);
        int[] iArr = this.T;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.T);
        }
    }
}
