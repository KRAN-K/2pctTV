package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lm2 extends g2 {
    public static final Parcelable.Creator<lm2> CREATOR = new jm3(18);
    public final PendingIntent R;

    public lm2(PendingIntent pendingIntent) {
        this.R = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.k(parcel, 1, this.R, i);
        a66.q(iP, parcel);
    }
}
