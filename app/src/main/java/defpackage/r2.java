package defpackage;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;
import java.lang.invoke.MethodHandles;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class r2 {
    public static /* synthetic */ NotificationChannel d(String str) {
        return new NotificationChannel("cast_keepalive", str, 2);
    }

    public static /* synthetic */ AudioFocusRequest.Builder f(int i) {
        return new AudioFocusRequest.Builder(i);
    }

    public static /* synthetic */ AudioFocusRequest.Builder j(AudioFocusRequest audioFocusRequest) {
        return new AudioFocusRequest.Builder(audioFocusRequest);
    }

    public static /* bridge */ /* synthetic */ Class n() {
        return MethodHandles.Lookup.class;
    }

    public static /* bridge */ /* synthetic */ MethodHandles.Lookup q(Object obj) {
        return (MethodHandles.Lookup) obj;
    }

    public static /* synthetic */ void s() {
    }
}
