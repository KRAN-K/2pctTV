package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wa3 extends py3 {
    public static final Parcelable.Creator<wa3> CREATOR = new v92(27);
    public final long R;
    public final long S;
    public final byte[] T;

    public wa3(long j, byte[] bArr, long j2) {
        this.R = j2;
        this.S = j;
        this.T = bArr;
    }

    @Override // defpackage.py3
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        sb.append(this.R);
        sb.append(", identifier= ");
        return cd2.t(sb, this.S, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.R);
        parcel.writeLong(this.S);
        parcel.writeByteArray(this.T);
    }

    public wa3(Parcel parcel) {
        this.R = parcel.readLong();
        this.S = parcel.readLong();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i = lw4.a;
        this.T = bArrCreateByteArray;
    }
}
