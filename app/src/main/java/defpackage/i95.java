package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i95 extends g2 implements fm3 {
    public static final Parcelable.Creator<i95> CREATOR = new jm3(24);
    public final List R;
    public final String S;

    public i95(String str, ArrayList arrayList) {
        this.R = arrayList;
        this.S = str;
    }

    @Override // defpackage.fm3
    public final Status getStatus() {
        return this.S != null ? Status.V : Status.X;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.m(parcel, 1, this.R);
        a66.l(parcel, 2, this.S);
        a66.q(iP, parcel);
    }
}
