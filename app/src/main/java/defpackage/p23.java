package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p23 implements v9 {
    public final /* synthetic */ PlayerActivity a;
    public final /* synthetic */ g71 b;

    public p23(PlayerActivity playerActivity, g71 g71Var) {
        this.a = playerActivity;
        this.b = g71Var;
    }

    @Override // defpackage.v9
    public final void e(u9 u9Var, r52 r52Var, xc2 xc2Var) {
        xv1.f(r52Var, "loadEventInfo");
        if (xc2Var.a == 1) {
            this.a.Q5.incrementAndGet();
        }
    }

    @Override // defpackage.v9
    public final void g(u9 u9Var, mc1 mc1Var) {
        xv1.f(mc1Var, "format");
        j93 j93Var = j93.a;
        PlayerActivity playerActivity = this.a;
        j93.v(playerActivity).getBoolean("audio_normalize", false);
        playerActivity.N5 = mc1Var;
        PlayerActivity.U(playerActivity);
    }

    @Override // defpackage.v9
    public final void j(u9 u9Var, mc1 mc1Var) {
        String url;
        xv1.f(mc1Var, "format");
        PlayerActivity playerActivity = this.a;
        StreamSource streamSource = playerActivity.D0;
        if (streamSource != null) {
            streamSource.getProvider();
        }
        StreamSource streamSource2 = playerActivity.D0;
        if (streamSource2 != null && (url = streamSource2.getUrl()) != null) {
            c24.m0(60, url);
        }
        playerActivity.M5 = mc1Var;
        PlayerActivity.U(playerActivity);
    }

    @Override // defpackage.v9
    public final void m(u9 u9Var, r52 r52Var, xc2 xc2Var) {
        xv1.f(r52Var, "loadEventInfo");
        if (xc2Var.a == 1) {
            this.a.Q5.updateAndGet(new o23());
            long j = r52Var.d;
            if (j < 1) {
                j = 1;
            }
            g71 g71Var = this.b;
            double dE0 = (g71Var.e0() - g71Var.P0()) / 1000.0d;
            long j2 = r52Var.e;
            long j3 = j2 / ((long) 1024);
            long j4 = ((j2 * ((long) 8)) / j) / ((long) 1000);
            String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dE0)}, 1));
            r52Var.b.getHost();
        }
    }

    @Override // defpackage.v9
    public final void n(u9 u9Var, r52 r52Var, xc2 xc2Var, IOException iOException) {
        Uri uri = r52Var.b;
        xv1.f(iOException, "error");
        if (xc2Var.a == 1) {
            this.a.Q5.updateAndGet(new o23());
        }
        String message = iOException.getMessage();
        if (message != null) {
            c24.m0(140, message);
        }
        iOException.getCause();
        uri.getHost();
        uri.getLastPathSegment();
    }

    @Override // defpackage.v9
    public final void p(u9 u9Var, r52 r52Var, xc2 xc2Var) {
        if (xc2Var.a == 1) {
            this.a.Q5.updateAndGet(new o23());
        }
    }

    @Override // defpackage.v9
    public final void l(u9 u9Var) {
    }

    @Override // defpackage.v9
    public final void f(u9 u9Var, int i) {
    }
}
