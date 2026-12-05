package defpackage;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qh implements m44 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    public /* synthetic */ qh(int i, int i2) {
        this.R = i2;
        this.S = i;
    }

    @Override // defpackage.m44
    public final Object get() {
        switch (this.R) {
            case 0:
                return new HandlerThread(rh.i(this.S, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(rh.i(this.S, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
