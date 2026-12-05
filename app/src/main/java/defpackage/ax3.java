package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ax3 implements yk2 {
    public static final Parcelable.Creator<ax3> CREATOR = new jm3(1);
    public final ArrayList R;

    public ax3(ArrayList arrayList) {
        this.R = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((zw3) arrayList.get(0)).S;
            for (int i = 1; i < arrayList.size(); i++) {
                if (((zw3) arrayList.get(i)).R < j) {
                    z = true;
                    break;
                }
                j = ((zw3) arrayList.get(i)).S;
            }
        }
        r26.c(!z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ax3.class != obj.getClass()) {
            return false;
        }
        return this.R.equals(((ax3) obj).R);
    }

    public final int hashCode() {
        return this.R.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.R;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.R);
    }
}
