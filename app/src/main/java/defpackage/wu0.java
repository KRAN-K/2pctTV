package defpackage;

import org.clipbox.player.ui.DevicesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wu0 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ DevicesActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wu0(DevicesActivity devicesActivity, int i) {
        super(0);
        this.R = i;
        this.S = devicesActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        DevicesActivity devicesActivity = this.S;
        switch (i) {
            case 0:
                f74 f74Var = pa.a;
                pa.d(devicesActivity);
                break;
            default:
                devicesActivity.r0 = true;
                break;
        }
        return pu4Var;
    }
}
