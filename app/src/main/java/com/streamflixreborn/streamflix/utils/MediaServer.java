package com.streamflixreborn.streamflix.utils;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.cd2;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaServer implements Parcelable {
    public static final Parcelable.Creator<MediaServer> CREATOR = new Creator();
    private final String id;
    private final String name;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Creator implements Parcelable.Creator<MediaServer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaServer createFromParcel(Parcel parcel) {
            xv1.f(parcel, "parcel");
            return new MediaServer(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MediaServer[] newArray(int i) {
            return new MediaServer[i];
        }
    }

    public MediaServer(String str, String str2) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "name");
        this.id = str;
        this.name = str2;
    }

    public static /* synthetic */ MediaServer copy$default(MediaServer mediaServer, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mediaServer.id;
        }
        if ((i & 2) != 0) {
            str2 = mediaServer.name;
        }
        return mediaServer.copy(str, str2);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final MediaServer copy(String str, String str2) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "name");
        return new MediaServer(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaServer)) {
            return false;
        }
        MediaServer mediaServer = (MediaServer) obj;
        return xv1.a(this.id, mediaServer.id) && xv1.a(this.name, mediaServer.name);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return cd2.B("MediaServer(id=", this.id, ", name=", this.name, ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        xv1.f(parcel, "out");
        parcel.writeString(this.id);
        parcel.writeString(this.name);
    }
}
