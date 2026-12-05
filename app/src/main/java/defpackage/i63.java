package defpackage;

import android.widget.LinearLayout;
import java.util.HashSet;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i63 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ k9 S;
    public final /* synthetic */ HashSet T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ StreamSource V;
    public final /* synthetic */ th3 W;
    public final /* synthetic */ LinearLayout X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ th3 a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i63(k9 k9Var, HashSet hashSet, Object obj, PlayerActivity playerActivity, StreamSource streamSource, th3 th3Var, LinearLayout linearLayout, float f, int i, th3 th3Var2, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.S = k9Var;
        this.T = hashSet;
        this.b0 = obj;
        this.U = playerActivity;
        this.V = streamSource;
        this.W = th3Var;
        this.X = linearLayout;
        this.Y = f;
        this.Z = i;
        this.a0 = th3Var2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new i63(this.S, this.T, (m90) this.b0, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, qj0Var, 0);
            default:
                return new i63(this.S, this.T, (vw0) this.b0, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                i63 i63Var = (i63) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                i63Var.invokeSuspend(pu4Var);
                return pu4Var;
            default:
                i63 i63Var2 = (i63) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                i63Var2.invokeSuspend(pu4Var2);
                return pu4Var2;
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        StreamSource streamSource = this.V;
        HashSet hashSet = this.T;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                m90 m90Var = (m90) obj2;
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                k9 k9Var = this.S;
                if (k9Var.isShowing()) {
                    String lowerCase = c24.p0(m90Var.b).toString().toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    if (hashSet.add("c:".concat(lowerCase))) {
                        String str = m90Var.b;
                        PlayerActivity playerActivity = this.U;
                        PlayerActivity.i0(this.W, this.X, playerActivity, this.Y, this.Z, this.a0, k9Var, str, R.drawable.ic_cast, new s(playerActivity, m90Var, streamSource));
                    }
                }
                break;
            default:
                vw0 vw0Var = (vw0) obj2;
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                k9 k9Var2 = this.S;
                if (k9Var2.isShowing()) {
                    if (hashSet.add("d:" + vw0Var.a + vw0Var.f)) {
                        String str2 = vw0Var.a;
                        PlayerActivity playerActivity2 = this.U;
                        PlayerActivity.i0(this.W, this.X, playerActivity2, this.Y, this.Z, this.a0, k9Var2, str2, R.drawable.ic_tab_tv, new m3(playerActivity2, vw0Var, streamSource, 10));
                    }
                }
                break;
        }
        return pu4Var;
    }
}
