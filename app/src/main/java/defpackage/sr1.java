package defpackage;

import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionMediaSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sr1 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ImaServerSideAdInsertionMediaSource S;

    public /* synthetic */ sr1(ImaServerSideAdInsertionMediaSource imaServerSideAdInsertionMediaSource, int i) {
        this.R = i;
        this.S = imaServerSideAdInsertionMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.lambda$prepareSourceInternal$0();
                break;
            case 1:
                this.S.lambda$releaseSourceInternal$1();
                break;
            default:
                this.S.lambda$setContentUri$2();
                break;
        }
    }
}
