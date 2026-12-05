package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o53 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ vw0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o53(PlayerActivity playerActivity, vw0 vw0Var, int i) {
        super(1);
        this.R = i;
        this.S = playerActivity;
        this.T = vw0Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                PlayerActivity playerActivity = this.S;
                playerActivity.D8 = iIntValue;
                l46.c(pi5.a(playerActivity), null, new vw(this.T, iIntValue, null, 3), 3);
                break;
            default:
                l46.c(pi5.a(this.S), null, new p53(this.T, ((Boolean) obj).booleanValue(), null), 3);
                break;
        }
        return pu4.a;
    }
}
