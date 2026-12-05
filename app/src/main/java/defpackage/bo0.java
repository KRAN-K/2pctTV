package defpackage;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bo0 {
    public static void a(ik ikVar, Object obj) {
        kj kjVar;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
        np0 np0Var = (np0) ikVar;
        if (audioDeviceInfo == null) {
            kjVar = null;
        } else {
            np0Var.getClass();
            kjVar = new kj(audioDeviceInfo);
        }
        np0Var.c0 = kjVar;
        jj jjVar = np0Var.y;
        if (jjVar != null) {
            jjVar.i(audioDeviceInfo);
        }
        AudioTrack audioTrack = np0Var.w;
        if (audioTrack != null) {
            ep0.a(audioTrack, np0Var.c0);
        }
    }
}
