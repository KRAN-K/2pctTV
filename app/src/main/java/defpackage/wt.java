package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wt extends or1 {
    public static final Parcelable.Creator<wt> CREATOR = new i4(9);
    public final byte[] S;

    public wt(String str, byte[] bArr) {
        super(str);
        this.S = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wt.class == obj.getClass()) {
            wt wtVar = (wt) obj;
            if (this.R.equals(wtVar.R) && Arrays.equals(this.S, wtVar.S)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.S) + sc0.c(527, 31, this.R);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        parcel.writeByteArray(this.S);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public wt(Parcel parcel) {
        String string = parcel.readString();
        int i = lw4.a;
        super(string);
        this.S = parcel.createByteArray();
    }
}
