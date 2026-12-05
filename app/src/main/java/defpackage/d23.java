package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d23 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ Activity T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d23(Activity activity, xb3 xb3Var, LinearLayout linearLayout, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 2;
        this.T = activity;
        this.U = xb3Var;
        this.V = linearLayout;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new d23((PlayerActivity) this.T, (StreamSource) this.U, (y50) this.V, this.W, qj0Var, 0);
            case 1:
                return new d23((PlayerActivity) this.T, (StreamSource) this.U, (y50) this.V, this.W, qj0Var, 1);
            default:
                return new d23(this.T, (xb3) this.U, (LinearLayout) this.V, qj0Var);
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
        return ((d23) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = (PlayerActivity) this.T;
                StreamSource streamSource = (StreamSource) this.U;
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    rm1 rm1Var = rm1.h;
                    String strC = ed6.c(playerActivity, streamSource.getUrl(), streamSource.getHeaders());
                    yr0 yr0Var = jw0.a;
                    vj1 vj1Var = r72.a;
                    p13 p13Var = new p13(strC, playerActivity, (y50) this.V, (StreamSource) this.U, this.W, (qj0) null);
                    this.S = 1;
                    if (l46.g(vj1Var, p13Var, this) == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                }
                return pu4.a;
            case 1:
                PlayerActivity playerActivity2 = (PlayerActivity) this.T;
                StreamSource streamSource2 = (StreamSource) this.U;
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                try {
                    if (i2 == 0) {
                        o56.d(obj);
                        rm1 rm1Var2 = rm1.h;
                        String strC2 = ed6.c(playerActivity2, streamSource2.getUrl(), streamSource2.getHeaders());
                        yr0 yr0Var2 = jw0.a;
                        vj1 vj1Var2 = r72.a;
                        d33 d33Var = new d33(strC2, playerActivity2, (y50) this.V, this.W, (qj0) null);
                        this.S = 1;
                        if (l46.g(vj1Var2, d33Var, this) == tk0Var2) {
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
            default:
                tk0 tk0Var3 = tk0.R;
                int i3 = this.S;
                try {
                    try {
                        try {
                            if (i3 != 0) {
                                if (i3 == 1) {
                                    jCurrentTimeMillis = this.W;
                                    o56.d(obj);
                                } else {
                                    if (i3 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    o56.d(obj);
                                }
                                Activity activity = this.T;
                                Activity activity2 = this.T;
                                Intent intent = new Intent(activity2, (Class<?>) wa6.c(activity2));
                                intent.setFlags(intent.getFlags() & (-268468225));
                                activity.startActivity(intent);
                                activity.finishAffinity();
                                x26.a = false;
                                return pu4.a;
                            }
                            o56.d(obj);
                            jCurrentTimeMillis = System.currentTimeMillis();
                            ic3 ic3Var = ic3.a;
                            Activity activity3 = this.T;
                            int i4 = ((xb3) this.U).a;
                            this.W = jCurrentTimeMillis;
                            this.S = 1;
                            if (l46.g(jw0.b, new o41(i4, (qj0) null, (Context) activity3, true), this) == tk0Var3) {
                                return tk0Var3;
                            }
                            List list = tb3.a;
                            tb3.d = true;
                            long jCurrentTimeMillis2 = ((long) 700) - (System.currentTimeMillis() - jCurrentTimeMillis);
                            if (jCurrentTimeMillis2 > 0) {
                                this.S = 2;
                                if (x86.a(jCurrentTimeMillis2, this) == tk0Var3) {
                                    return tk0Var3;
                                }
                            }
                            Activity activity4 = this.T;
                            Activity activity5 = this.T;
                            Intent intent2 = new Intent(activity5, (Class<?>) wa6.c(activity5));
                            intent2.setFlags(intent2.getFlags() & (-268468225));
                            activity4.startActivity(intent2);
                            activity4.finishAffinity();
                            break;
                        } catch (Throwable unused) {
                            ViewParent parent = ((LinearLayout) this.V).getParent();
                            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                            if (viewGroup != null) {
                                viewGroup.removeView((LinearLayout) this.V);
                            }
                        }
                        x26.a = false;
                        return pu4.a;
                    } catch (CancellationException e) {
                        throw e;
                    }
                } catch (Throwable th2) {
                    x26.a = false;
                    throw th2;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d23(PlayerActivity playerActivity, StreamSource streamSource, y50 y50Var, long j, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = playerActivity;
        this.U = streamSource;
        this.V = y50Var;
        this.W = j;
    }
}
