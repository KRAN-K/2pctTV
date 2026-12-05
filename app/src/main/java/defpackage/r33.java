package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r33 extends u02 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ PlayerActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r33(int i, int i2, PlayerActivity playerActivity) {
        super(2);
        this.R = i2;
        this.S = i;
        this.T = playerActivity;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                PlayerActivity playerActivity = this.T;
                if (this.S == playerActivity.r1) {
                    playerActivity.A1 = iIntValue;
                    playerActivity.z1 = iIntValue2;
                }
                break;
            default:
                int iIntValue3 = ((Number) obj).intValue();
                int iIntValue4 = ((Number) obj2).intValue();
                PlayerActivity playerActivity2 = this.T;
                if (this.S == playerActivity2.r1) {
                    playerActivity2.C1 = iIntValue3;
                    playerActivity2.B1 = iIntValue4;
                }
                break;
        }
        return pu4.a;
    }
}
