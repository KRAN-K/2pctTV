package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class in2 implements yk2 {
    public static final Parcelable.Creator<in2> CREATOR = new v92(17);
    public final long R;
    public final long S;
    public final long T;

    public in2(long j, long j2, long j3) {
        this.R = j;
        this.S = j2;
        this.T = j3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof in2)) {
            return false;
        }
        in2 in2Var = (in2) obj;
        return this.R == in2Var.R && this.S == in2Var.S && this.T == in2Var.T;
    }

    public final int hashCode() {
        return kj5.a(this.T) + ((kj5.a(this.S) + ((kj5.a(this.R) + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.R + ", modification time=" + this.S + ", timescale=" + this.T;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.R);
        parcel.writeLong(this.S);
        parcel.writeLong(this.T);
    }

    public in2(Parcel parcel) {
        this.R = parcel.readLong();
        this.S = parcel.readLong();
        this.T = parcel.readLong();
    }
}
