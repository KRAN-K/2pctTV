package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class w implements Parcelable {
    public final Parcelable R;
    public static final u S = new u();
    public static final Parcelable.Creator<w> CREATOR = new v(0);

    public w() {
        this.R = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.R, i);
    }

    public w(Parcelable parcelable) {
        if (parcelable != null) {
            this.R = parcelable == S ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public w(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.R = parcelable == null ? S : parcelable;
    }
}
