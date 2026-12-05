package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d85 extends g2 implements fm3 {
    public static final Parcelable.Creator<d85> CREATOR = new jm3(19);
    public final int R;
    public final int S;
    public final Intent T;

    public d85(int i, int i2, Intent intent) {
        this.R = i;
        this.S = i2;
        this.T = intent;
    }

    @Override // defpackage.fm3
    public final Status getStatus() {
        return this.S == 0 ? Status.V : Status.X;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S);
        a66.k(parcel, 3, this.T, i);
        a66.q(iP, parcel);
    }
}
