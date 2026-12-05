package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.a66;
import defpackage.g2;
import defpackage.tw1;
import defpackage.w95;
import defpackage.z50;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class MediaError extends g2 implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaError> CREATOR = new w95(15);
    public final String R;
    public final long S;
    public final Integer T;
    public final String U;
    public String V;
    public final tw1 W;

    public MediaError(String str, long j, Integer num, String str2, tw1 tw1Var) {
        this.R = str;
        this.S = j;
        this.T = num;
        this.U = str2;
        this.W = tw1Var;
    }

    public static MediaError d(tw1 tw1Var) {
        String strW = tw1Var.w("type", "ERROR");
        long jU = tw1Var.u(0L, "requestId");
        HashMap map = tw1Var.a;
        return new MediaError(strW, jU, map.containsKey("detailedErrorCode") ? Integer.valueOf(tw1Var.r(0, "detailedErrorCode")) : null, z50.a(tw1Var, "reason"), map.containsKey("customData") ? tw1Var.t("customData") : null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        tw1 tw1Var = this.W;
        this.V = tw1Var == null ? null : tw1Var.toString();
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.r(parcel, 3, 8);
        parcel.writeLong(this.S);
        Integer num = this.T;
        if (num != null) {
            a66.r(parcel, 4, 4);
            parcel.writeInt(num.intValue());
        }
        a66.l(parcel, 5, this.U);
        a66.l(parcel, 6, this.V);
        a66.q(iP, parcel);
    }
}
