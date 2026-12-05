package defpackage;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.AbstractCollection;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nz2 implements Parcelable {
    public static final Parcelable.Creator<nz2> CREATOR = new v92(23);
    public final int R;
    public final long S;
    public final long T;
    public final float U;
    public final long V;
    public final int W;
    public final CharSequence X;
    public final long Y;
    public final AbstractCollection Z;
    public final long a0;
    public final Bundle b0;
    public PlaybackState c0;

    public nz2(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, ArrayList arrayList, long j5, Bundle bundle) {
        this.R = i;
        this.S = j;
        this.T = j2;
        this.U = f;
        this.V = j3;
        this.W = i2;
        this.X = charSequence;
        this.Y = j4;
        this.Z = new ArrayList(arrayList);
        this.a0 = j5;
        this.b0 = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.R);
        sb.append(", position=");
        sb.append(this.S);
        sb.append(", buffered position=");
        sb.append(this.T);
        sb.append(", speed=");
        sb.append(this.U);
        sb.append(", updated=");
        sb.append(this.Y);
        sb.append(", actions=");
        sb.append(this.V);
        sb.append(", error code=");
        sb.append(this.W);
        sb.append(", error message=");
        sb.append(this.X);
        sb.append(", custom actions=");
        sb.append(this.Z);
        sb.append(", active item id=");
        return cd2.t(sb, this.a0, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.R);
        parcel.writeLong(this.S);
        parcel.writeFloat(this.U);
        parcel.writeLong(this.Y);
        parcel.writeLong(this.T);
        parcel.writeLong(this.V);
        TextUtils.writeToParcel(this.X, parcel, i);
        parcel.writeTypedList(this.Z);
        parcel.writeLong(this.a0);
        parcel.writeBundle(this.b0);
        parcel.writeInt(this.W);
    }

    public nz2(Parcel parcel) {
        this.R = parcel.readInt();
        this.S = parcel.readLong();
        this.U = parcel.readFloat();
        this.Y = parcel.readLong();
        this.T = parcel.readLong();
        this.V = parcel.readLong();
        this.X = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        AbstractCollection abstractCollectionCreateTypedArrayList = parcel.createTypedArrayList(mz2.CREATOR);
        if (abstractCollectionCreateTypedArrayList == null) {
            qt1 qt1Var = st1.S;
            abstractCollectionCreateTypedArrayList = dj3.V;
        }
        this.Z = abstractCollectionCreateTypedArrayList;
        this.a0 = parcel.readLong();
        this.b0 = parcel.readBundle(zg2.class.getClassLoader());
        this.W = parcel.readInt();
    }
}
