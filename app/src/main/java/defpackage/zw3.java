package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zw3 implements Parcelable {
    public static final Parcelable.Creator<zw3> CREATOR = new jm3(2);
    public final long R;
    public final long S;
    public final int T;

    public zw3(int i, long j, long j2) {
        r26.c(j < j2);
        this.R = j;
        this.S = j2;
        this.T = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zw3.class == obj.getClass()) {
            zw3 zw3Var = (zw3) obj;
            if (this.R == zw3Var.R && this.S == zw3Var.S && this.T == zw3Var.T) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.R), Long.valueOf(this.S), Integer.valueOf(this.T)});
    }

    public final String toString() {
        int i = lw4.a;
        Locale locale = Locale.US;
        StringBuilder sbR = t00.r("Segment: startTimeMs=", this.R, ", endTimeMs=");
        sbR.append(this.S);
        sbR.append(", speedDivisor=");
        sbR.append(this.T);
        return sbR.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.R);
        parcel.writeLong(this.S);
        parcel.writeInt(this.T);
    }
}
