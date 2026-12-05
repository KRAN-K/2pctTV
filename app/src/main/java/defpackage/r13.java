package defpackage;

import java.util.Arrays;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r13 extends v54 implements rf1 {
    public final /* synthetic */ String R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ String T;
    public final /* synthetic */ y24 U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r13(String str, PlayerActivity playerActivity, String str2, y24 y24Var, boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = str;
        this.S = playerActivity;
        this.T = str2;
        this.U = y24Var;
        this.V = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new r13(this.R, this.S, this.T, this.U, this.V, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        r13 r13Var = (r13) create((sk0) obj, (qj0) obj2);
        pu4 pu4Var = pu4.a;
        r13Var.invokeSuspend(pu4Var);
        return pu4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        String strY3;
        y24 y24Var = this.U;
        double d = y24Var.a;
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        mi3 mi3Var = PlayerActivity.b9;
        PlayerActivity playerActivity = this.S;
        boolean zEquals = this.R.equals(playerActivity.i1());
        pu4 pu4Var = pu4.a;
        if (zEquals && playerActivity.F7 == this.T && !playerActivity.C8) {
            playerActivity.J7 = d;
            playerActivity.I7 = y24Var.b;
            playerActivity.K6 = true;
            if (this.V) {
                playerActivity.f8 = true;
                playerActivity.r5();
            }
            String.format("%.5f", Arrays.copyOf(new Object[]{new Double(d)}, 1));
            playerActivity.u5();
            if (playerActivity.q2()) {
                playerActivity.D7 = true;
                String str = playerActivity.F7;
                if (str != null) {
                    vw0 vw0Var = playerActivity.g2;
                    if (vw0Var != null) {
                        playerActivity.I3();
                        StreamSource streamSource = playerActivity.D0;
                        if (streamSource != null) {
                            playerActivity.Z0(vw0Var, streamSource, playerActivity.t7);
                            return pu4Var;
                        }
                    } else {
                        y50 y50VarG1 = playerActivity.g1();
                        if (y50VarG1 != null && (strY3 = playerActivity.y3(str)) != null) {
                            playerActivity.N2 = strY3;
                            playerActivity.z7 = playerActivity.H7;
                            playerActivity.A7 = playerActivity.G7;
                            k26.c();
                            sj3 sj3Var = y50VarG1.j;
                            playerActivity.C2(y50VarG1, sj3Var != null ? sj3Var.a() : 0L);
                        }
                    }
                }
            }
        }
        return pu4Var;
    }
}
