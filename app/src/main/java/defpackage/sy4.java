package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sy4 implements Choreographer.FrameCallback, Handler.Callback {
    public static final sy4 V = new sy4();
    public volatile long R = -9223372036854775807L;
    public final Handler S;
    public Choreographer T;
    public int U;

    public sy4() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i = lw4.a;
        Handler handler = new Handler(looper, this);
        this.S = handler;
        handler.sendEmptyMessage(1);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.R = j;
        Choreographer choreographer = this.T;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            try {
                this.T = Choreographer.getInstance();
                return true;
            } catch (RuntimeException e) {
                qi5.h("Vsync sampling disabled due to platform error", e);
                return true;
            }
        }
        if (i == 2) {
            Choreographer choreographer = this.T;
            if (choreographer != null) {
                int i2 = this.U + 1;
                this.U = i2;
                if (i2 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        } else {
            if (i != 3) {
                return false;
            }
            Choreographer choreographer2 = this.T;
            if (choreographer2 != null) {
                int i3 = this.U - 1;
                this.U = i3;
                if (i3 == 0) {
                    choreographer2.removeFrameCallback(this);
                    this.R = -9223372036854775807L;
                    return true;
                }
            }
        }
        return true;
    }
}
