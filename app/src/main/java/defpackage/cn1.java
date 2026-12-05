package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cn1 implements yk2 {
    public static final Parcelable.Creator<cn1> CREATOR = new i4(23);
    public final String R;
    public final String S;
    public final List T;

    public cn1(String str, String str2, List list) {
        this.R = str;
        this.S = str2;
        this.T = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cn1.class == obj.getClass()) {
            cn1 cn1Var = (cn1) obj;
            if (TextUtils.equals(this.R, cn1Var.R) && TextUtils.equals(this.S, cn1Var.S) && this.T.equals(cn1Var.T)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.R;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.S;
        return this.T.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HlsTrackMetadataEntry");
        String str = this.R;
        sb.append(str != null ? sc0.i(t00.s(" [", str, ", "), this.S, "]") : "");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        List list = this.T;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeParcelable((Parcelable) list.get(i2), 0);
        }
    }

    public cn1(Parcel parcel) {
        this.R = parcel.readString();
        this.S = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add((bn1) parcel.readParcelable(bn1.class.getClassLoader()));
        }
        this.T = Collections.unmodifiableList(arrayList);
    }
}
