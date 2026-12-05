package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class du5 extends h85 {
    public final /* synthetic */ i94 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du5(i94 i94Var) {
        super("com.google.android.gms.ads.signalsdk.ISignalSdkCallback", 3);
        this.f = i94Var;
    }

    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        i94 i94Var = this.f;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int i2 = parcel.readInt();
            nq5.a(parcel);
            i94Var.c(new wt5(cd2.l(i2, "Signal SDK error code: ")));
            return true;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        int i3 = nq5.a;
        Parcelable parcelable = parcel.readInt() == 0 ? null : (Parcelable) creator.createFromParcel(parcel);
        nq5.a(parcel);
        i94Var.d(((Bundle) parcelable).getString("newToken"));
        return true;
    }
}
