package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Process;
import android.view.Surface;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.leanback.widget.VerticalGridView;
import androidx.media3.ui.PlayerView;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.google.crypto.tink.subtle.Base64;
import com.streamflixreborn.streamflix.utils.WebViewResolver;
import java.util.Iterator;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAboutActivity;
import org.clipbox.player.tv.TvDevicesActivity;
import org.clipbox.player.tv.TvProfilesActivity;
import org.clipbox.player.tv.TvVpnActivity;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.RegisterActivity;
import org.clipbox.player.ui.ScanQrActivity;
import org.clipbox.player.ui.SearchActivity;
import org.clipbox.player.ui.TermsActivity;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j73 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ j73(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        Object objA;
        Object objA2;
        int i = 6;
        int i2 = 1;
        switch (this.R) {
            case 0:
                ((PlayerView) this.S).invalidate();
                return;
            case 1:
                ((y93) this.S).n();
                return;
            case 2:
                ab3 ab3Var = (ab3) this.S;
                f32 f32Var = ab3Var.W;
                if (ab3Var.S == 0) {
                    ab3Var.T = true;
                    f32Var.d(q22.ON_PAUSE);
                }
                if (ab3Var.R == 0 && ab3Var.T) {
                    f32Var.d(q22.ON_STOP);
                    ab3Var.U = true;
                    return;
                }
                return;
            case 3:
                ((mf3) this.S).m();
                return;
            case 4:
                RegisterActivity registerActivity = (RegisterActivity) this.S;
                int i3 = RegisterActivity.u0;
                boolean z = xn4.a;
                g5 g5Var = registerActivity.q0;
                if (g5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                CoordinatorLayout coordinatorLayout = g5Var.a;
                xv1.e(coordinatorLayout, "getRoot(...)");
                xn4.h(coordinatorLayout, 0.0f, 6);
                return;
            case 5:
                ScanQrActivity scanQrActivity = (ScanQrActivity) this.S;
                int i4 = ScanQrActivity.E0;
                TextView textView = scanQrActivity.r0;
                if (textView != null) {
                    textView.setText(((Boolean) scanQrActivity.A0.getValue()).booleanValue() ? R.string.voucher_scan_hint : R.string.pair_scan_hint);
                    return;
                } else {
                    xv1.q("hint");
                    throw null;
                }
            case 6:
                dp3 dp3Var = (dp3) this.S;
                ep3 ep3Var = dp3Var.R;
                if (ep3Var != null) {
                    ep3Var.invoke(new RectF(dp3Var.W));
                    return;
                }
                return;
            case 7:
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) this.S;
                int i5 = SearchActivity.S0;
                xv1.f(horizontalScrollView, "$row");
                View childAt = horizontalScrollView.getChildAt(0);
                int paddingRight = (horizontalScrollView.getPaddingRight() + (horizontalScrollView.getPaddingLeft() + (childAt != null ? childAt.getWidth() : 0))) - horizontalScrollView.getWidth();
                if (paddingRight > 0) {
                    horizontalScrollView.smoothScrollTo(paddingRight, 0);
                    return;
                }
                return;
            case 8:
                cv cvVar = (cv) this.S;
                cvVar.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) cvVar.e;
                e05 e05Var = sideSheetBehavior.Z;
                if (e05Var != null && e05Var.g()) {
                    cvVar.b(cvVar.b);
                    return;
                } else {
                    if (sideSheetBehavior.Y == 2) {
                        sideSheetBehavior.x(cvVar.b);
                        return;
                    }
                    return;
                }
            case 9:
                oy3 oy3Var = (oy3) this.S;
                Surface surface = oy3Var.b0;
                if (surface != null) {
                    Iterator it = oy3Var.R.iterator();
                    while (it.hasNext()) {
                        ((d71) it.next()).R.z1(null);
                    }
                }
                SurfaceTexture surfaceTexture = oy3Var.a0;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                oy3Var.a0 = null;
                oy3Var.b0 = null;
                return;
            case 10:
                Runnable runnable = (Runnable) this.S;
                Process.setThreadPriority(10);
                runnable.run();
                return;
            case 11:
                pz0 pz0Var = (pz0) ((ah2) this.S).T;
                if (pz0Var != null) {
                    Iterator it2 = pz0Var.values().iterator();
                    while (it2.hasNext()) {
                        ((k54) it2.next()).b();
                    }
                    return;
                }
                return;
            case 12:
                ((w40) this.S).c();
                return;
            case 13:
                ((z84) this.S).c();
                return;
            case 14:
                ah2 ah2Var = (ah2) this.S;
                int i6 = TermsActivity.q0;
                ScrollView scrollView = (ScrollView) ah2Var.T;
                View childAt2 = scrollView.getChildAt(0);
                if ((childAt2 != null ? childAt2.getHeight() : 0) > (scrollView.getHeight() - scrollView.getPaddingTop()) - scrollView.getPaddingBottom()) {
                    scrollView.setFocusable(true);
                    scrollView.setFocusableInTouchMode(false);
                    boolean z2 = xn4.a;
                    xn4.e(scrollView, 8.0f);
                    return;
                }
                return;
            case 15:
                ((TextInputLayout) this.S).U.requestLayout();
                return;
            case 16:
                TvAboutActivity tvAboutActivity = (TvAboutActivity) this.S;
                int i7 = TvAboutActivity.x0;
                xv1.f(tvAboutActivity, "this$0");
                VerticalGridView verticalGridView = tvAboutActivity.q0;
                if (verticalGridView == null) {
                    xv1.q("list");
                    throw null;
                }
                View childAt3 = verticalGridView.getChildAt(0);
                if (childAt3 == null || (viewFindViewById = childAt3.findViewById(R.id.tvCell)) == null) {
                    return;
                }
                viewFindViewById.requestFocus();
                return;
            case 17:
                yh3 yh3Var = (yh3) this.S;
                int i8 = TvDevicesActivity.u0;
                ((View) yh3Var.R).requestFocus();
                return;
            case 18:
                Bitmap bitmap = (Bitmap) this.S;
                try {
                    objA = ao4.c(ao4.a, bitmap);
                    break;
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                Bitmap bitmap2 = (Bitmap) objA;
                try {
                    objA2 = ao4.b(bitmap, 1.0f);
                    break;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                ao4.h.post(new rk3(bitmap, bitmap2, (Bitmap) (objA2 instanceof dm3 ? null : objA2), i));
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TvNavBar tvNavBar = (TvNavBar) this.S;
                int i9 = TvNavBar.C0;
                tvNavBar.f();
                return;
            case 20:
                TvProfilesActivity tvProfilesActivity = (TvProfilesActivity) this.S;
                int i10 = TvProfilesActivity.y0;
                oi1.p(tvProfilesActivity, null, new cr4(tvProfilesActivity, i2), 2);
                return;
            case 21:
                TvVpnActivity tvVpnActivity = (TvVpnActivity) this.S;
                if (tvVpnActivity.isFinishing()) {
                    return;
                }
                f74 f74Var = VpnActivity.u0;
                tvVpnActivity.w(zc6.i(tvVpnActivity));
                return;
            case 22:
                WebViewResolver.showVisibleChallenge$lambda$16$lambda$15((WebViewResolver) this.S);
                return;
            default:
                r74 r74Var = (r74) this.S;
                ((bo3) ((a74) r74Var.V)).q(new li2(r74Var, 25));
                return;
        }
    }
}
