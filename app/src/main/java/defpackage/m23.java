package defpackage;

import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m23 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ PlayerActivity U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m23(int i, PlayerActivity playerActivity, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = i;
        this.U = playerActivity;
        this.V = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new m23(this.U, this.T, this.V, qj0Var);
            default:
                return new m23(this.T, this.U, this.V, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((m23) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        g71 g71Var;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    long j = this.U.U4;
                    this.S = 1;
                    if (x86.a(j, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                PlayerActivity playerActivity = this.U;
                if (playerActivity.Q4 > 0 && playerActivity.p4 == this.T) {
                    StreamSource streamSource = this.U.D0;
                    if (xv1.a(streamSource != null ? streamSource.getUrl() : null, this.V) && this.U.L1() && (g71Var = this.U.t0) != null && g71Var.e() == 2) {
                        PlayerActivity playerActivity2 = this.U;
                        playerActivity2.K1("one stall of " + (playerActivity2.U4 / ((long) 1000)) + "s", false);
                    }
                }
                return pu4.a;
            default:
                pu4 pu4Var = pu4.a;
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    this.S = 1;
                    if (x86.a(1200L, this) == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                if (this.T != this.U.o4) {
                    return pu4Var;
                }
                PlayerActivity playerActivity3 = this.U;
                if (playerActivity3.p2 || playerActivity3.I2 == playerActivity3.p4) {
                    return pu4Var;
                }
                c24.m0(60, this.V);
                tz3 tz3Var = this.U.n4;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                this.U.m2();
                this.U.D5("source-timeout");
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m23(PlayerActivity playerActivity, int i, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = playerActivity;
        this.T = i;
        this.V = str;
    }
}
