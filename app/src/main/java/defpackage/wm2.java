package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wm2 implements yk2 {
    public static final Parcelable.Creator<wm2> CREATOR = new v92(15);
    public final long R;
    public final long S;
    public final long T;
    public final long U;
    public final long V;

    public wm2(long j, long j2, long j3, long j4, long j5) {
        this.R = j;
        this.S = j2;
        this.T = j3;
        this.U = j4;
        this.V = j5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wm2.class == obj.getClass()) {
            wm2 wm2Var = (wm2) obj;
            if (this.R == wm2Var.R && this.S == wm2Var.S && this.T == wm2Var.T && this.U == wm2Var.U && this.V == wm2Var.V) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kj5.a(this.V) + ((kj5.a(this.U) + ((kj5.a(this.T) + ((kj5.a(this.S) + ((kj5.a(this.R) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.R + ", photoSize=" + this.S + ", photoPresentationTimestampUs=" + this.T + ", videoStartPosition=" + this.U + ", videoSize=" + this.V;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.R);
        parcel.writeLong(this.S);
        parcel.writeLong(this.T);
        parcel.writeLong(this.U);
        parcel.writeLong(this.V);
    }

    public wm2(Parcel parcel) {
        this.R = parcel.readLong();
        this.S = parcel.readLong();
        this.T = parcel.readLong();
        this.U = parcel.readLong();
        this.V = parcel.readLong();
    }
}
