package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wd1 implements Parcelable {
    public static final Parcelable.Creator<wd1> CREATOR = new i4(19);
    public ArrayList R;
    public ArrayList S;
    public mn[] T;
    public int U;
    public String V;
    public ArrayList W;
    public ArrayList X;
    public ArrayList Y;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.R);
        parcel.writeStringList(this.S);
        parcel.writeTypedArray(this.T, i);
        parcel.writeInt(this.U);
        parcel.writeString(this.V);
        parcel.writeStringList(this.W);
        parcel.writeTypedList(this.X);
        parcel.writeTypedList(this.Y);
    }
}
