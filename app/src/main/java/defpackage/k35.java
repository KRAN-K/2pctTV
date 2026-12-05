package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k35 extends g2 {
    public static final Parcelable.Creator<k35> CREATOR = new jm3(23);
    public final int R;
    public final Uri S;
    public final int T;
    public final int U;

    public k35(int i, Uri uri, int i2, int i3) {
        this.R = i;
        this.S = uri;
        this.T = i2;
        this.U = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof k35)) {
            k35 k35Var = (k35) obj;
            if (ga5.a(this.S, k35Var.S) && this.T == k35Var.T && this.U == k35Var.U) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.S, Integer.valueOf(this.T), Integer.valueOf(this.U)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String string = this.S.toString();
        StringBuilder sbK = sc0.k(this.T, this.U, "Image ", "x", " ");
        sbK.append(string);
        return sbK.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.k(parcel, 2, this.S, i);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.T);
        a66.r(parcel, 4, 4);
        parcel.writeInt(this.U);
        a66.q(iP, parcel);
    }

    public k35(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            throw new IllegalArgumentException("url cannot be null");
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("width and height must not be negative");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k35(tw1 tw1Var) {
        Uri uri = Uri.EMPTY;
        if (tw1Var.a.containsKey("url")) {
            try {
                uri = Uri.parse(tw1Var.k("url"));
            } catch (sw1 unused) {
            }
        }
        this(uri, tw1Var.r(0, "width"), tw1Var.r(0, "height"));
    }
}
