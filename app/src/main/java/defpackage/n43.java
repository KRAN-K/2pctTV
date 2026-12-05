package defpackage;

import java.io.IOException;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n43 extends im0 {
    public final /* synthetic */ PlayerActivity T;

    public n43(PlayerActivity playerActivity) {
        super(2);
        this.T = playerActivity;
    }

    @Override // defpackage.im0, defpackage.q52
    public final long j(jf4 jf4Var) {
        int i;
        StreamSource streamSource;
        String provider;
        IOException iOException = (IOException) jf4Var.T;
        xv1.e(iOException, "exception");
        if (!(iOException instanceof rp1) || ((i = ((rp1) iOException).V) != 403 && i != 429)) {
            return super.j(jf4Var);
        }
        if (i == 403) {
            PlayerActivity playerActivity = this.T;
            if (!playerActivity.p2 && (streamSource = playerActivity.D0) != null && (provider = streamSource.getProvider()) != null && k24.u(provider, "[Plugin]", false)) {
                return -9223372036854775807L;
            }
        }
        int i2 = jf4Var.S;
        if (i2 <= 5) {
            return ((long) i2) * 250;
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.im0, defpackage.q52
    public final int m(int i) {
        return 6;
    }
}
