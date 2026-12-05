package defpackage;

import android.app.Person;
import android.media.session.MediaSessionManager;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class q2 {
    public static /* bridge */ /* synthetic */ Person c(Parcelable parcelable) {
        return (Person) parcelable;
    }

    public static /* synthetic */ void n(int i, int i2, String str) {
        new MediaSessionManager.RemoteUserInfo(str, i, i2);
    }
}
