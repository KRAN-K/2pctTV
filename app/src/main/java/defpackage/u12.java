package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u12 extends g2 {
    public static final Parcelable.Creator<u12> CREATOR = new w95(14);
    public final boolean R;
    public final String S;
    public final boolean T;
    public final cl0 U;

    public u12(boolean z, String str, boolean z2, cl0 cl0Var) {
        this.R = z;
        this.S = str;
        this.T = z2;
        this.U = cl0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u12)) {
            return false;
        }
        u12 u12Var = (u12) obj;
        return this.R == u12Var.R && z50.d(this.S, u12Var.S) && this.T == u12Var.T && z50.d(this.U, u12Var.U);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.R), this.S, Boolean.valueOf(this.T), this.U});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchOptions(relaunchIfRunning=");
        sb.append(this.R);
        sb.append(", language=");
        sb.append(this.S);
        sb.append(", androidReceiverCompatible: ");
        return t00.q(")", sb, this.T);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.R ? 1 : 0);
        a66.l(parcel, 3, this.S);
        a66.r(parcel, 4, 4);
        parcel.writeInt(this.T ? 1 : 0);
        a66.k(parcel, 5, this.U, i);
        a66.q(iP, parcel);
    }

    public u12() {
        Locale locale = Locale.getDefault();
        Pattern pattern = z50.a;
        StringBuilder sb = new StringBuilder(20);
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            sb.append('-');
            sb.append(country);
        }
        String variant = locale.getVariant();
        if (!TextUtils.isEmpty(variant)) {
            sb.append('-');
            sb.append(variant);
        }
        this(false, sb.toString(), false, null);
    }
}
