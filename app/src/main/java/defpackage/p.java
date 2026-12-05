package defpackage;

import android.animation.AnimatorSet;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.leanback.widget.VerticalGridView;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.WeakHashMap;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.TvPluginsActivity;
import org.clipbox.player.tv.TvSettingsActivity;
import org.clipbox.player.ui.AboutActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.AttributionsActivity;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PluginsActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.ProfilesActivity;
import org.clipbox.player.ui.RegisterActivity;
import org.clipbox.player.ui.SearchActivity;
import org.clipbox.player.ui.SettingsActivity;
import org.clipbox.player.ui.SupportActivity;
import org.clipbox.player.ui.TermsActivity;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends yt2 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, int i) {
        super(true);
        this.d = i;
        this.e = obj;
    }

    @Override // defpackage.yt2
    public final void a() {
        View viewFindViewById;
        int i = this.d;
        int i2 = 1;
        Integer num = null;
        Object obj = this.e;
        switch (i) {
            case 0:
                f74 f74Var = pa.a;
                pa.d((AboutActivity) obj);
                return;
            case 1:
                f74 f74Var2 = pa.a;
                pa.d((AccountActivity) obj);
                return;
            case 2:
                f74 f74Var3 = pa.a;
                pa.d((AttributionsActivity) obj);
                return;
            case 3:
                BrowseActivity browseActivity = (BrowseActivity) obj;
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                View viewF = x4Var.e.f(8388611);
                if (!(viewF != null ? DrawerLayout.m(viewF) : false)) {
                    c(false);
                    browseActivity.i().d();
                    return;
                }
                x4 x4Var2 = browseActivity.q0;
                if (x4Var2 != null) {
                    x4Var2.e.d(true);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 4:
                f74 f74Var4 = pa.a;
                pa.d((DetailActivity) obj);
                return;
            case 5:
                f74 f74Var5 = pa.a;
                pa.d((DevicesActivity) obj);
                return;
            case 6:
                ud1 ud1Var = (ud1) obj;
                ud1Var.y(true);
                if (ud1Var.h.a) {
                    ud1Var.M();
                    return;
                } else {
                    ud1Var.g.d();
                    return;
                }
            case 7:
                f74 f74Var6 = pa.a;
                pa.d((HistoryActivity) obj);
                return;
            case 8:
                MyListActivity myListActivity = (MyListActivity) obj;
                if (myListActivity.z0) {
                    myListActivity.z();
                    return;
                } else {
                    pa.d(myListActivity);
                    return;
                }
            case 9:
                PlayerActivity playerActivity = (PlayerActivity) obj;
                if (playerActivity.a2) {
                    playerActivity.W1(false);
                    return;
                }
                if (!playerActivity.X1 || playerActivity.f3() || playerActivity.q2() || !c96.c(playerActivity)) {
                    playerActivity.A2();
                    return;
                } else {
                    playerActivity.k2();
                    return;
                }
            case 10:
                f74 f74Var7 = pa.a;
                pa.d((PluginsActivity) obj);
                return;
            case 11:
                f74 f74Var8 = pa.a;
                pa.d((PremiumActivity) obj);
                return;
            case 12:
                ProfilesActivity profilesActivity = (ProfilesActivity) obj;
                if (profilesActivity.u0) {
                    return;
                }
                if (profilesActivity.s0) {
                    profilesActivity.s0 = false;
                    profilesActivity.x();
                    return;
                } else if (profilesActivity.t0) {
                    profilesActivity.finishAffinity();
                    return;
                } else if (ic3.c(profilesActivity) != profilesActivity.v0) {
                    profilesActivity.w();
                    return;
                } else {
                    profilesActivity.finish();
                    return;
                }
            case 13:
                f74 f74Var9 = pa.a;
                pa.d((RegisterActivity) obj);
                return;
            case 14:
                SearchActivity searchActivity = (SearchActivity) obj;
                boolean zC = c96.c(searchActivity);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                boolean z = jElapsedRealtime - searchActivity.I0 < 1200;
                searchActivity.I0 = jElapsedRealtime;
                if (zC && !z) {
                    EditText editText = searchActivity.y0;
                    if (editText == null) {
                        xv1.q("input");
                        throw null;
                    }
                    WeakHashMap weakHashMap = zz4.a;
                    r55 r55VarA = oz4.a(editText);
                    if (r55VarA != null && r55VarA.a.o(8)) {
                        Object systemService = searchActivity.getSystemService("input_method");
                        xv1.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                        EditText editText2 = searchActivity.y0;
                        if (editText2 == null) {
                            xv1.q("input");
                            throw null;
                        }
                        boolean zHideSoftInputFromWindow = inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                        EditText editText3 = searchActivity.y0;
                        if (editText3 == null) {
                            xv1.q("input");
                            throw null;
                        }
                        editText3.clearFocus();
                        if (zHideSoftInputFromWindow) {
                            return;
                        }
                    }
                }
                pa.e();
                pa.d(searchActivity);
                return;
            case 15:
                SettingsActivity settingsActivity = (SettingsActivity) obj;
                int i3 = SettingsActivity.z0;
                if (settingsActivity.v0 != null) {
                    settingsActivity.H(null, null, R.string.settings_title);
                    return;
                } else {
                    pa.d(settingsActivity);
                    return;
                }
            case 16:
                SupportActivity supportActivity = (SupportActivity) obj;
                jl2 jl2Var = supportActivity.q0;
                if (jl2Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                if (!((WebView) jl2Var.f).canGoBack()) {
                    c(false);
                    supportActivity.i().d();
                    return;
                }
                jl2 jl2Var2 = supportActivity.q0;
                if (jl2Var2 != null) {
                    ((WebView) jl2Var2.f).goBack();
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 17:
                int i4 = TermsActivity.q0;
                ((TermsActivity) obj).finishAffinity();
                return;
            case 18:
                TvAccountActivity tvAccountActivity = (TvAccountActivity) obj;
                tl4 tl4Var = tvAccountActivity.O0;
                tl4 tl4Var2 = tl4.R;
                if (tl4Var != tl4Var2 && !j93.a.z(tvAccountActivity)) {
                    tvAccountActivity.G(tl4Var2);
                    return;
                }
                c(false);
                tvAccountActivity.i().d();
                c(true);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TvDetailActivity tvDetailActivity = (TvDetailActivity) obj;
                VerticalGridView verticalGridView = tvDetailActivity.q0;
                if (verticalGridView == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                if (verticalGridView.getSelectedPosition() <= 0) {
                    c(false);
                    tvDetailActivity.i().d();
                    return;
                }
                VerticalGridView verticalGridView2 = tvDetailActivity.q0;
                if (verticalGridView2 == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                verticalGridView2.setSelectedPosition(0);
                View view = tvDetailActivity.x0;
                if (view == null || (viewFindViewById = view.findViewById(R.id.tvDetailPlay)) == null) {
                    return;
                }
                viewFindViewById.post(new an4(tvDetailActivity, i2));
                return;
            case 20:
                lo4 lo4Var = (lo4) obj;
                if (lo4Var.U().getSelectedPosition() > 0) {
                    lo4Var.U().setSelectedPosition(0);
                    lo4Var.N(0);
                    return;
                } else {
                    c(false);
                    lo4Var.i().d();
                    return;
                }
            case 21:
                TvHomeActivity tvHomeActivity = (TvHomeActivity) obj;
                VerticalGridView verticalGridView3 = tvHomeActivity.r0;
                if (verticalGridView3 == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                if (verticalGridView3.getSelectedPosition() <= 0) {
                    c(false);
                    tvHomeActivity.i().d();
                    return;
                }
                VerticalGridView verticalGridView4 = tvHomeActivity.r0;
                if (verticalGridView4 == null) {
                    xv1.q("rowsView");
                    throw null;
                }
                verticalGridView4.setSelectedPosition(0);
                tvHomeActivity.C();
                return;
            case 22:
                TvPluginsActivity tvPluginsActivity = (TvPluginsActivity) obj;
                VerticalGridView verticalGridView5 = tvPluginsActivity.q0;
                if (verticalGridView5 == null) {
                    xv1.q("list");
                    throw null;
                }
                if (verticalGridView5.getSelectedPosition() <= 1) {
                    c(false);
                    tvPluginsActivity.i().d();
                    return;
                }
                VerticalGridView verticalGridView6 = tvPluginsActivity.q0;
                if (verticalGridView6 == null) {
                    xv1.q("list");
                    throw null;
                }
                verticalGridView6.setSelectedPosition(1);
                tvPluginsActivity.x();
                return;
            case 23:
                TvSettingsActivity tvSettingsActivity = (TvSettingsActivity) obj;
                cs4 cs4Var = tvSettingsActivity.E0;
                cs4 cs4Var2 = cs4.R;
                if (cs4Var != cs4Var2) {
                    tvSettingsActivity.E0 = cs4Var2;
                    tvSettingsActivity.I();
                    tvSettingsActivity.B();
                    xo2 xo2Var = tvSettingsActivity.t0;
                    if (xo2Var == null) {
                        xv1.q("adapter");
                        throw null;
                    }
                    xo2Var.notifyDataSetChanged();
                    int i5 = tvSettingsActivity.F0;
                    Integer numValueOf = Integer.valueOf(i5);
                    if (i5 >= 0 && i5 < tvSettingsActivity.s0.size()) {
                        num = numValueOf;
                    }
                    tvSettingsActivity.D(num != null ? num.intValue() : 1);
                    return;
                }
                VerticalGridView verticalGridView7 = tvSettingsActivity.q0;
                if (verticalGridView7 == null) {
                    xv1.q("list");
                    throw null;
                }
                if (verticalGridView7.getSelectedPosition() <= 1) {
                    c(false);
                    tvSettingsActivity.i().d();
                    return;
                }
                VerticalGridView verticalGridView8 = tvSettingsActivity.q0;
                if (verticalGridView8 == null) {
                    xv1.q("list");
                    throw null;
                }
                verticalGridView8.setSelectedPosition(1);
                tvSettingsActivity.C();
                return;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                f74 f74Var10 = pa.a;
                pa.d((VpnActivity) obj);
                return;
            default:
                ((AnimatorSet) obj).start();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ud1 ud1Var) {
        super(false);
        this.d = 6;
        this.e = ud1Var;
    }
}
