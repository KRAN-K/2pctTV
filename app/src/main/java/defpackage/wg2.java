package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wg2 implements Parcelable {
    public static final Parcelable.Creator<wg2> CREATOR = new v92(7);
    public final dc2 R;
    public final long S;
    public MediaSession.QueueItem T;

    public wg2(dc2 dc2Var, long j) {
        if (j == -1) {
            throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
        }
        this.R = dc2Var;
        this.S = j;
        this.T = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
        sb.append(this.R);
        sb.append(", Id=");
        return cd2.t(sb, this.S, " }");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.R.writeToParcel(parcel, i);
        parcel.writeLong(this.S);
    }

    public wg2(Parcel parcel) {
        this.R = dc2.CREATOR.createFromParcel(parcel);
        this.S = parcel.readLong();
    }
}
