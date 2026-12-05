package defpackage;

import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jp0 {
    public final AudioTrack a;
    public final jj b;
    public ip0 c = new AudioRouting.OnRoutingChangedListener() { // from class: ip0
        @Override // android.media.AudioRouting.OnRoutingChangedListener
        public final void onRoutingChanged(AudioRouting audioRouting) {
            this.a.b(audioRouting);
        }
    };

    /* JADX WARN: Type inference failed for: r3v1, types: [ip0] */
    public jp0(AudioTrack audioTrack, jj jjVar) {
        this.a = audioTrack;
        this.b = jjVar;
        audioTrack.addOnRoutingChangedListener(this.c, new Handler(Looper.myLooper()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AudioRouting audioRouting) {
        if (this.c == null || audioRouting.getRoutedDevice() == null) {
            return;
        }
        this.b.i(audioRouting.getRoutedDevice());
    }

    public void c() {
        ip0 ip0Var = this.c;
        ip0Var.getClass();
        this.a.removeOnRoutingChangedListener(ip0Var);
        this.c = null;
    }
}
