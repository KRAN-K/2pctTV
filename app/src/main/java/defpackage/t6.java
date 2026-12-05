package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t6 extends g2 {
    public static final Parcelable.Creator<t6> CREATOR = new w95(13);
    public final long R;
    public final String S;
    public final long T;
    public final boolean U;
    public final String[] V;
    public final boolean W;
    public final boolean X;

    public t6(long j, String str, long j2, boolean z, String[] strArr, boolean z2, boolean z3) {
        this.R = j;
        this.S = str;
        this.T = j2;
        this.U = z;
        this.V = strArr;
        this.W = z2;
        this.X = z3;
    }

    public final tw1 d() {
        tw1 tw1Var = new tw1();
        try {
            tw1Var.y(this.S, TranslateLanguage.INDONESIAN);
            long j = this.R;
            Pattern pattern = z50.a;
            tw1Var.y(Double.valueOf(j / 1000.0d), "position");
            tw1Var.z("isWatched", this.U);
            tw1Var.z("isEmbedded", this.W);
            tw1Var.y(Double.valueOf(this.T / 1000.0d), "duration");
            tw1Var.z("expanded", this.X);
            String[] strArr = this.V;
            if (strArr != null) {
                rw1 rw1Var = new rw1();
                for (String str : strArr) {
                    rw1Var.put(str);
                }
                tw1Var.y(rw1Var, "breakClipIds");
            }
        } catch (sw1 unused) {
        }
        return tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6)) {
            return false;
        }
        t6 t6Var = (t6) obj;
        return z50.d(this.S, t6Var.S) && this.R == t6Var.R && this.T == t6Var.T && this.U == t6Var.U && Arrays.equals(this.V, t6Var.V) && this.W == t6Var.W && this.X == t6Var.X;
    }

    public final int hashCode() {
        return this.S.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 2, 8);
        parcel.writeLong(this.R);
        a66.l(parcel, 3, this.S);
        a66.r(parcel, 4, 8);
        parcel.writeLong(this.T);
        a66.r(parcel, 5, 4);
        parcel.writeInt(this.U ? 1 : 0);
        String[] strArr = this.V;
        if (strArr != null) {
            int iP2 = a66.p(6, parcel);
            parcel.writeStringArray(strArr);
            a66.q(iP2, parcel);
        }
        a66.r(parcel, 7, 4);
        parcel.writeInt(this.W ? 1 : 0);
        a66.r(parcel, 8, 4);
        parcel.writeInt(this.X ? 1 : 0);
        a66.q(iP, parcel);
    }
}
