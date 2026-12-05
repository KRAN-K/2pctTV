package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class lm3 implements Parcelable {
    public static final Parcelable.Creator<lm3> CREATOR = new jm3(0);
    public br1 R;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                if (this.R == null) {
                    this.R = new km3(this);
                }
                parcel.writeStrongBinder(this.R.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(int i, Bundle bundle) {
    }
}
