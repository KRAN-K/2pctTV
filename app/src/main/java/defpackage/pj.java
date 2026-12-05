package defpackage;

import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pj implements AudioManager.OnAudioFocusChangeListener {
    public final Handler a;
    public final /* synthetic */ qj b;

    public pj(qj qjVar, Handler handler) {
        this.b = qjVar;
        this.a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.a.post(new oj(this, i, 0));
    }
}
