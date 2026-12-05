package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jb4 extends py3 {
    public static final Parcelable.Creator<jb4> CREATOR = new jm3(12);
    public final long R;
    public final long S;

    public jb4(long j, long j2) {
        this.R = j;
        this.S = j2;
    }

    public static long d(long j, jx2 jx2Var) {
        long jU = jx2Var.u();
        if ((128 & jU) != 0) {
            return 8589934591L & ((((jU & 1) << 32) | jx2Var.w()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.py3
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
        sb.append(this.R);
        sb.append(", playbackPositionUs= ");
        return cd2.t(sb, this.S, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.R);
        parcel.writeLong(this.S);
    }
}
