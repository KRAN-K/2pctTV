package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hn2 implements yk2 {
    public static final Parcelable.Creator<hn2> CREATOR = new v92(16);
    public final float R;
    public final float S;

    public hn2(float f, float f2) {
        r26.b("Invalid latitude or longitude", f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f);
        this.R = f;
        this.S = f2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hn2.class == obj.getClass()) {
            hn2 hn2Var = (hn2) obj;
            if (this.R == hn2Var.R && this.S == hn2Var.S) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.S).hashCode() + ((Float.valueOf(this.R).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.R + ", longitude=" + this.S;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.R);
        parcel.writeFloat(this.S);
    }

    public hn2(Parcel parcel) {
        this.R = parcel.readFloat();
        this.S = parcel.readFloat();
    }
}
