package defpackage;

import android.util.Log;
import java.util.List;
import java.util.Objects;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v23 extends v54 implements rf1 {
    public int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ int T;
    public final /* synthetic */ MovieInfo U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v23(int i, int i2, int i3, qj0 qj0Var, String str, MovieInfo movieInfo, PlayerActivity playerActivity) {
        super(2, qj0Var);
        this.S = playerActivity;
        this.T = i;
        this.U = movieInfo;
        this.V = i2;
        this.W = i3;
        this.X = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new v23(this.T, this.V, this.W, qj0Var, this.X, this.U, this.S);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((v23) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objG;
        MovieInfo movieInfo = this.U;
        tk0 tk0Var = tk0.R;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        String str = this.X;
        PlayerActivity playerActivity = this.S;
        try {
            if (i == 0) {
                o56.d(obj);
                mi3 mi3Var = PlayerActivity.b9;
                long jU2 = playerActivity.U2();
                int i2 = this.T;
                String imdbId = movieInfo.getImdbId();
                String title = movieInfo.getTitle();
                int i3 = this.V;
                int i4 = this.W;
                this.R = 1;
                objG = l46.g(jw0.b, new vw3(i2, imdbId, i3, i4, jU2, playerActivity, title, null), this);
                if (objG == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                objG = obj;
            }
            List list = (List) objG;
            if (xv1.a(playerActivity.F5, str)) {
                playerActivity.C5 = list;
                if (!list.isEmpty()) {
                    Objects.toString(list);
                }
                if (xv1.a(playerActivity.F5, str)) {
                    playerActivity.G5 = false;
                    return pu4Var;
                }
            } else if (xv1.a(playerActivity.F5, str)) {
                playerActivity.G5 = false;
                return pu4Var;
            }
        } catch (Throwable th) {
            try {
                Log.e("PlayerActivity", "skip segment lookup failed", th);
            } finally {
                if (xv1.a(playerActivity.F5, str)) {
                    playerActivity.G5 = false;
                }
            }
        }
        return pu4Var;
    }
}
