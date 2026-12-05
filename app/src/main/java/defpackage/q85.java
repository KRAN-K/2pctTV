package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class q85 extends h85 {
    @Override // defpackage.h85
    public final boolean z0(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 3:
                p85.b(parcel);
                break;
            case 4:
                p85.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                p85.b(parcel);
                break;
            case 7:
                p85.b(parcel);
                break;
            case 8:
                m95 m95Var = (m95) p85.a(parcel, m95.CREATOR);
                p85.b(parcel);
                z85 z85Var = (z85) this;
                z85Var.g.post(new lg1(15, z85Var, m95Var, false));
                break;
            case 9:
                p85.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
