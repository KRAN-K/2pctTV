package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ov1 implements Parcelable {
    public static final Parcelable.Creator<ov1> CREATOR = new i4(27);
    public final IntentSender R;
    public final Intent S;
    public final int T;
    public final int U;

    public ov1(IntentSender intentSender, Intent intent, int i, int i2) {
        this.R = intentSender;
        this.S = intent;
        this.T = i;
        this.U = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        xv1.f(parcel, "dest");
        parcel.writeParcelable(this.R, i);
        parcel.writeParcelable(this.S, i);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U);
    }
}
