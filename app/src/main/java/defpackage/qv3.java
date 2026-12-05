package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qv3 extends w {
    public static final Parcelable.Creator<qv3> CREATOR = new v(9);
    public final int T;

    public qv3(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.T = parcel.readInt();
    }

    @Override // defpackage.w, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.T);
    }

    public qv3(SideSheetBehavior sideSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.T = sideSheetBehavior.Y;
    }
}
