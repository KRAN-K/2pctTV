package defpackage;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hj extends AudioDeviceCallback {
    public final /* synthetic */ jj a;

    public hj(jj jjVar) {
        this.a = jjVar;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        jj jjVar = this.a;
        jjVar.h(fj.b((Context) jjVar.c, (ui) jjVar.k, (kj) jjVar.j));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        jj jjVar = this.a;
        if (lw4.j(audioDeviceInfoArr, (kj) jjVar.j)) {
            jjVar.j = null;
        }
        jjVar.h(fj.b((Context) jjVar.c, (ui) jjVar.k, (kj) jjVar.j));
    }
}
