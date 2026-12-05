package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qz3 implements Parcelable {
    public static final Parcelable.Creator<qz3> CREATOR = new jm3(8);
    public int R;
    public int S;
    public int T;
    public int[] U;
    public int V;
    public int[] W;
    public ArrayList X;
    public boolean Y;
    public boolean Z;
    public boolean a0;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
        if (this.T > 0) {
            parcel.writeIntArray(this.U);
        }
        parcel.writeInt(this.V);
        if (this.V > 0) {
            parcel.writeIntArray(this.W);
        }
        parcel.writeInt(this.Y ? 1 : 0);
        parcel.writeInt(this.Z ? 1 : 0);
        parcel.writeInt(this.a0 ? 1 : 0);
        parcel.writeList(this.X);
    }
}
