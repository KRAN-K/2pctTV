package defpackage;

import android.graphics.Bitmap;
import android.view.ViewPropertyAnimator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;
import org.clipbox.player.cast.CastKeepAliveService;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fu0 extends v54 implements rf1 {
    public final /* synthetic */ int R = 0;
    public int S;
    public final /* synthetic */ boolean T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu0(DetailActivity detailActivity, String str, boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = detailActivity;
        this.V = str;
        this.T = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new fu0((DetailActivity) this.U, (String) this.V, this.T, qj0Var);
            case 1:
                fu0 fu0Var = new fu0(this.T, (yh3) this.V, qj0Var);
                fu0Var.U = obj;
                return fu0Var;
            default:
                return new fu0(this.T, (vw0) this.U, (PlayerActivity) this.V, qj0Var);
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
        return ((fu0) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        boolean z = false;
        switch (this.R) {
            case 0:
                boolean z2 = this.T;
                String str = (String) this.V;
                DetailActivity detailActivity = (DetailActivity) this.U;
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    a5 a5Var = detailActivity.q0;
                    if (a5Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    Integer num = new Integer(a5Var.c.getWidth());
                    if (num.intValue() <= 0) {
                        num = null;
                    }
                    int iIntValue = num != null ? num.intValue() : detailActivity.getResources().getDisplayMetrics().widthPixels;
                    zq0 zq0Var = jw0.b;
                    eu0 eu0Var = new eu0(str, iIntValue, (qj0) null);
                    this.S = 1;
                    obj = l46.g(zq0Var, eu0Var, this);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    x83 x83Var = x83.a;
                    x83.d(str, bitmap);
                    a5 a5Var2 = detailActivity.q0;
                    if (a5Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var2.c.setImageBitmap(bitmap);
                    if (z2) {
                        a5 a5Var3 = detailActivity.q0;
                        if (a5Var3 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        a5Var3.c.setAlpha(1.0f);
                    } else {
                        a5 a5Var4 = detailActivity.q0;
                        if (a5Var4 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAlpha = a5Var4.c.animate().alpha(1.0f);
                        xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
                        e26.a(viewPropertyAnimatorAlpha, 220L).start();
                    }
                } else if (!z2) {
                    a5 a5Var5 = detailActivity.q0;
                    if (a5Var5 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    a5Var5.c.setAlpha(1.0f);
                }
                return pu4.a;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        if (this.T) {
                            return null;
                        }
                        yh3 yh3Var = (yh3) this.V;
                        List list = vl1.a;
                        String url = ((StreamSource) yh3Var.R).getUrl();
                        Map<String, String> headers = ((StreamSource) yh3Var.R).getHeaders();
                        this.S = 1;
                        obj = l46.g(jw0.b, new ul1(url, headers, z ? 1 : 0, 0), this);
                        if (obj == tk0Var2) {
                            return tk0Var2;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        o56.d(obj);
                    }
                    objA = (String) obj;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                return (String) (objA instanceof dm3 ? null : objA);
            default:
                tk0 tk0Var3 = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    if (this.T) {
                        ConcurrentHashMap concurrentHashMap = u50.a;
                        vw0 vw0Var = (vw0) this.U;
                        this.S = 1;
                        obj = l46.g(jw0.b, new q50(3, null, vw0Var), this);
                        if (obj == tk0Var3) {
                            return tk0Var3;
                        }
                    } else {
                        ConcurrentHashMap concurrentHashMap2 = u50.a;
                        vw0 vw0Var2 = (vw0) this.U;
                        this.S = 2;
                        obj = l46.g(jw0.b, new q50(4, null, vw0Var2), this);
                        if (obj == tk0Var3) {
                            return tk0Var3;
                        }
                    }
                } else {
                    if (i3 != 1 && i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    boolean z3 = this.T;
                    PlayerActivity playerActivity = (PlayerActivity) this.V;
                    playerActivity.h2 = z3;
                    c5 c5Var = playerActivity.q0;
                    if (c5Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var.o.setImageResource(z3 ? R.drawable.ic_pause : R.drawable.ic_play);
                    PlayerActivity playerActivity2 = (PlayerActivity) this.V;
                    c5 c5Var2 = playerActivity2.q0;
                    if (c5Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var2.u.setText(playerActivity2.getString(playerActivity2.h2 ? R.string.cast_status_playing : R.string.cast_status_paused));
                    boolean z4 = CastKeepAliveService.T;
                    CastKeepAliveService.X = ((PlayerActivity) this.V).h2;
                    mv5.h((PlayerActivity) this.V);
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu0(boolean z, vw0 vw0Var, PlayerActivity playerActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = z;
        this.U = vw0Var;
        this.V = playerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu0(boolean z, yh3 yh3Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.T = z;
        this.V = yh3Var;
    }
}
