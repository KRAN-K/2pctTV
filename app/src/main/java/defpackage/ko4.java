package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvMyListActivity;
import org.clipbox.player.tv.TvPluginsActivity;
import org.clipbox.player.tv.TvProfilesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ko4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ko4(th3 th3Var, bf1 bf1Var) {
        super(0);
        this.R = 7;
        this.S = th3Var;
        this.T = (u02) bf1Var;
    }

    /* JADX WARN: Type inference failed for: r6v8, types: [bf1, u02] */
    @Override // defpackage.bf1
    public final Object invoke() {
        Object objA;
        int i = this.R;
        qj0 qj0Var = null;
        pu4 pu4Var = pu4.a;
        Object obj = this.T;
        Object obj2 = this.S;
        switch (i) {
            case 0:
                lo4 lo4Var = (lo4) obj2;
                String[] strArr = {lo4.c0((TmdbMovie) obj)};
                LinkedHashSet linkedHashSet = new LinkedHashSet(q82.c(1));
                yg.B(strArr, linkedHashSet);
                lo4Var.g1 = linkedHashSet;
                rq4 rq4Var = lo4Var.S0;
                if (rq4Var == null) {
                    xv1.q("adapter");
                    throw null;
                }
                rq4Var.c = linkedHashSet;
                rq4Var.notifyDataSetChanged();
                lo4Var.s0();
                return pu4Var;
            case 1:
                lo4 lo4Var2 = (lo4) obj2;
                int i2 = lo4.j1;
                lo4Var2.G();
                lo4Var2.y0((Set) obj);
                lo4Var2.w0();
                return pu4Var;
            case 2:
                d35 d35Var = d35.a;
                TvMyListActivity tvMyListActivity = (TvMyListActivity) obj2;
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                d35.g(tvMyListActivity, tmdbMovie.getId(), tmdbMovie.getMediaType());
                d24.d(tvMyListActivity, tmdbMovie.getId(), tmdbMovie.getMediaType());
                return pu4Var;
            case 3:
                oi1.d((ye0) obj2, (ls4) obj);
                return pu4Var;
            case 4:
                TvPluginsActivity tvPluginsActivity = (TvPluginsActivity) obj2;
                a83 a83Var = (a83) obj;
                int i3 = TvPluginsActivity.v0;
                String str = a83Var.b;
                if (c24.J(str)) {
                    str = a83Var.a;
                }
                j9 j9Var = new j9(tvPluginsActivity);
                j9Var.l(R.string.plugins_remove_repo);
                j9Var.a.f = tvPluginsActivity.getString(R.string.plugins_remove_confirm, str);
                j9Var.setPositiveButton(R.string.plugins_remove, new j60(tvPluginsActivity, a83Var, 16)).setNegativeButton(android.R.string.cancel, null).m();
                return pu4Var;
            case 5:
                TvProfilesActivity tvProfilesActivity = (TvProfilesActivity) obj2;
                List list = tb3.a;
                tvProfilesActivity.startActivity(tb3.e(tvProfilesActivity, (Integer) obj));
                return pu4Var;
            case 6:
                TvProfilesActivity tvProfilesActivity2 = (TvProfilesActivity) obj2;
                xb3 xb3Var = (xb3) obj;
                if (!tvProfilesActivity2.u0) {
                    tvProfilesActivity2.u0 = true;
                    View viewFindViewById = tvProfilesActivity2.findViewById(R.id.tvProfilesSwitching);
                    List list2 = tb3.a;
                    View viewFindViewById2 = tvProfilesActivity2.findViewById(R.id.tvProfilesSwitchingAvatar);
                    xv1.e(viewFindViewById2, "findViewById(...)");
                    tb3.k((ImageView) viewFindViewById2, xb3Var);
                    ((TextView) tvProfilesActivity2.findViewById(R.id.tvProfilesSwitchingText)).setText(tvProfilesActivity2.getString(R.string.profile_switching, xb3Var.b));
                    viewFindViewById.setAlpha(0.0f);
                    viewFindViewById.setVisibility(0);
                    viewFindViewById.animate().alpha(1.0f).setDuration(180L).start();
                    View viewFindViewById3 = tvProfilesActivity2.findViewById(R.id.tvProfilesSwitchingAvatar);
                    viewFindViewById3.setScaleX(0.8f);
                    viewFindViewById3.setScaleY(0.8f);
                    viewFindViewById3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).start();
                    l46.c(pi5.a(tvProfilesActivity2), null, new s81(tvProfilesActivity2, xb3Var, qj0Var, 5), 3);
                }
                return pu4Var;
            case 7:
                th3 th3Var = (th3) obj2;
                if (!th3Var.R) {
                    th3Var.R = true;
                    ((u02) obj).invoke();
                }
                return pu4Var;
            case 8:
                Activity activity = (Activity) obj2;
                try {
                    activity.startActivity((Intent) obj);
                    objA = Boolean.TRUE;
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                Object obj3 = Boolean.FALSE;
                if (objA instanceof dm3) {
                    objA = obj3;
                }
                if (!((Boolean) objA).booleanValue()) {
                    df6.m(activity, R.string.error_no_browser, false);
                }
                return pu4Var;
            case 9:
                zc zcVar = (zc) obj2;
                nb6.c(zcVar, (File) obj);
                if (Build.VERSION.SDK_INT < 26 && !zcVar.isFinishing() && !zcVar.isDestroyed()) {
                    j9 j9Var2 = new j9(zcVar);
                    j9Var2.l(R.string.update_install_help_title);
                    j9Var2.c(R.string.update_install_help);
                    k9 k9VarM = j9Var2.setPositiveButton(android.R.string.ok, null).m();
                    int i4 = gv0.a;
                    gv0.m(k9VarM);
                }
                return pu4Var;
            default:
                zc zcVar2 = (zc) obj2;
                ProgressBar progressBar = new ProgressBar(zcVar2, null, android.R.attr.progressBarStyleHorizontal);
                progressBar.setIndeterminate(true);
                int i5 = (int) (zcVar2.getResources().getDisplayMetrics().density * 20);
                progressBar.setPadding(i5, i5, i5, i5);
                progressBar.setIndeterminate(false);
                progressBar.setMax(100);
                j9 j9Var3 = new j9(zcVar2);
                j9Var3.l(R.string.update_downloading);
                k9 k9VarCreate = j9Var3.setView(progressBar).a(false).create();
                xv1.e(k9VarCreate, "create(...)");
                k9VarCreate.show();
                int i6 = gv0.a;
                gv0.m(k9VarCreate);
                l46.c(pi5.a(zcVar2), null, new n3(zcVar2, (iv4) obj, progressBar, k9VarCreate, (qj0) null, 11), 3);
                return pu4Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ko4(Activity activity, Object obj, int i) {
        super(0);
        this.R = i;
        this.S = activity;
        this.T = obj;
    }
}
