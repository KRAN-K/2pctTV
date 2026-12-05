package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.ah2;
import defpackage.cd2;
import defpackage.jz2;
import defpackage.lz2;
import defpackage.v92;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new v92(24);
    public final int R;
    public final long S;
    public final long T;
    public final float U;
    public final long V;
    public final int W;
    public final CharSequence X;
    public final long Y;
    public final ArrayList Z;
    public final long a0;
    public final Bundle b0;
    public PlaybackState c0;

    public PlaybackStateCompat(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, ArrayList arrayList, long j5, Bundle bundle) {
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

    public static PlaybackStateCompat d(PlaybackState playbackState) {
        ArrayList arrayList;
        CustomAction customAction;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> listJ = jz2.j(playbackState);
        if (listJ != null) {
            ArrayList arrayList2 = new ArrayList(listJ.size());
            for (PlaybackState.CustomAction customAction2 : listJ) {
                if (customAction2 != null) {
                    PlaybackState.CustomAction customAction3 = customAction2;
                    Bundle bundleL = jz2.l(customAction3);
                    ah2.H(bundleL);
                    customAction = new CustomAction(jz2.f(customAction3), jz2.o(customAction3), jz2.m(customAction3), bundleL);
                    customAction.V = customAction3;
                } else {
                    customAction = null;
                }
                arrayList2.add(customAction);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Bundle bundleA = lz2.a(playbackState);
        ah2.H(bundleA);
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(jz2.r(playbackState), jz2.q(playbackState), jz2.i(playbackState), jz2.p(playbackState), jz2.g(playbackState), 0, jz2.k(playbackState), jz2.n(playbackState), arrayList, jz2.h(playbackState), bundleA);
        playbackStateCompat.c0 = playbackState;
        return playbackStateCompat;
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

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new h();
        public final String R;
        public final CharSequence S;
        public final int T;
        public final Bundle U;
        public PlaybackState.CustomAction V;

        public CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
            this.R = str;
            this.S = charSequence;
            this.T = i;
            this.U = bundle;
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

        public CustomAction(Parcel parcel) {
            this.R = parcel.readString();
            this.S = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.T = parcel.readInt();
            this.U = parcel.readBundle(ah2.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.R = parcel.readInt();
        this.S = parcel.readLong();
        this.U = parcel.readFloat();
        this.Y = parcel.readLong();
        this.T = parcel.readLong();
        this.V = parcel.readLong();
        this.X = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.Z = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.a0 = parcel.readLong();
        this.b0 = parcel.readBundle(ah2.class.getClassLoader());
        this.W = parcel.readInt();
    }
}
