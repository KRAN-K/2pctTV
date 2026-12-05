package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bg extends g2 {
    public static final Parcelable.Creator<bg> CREATOR = new w95(28);
    public final String R;
    public final String S;
    public final List T;
    public final String U;
    public final Uri V;
    public final String W;
    public final String X;
    public final Boolean Y;
    public final Boolean Z;

    public bg(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2) {
        this.R = str;
        this.S = str2;
        this.T = arrayList;
        this.U = str3;
        this.V = uri;
        this.W = str4;
        this.X = str5;
        this.Y = bool;
        this.Z = bool2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bg)) {
            return false;
        }
        bg bgVar = (bg) obj;
        return z50.d(this.R, bgVar.R) && z50.d(this.S, bgVar.S) && z50.d(this.T, bgVar.T) && z50.d(this.U, bgVar.U) && z50.d(this.V, bgVar.V) && z50.d(this.W, bgVar.W) && z50.d(this.X, bgVar.X);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S, this.T, this.U, this.V, this.W});
    }

    public final String toString() {
        List list = this.T;
        int size = list == null ? 0 : list.size();
        String strValueOf = String.valueOf(this.V);
        StringBuilder sbT = t00.t("applicationId: ", this.R, ", name: ", this.S, ", namespaces.count: ");
        sbT.append(size);
        sbT.append(", senderAppIdentifier: ");
        sbT.append(this.U);
        sbT.append(", senderAppLaunchUrl: ");
        sc0.u(sbT, strValueOf, ", iconUrl: ", this.W, ", type: ");
        sbT.append(this.X);
        return sbT.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.l(parcel, 3, this.S);
        a66.m(parcel, 5, Collections.unmodifiableList(this.T));
        a66.l(parcel, 6, this.U);
        a66.k(parcel, 7, this.V, i);
        a66.l(parcel, 8, this.W);
        a66.l(parcel, 9, this.X);
        a66.e(parcel, 10, this.Y);
        a66.e(parcel, 11, this.Z);
        a66.q(iP, parcel);
    }
}
