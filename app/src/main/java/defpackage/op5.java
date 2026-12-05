package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class op5 implements Parcelable {
    public static final Parcelable.Creator<op5> CREATOR = new nm5(4);
    public final List R;

    public op5(List list) {
        if (list == null) {
            throw new NullPointerException("Null iconClickFallbackImageList");
        }
        this.R = list;
    }

    public static f34 d(ArrayList arrayList) {
        f34 f34Var = new f34(12);
        pg5 pg5Var = wg5.S;
        Object[] array = arrayList.toArray();
        int length = array.length;
        for (int i = 0; i < length; i++) {
            if (array[i] == null) {
                throw new NullPointerException(cd2.l(i, "at index "));
            }
        }
        oh5 oh5VarK = wg5.k(length, array);
        if (oh5VarK == null) {
            throw new NullPointerException("Null iconClickFallbackImageList");
        }
        f34Var.S = oh5VarK;
        return f34Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof op5) {
            return this.R.equals(((op5) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return this.R.hashCode() ^ 1000003;
    }

    public final String toString() {
        return cd2.p("IconClickFallbackImages{iconClickFallbackImageList=", this.R.toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.R);
    }
}
