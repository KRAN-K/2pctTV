package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vf3 implements Parcelable {
    public static final Parcelable.Creator<vf3> CREATOR = new v92(28);
    public final int R;
    public final float S;
    public Object T;

    public vf3(float f, int i) {
        this.R = i;
        this.S = f;
    }

    public static vf3 f(float f) {
        if (f >= 0.0f && f <= 100.0f) {
            return new vf3(f, 6);
        }
        Log.e("Rating", "Invalid percentage-based rating value");
        return null;
    }

    public static vf3 g(float f, int i) {
        float f2;
        if (i == 3) {
            f2 = 3.0f;
        } else if (i == 4) {
            f2 = 4.0f;
        } else {
            if (i != 5) {
                Log.e("Rating", "Invalid rating style (" + i + ") for a star rating");
                return null;
            }
            f2 = 5.0f;
        }
        if (f >= 0.0f && f <= f2) {
            return new vf3(f, i);
        }
        Log.e("Rating", "Trying to set out of range star-based rating");
        return null;
    }

    public final float d() {
        int i = this.R;
        if ((i == 3 || i == 4 || i == 5) && e()) {
            return this.S;
        }
        return -1.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.R;
    }

    public final boolean e() {
        return this.S >= 0.0f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.R);
        sb.append(" rating=");
        float f = this.S;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeFloat(this.S);
    }
}
