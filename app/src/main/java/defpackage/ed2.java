package defpackage;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ed2 implements Parcelable {
    public static final Parcelable.Creator<ed2> CREATOR;
    public static final tg T;
    public static final String[] U;
    public final Bundle R;
    public MediaMetadata S;

    static {
        tg tgVar = new tg();
        T = tgVar;
        tgVar.put("android.media.metadata.TITLE", 1);
        tgVar.put("android.media.metadata.ARTIST", 1);
        tgVar.put("android.media.metadata.DURATION", 0);
        tgVar.put("android.media.metadata.ALBUM", 1);
        tgVar.put("android.media.metadata.AUTHOR", 1);
        tgVar.put("android.media.metadata.WRITER", 1);
        tgVar.put("android.media.metadata.COMPOSER", 1);
        tgVar.put("android.media.metadata.COMPILATION", 1);
        tgVar.put("android.media.metadata.DATE", 1);
        tgVar.put("android.media.metadata.YEAR", 0);
        tgVar.put("android.media.metadata.GENRE", 1);
        tgVar.put("android.media.metadata.TRACK_NUMBER", 0);
        tgVar.put("android.media.metadata.NUM_TRACKS", 0);
        tgVar.put("android.media.metadata.DISC_NUMBER", 0);
        tgVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        tgVar.put("android.media.metadata.ART", 2);
        tgVar.put("android.media.metadata.ART_URI", 1);
        tgVar.put("android.media.metadata.ALBUM_ART", 2);
        tgVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        tgVar.put("android.media.metadata.USER_RATING", 3);
        tgVar.put("android.media.metadata.RATING", 3);
        tgVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        tgVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        tgVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        tgVar.put("android.media.metadata.DISPLAY_ICON", 2);
        tgVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        tgVar.put("android.media.metadata.MEDIA_ID", 1);
        tgVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        tgVar.put("android.media.metadata.MEDIA_URI", 1);
        tgVar.put("android.media.metadata.ADVERTISEMENT", 0);
        tgVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        U = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        CREATOR = new v92(5);
    }

    public ed2(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.R = bundle2;
        zg2.a(bundle2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.R);
    }

    public ed2(Parcel parcel) {
        Bundle bundle = parcel.readBundle(zg2.class.getClassLoader());
        bundle.getClass();
        this.R = bundle;
    }
}
