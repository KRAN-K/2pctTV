package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qf5 extends g2 {
    public static final Parcelable.Creator<qf5> CREATOR = new w95(9);
    public final hf5 R;
    public final hf5 S;

    public qf5(hf5 hf5Var, hf5 hf5Var2) {
        this.R = hf5Var;
        this.S = hf5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf5)) {
            return false;
        }
        qf5 qf5Var = (qf5) obj;
        return z50.d(this.R, qf5Var.R) && z50.d(this.S, qf5Var.S);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.k(parcel, 2, this.R, i);
        a66.k(parcel, 3, this.S, i);
        a66.q(iP, parcel);
    }
}
