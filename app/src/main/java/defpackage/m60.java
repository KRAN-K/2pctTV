package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m60 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ m60(Context context, g gVar, c cVar, TmdbMovie tmdbMovie, int i) {
        this.R = i;
        this.S = context;
        this.U = gVar;
        this.V = cVar;
        this.T = tmdbMovie;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Exception {
        int i = this.R;
        int i2 = 24;
        int i3 = 5;
        int i4 = 0;
        int i5 = 1;
        Object obj = this.V;
        Object obj2 = this.S;
        Object obj3 = this.T;
        Object obj4 = this.U;
        switch (i) {
            case 0:
                p60 p60Var = (p60) obj4;
                TmdbMovie tmdbMovie = (TmdbMovie) obj3;
                Context context = (Context) obj2;
                n60 n60Var = (n60) obj;
                xv1.f(n60Var, "$h");
                if (((Boolean) p60Var.e.invoke(tmdbMovie)).booleanValue()) {
                    return;
                }
                Activity activityC = pa.c(context);
                if (activityC != null) {
                    j93 j93Var = j93.a;
                    if (j93.g0(context)) {
                        View view2 = n60Var.itemView;
                        xv1.e(view2, "itemView");
                        if (bd6.e(activityC, view2, new o60(p60Var, tmdbMovie, i4), new m3(context, tmdbMovie, p60Var, 2))) {
                            return;
                        }
                    }
                }
                p60Var.b.invoke(tmdbMovie);
                return;
            case 1:
                Context context2 = (Context) obj2;
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj3;
                bf1 bf1Var = (bf1) obj;
                xv1.f(context2, "$context");
                xv1.f(tmdbMovie2, "$movie");
                d24.d(context2, tmdbMovie2.getId(), tmdbMovie2.getMediaType());
                String string = context2.getString(R.string.removed_from_continue);
                xv1.e(string, "getString(...)");
                df6.p(context2, string, false);
                ((fv) obj4).dismiss();
                if (bf1Var != null) {
                    bf1Var.invoke();
                    return;
                }
                return;
            case 2:
                fq4 fq4Var = (fq4) obj4;
                PlayerActivity playerActivity = (PlayerActivity) obj3;
                wh3 wh3Var = (wh3) obj2;
                TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) obj;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(fq4Var, "$sheet");
                xv1.f(playerActivity, "this$0");
                xv1.f(wh3Var, "$shownSeason");
                xv1.f(tmdbApi$TmdbEpisode, "$ep");
                fq4Var.a();
                playerActivity.p0(wh3Var.R, tmdbApi$TmdbEpisode.getNumber());
                return;
            case 3:
                PlayerActivity playerActivity2 = (PlayerActivity) obj2;
                StreamSource streamSource = (StreamSource) obj;
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(streamSource, "$src");
                ((th3) obj4).R = true;
                ((k9) obj3).dismiss();
                EditText editText = new EditText(playerActivity2);
                editText.setHint("192.168.1.x");
                editText.setInputType(3);
                editText.setPadding(48, 24, 48, 24);
                j9 j9Var = new j9(playerActivity2);
                j9Var.l(R.string.cast_manual_title);
                j9Var.c(R.string.cast_manual_msg);
                j9Var.setView(editText).setPositiveButton(R.string.cast_button_cast, new sx(editText, playerActivity2, streamSource, i3)).setNegativeButton(android.R.string.cancel, new uz2(i5, playerActivity2)).m();
                return;
            case 4:
                Context context3 = (Context) obj2;
                y83 y83Var = (y83) obj4;
                sn3 sn3Var = (sn3) obj;
                TmdbMovie tmdbMovie3 = (TmdbMovie) obj3;
                xv1.f(y83Var, "$h");
                Activity activityC2 = pa.c(context3);
                if (activityC2 != null) {
                    j93 j93Var2 = j93.a;
                    if (j93.g0(context3)) {
                        View view3 = y83Var.itemView;
                        xv1.e(view3, "itemView");
                        if (bd6.e(activityC2, view3, new s(sn3Var, tmdbMovie3, i2), new m3(context3, tmdbMovie3, sn3Var, 15))) {
                            return;
                        }
                    }
                }
                sn3Var.b.invoke(tmdbMovie3);
                return;
            case 5:
                Context context4 = (Context) obj2;
                jq3 jq3Var = (jq3) obj4;
                kq3 kq3Var = (kq3) obj;
                TmdbMovie tmdbMovie4 = (TmdbMovie) obj3;
                xv1.f(jq3Var, "$h");
                f74 f74Var = pa.a;
                xv1.c(context4);
                Activity activityC3 = pa.c(context4);
                if (activityC3 != null) {
                    j93 j93Var3 = j93.a;
                    if (j93.g0(context4)) {
                        View view4 = jq3Var.itemView;
                        xv1.e(view4, "itemView");
                        if (bd6.e(activityC3, view4, new s(kq3Var, tmdbMovie4, 25), new dn1(context4, tmdbMovie4, i5))) {
                            return;
                        }
                    }
                }
                kq3Var.b.invoke(tmdbMovie4);
                return;
            case 6:
                TvDetailActivity tvDetailActivity = (TvDetailActivity) obj4;
                View view5 = (View) obj3;
                TextView textView = (TextView) obj2;
                TextView textView2 = (TextView) obj;
                int i6 = TvDetailActivity.Y0;
                xv1.f(view5, "$view");
                tvDetailActivity.J0 = !tvDetailActivity.J0;
                View viewFindViewById = view5.findViewById(R.id.tvDetailCopy);
                int dimensionPixelSize = tvDetailActivity.getResources().getDimensionPixelSize(R.dimen.tv_safe_vertical);
                ViewGroup viewGroup = (ViewGroup) view5;
                TransitionManager.endTransitions(viewGroup);
                if (tvDetailActivity.J0) {
                    View viewFindViewById2 = view5.findViewById(R.id.tvDetailSide);
                    tvDetailActivity.N0 = viewFindViewById2 != null ? viewFindViewById2.getTop() : 0;
                }
                tvDetailActivity.N(view5, tvDetailActivity.J0);
                if (viewFindViewById != null) {
                    if (tvDetailActivity.J0) {
                        tvDetailActivity.M0 = viewFindViewById.getTop();
                    }
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                    if (layoutParams2 != null) {
                        if (tvDetailActivity.J0) {
                            layoutParams2.gravity = 8388659;
                            layoutParams2.topMargin = tvDetailActivity.M0;
                            layoutParams2.bottomMargin = 0;
                        } else {
                            layoutParams2.gravity = 8388691;
                            layoutParams2.topMargin = 0;
                            layoutParams2.bottomMargin = dimensionPixelSize;
                        }
                        viewFindViewById.setLayoutParams(layoutParams2);
                    }
                }
                TransitionManager.beginDelayedTransition(viewGroup, new ChangeBounds().setDuration(260L).setInterpolator(new DecelerateInterpolator()));
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setMaxLines(tvDetailActivity.J0 ? 60 : 3);
                textView2.setText(tvDetailActivity.J0 ? R.string.tv_read_less : R.string.tv_read_more);
                ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                int iIntValue = -2;
                if (layoutParams3 == null) {
                    layoutParams3 = new dh3(-1, -2);
                }
                if (!tvDetailActivity.J0) {
                    VerticalGridView verticalGridView = tvDetailActivity.q0;
                    if (verticalGridView == null) {
                        xv1.q("rowsView");
                        throw null;
                    }
                    int height = verticalGridView.getHeight();
                    Integer numValueOf = height > 0 ? Integer.valueOf(height) : null;
                    if (numValueOf != null) {
                        iIntValue = (int) (numValueOf.intValue() * 0.92f);
                    }
                }
                layoutParams3.height = iIntValue;
                viewGroup.setLayoutParams(layoutParams3);
                view5.postDelayed(new rk3(tvDetailActivity, view5, viewFindViewById, i3), 300L);
                return;
            default:
                zc zcVar = (zc) obj3;
                String str = (String) obj2;
                bf1 bf1Var2 = (bf1) obj;
                xv1.f(str, "$token");
                xv1.f(bf1Var2, "$onDone");
                Dialog dialog = (Dialog) ((yh3) obj4).R;
                if (dialog != null) {
                    dialog.dismiss();
                }
                yh3 yh3Var = new yh3();
                q5 q5VarC = zcVar.Z.c(cd2.n(System.nanoTime(), "tvlink-scan-"), new j5(4), new so0(yh3Var, zcVar, str, bf1Var2));
                yh3Var.R = q5VarC;
                q5VarC.a(new Intent(zcVar, (Class<?>) ScanQrActivity.class));
                return;
        }
    }

    public /* synthetic */ m60(Context context, TmdbMovie tmdbMovie, fv fvVar, bf1 bf1Var) {
        this.R = 1;
        this.S = context;
        this.T = tmdbMovie;
        this.U = fvVar;
        this.V = bf1Var;
    }

    public /* synthetic */ m60(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.R = i;
        this.U = obj;
        this.T = obj2;
        this.S = obj3;
        this.V = obj4;
    }
}
