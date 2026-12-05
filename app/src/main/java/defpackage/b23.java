package defpackage;

import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b23 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b23(int i, qj0 qj0Var, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.R = 0;
        this.U = i;
        this.T = playerActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new b23(this.U, qj0Var, this.T);
            case 1:
                return new b23(this.T, this.U, qj0Var, 1);
            default:
                return new b23(this.T, this.U, qj0Var, 2);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((b23) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    this.S = 1;
                    if (x86.a(30000L, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                int i2 = this.U;
                PlayerActivity playerActivity = this.T;
                int i3 = playerActivity.Z0;
                pu4 pu4Var = pu4.a;
                if (i2 == i3 && playerActivity.q1 && !playerActivity.p2 && !playerActivity.isFinishing() && !playerActivity.isDestroyed()) {
                    playerActivity.q1 = false;
                    playerActivity.a1.size();
                    playerActivity.I1();
                }
                return pu4Var;
            case 1:
                Object obj2 = tk0.R;
                int i4 = this.S;
                int i5 = this.U;
                PlayerActivity playerActivity2 = this.T;
                try {
                    if (i4 == 0) {
                        o56.d(obj);
                        MovieInfo movieInfo = playerActivity2.c3;
                        if (movieInfo != null) {
                            this.S = 1;
                            if (playerActivity2.u3(movieInfo, null, i5, this) != obj2) {
                            }
                        }
                        return obj2;
                    }
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    int i6 = playerActivity2.r1;
                    if (i5 == i6) {
                        playerActivity2.v1 = false;
                    }
                    obj2 = pu4.a;
                    if (i5 == i6) {
                        a63 a63Var = playerActivity2.G0;
                        if (a63Var != null) {
                            a63Var.invoke();
                        }
                        playerActivity2.c3();
                    }
                    return obj2;
                } catch (Throwable th) {
                    if (i5 == playerActivity2.r1) {
                        playerActivity2.v1 = false;
                    }
                    throw th;
                }
            default:
                tk0 tk0Var2 = tk0.R;
                int i7 = this.S;
                PlayerActivity playerActivity3 = this.T;
                if (i7 == 0) {
                    o56.d(obj);
                    long j = playerActivity3.i5;
                    this.S = 1;
                    if (x86.a(j, this) == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                if (playerActivity3.a5 && this.U == playerActivity3.Z0) {
                    playerActivity3.x1();
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b23(PlayerActivity playerActivity, int i, qj0 qj0Var, int i2) {
        super(2, qj0Var);
        this.R = i2;
        this.T = playerActivity;
        this.U = i;
    }
}
