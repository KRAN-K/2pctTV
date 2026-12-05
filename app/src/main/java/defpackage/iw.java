package defpackage;

import android.graphics.Bitmap;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iw extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ BrowseActivity U;
    public final /* synthetic */ TmdbMovie V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iw(BrowseActivity browseActivity, TmdbMovie tmdbMovie, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = browseActivity;
        this.V = tmdbMovie;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                iw iwVar = new iw(this.U, this.V, qj0Var, 0);
                iwVar.T = obj;
                return iwVar;
            default:
                iw iwVar2 = new iw(this.U, this.V, qj0Var, 1);
                iwVar2.T = obj;
                return iwVar2;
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
        return ((iw) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                try {
                    if (i == 0) {
                        o56.d(obj);
                        TmdbMovie tmdbMovie = this.V;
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
                    objA = (Bitmap) obj;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                return objA;
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        TmdbMovie tmdbMovie2 = this.V;
                        gp4 gp4Var2 = gp4.a;
                        this.S = 1;
                        obj = gp4Var2.d(tmdbMovie2.getId(), this, tmdbMovie2.getMediaType());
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
        }
    }
}
