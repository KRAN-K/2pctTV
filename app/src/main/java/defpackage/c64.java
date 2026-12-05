package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c64 extends View.BaseSavedState {
    public static final Parcelable.Creator<c64> CREATOR = new jm3(10);
    public final boolean R;

    public c64(Parcelable parcelable, boolean z) {
        super(parcelable);
        this.R = z;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.R ? (byte) 1 : (byte) 0);
    }

    public c64(Parcel parcel) {
        super(parcel);
        this.R = parcel.readByte() != 0;
    }
}
