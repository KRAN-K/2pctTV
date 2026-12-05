package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nd2 extends g2 {
    public static final Parcelable.Creator<nd2> CREATOR = new w95(23);
    public int R;
    public String S;
    public List T;
    public List U;
    public double V;

    public final tw1 d() {
        tw1 tw1Var = new tw1();
        try {
            int i = this.R;
            if (i == 0) {
                tw1Var.y("GENERIC_CONTAINER", "containerType");
            } else if (i == 1) {
                tw1Var.y("AUDIOBOOK_CONTAINER", "containerType");
            }
            if (!TextUtils.isEmpty(this.S)) {
                tw1Var.y(this.S, "title");
            }
            List list = this.T;
            if (list != null && !list.isEmpty()) {
                rw1 rw1Var = new rw1();
                Iterator it = this.T.iterator();
                while (it.hasNext()) {
                    rw1Var.put(((ad2) it.next()).e());
                }
                tw1Var.y(rw1Var, "sections");
            }
            List list2 = this.U;
            if (list2 != null && !list2.isEmpty()) {
                tw1Var.y(z95.b(this.U), "containerImages");
            }
            tw1Var.y(Double.valueOf(this.V), "containerDuration");
        } catch (sw1 unused) {
        }
        return tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd2)) {
            return false;
        }
        nd2 nd2Var = (nd2) obj;
        return this.R == nd2Var.R && TextUtils.equals(this.S, nd2Var.S) && ga5.a(this.T, nd2Var.T) && ga5.a(this.U, nd2Var.U) && this.V == nd2Var.V;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.R), this.S, this.T, this.U, Double.valueOf(this.V)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        int i2 = this.R;
        a66.r(parcel, 2, 4);
        parcel.writeInt(i2);
        a66.l(parcel, 3, this.S);
        List list = this.T;
        a66.o(parcel, 4, list == null ? null : Collections.unmodifiableList(list));
        List list2 = this.U;
        a66.o(parcel, 5, list2 != null ? Collections.unmodifiableList(list2) : null);
        double d = this.V;
        a66.r(parcel, 6, 8);
        parcel.writeDouble(d);
        a66.q(iP, parcel);
    }
}
