package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g91 extends g2 {
    public static final Parcelable.Creator<g91> CREATOR = new w95(20);
    public final String R;
    public final int S;
    public final long T;

    public g91(int i, long j, String str) {
        this.R = str;
        this.S = i;
        this.T = j;
    }

    public final long d() {
        long j = this.T;
        return j == -1 ? this.S : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g91) {
            g91 g91Var = (g91) obj;
            String str = g91Var.R;
            String str2 = this.R;
            if (((str2 != null && str2.equals(str)) || (str2 == null && str == null)) && d() == g91Var.d()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, Long.valueOf(d())});
    }

    public final String toString() {
        k65 k65Var = new k65(this);
        k65Var.c(this.R, "name");
        k65Var.c(Long.valueOf(d()), "version");
        return k65Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 1, this.R);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S);
        long jD = d();
        a66.r(parcel, 3, 8);
        parcel.writeLong(jD);
        a66.q(iP, parcel);
    }

    public g91(long j, String str) {
        this.R = str;
        this.T = j;
        this.S = -1;
    }
}
