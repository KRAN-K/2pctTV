package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mz2 implements Parcelable {
    public static final Parcelable.Creator<mz2> CREATOR = new v92(25);
    public final String R;
    public final CharSequence S;
    public final int T;
    public final Bundle U;

    public mz2(Parcel parcel) {
        String string = parcel.readString();
        string.getClass();
        this.R = string;
        CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        charSequence.getClass();
        this.S = charSequence;
        this.T = parcel.readInt();
        this.U = parcel.readBundle(zg2.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "Action:mName='" + ((Object) this.S) + ", mIcon=" + this.T + ", mExtras=" + this.U;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.R);
        TextUtils.writeToParcel(this.S, parcel, i);
        parcel.writeInt(this.T);
        parcel.writeBundle(this.U);
    }
}
