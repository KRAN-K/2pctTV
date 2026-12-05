package defpackage;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v33 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ PlayerActivity T;
    public final /* synthetic */ String U;
    public final /* synthetic */ StreamSource V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v33(PlayerActivity playerActivity, String str, StreamSource streamSource, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = playerActivity;
        this.U = str;
        this.V = streamSource;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new v33(this.T, this.U, this.V, qj0Var, 0);
            default:
                return new v33(this.T, this.U, this.V, qj0Var, 1);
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
        return ((v33) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        hd3 hd3VarE;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    PlayerActivity playerActivity = this.T;
                    MovieInfo movieInfo = playerActivity.c3;
                    if (movieInfo != null) {
                        String str = this.U;
                        this.S = 1;
                        if (playerActivity.u3(movieInfo, str, playerActivity.r1, this) == tk0Var) {
                            return tk0Var;
                        }
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                while (this.T.l5) {
                    zd3 zd3Var = zd3.a;
                    z02 z02Var = z02.a;
                    if (zd3.e(z02.c(this.U)) != null) {
                        zd3 zd3Var2 = zd3.a;
                        z02 z02Var2 = z02.a;
                        hd3VarE = zd3.e(z02.c(this.U));
                        if (hd3VarE == null) {
                            this.T.D5("lampac-none");
                        } else {
                            PlayerActivity playerActivity2 = this.T;
                            StreamSource streamSource = this.V;
                            String str2 = hd3VarE.a;
                            playerActivity2.q3(StreamSource.copy$default(streamSource, null, str2, null, PlayerActivity.s5(str2), null, null, 0, 117, null), playerActivity2.o4);
                        }
                        return pu4.a;
                    }
                    this.S = 2;
                    if (x86.a(300L, this) == tk0Var) {
                        return tk0Var;
                    }
                }
                zd3 zd3Var3 = zd3.a;
                z02 z02Var3 = z02.a;
                hd3VarE = zd3.e(z02.c(this.U));
                if (hd3VarE == null) {
                    this.T.D5("lampac-none");
                } else {
                    PlayerActivity playerActivity3 = this.T;
                    StreamSource streamSource2 = this.V;
                    String str3 = hd3VarE.a;
                    playerActivity3.q3(StreamSource.copy$default(streamSource2, null, str3, null, PlayerActivity.s5(str3), null, null, 0, 117, null), playerActivity3.o4);
                }
                return pu4.a;
            default:
                String str4 = this.U;
                PlayerActivity playerActivity4 = this.T;
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        ConcurrentHashMap concurrentHashMap = u50.a;
                        this.S = 1;
                        obj = l46.g(jw0.b, new ip(str4, null, 3), this);
                        if (obj == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    vw0 vw0Var = (vw0) obj;
                    if (vw0Var != null) {
                        mi3 mi3Var = PlayerActivity.b9;
                        playerActivity4.w1(false);
                        StreamSource streamSource3 = this.V;
                        g71 g71Var = playerActivity4.t0;
                        playerActivity4.Z0(vw0Var, streamSource3, g71Var != null ? g71Var.P0() : 0L);
                    } else {
                        String string = playerActivity4.getString(R.string.cast_no_response_fmt, str4);
                        xv1.e(string, "getString(...)");
                        df6.p(playerActivity4, string, true);
                        playerActivity4.w1(true);
                    }
                } catch (Throwable th) {
                    Log.e("PlayerActivity", "coroutine crashed", th);
                }
                return pu4.a;
        }
    }
}
