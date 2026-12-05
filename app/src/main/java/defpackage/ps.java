package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.clipbox.player.R;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ps implements Runnable {
    public final /* synthetic */ int R;
    public int S;
    public final Object T;

    public /* synthetic */ ps(Object obj, int i, int i2) {
        this.R = i2;
        this.T = obj;
        this.S = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uc5 uc5VarV;
        switch (this.R) {
            case 0:
                ((ss) this.T).b0.x(this.S, 4);
                return;
            case 1:
                BrowseActivity browseActivity = (BrowseActivity) this.T;
                if (browseActivity.isFinishing() || browseActivity.isDestroyed() || browseActivity.l1) {
                    return;
                }
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                View viewFindViewById = x4Var.h.findViewById(R.id.heroPlay);
                if (viewFindViewById != null && viewFindViewById.isShown() && viewFindViewById.requestFocus()) {
                    browseActivity.l1 = true;
                    return;
                }
                int i = this.S + 1;
                this.S = i;
                if (i < 25) {
                    x4 x4Var2 = browseActivity.q0;
                    if (x4Var2 != null) {
                        x4Var2.h.postDelayed(this, 120L);
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
            case 2:
                ze1 ze1Var = (ze1) this.T;
                int i2 = this.S;
                h56 h56Var = (h56) ze1Var.S;
                if (h56Var != null) {
                    h56Var.f(i2);
                    return;
                }
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.T;
                int size = arrayList.size();
                int i3 = 0;
                if (this.S != 1) {
                    while (i3 < size) {
                        ((l11) arrayList.get(i3)).a();
                        i3++;
                    }
                    return;
                } else {
                    while (i3 < size) {
                        ((l11) arrayList.get(i3)).b();
                        i3++;
                    }
                    return;
                }
            case 4:
                ((u92) this.T).S0.n0(this.S);
                return;
            case 5:
                ((SystemForegroundService) this.T).V.cancel(this.S);
                return;
            case 6:
                ((RecyclerView) this.T).n0(this.S);
                return;
            case 7:
                ((k85) this.T).g(this.S);
                return;
            case 8:
                sm5 sm5Var = (sm5) this.T;
                int i4 = this.S;
                if (i4 > 0) {
                    try {
                        Thread.sleep(i4 * 1000);
                        break;
                    } catch (InterruptedException unused) {
                    }
                }
                uc5 uc5Var = null;
                try {
                    PackageInfo packageInfo = sm5Var.a.getPackageManager().getPackageInfo(sm5Var.a.getPackageName(), 0);
                    Context context = sm5Var.a;
                    try {
                        uc5VarV = (uc5) ((LinkedBlockingQueue) new qc0(context, context.getPackageName(), Integer.toString(packageInfo.versionCode)).V).poll(5000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused2) {
                        uc5VarV = null;
                    }
                    if (uc5VarV == null) {
                        uc5VarV = qc0.v();
                    }
                    uc5Var = uc5VarV;
                    break;
                } catch (Throwable unused3) {
                }
                ((sm5) this.T).j = uc5Var;
                if (this.S < 4) {
                    if (uc5Var != null && uc5Var.U() && !uc5Var.e0().equals("0000000000000000000000000000000000000000000000000000000000000000") && uc5Var.V() && uc5Var.d0().o() && uc5Var.d0().m() != -2) {
                        return;
                    }
                    sm5 sm5Var2 = (sm5) this.T;
                    int i5 = this.S + 1;
                    if (sm5Var2.n) {
                        Future<?> futureSubmit = sm5Var2.b.submit(new ps(sm5Var2, i5, 8));
                        if (i5 == 0) {
                            sm5Var2.k = futureSubmit;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ((ni6) this.T).T.b(this.S);
                return;
        }
    }

    public ps(BrowseActivity browseActivity) {
        this.R = 1;
        this.T = browseActivity;
    }

    public ps(int i, a15 a15Var) {
        this.R = 6;
        this.S = i;
        this.T = a15Var;
    }

    public ps(List list, int i, Throwable th) {
        this.R = 3;
        n26.e(list, "initCallbacks cannot be null");
        this.T = new ArrayList(list);
        this.S = i;
    }

    public ps(ss ssVar) {
        this.R = 0;
        this.T = ssVar;
        this.S = -1;
    }
}
