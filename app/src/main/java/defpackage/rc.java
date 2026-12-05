package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rc extends g2 {
    public static final Parcelable.Creator<rc> CREATOR = new jm3(21);
    public final List R;
    public final boolean S;
    public final String T;
    public final String U;

    public rc(ArrayList arrayList, boolean z, String str, String str2) {
        k26.h(arrayList);
        this.R = arrayList;
        this.S = z;
        this.T = str;
        this.U = str2;
    }

    public static rc d(List list, boolean z) {
        TreeSet treeSet = new TreeSet(be2.V);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((iv2) it.next()).getOptionalFeatures());
        }
        return new rc(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof rc)) {
            return false;
        }
        rc rcVar = (rc) obj;
        return this.S == rcVar.S && ga5.a(this.R, rcVar.R) && ga5.a(this.T, rcVar.T) && ga5.a(this.U, rcVar.U);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.S), this.R, this.T, this.U});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.o(parcel, 1, this.R);
        a66.r(parcel, 2, 4);
        parcel.writeInt(this.S ? 1 : 0);
        a66.l(parcel, 3, this.T);
        a66.l(parcel, 4, this.U);
        a66.q(iP, parcel);
    }
}
