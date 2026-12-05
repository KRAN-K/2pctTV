package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u33 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ StreamSource T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u33(PlayerActivity playerActivity, StreamSource streamSource, int i) {
        super(0);
        this.R = i;
        this.S = playerActivity;
        this.T = streamSource;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                playerActivity.runOnUiThread(new j03(playerActivity.o4, 2, new th3(), c24.S(this.T.getUrl(), "pending:vidlink:"), this.T, playerActivity));
                break;
            case 1:
                PlayerActivity playerActivity2 = this.S;
                playerActivity2.runOnUiThread(new i03(playerActivity2.o4, new th3(), playerActivity2.R5(), c24.S(this.T.getUrl(), "pending:vidcore:"), this.T, playerActivity2));
                break;
            case 2:
                PlayerActivity playerActivity3 = this.S;
                playerActivity3.runOnUiThread(new j03(playerActivity3.o4, 1, new th3(), c24.S(this.T.getUrl(), "pending:videasy:"), this.T, playerActivity3));
                break;
            default:
                PlayerActivity playerActivity4 = this.S;
                StreamSource streamSource = this.T;
                String strS = c24.S(streamSource.getUrl(), "pending:cinejoy:");
                mi3 mi3Var = PlayerActivity.b9;
                playerActivity4.runOnUiThread(new k03(playerActivity4.o4, new th3(), strS, "Cinejoy", new AtomicBoolean(false), streamSource, playerActivity4));
                break;
        }
        return pu4.a;
    }
}
