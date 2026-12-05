package defpackage;

import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.ui.DefaultTimeBar;
import com.google.android.material.button.MaterialButton;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Iterator;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.widget.ShadowImageButton;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vz2 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    public /* synthetic */ vz2(int i, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String strY3;
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                mi3 mi3Var = PlayerActivity.b9;
                String str = playerActivity.F7;
                if (str == null) {
                    return;
                }
                playerActivity.C8 = true;
                playerActivity.B8 = false;
                playerActivity.f8 = true;
                playerActivity.r5();
                if (!playerActivity.q2()) {
                    playerActivity.u5();
                    return;
                }
                y50 y50VarG1 = playerActivity.g1();
                if (y50VarG1 == null || (strY3 = playerActivity.y3(str)) == null) {
                    return;
                }
                playerActivity.N2 = strY3;
                playerActivity.z7 = playerActivity.H7;
                playerActivity.A7 = playerActivity.G7;
                k26.c();
                sj3 sj3Var = y50VarG1.j;
                playerActivity.C2(y50VarG1, sj3Var != null ? sj3Var.a() : 0L);
                return;
            case 1:
                PlayerActivity playerActivity2 = this.S;
                mi3 mi3Var2 = PlayerActivity.b9;
                if (playerActivity2.m2) {
                    c5 c5Var = playerActivity2.q0;
                    if (c5Var != null) {
                        c5Var.i.setVisibility(4);
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
            case 2:
                PlayerActivity playerActivity3 = this.S;
                mi3 mi3Var3 = PlayerActivity.b9;
                xv1.f(playerActivity3, "this$0");
                if (playerActivity3.isFinishing() || playerActivity3.isDestroyed()) {
                    return;
                }
                c5 c5Var2 = playerActivity3.q0;
                if (c5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                if (c5Var2.N.getVisibility() != 0) {
                    c5 c5Var3 = playerActivity3.q0;
                    if (c5Var3 != null) {
                        c5Var3.v0.setVisibility(8);
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
            case 3:
                PlayerActivity playerActivity4 = this.S;
                mi3 mi3Var4 = PlayerActivity.b9;
                if (playerActivity4.O0 && playerActivity4.U0) {
                    playerActivity4.n3();
                    return;
                }
                return;
            case 4:
                PlayerActivity playerActivity5 = this.S;
                mi3 mi3Var5 = PlayerActivity.b9;
                xv1.f(playerActivity5, "this$0");
                playerActivity5.N3();
                return;
            case 5:
                PlayerActivity playerActivity6 = this.S;
                mi3 mi3Var6 = PlayerActivity.b9;
                if (c96.c(playerActivity6)) {
                    c5 c5Var4 = playerActivity6.q0;
                    if (c5Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var4.j0.setTag(R.id.tv_focus_applied, Boolean.TRUE);
                    boolean z = xn4.a;
                    xn4.b = false;
                }
                boolean z2 = xn4.a;
                c5 c5Var5 = playerActivity6.q0;
                if (c5Var5 == null) {
                    xv1.q("binding");
                    throw null;
                }
                xn4.h(c5Var5.C, 10.0f, 4);
                if (c96.c(playerActivity6)) {
                    c5 c5Var6 = playerActivity6.q0;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ShadowImageButton shadowImageButton = c5Var6.a0;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ShadowImageButton shadowImageButton2 = c5Var6.i0;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ShadowImageButton shadowImageButton3 = c5Var6.l0;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ShadowImageButton shadowImageButton4 = c5Var6.c0;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ShadowImageButton shadowImageButton5 = c5Var6.R;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton = c5Var6.w0;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton2 = c5Var6.c;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton3 = c5Var6.d0;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    MaterialButton materialButton4 = c5Var6.f;
                    if (c5Var6 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    for (View view : jc0.v(shadowImageButton, shadowImageButton2, shadowImageButton3, shadowImageButton4, shadowImageButton5, materialButton, materialButton2, materialButton3, materialButton4, c5Var6.u0)) {
                        if (view != null) {
                            view.setTag(R.id.tv_focus_applied, null);
                            xn4.b(view, -1.0f, false, 8);
                        }
                    }
                    c5 c5Var7 = playerActivity6.q0;
                    if (c5Var7 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var7.r0.setTag(R.id.tv_focus_applied, null);
                    c5 c5Var8 = playerActivity6.q0;
                    if (c5Var8 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var8.F.setTag(R.id.tv_focus_applied, null);
                    boolean z3 = xn4.a;
                    c5 c5Var9 = playerActivity6.q0;
                    if (c5Var9 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    xn4.b(c5Var9.r0, 18.0f, false, 8);
                    c5 c5Var10 = playerActivity6.q0;
                    if (c5Var10 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    xn4.b(c5Var10.F, 18.0f, false, 8);
                    c5 c5Var11 = playerActivity6.q0;
                    if (c5Var11 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    ImageButton imageButton = c5Var11.b;
                    imageButton.setTag(R.id.tv_focus_applied, null);
                    xn4.b(imageButton, -1.0f, false, 8);
                    c5 c5Var12 = playerActivity6.q0;
                    if (c5Var12 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    for (MaterialButton materialButton5 : jc0.v(c5Var12.w0, c5Var12.c, c5Var12.d0, c5Var12.f, c5Var12.u0)) {
                        materialButton5.setNextFocusUpId(R.id.playPauseButton);
                        materialButton5.setNextFocusDownId(R.id.seekBar);
                    }
                    c5 c5Var13 = playerActivity6.q0;
                    if (c5Var13 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var13.j0.setNextFocusUpId(R.id.subtitlesButton);
                }
                if (c96.c(playerActivity6)) {
                    int i = (int) (12 * playerActivity6.getResources().getDisplayMetrics().density);
                    c5 c5Var14 = playerActivity6.q0;
                    if (c5Var14 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var14.z0.setPadding(i, i, i, i);
                    c5 c5Var15 = playerActivity6.q0;
                    if (c5Var15 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    LinearLayout linearLayout = c5Var15.e;
                    linearLayout.setPadding(i, linearLayout.getPaddingTop(), i, i);
                }
                boolean z4 = xn4.a;
                c5 c5Var16 = playerActivity6.q0;
                if (c5Var16 == null) {
                    xv1.q("binding");
                    throw null;
                }
                xn4.d(c5Var16.N);
                c5 c5Var17 = playerActivity6.q0;
                if (c5Var17 == null) {
                    xv1.q("binding");
                    throw null;
                }
                xn4.h(c5Var17.N, 22.0f, 4);
                c5 c5Var18 = playerActivity6.q0;
                if (c5Var18 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var18.O.setTag(R.id.tv_focus_applied, null);
                c5 c5Var19 = playerActivity6.q0;
                if (c5Var19 == null) {
                    xv1.q("binding");
                    throw null;
                }
                xn4.b(c5Var19.O, -1.0f, false, 8);
                c5 c5Var20 = playerActivity6.q0;
                if (c5Var20 == null) {
                    xv1.q("binding");
                    throw null;
                }
                xn4.h(c5Var20.P, 22.0f, 4);
                c5 c5Var21 = playerActivity6.q0;
                if (c5Var21 == null) {
                    xv1.q("binding");
                    throw null;
                }
                xn4.h(c5Var21.i, 12.0f, 4);
                xn4.b = r12;
                if (c96.c(playerActivity6)) {
                    c5 c5Var22 = playerActivity6.q0;
                    if (c5Var22 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    Iterator it = jc0.v(c5Var22.O, c5Var22.e0, c5Var22.W, c5Var22.X).iterator();
                    while (it.hasNext()) {
                        ((MaterialButton) it.next()).setFocusableInTouchMode(true);
                    }
                    c5 c5Var23 = playerActivity6.q0;
                    if (c5Var23 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var23.L.setNextFocusDownId(R.id.loadingServerButton);
                    c5 c5Var24 = playerActivity6.q0;
                    if (c5Var24 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var24.O.setNextFocusUpId(R.id.loadingBackButton);
                    c5 c5Var25 = playerActivity6.q0;
                    if (c5Var25 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var25.O.setNextFocusDownId(R.id.retryButton);
                    c5 c5Var26 = playerActivity6.q0;
                    if (c5Var26 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var26.e0.setNextFocusUpId(R.id.loadingServerButton);
                    c5 c5Var27 = playerActivity6.q0;
                    if (c5Var27 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var27.Y.setNextFocusDownId(R.id.playPauseButton);
                    c5 c5Var28 = playerActivity6.q0;
                    if (c5Var28 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var28.r0.setNextFocusDownId(R.id.playPauseButton);
                    c5 c5Var29 = playerActivity6.q0;
                    if (c5Var29 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var29.d.setNextFocusDownId(R.id.playPauseButton);
                    c5 c5Var30 = playerActivity6.q0;
                    if (c5Var30 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var30.w0.setNextFocusLeftId(R.id.subtitlesButton);
                    c5 c5Var31 = playerActivity6.q0;
                    if (c5Var31 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var31.u0.setNextFocusRightId(R.id.speedButton);
                    playerActivity6.f4();
                    playerActivity6.T5();
                }
                if (c96.c(playerActivity6)) {
                    c5 c5Var32 = playerActivity6.q0;
                    if (c5Var32 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var32.j0.setProgressDrawable(gj0.b(playerActivity6, R.drawable.tv_seekbar_track));
                    c5 c5Var33 = playerActivity6.q0;
                    if (c5Var33 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var33.j0.setThumb(gj0.b(playerActivity6, R.drawable.tv_seekbar_thumb));
                    c5 c5Var34 = playerActivity6.q0;
                    if (c5Var34 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var34.j0.setThumbTintList(null);
                    c5 c5Var35 = playerActivity6.q0;
                    if (c5Var35 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var35.j0.setProgressTintList(null);
                    c5 c5Var36 = playerActivity6.q0;
                    if (c5Var36 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var36.j0.setProgressBackgroundTintList(null);
                    c5 c5Var37 = playerActivity6.q0;
                    if (c5Var37 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var37.j0.setSecondaryProgressTintList(null);
                    c5 c5Var38 = playerActivity6.q0;
                    if (c5Var38 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var38.j0.setSplitTrack(false);
                    c5 c5Var39 = playerActivity6.q0;
                    if (c5Var39 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var39.j0.setFocusableInTouchMode(true);
                    int i2 = (int) (17 * playerActivity6.getResources().getDisplayMetrics().density);
                    c5 c5Var40 = playerActivity6.q0;
                    if (c5Var40 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var40.j0.setPadding(i2, 0, i2, 0);
                    c5 c5Var41 = playerActivity6.q0;
                    if (c5Var41 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var41.x0.setPadding(i2, 0, i2, 0);
                    c5 c5Var42 = playerActivity6.q0;
                    if (c5Var42 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var42.B0.setPadding(i2, 0, i2, 0);
                    float f = playerActivity6.getResources().getDisplayMetrics().density;
                    int i3 = (int) (36.0f * f);
                    int i4 = (int) (8.0f * f);
                    c5 c5Var43 = playerActivity6.q0;
                    if (c5Var43 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    int i5 = i3 - i4;
                    c5Var43.z0.setPadding(i5, (int) (20.0f * f), i5, i4);
                    c5 c5Var44 = playerActivity6.q0;
                    if (c5Var44 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var44.y0.setTextSize(20.0f);
                    c5 c5Var45 = playerActivity6.q0;
                    if (c5Var45 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var45.y0.setTypeface(Typeface.create("sans-serif-medium", 0));
                    c5 c5Var46 = playerActivity6.q0;
                    if (c5Var46 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    LinearLayout linearLayout2 = c5Var46.e;
                    linearLayout2.setPadding(i5, linearLayout2.getPaddingTop(), i5, (int) (26.0f * f));
                    c5 c5Var47 = playerActivity6.q0;
                    if (c5Var47 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var47.B0.setPadding(0, 0, 0, (int) (6.0f * f));
                    c5 c5Var48 = playerActivity6.q0;
                    if (c5Var48 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    TextView textView = c5Var48.D;
                    if (c5Var48 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    TextView textView2 = c5Var48.E;
                    if (c5Var48 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    View view2 = c5Var48.j0;
                    LinearLayout linearLayout3 = new LinearLayout(playerActivity6);
                    linearLayout3.setOrientation(0);
                    linearLayout3.setGravity(16);
                    linearLayout3.setPadding(i4, 0, i4, 0);
                    int iMeasureText = ((int) textView.getPaint().measureText("00:00:00")) + 1;
                    ViewParent parent = textView.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(textView);
                    }
                    ViewParent parent2 = textView2.getParent();
                    ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(textView2);
                    }
                    int iIndexOfChild = linearLayout2.indexOfChild(view2);
                    linearLayout2.removeView(view2);
                    textView.setMinWidth(iMeasureText);
                    textView.setGravity(8388627);
                    textView2.setMinWidth(iMeasureText);
                    textView2.setGravity(8388629);
                    linearLayout3.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    int i6 = (int) (10.0f * f);
                    layoutParams.setMarginStart(i6);
                    layoutParams.setMarginEnd(i6);
                    linearLayout3.addView(view2, layoutParams);
                    linearLayout3.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
                    linearLayout2.addView(linearLayout3, iIndexOfChild, new LinearLayout.LayoutParams(-1, -2));
                    c5 c5Var49 = playerActivity6.q0;
                    if (c5Var49 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var49.x0.setVisibility(8);
                    c5 c5Var50 = playerActivity6.q0;
                    if (c5Var50 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    View view3 = c5Var50.g0;
                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                    layoutParams2.height = (int) (280.0f * f);
                    view3.setLayoutParams(layoutParams2);
                    c5 c5Var51 = playerActivity6.q0;
                    if (c5Var51 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    View view4 = c5Var51.h0;
                    ViewGroup.LayoutParams layoutParams3 = view4.getLayoutParams();
                    layoutParams3.height = (int) (160.0f * f);
                    view4.setLayoutParams(layoutParams3);
                    return;
                }
                return;
            case 6:
                PlayerActivity playerActivity7 = this.S;
                mi3 mi3Var7 = PlayerActivity.b9;
                xv1.f(playerActivity7, "this$0");
                c5 c5Var52 = playerActivity7.q0;
                if (c5Var52 != null) {
                    c5Var52.C.setVisibility(4);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 7:
                PlayerActivity playerActivity8 = this.S;
                mi3 mi3Var8 = PlayerActivity.b9;
                xv1.f(playerActivity8, "this$0");
                playerActivity8.B2 = -1L;
                return;
            case 8:
                PlayerActivity playerActivity9 = this.S;
                mi3 mi3Var9 = PlayerActivity.b9;
                c5 c5Var53 = playerActivity9.q0;
                if (c5Var53 != null) {
                    c5Var53.E0.animate().alpha(0.0f).scaleX(0.92f).scaleY(0.92f).setStartDelay(0L).setDuration(200L).setInterpolator(new AccelerateInterpolator()).withEndAction(new vz2(16, playerActivity9)).start();
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 9:
                PlayerActivity playerActivity10 = this.S;
                mi3 mi3Var10 = PlayerActivity.b9;
                xv1.f(playerActivity10, "this$0");
                if (Build.VERSION.SDK_INT < 30) {
                    return;
                }
                WindowManager.LayoutParams attributes = playerActivity10.getWindow().getAttributes();
                if (attributes.preferredRefreshRate == 0.0f) {
                    return;
                }
                attributes.preferredRefreshRate = 0.0f;
                playerActivity10.getWindow().setAttributes(attributes);
                return;
            case 10:
                PlayerActivity playerActivity11 = this.S;
                mi3 mi3Var11 = PlayerActivity.b9;
                xv1.f(playerActivity11, "this$0");
                WebView webView = playerActivity11.v0;
                if (webView != null) {
                    webView.evaluateJavascript("document.querySelectorAll('video,audio').forEach(function(m){m.pause();m.src='';})", null);
                }
                WebView webView2 = playerActivity11.v0;
                if (webView2 != null) {
                    webView2.stopLoading();
                }
                WebView webView3 = playerActivity11.v0;
                if (webView3 != null) {
                    webView3.loadUrl("about:blank");
                }
                WebView webView4 = playerActivity11.v0;
                if (webView4 != null) {
                    webView4.destroy();
                }
                playerActivity11.v0 = null;
                return;
            case 11:
                PlayerActivity playerActivity12 = this.S;
                mi3 mi3Var12 = PlayerActivity.b9;
                if (playerActivity12.d2) {
                    return;
                }
                ViewGroup viewGroup3 = (ViewGroup) playerActivity12.findViewById(android.R.id.content);
                if ((viewGroup3 != null ? viewGroup3.findViewById(R.id.tvChooserRoot) : null) != null) {
                    playerActivity12.V3(3500L);
                    return;
                } else {
                    playerActivity12.o2();
                    playerActivity12.W1.postDelayed(new vz2(14, playerActivity12), playerActivity12.o3);
                    return;
                }
            case 12:
                PlayerActivity playerActivity13 = this.S;
                mi3 mi3Var13 = PlayerActivity.b9;
                if (playerActivity13.o2) {
                    playerActivity13.o2 = false;
                    playerActivity13.L3();
                    g71 g71Var = playerActivity13.t0;
                    if (g71Var != null) {
                        g71Var.stop();
                    }
                    g71 g71Var2 = playerActivity13.t0;
                    if (g71Var2 != null) {
                        g71Var2.s1();
                    }
                    playerActivity13.t0 = null;
                    playerActivity13.finishAndRemoveTask();
                    return;
                }
                return;
            case 13:
                PlayerActivity playerActivity14 = this.S;
                mi3 mi3Var14 = PlayerActivity.b9;
                if (playerActivity14.X1 && !playerActivity14.b5()) {
                    c5 c5Var54 = playerActivity14.q0;
                    if (c5Var54 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    if (c5Var54.j0.getVisibility() == 0) {
                        c5 c5Var55 = playerActivity14.q0;
                        if (c5Var55 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        if (c5Var55.j0.requestFocus()) {
                            return;
                        }
                    }
                    c5 c5Var56 = playerActivity14.q0;
                    if (c5Var56 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    if (c5Var56.a0.getVisibility() == 0) {
                        c5 c5Var57 = playerActivity14.q0;
                        if (c5Var57 != null) {
                            c5Var57.a0.requestFocus();
                            return;
                        } else {
                            xv1.q("binding");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            case 14:
                PlayerActivity playerActivity15 = this.S;
                mi3 mi3Var15 = PlayerActivity.b9;
                if (!playerActivity15.X1 || playerActivity15.d2) {
                    return;
                }
                playerActivity15.k2();
                return;
            case 15:
                PlayerActivity playerActivity16 = this.S;
                mi3 mi3Var16 = PlayerActivity.b9;
                xv1.f(playerActivity16, "this$0");
                c5 c5Var58 = playerActivity16.q0;
                if (c5Var58 != null) {
                    c5Var58.u.setText(playerActivity16.getString(R.string.cast_proxy_starting));
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 16:
                PlayerActivity playerActivity17 = this.S;
                mi3 mi3Var17 = PlayerActivity.b9;
                if (playerActivity17.a2) {
                    c5 c5Var59 = playerActivity17.q0;
                    if (c5Var59 != null) {
                        c5Var59.E0.setVisibility(4);
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
            case 17:
                PlayerActivity playerActivity18 = this.S;
                c5 c5Var60 = playerActivity18.q0;
                if (c5Var60 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var60.g.setVisibility(8);
                df6.o(playerActivity18, R.string.subtitle_search_error, false);
                return;
            case 18:
                PlayerActivity playerActivity19 = this.S;
                xv1.f(playerActivity19, "this$0");
                mi3 mi3Var18 = PlayerActivity.b9;
                playerActivity19.S2();
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                PlayerActivity playerActivity20 = this.S;
                PlayerActivity.M(playerActivity20);
                df6.o(playerActivity20, R.string.subtitle_search_error, false);
                return;
            case 20:
                PlayerActivity playerActivity21 = this.S;
                xv1.f(playerActivity21, "this$0");
                mi3 mi3Var19 = PlayerActivity.b9;
                playerActivity21.y1();
                playerActivity21.m2 = true;
                if (playerActivity21.v7 == Integer.MIN_VALUE) {
                    playerActivity21.v7 = playerActivity21.getRequestedOrientation();
                }
                playerActivity21.setRequestedOrientation(1);
                playerActivity21.W1.removeCallbacksAndMessages(null);
                c5 c5Var61 = playerActivity21.q0;
                if (c5Var61 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var61.C.animate().cancel();
                c5 c5Var62 = playerActivity21.q0;
                if (c5Var62 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var62.C.setAlpha(0.0f);
                c5 c5Var63 = playerActivity21.q0;
                if (c5Var63 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var63.C.setVisibility(8);
                playerActivity21.X1 = false;
                c5 c5Var64 = playerActivity21.q0;
                if (c5Var64 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var64.i.animate().cancel();
                c5 c5Var65 = playerActivity21.q0;
                if (c5Var65 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var65.i.setAlpha(1.0f);
                c5 c5Var66 = playerActivity21.q0;
                if (c5Var66 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var66.i.setTranslationZ(200.0f);
                c5 c5Var67 = playerActivity21.q0;
                if (c5Var67 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var67.i.setVisibility(0);
                c5 c5Var68 = playerActivity21.q0;
                if (c5Var68 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var68.i.bringToFront();
                c5 c5Var69 = playerActivity21.q0;
                if (c5Var69 == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var69.u.setText(playerActivity21.getString(R.string.cast_connecting));
                c5 c5Var70 = playerActivity21.q0;
                if (c5Var70 == null) {
                    xv1.q("binding");
                    throw null;
                }
                TextView textView3 = c5Var70.w;
                String str2 = playerActivity21.S1;
                if (c24.J(str2)) {
                    str2 = "";
                }
                textView3.setText(str2);
                c5 c5Var71 = playerActivity21.q0;
                if (c5Var71 != null) {
                    c5Var71.l.setText("");
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 21:
                PlayerActivity playerActivity22 = this.S;
                xv1.f(playerActivity22, "this$0");
                playerActivity22.m2 = false;
                playerActivity22.j2();
                return;
            case 22:
                PlayerActivity playerActivity23 = this.S;
                playerActivity23.m2 = false;
                playerActivity23.j2();
                String string = playerActivity23.getString(R.string.cast_failed_fmt, "device");
                xv1.e(string, "getString(...)");
                df6.p(playerActivity23, string, true);
                return;
            case 23:
                PlayerActivity playerActivity24 = this.S;
                playerActivity24.k3 = null;
                boolean z5 = playerActivity24.X1;
                playerActivity24.j3 = z5;
                if (z5) {
                    playerActivity24.k2();
                    return;
                } else {
                    playerActivity24.G4();
                    return;
                }
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                PlayerActivity playerActivity25 = this.S;
                String string2 = playerActivity25.getString(R.string.cast_quality_refused);
                xv1.e(string2, "getString(...)");
                df6.p(playerActivity25, string2, true);
                playerActivity25.H6 = 0;
                return;
            case 25:
                PlayerActivity playerActivity26 = this.S;
                xv1.f(playerActivity26, "this$0");
                mi3 mi3Var20 = PlayerActivity.b9;
                playerActivity26.D5("cast-session-error");
                return;
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                PlayerActivity playerActivity27 = this.S;
                xv1.f(playerActivity27, "this$0");
                mi3 mi3Var21 = PlayerActivity.b9;
                playerActivity27.o0();
                return;
            case 27:
                PlayerActivity playerActivity28 = this.S;
                xv1.f(playerActivity28, "this$0");
                if (playerActivity28.isFinishing() || playerActivity28.isDestroyed()) {
                    return;
                }
                playerActivity28.H4();
                return;
            case 28:
                PlayerActivity playerActivity29 = this.S;
                if (playerActivity29.isFinishing() || playerActivity29.isDestroyed()) {
                    return;
                }
                ViewGroup viewGroup4 = (ViewGroup) playerActivity29.findViewById(android.R.id.content);
                if ((viewGroup4 != null ? viewGroup4.findViewById(R.id.tvSheetRoot) : null) != null) {
                    return;
                }
                View currentFocus = playerActivity29.getCurrentFocus();
                if (currentFocus == null || !currentFocus.isShown()) {
                    c5 c5Var72 = playerActivity29.q0;
                    if (c5Var72 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    if (c5Var72.N.getVisibility() == 0) {
                        playerActivity29.g3(0);
                        return;
                    } else {
                        playerActivity29.Y1();
                        return;
                    }
                }
                return;
            default:
                PlayerActivity playerActivity30 = this.S;
                xv1.f(playerActivity30, "this$0");
                playerActivity30.F0 = false;
                if (playerActivity30.isFinishing() || playerActivity30.isDestroyed()) {
                    return;
                }
                playerActivity30.Q4();
                return;
        }
    }
}
