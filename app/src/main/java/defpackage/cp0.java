package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class cp0 {
    public static sj a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z) {
        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return sj.d;
        }
        rj rjVar = new rj();
        boolean z2 = lw4.a > 32 && playbackOffloadSupport == 2;
        rjVar.a = true;
        rjVar.b = z2;
        rjVar.c = z;
        return rjVar.a();
    }
}
