package defpackage;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dc2 implements Parcelable {
    public static final Parcelable.Creator<dc2> CREATOR = new v92(3);
    public final String R;
    public final CharSequence S;
    public final CharSequence T;
    public final CharSequence U;
    public final Bitmap V;
    public final Uri W;
    public final Bundle X;
    public final Uri Y;
    public MediaDescription Z;

    public dc2(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.R = str;
        this.S = charSequence;
        this.T = charSequence2;
        this.U = charSequence3;
        this.V = bitmap;
        this.W = uri;
        this.X = bundle;
        this.Y = uri2;
    }

    public final MediaDescription d() {
        MediaDescription mediaDescription = this.Z;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderB = zb2.b();
        zb2.n(builderB, this.R);
        zb2.p(builderB, this.S);
        zb2.o(builderB, this.T);
        zb2.j(builderB, this.U);
        zb2.l(builderB, this.V);
        zb2.m(builderB, this.W);
        zb2.k(builderB, this.X);
        bc2.b(builderB, this.Y);
        MediaDescription mediaDescriptionA = zb2.a(builderB);
        this.Z = mediaDescriptionA;
        return mediaDescriptionA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.S) + ", " + ((Object) this.T) + ", " + ((Object) this.U);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        d().writeToParcel(parcel, i);
    }
}
