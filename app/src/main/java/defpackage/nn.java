package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nn implements Parcelable {
    public static final Parcelable.Creator<nn> CREATOR = new i4(6);
    public final ArrayList R;
    public final ArrayList S;

    public nn(Parcel parcel) {
        this.R = parcel.createStringArrayList();
        this.S = parcel.createTypedArrayList(mn.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.R);
        parcel.writeTypedList(this.S);
    }
}
