package defpackage;

import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y33 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ StreamSource U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y33(int i, int i2, qj0 qj0Var, StreamSource streamSource, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.R = i2;
        this.S = i;
        this.T = playerActivity;
        this.U = streamSource;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                StreamSource streamSource = this.U;
                return new y33(this.S, 0, qj0Var, streamSource, this.T);
            default:
                StreamSource streamSource2 = this.U;
                return new y33(this.S, 1, qj0Var, streamSource2, this.T);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                y33 y33Var = (y33) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                y33Var.invokeSuspend(pu4Var);
                return pu4Var;
            default:
                y33 y33Var2 = (y33) create(sk0Var, qj0Var);
                pu4 pu4Var2 = pu4.a;
                y33Var2.invokeSuspend(pu4Var2);
                return pu4Var2;
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                pu4 pu4Var = pu4.a;
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                if (this.S == this.T.o4) {
                    StreamSource streamSource = this.U;
                    if (streamSource != null) {
                        PlayerActivity playerActivity = this.T;
                        playerActivity.q3(streamSource, playerActivity.o4);
                    } else {
                        this.T.D5("dub-missing");
                    }
                }
                return pu4Var;
            default:
                pu4 pu4Var2 = pu4.a;
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                if (this.S == this.T.o4) {
                    StreamSource streamSource2 = this.U;
                    if (streamSource2 != null) {
                        PlayerActivity playerActivity2 = this.T;
                        playerActivity2.q3(streamSource2, playerActivity2.o4);
                    } else {
                        this.T.D5("resolveNative-failed");
                    }
                }
                return pu4Var2;
        }
    }
}
