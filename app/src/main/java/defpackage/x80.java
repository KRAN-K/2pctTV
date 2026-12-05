package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x80 extends w {
    public static final Parcelable.Creator<x80> CREATOR = new v(2);
    public boolean T;

    public x80(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.T = parcel.readInt() == 1;
    }

    @Override // defpackage.w, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.T ? 1 : 0);
    }
}
