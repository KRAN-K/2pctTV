package defpackage;

import android.widget.LinearLayout;
import java.util.HashSet;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j63 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ k9 T;
    public final /* synthetic */ HashSet U;
    public final /* synthetic */ StreamSource V;
    public final /* synthetic */ th3 W;
    public final /* synthetic */ LinearLayout X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ th3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j63(PlayerActivity playerActivity, k9 k9Var, HashSet hashSet, StreamSource streamSource, th3 th3Var, LinearLayout linearLayout, float f, int i, th3 th3Var2, int i2) {
        super(1);
        this.R = i2;
        this.S = playerActivity;
        this.T = k9Var;
        this.U = hashSet;
        this.V = streamSource;
        this.W = th3Var;
        this.X = linearLayout;
        this.Y = f;
        this.Z = i;
        this.a0 = th3Var2;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        switch (i) {
            case 0:
                m90 m90Var = (m90) obj;
                xv1.f(m90Var, "dev");
                PlayerActivity playerActivity = this.S;
                w22 w22VarA = pi5.a(playerActivity);
                yr0 yr0Var = jw0.a;
                l46.c(w22VarA, r72.a, new i63(this.T, this.U, m90Var, playerActivity, this.V, this.W, this.X, this.Y, this.Z, this.a0, null, 0), 2);
                break;
            default:
                vw0 vw0Var = (vw0) obj;
                xv1.f(vw0Var, "dev");
                PlayerActivity playerActivity2 = this.S;
                w22 w22VarA2 = pi5.a(playerActivity2);
                yr0 yr0Var2 = jw0.a;
                l46.c(w22VarA2, r72.a, new i63(this.T, this.U, vw0Var, playerActivity2, this.V, this.W, this.X, this.Y, this.Z, this.a0, null, 1), 2);
                break;
        }
        return pu4Var;
    }
}
