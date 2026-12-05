package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class la2 implements yk2 {
    public static final Parcelable.Creator<la2> CREATOR = new v92(1);
    public final String R;
    public final byte[] S;
    public final int T;
    public final int U;

    public la2(String str, byte[] bArr, int i, int i2) {
        this.R = str;
        this.S = bArr;
        this.T = i;
        this.U = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && la2.class == obj.getClass()) {
            la2 la2Var = (la2) obj;
            if (this.R.equals(la2Var.R) && Arrays.equals(this.S, la2Var.S) && this.T == la2Var.T && this.U == la2Var.U) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.S) + sc0.c(527, 31, this.R)) * 31) + this.T) * 31) + this.U;
    }

    public final String toString() {
        String strM;
        byte[] bArr = this.S;
        int i = this.U;
        if (i == 1) {
            strM = lw4.m(bArr);
        } else if (i == 23) {
            strM = String.valueOf(Float.intBitsToFloat(ex2.e(bArr)));
        } else if (i != 67) {
            int i2 = lw4.a;
            StringBuilder sb = new StringBuilder(bArr.length * 2);
            for (int i3 = 0; i3 < bArr.length; i3++) {
                sb.append(Character.forDigit((bArr[i3] >> 4) & 15, 16));
                sb.append(Character.forDigit(bArr[i3] & 15, 16));
            }
            strM = sb.toString();
        } else {
            strM = String.valueOf(ex2.e(bArr));
        }
        return "mdta: key=" + this.R + ", value=" + strM;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeByteArray(this.S);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U);
    }

    public la2(Parcel parcel) {
        String string = parcel.readString();
        int i = lw4.a;
        this.R = string;
        this.S = parcel.createByteArray();
        this.T = parcel.readInt();
        this.U = parcel.readInt();
    }
}
