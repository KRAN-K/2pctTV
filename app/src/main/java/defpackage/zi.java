package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zi extends BroadcastReceiver implements Runnable {
    public final d71 R;
    public final Handler S;
    public final /* synthetic */ ea T;

    public zi(ea eaVar, Handler handler, d71 d71Var) {
        this.T = eaVar;
        this.S = handler;
        this.R = d71Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.S.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.T.S) {
            this.R.R.C1(-1, 3, false);
        }
    }
}
