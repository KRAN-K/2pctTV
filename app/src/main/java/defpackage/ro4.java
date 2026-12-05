package defpackage;

import org.clipbox.player.api.TmdbImages;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvHomeActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ro4 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ TmdbMovie U;
    public final /* synthetic */ TvHomeActivity V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ro4(TmdbMovie tmdbMovie, TvHomeActivity tvHomeActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 1;
        this.U = tmdbMovie;
        this.V = tvHomeActivity;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                ro4 ro4Var = new ro4(this.V, this.U, qj0Var, 0);
                ro4Var.T = obj;
                return ro4Var;
            case 1:
                ro4 ro4Var2 = new ro4(this.U, this.V, qj0Var);
                ro4Var2.T = obj;
                return ro4Var2;
            default:
                ro4 ro4Var3 = new ro4(this.V, this.U, qj0Var, 2);
                ro4Var3.T = obj;
                return ro4Var3;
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
        return ((ro4) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                try {
                    if (i == 0) {
                        o56.d(obj);
                        TmdbMovie tmdbMovie = this.U;
                        gp4 gp4Var = gp4.a;
                        this.S = 1;
                        obj = gp4Var.d(tmdbMovie.getId(), this, tmdbMovie.getMediaType());
                        if (obj == tk0Var) {
                            return tk0Var;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    break;
                } catch (Throwable th) {
                    o56.a(th);
                }
                return pu4.a;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        TmdbMovie tmdbMovie2 = this.U;
                        TvHomeActivity tvHomeActivity = this.V;
                        zo4 zo4Var = zo4.a;
                        String strUrl = TmdbImages.INSTANCE.url(tmdbMovie2.getBackdropPath(), "w1280");
                        int i3 = tvHomeActivity.getResources().getDisplayMetrics().widthPixels;
                        this.S = 1;
                        obj = zo4Var.a(strUrl, i3, true, this);
                        if (obj == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    break;
                } catch (Throwable th2) {
                    o56.a(th2);
                }
                return pu4.a;
            default:
                tk0 tk0Var3 = tk0.R;
                int i4 = this.S;
                try {
                    if (i4 == 0) {
                        o56.d(obj);
                        TmdbMovie tmdbMovie3 = this.U;
                        gp4 gp4Var2 = gp4.a;
                        this.S = 1;
                        obj = gp4Var2.d(tmdbMovie3.getId(), this, tmdbMovie3.getMediaType());
                        if (obj == tk0Var3) {
                            return tk0Var3;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    break;
                } catch (Throwable th3) {
                    o56.a(th3);
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ro4(TvHomeActivity tvHomeActivity, TmdbMovie tmdbMovie, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.V = tvHomeActivity;
        this.U = tmdbMovie;
    }
}
