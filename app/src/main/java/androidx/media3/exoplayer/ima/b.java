package androidx.media3.exoplayer.ima;

import defpackage.qb4;
import defpackage.qz2;
import defpackage.sz2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ qz2 S;
    public final /* synthetic */ Object T;

    public /* synthetic */ b(qz2 qz2Var, Object obj, int i) {
        this.R = i;
        this.S = qz2Var;
        this.T = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ((AdTagLoader) this.S).lambda$deactivate$0((sz2) this.T);
                break;
            default:
                ((ImaServerSideAdInsertionMediaSource.ComponentListener) this.S).lambda$onAdPlaybackStateUpdateRequested$0((qb4) this.T);
                break;
        }
    }
}
