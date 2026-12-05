package defpackage;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import java.util.List;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d53 extends WebChromeClient {
    public final /* synthetic */ PlayerActivity a;
    public final /* synthetic */ int b;

    public d53(int i, PlayerActivity playerActivity) {
        this.a = playerActivity;
        this.b = i;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        tz3 tz3Var;
        xv1.f(consoleMessage, "cm");
        String strMessage = consoleMessage.message();
        List<String> list = this.a.I4;
        if (list == null || !list.isEmpty()) {
            for (String str : list) {
                xv1.c(strMessage);
                if (c24.w(strMessage, str, true)) {
                    PlayerActivity playerActivity = this.a;
                    int i = this.b;
                    if (i != playerActivity.o4 || playerActivity.p2 || playerActivity.I2 == playerActivity.p4 || ((tz3Var = playerActivity.J4) != null && tz3Var.a())) {
                        break;
                        break;
                        break;
                        break;
                    }
                    w22 w22VarA = pi5.a(playerActivity);
                    yr0 yr0Var = jw0.a;
                    playerActivity.J4 = l46.c(w22VarA, r72.a, new m23(i, playerActivity, strMessage, (qj0) null), 2);
                    break;
                }
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }
}
