package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ez5 extends h85 implements wc5 {
    public final /* synthetic */ int f;
    public final /* synthetic */ i94 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez5(int i, i94 i94Var) {
        super("com.google.android.gms.cast.internal.IBundleCallback", 1);
        this.f = i;
        this.g = i94Var;
    }

    @Override // defpackage.h85
    public final boolean A0(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) bj5.a(parcel, Bundle.CREATOR);
        bj5.b(parcel);
        k0(bundle);
        return true;
    }

    @Override // defpackage.wc5
    public final void k0(Bundle bundle) {
        switch (this.f) {
            case 0:
                this.g.b(bundle);
                break;
            case 1:
                this.g.b(bundle);
                break;
            default:
                this.g.b(bundle);
                break;
        }
    }
}
