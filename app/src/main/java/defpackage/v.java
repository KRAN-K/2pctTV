package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return w.S;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new bv(parcel, null);
            case 2:
                return new x80(parcel, null);
            case 3:
                return new fk0(parcel, null);
            case 4:
                return new dy0(parcel, null);
            case 5:
                return new m92(parcel, null);
            case 6:
                return new tp2(parcel, null);
            case 7:
                return new fx2(parcel, null);
            case 8:
                return new jh3(parcel, null);
            case 9:
                return new qv3(parcel, null);
            case 10:
                return new ga4(parcel, null);
            case 11:
                return new hi4(parcel, null);
            default:
                b15 b15Var = new b15(parcel, null);
                b15Var.R = parcel.readInt();
                b15Var.S = parcel.readInt();
                b15Var.T = parcel.readParcelable(null);
                return b15Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w[i];
            case 1:
                return new bv[i];
            case 2:
                return new x80[i];
            case 3:
                return new fk0[i];
            case 4:
                return new dy0[i];
            case 5:
                return new m92[i];
            case 6:
                return new tp2[i];
            case 7:
                return new fx2[i];
            case 8:
                return new jh3[i];
            case 9:
                return new qv3[i];
            case 10:
                return new ga4[i];
            case 11:
                return new hi4[i];
            default:
                return new b15[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return w.S;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new bv(parcel, classLoader);
            case 2:
                return new x80(parcel, classLoader);
            case 3:
                return new fk0(parcel, classLoader);
            case 4:
                return new dy0(parcel, classLoader);
            case 5:
                return new m92(parcel, classLoader);
            case 6:
                return new tp2(parcel, classLoader);
            case 7:
                return new fx2(parcel, classLoader);
            case 8:
                return new jh3(parcel, classLoader);
            case 9:
                return new qv3(parcel, classLoader);
            case 10:
                return new ga4(parcel, classLoader);
            case 11:
                return new hi4(parcel, classLoader);
            default:
                b15 b15Var = new b15(parcel, classLoader);
                b15Var.R = parcel.readInt();
                b15Var.S = parcel.readInt();
                b15Var.T = parcel.readParcelable(classLoader);
                return b15Var;
        }
    }
}
