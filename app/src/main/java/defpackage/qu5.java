package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qu5 extends g2 {
    public static final Parcelable.Creator<qu5> CREATOR = new nm5(7);
    public final int R;
    public uc5 S = null;
    public byte[] T;

    public qu5(int i, byte[] bArr) {
        this.R = i;
        this.T = bArr;
        zzb();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        byte[] bArrB = this.T;
        if (bArrB == null) {
            bArrB = this.S.b();
        }
        a66.g(parcel, 2, bArrB);
        a66.q(iP, parcel);
    }

    public final void zzb() {
        uc5 uc5Var = this.S;
        if (uc5Var != null || this.T == null) {
            if (uc5Var == null || this.T != null) {
                if (uc5Var != null && this.T != null) {
                    throw new IllegalStateException("Invalid internal representation - full");
                }
                if (uc5Var != null || this.T != null) {
                    throw new IllegalStateException("Impossible");
                }
                throw new IllegalStateException("Invalid internal representation - empty");
            }
        }
    }
}
