package defpackage;

import org.clipbox.player.tv.TvDevicesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mn4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvDevicesActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mn4(TvDevicesActivity tvDevicesActivity, int i) {
        super(0);
        this.R = i;
        this.S = tvDevicesActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                this.S.finish();
                break;
            default:
                this.S.t0 = true;
                break;
        }
        return pu4.a;
    }
}
