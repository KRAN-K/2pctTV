package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bx3 implements yk2 {
    public static final Parcelable.Creator<bx3> CREATOR = new jm3(3);
    public final float R;
    public final int S;

    public bx3(float f, int i) {
        this.R = f;
        this.S = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bx3.class == obj.getClass()) {
            bx3 bx3Var = (bx3) obj;
            if (this.R == bx3Var.R && this.S == bx3Var.S) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.R).hashCode() + 527) * 31) + this.S;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.R + ", svcTemporalLayerCount=" + this.S;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.R);
        parcel.writeInt(this.S);
    }

    public bx3(Parcel parcel) {
        this.R = parcel.readFloat();
        this.S = parcel.readInt();
    }
}
