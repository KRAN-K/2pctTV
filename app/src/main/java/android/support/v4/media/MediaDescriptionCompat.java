package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ac2;
import defpackage.ah2;
import defpackage.cc2;
import defpackage.v92;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new v92(4);
    public final String R;
    public final CharSequence S;
    public final CharSequence T;
    public final CharSequence U;
    public final Bitmap V;
    public final Uri W;
    public final Bundle X;
    public final Uri Y;
    public MediaDescription Z;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.R = str;
        this.S = charSequence;
        this.T = charSequence2;
        this.U = charSequence3;
        this.V = bitmap;
        this.W = uri;
        this.X = bundle;
        this.Y = uri2;
    }

    public static MediaDescriptionCompat d(Object obj) {
        Bundle bundle;
        if (obj == null) {
            return null;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        String strG = ac2.g(mediaDescription);
        CharSequence charSequenceI = ac2.i(mediaDescription);
        CharSequence charSequenceH = ac2.h(mediaDescription);
        CharSequence charSequenceC = ac2.c(mediaDescription);
        Bitmap bitmapE = ac2.e(mediaDescription);
        Uri uriF = ac2.f(mediaDescription);
        Bundle bundleD = ac2.d(mediaDescription);
        if (bundleD != null) {
            bundleD = ah2.X(bundleD);
        }
        Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uriA == null) {
            bundle = bundleD;
        } else if (bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleD.size() == 2) {
            bundle = null;
        } else {
            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleD;
        }
        if (uriA == null) {
            uriA = cc2.a(mediaDescription);
        }
        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
        mediaDescriptionCompat.Z = mediaDescription;
        return mediaDescriptionCompat;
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
        MediaDescription mediaDescriptionA = this.Z;
        if (mediaDescriptionA == null) {
            MediaDescription.Builder builderB = ac2.b();
            ac2.n(builderB, this.R);
            ac2.p(builderB, this.S);
            ac2.o(builderB, this.T);
            ac2.j(builderB, this.U);
            ac2.l(builderB, this.V);
            ac2.m(builderB, this.W);
            ac2.k(builderB, this.X);
            cc2.b(builderB, this.Y);
            mediaDescriptionA = ac2.a(builderB);
            this.Z = mediaDescriptionA;
        }
        mediaDescriptionA.writeToParcel(parcel, i);
    }
}
