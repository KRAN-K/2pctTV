package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rs extends View.BaseSavedState {
    public static final Parcelable.Creator<rs> CREATOR = new i4(8);
    public float R;
    public float S;
    public ArrayList T;
    public float U;
    public boolean V;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.R);
        parcel.writeFloat(this.S);
        parcel.writeList(this.T);
        parcel.writeFloat(this.U);
        parcel.writeBooleanArray(new boolean[]{this.V});
    }
}
