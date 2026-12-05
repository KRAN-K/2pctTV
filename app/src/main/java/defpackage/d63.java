package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import java.util.List;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.scraper.Subtitle;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d63 extends u02 implements bf1 {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ ExoPlayer S;
    public final /* synthetic */ lj4 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d63(PlayerActivity playerActivity, g71 g71Var, lj4 lj4Var, int i, String str, String str2) {
        super(0);
        this.R = playerActivity;
        this.S = g71Var;
        this.T = lj4Var;
        this.U = i;
        this.V = str;
        this.W = str2;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        List<Subtitle> subtitles;
        PlayerActivity playerActivity = this.R;
        b34 b34Var = playerActivity.K7;
        if (b34Var != null) {
            b34Var.b();
        }
        g71 g71Var = (g71) this.S;
        qs0 qs0Var = (qs0) g71Var.G0();
        qs0Var.getClass();
        ps0 ps0Var = new ps0(qs0Var);
        ps0Var.m(3, false);
        ps0Var.j(new fj4(this.T.b, this.U));
        g71Var.O(new qs0(ps0Var));
        StreamSource streamSource = playerActivity.D0;
        Subtitle subtitle = null;
        Object obj = null;
        subtitle = null;
        String str = this.V;
        if (streamSource != null && (subtitles = streamSource.getSubtitles()) != null) {
            for (Object obj2 : subtitles) {
                Subtitle subtitle2 = (Subtitle) obj2;
                String str2 = this.W;
                if ((str2 != null && k24.n(subtitle2.getLanguage(), str2)) || k24.n(subtitle2.getLabel(), str)) {
                    obj = obj2;
                    break;
                }
            }
            subtitle = (Subtitle) obj;
        }
        if (subtitle != null && playerActivity.q2()) {
            playerActivity.D2(subtitle.getUrl(), subtitle.getLanguage(), str);
        }
        return pu4.a;
    }
}
