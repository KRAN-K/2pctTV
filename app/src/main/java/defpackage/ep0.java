package defpackage;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ep0 {
    public static void a(AudioTrack audioTrack, kj kjVar) {
        audioTrack.setPreferredDevice(kjVar == null ? null : kjVar.a);
    }
}
