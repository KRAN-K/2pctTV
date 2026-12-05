package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ly0 implements Comparator, Parcelable {
    public static final Parcelable.Creator<ly0> CREATOR = new i4(15);
    public final ky0[] R;
    public int S;
    public final String T;
    public final int U;

    public ly0(String str, ArrayList arrayList) {
        this(str, false, (ky0[]) arrayList.toArray(new ky0[0]));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ky0 ky0Var = (ky0) obj;
        ky0 ky0Var2 = (ky0) obj2;
        UUID uuid = wy.a;
        if (uuid.equals(ky0Var.S)) {
            return uuid.equals(ky0Var2.S) ? 0 : 1;
        }
        return ky0Var.S.compareTo(ky0Var2.S);
    }

    public final ly0 d(String str) {
        return lw4.a(this.T, str) ? this : new ly0(str, false, this.R);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ly0.class == obj.getClass()) {
            ly0 ly0Var = (ly0) obj;
            if (lw4.a(this.T, ly0Var.T) && Arrays.equals(this.R, ly0Var.R)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.S == 0) {
            String str = this.T;
            this.S = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.R);
        }
        return this.S;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.T);
        parcel.writeTypedArray(this.R, 0);
    }

    public ly0(ky0... ky0VarArr) {
        this(null, true, ky0VarArr);
    }

    public ly0(String str, boolean z, ky0... ky0VarArr) {
        this.T = str;
        ky0VarArr = z ? (ky0[]) ky0VarArr.clone() : ky0VarArr;
        this.R = ky0VarArr;
        this.U = ky0VarArr.length;
        Arrays.sort(ky0VarArr, this);
    }

    public ly0(Parcel parcel) {
        this.T = parcel.readString();
        ky0[] ky0VarArr = (ky0[]) parcel.createTypedArray(ky0.CREATOR);
        int i = lw4.a;
        this.R = ky0VarArr;
        this.U = ky0VarArr.length;
    }
}
