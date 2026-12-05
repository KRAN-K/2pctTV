package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.nx4;
import defpackage.ox4;
import defpackage.v92;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new v92(19);
    public final ox4 R;

    public ParcelImpl(ox4 ox4Var) {
        this.R = ox4Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new nx4(parcel).l(this.R);
    }

    public ParcelImpl(Parcel parcel) {
        this.R = new nx4(parcel).h();
    }
}
