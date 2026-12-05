package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n51 implements yk2 {
    public static final Parcelable.Creator<n51> CREATOR;
    public static final mc1 X;
    public static final mc1 Y;
    public final String R;
    public final String S;
    public final long T;
    public final long U;
    public final byte[] V;
    public int W;

    static {
        lc1 lc1Var = new lc1();
        lc1Var.l = nl2.n("application/id3");
        X = new mc1(lc1Var);
        lc1 lc1Var2 = new lc1();
        lc1Var2.l = nl2.n("application/x-scte35");
        Y = new mc1(lc1Var2);
        CREATOR = new i4(17);
    }

    public n51(String str, String str2, long j, long j2, byte[] bArr) {
        this.R = str;
        this.S = str2;
        this.T = j;
        this.U = j2;
        this.V = bArr;
    }

    @Override // defpackage.yk2
    public final mc1 a() {
        String str = this.R;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return Y;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return X;
            default:
                return null;
        }
    }

    @Override // defpackage.yk2
    public final byte[] c() {
        if (a() != null) {
            return this.V;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n51.class == obj.getClass()) {
            n51 n51Var = (n51) obj;
            if (this.T == n51Var.T && this.U == n51Var.U && lw4.a(this.R, n51Var.R) && lw4.a(this.S, n51Var.S) && Arrays.equals(this.V, n51Var.V)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.W == 0) {
            String str = this.R;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.S;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j = this.T;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.U;
            this.W = Arrays.hashCode(this.V) + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        }
        return this.W;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.R + ", id=" + this.U + ", durationMs=" + this.T + ", value=" + this.S;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        parcel.writeLong(this.T);
        parcel.writeLong(this.U);
        parcel.writeByteArray(this.V);
    }

    public n51(Parcel parcel) {
        String string = parcel.readString();
        int i = lw4.a;
        this.R = string;
        this.S = parcel.readString();
        this.T = parcel.readLong();
        this.U = parcel.readLong();
        this.V = parcel.createByteArray();
    }
}
