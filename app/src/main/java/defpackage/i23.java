package defpackage;

import android.os.SystemClock;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i23 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ StreamSource U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i23(int i, PlayerActivity playerActivity, String str, StreamSource streamSource, long j, bf1 bf1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = i;
        this.T = playerActivity;
        this.W = str;
        this.U = streamSource;
        this.V = j;
        this.X = (u02) bf1Var;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [bf1, u02] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new i23(this.T, this.U, (k9) this.W, (vw0) this.X, this.V, qj0Var);
            default:
                return new i23(this.S, this.T, (String) this.W, this.U, this.V, (u02) this.X, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((i23) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                i23 i23Var = (i23) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                i23Var.invokeSuspend(pu4Var);
                return pu4Var;
        }
    }

    /* JADX WARN: Type inference failed for: r13v10, types: [bf1, u02] */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.T;
                StreamSource streamSource = this.U;
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    rm1 rm1Var = rm1.h;
                    String strC = ed6.c(playerActivity, streamSource.getUrl(), streamSource.getHeaders());
                    yr0 yr0Var = jw0.a;
                    vj1 vj1Var = r72.a;
                    p50 p50Var = new p50(playerActivity, strC, (k9) this.W, (vw0) this.X, this.V, this.U, (qj0) null);
                    this.S = 1;
                    if (l46.g(vj1Var, p50Var, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                return pu4.a;
            default:
                pu4 pu4Var = pu4.a;
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                if (this.S == this.T.o4) {
                    SystemClock.elapsedRealtime();
                    StreamSource streamSource2 = this.U;
                    if (streamSource2 != null) {
                        PlayerActivity playerActivity2 = this.T;
                        playerActivity2.q3(streamSource2, playerActivity2.o4);
                    } else {
                        ((u02) this.X).invoke();
                    }
                }
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i23(PlayerActivity playerActivity, StreamSource streamSource, k9 k9Var, vw0 vw0Var, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = playerActivity;
        this.U = streamSource;
        this.W = k9Var;
        this.X = vw0Var;
        this.V = j;
    }
}
