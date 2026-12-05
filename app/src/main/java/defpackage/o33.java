package defpackage;

import android.util.Log;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o33 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ int U;
    public final /* synthetic */ MovieInfo V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o33(int i, PlayerActivity playerActivity, MovieInfo movieInfo, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = i;
        this.T = playerActivity;
        this.V = movieInfo;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new o33(this.U, this.T, this.V, qj0Var);
            default:
                return new o33(this.T, this.U, this.V, qj0Var);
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
        return ((o33) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    zq0 zq0Var = jw0.b;
                    rq rqVar = new rq(this.V, null, 17);
                    this.S = 1;
                    if (l46.g(zq0Var, rqVar, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                PlayerActivity playerActivity = this.T;
                if (this.U == playerActivity.X6) {
                    playerActivity.Q5();
                }
                return pu4.a;
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        PlayerActivity playerActivity2 = this.T;
                        int i3 = this.U;
                        int iIntValue = this.V.getSeason().intValue();
                        this.S = 1;
                        if (PlayerActivity.P(playerActivity2, i3, iIntValue, this) == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    break;
                } catch (Throwable th) {
                    Log.e("PlayerActivity", "coroutine crashed", th);
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o33(PlayerActivity playerActivity, int i, MovieInfo movieInfo, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = playerActivity;
        this.U = i;
        this.V = movieInfo;
    }
}
