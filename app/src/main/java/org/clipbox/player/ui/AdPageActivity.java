package org.clipbox.player.ui;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.subtle.Base64;
import defpackage.a7;
import defpackage.c8;
import defpackage.di5;
import defpackage.f74;
import defpackage.f8;
import defpackage.g6;
import defpackage.i;
import defpackage.k24;
import defpackage.m6;
import defpackage.o56;
import defpackage.p6;
import defpackage.q46;
import defpackage.w6;
import defpackage.x6;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.y6;
import defpackage.z6;
import defpackage.zc;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AdPageActivity extends zc {
    public static final /* synthetic */ int D0 = 0;
    public final f74 A0 = di5.e(new a7(this, 0));
    public View B0;
    public WebChromeClient.CustomViewCallback C0;
    public WebView q0;
    public z6 r0;
    public TextView s0;
    public ProgressBar t0;
    public TextView u0;
    public ImageView v0;
    public float w0;
    public float x0;
    public long y0;
    public float z0;

    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        xv1.f(keyEvent, "event");
        if (keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        ImageView imageView = this.v0;
        if (imageView == null) {
            xv1.q("close");
            throw null;
        }
        int i = 0;
        if (imageView.isFocused()) {
            if (keyEvent.getKeyCode() != 20) {
                return super.dispatchKeyEvent(keyEvent);
            }
            z6 z6Var = this.r0;
            if (z6Var == null) {
                xv1.q("pointer");
                throw null;
            }
            z6Var.setVisibility(0);
            z6 z6Var2 = this.r0;
            if (z6Var2 != null) {
                z6Var2.requestFocus();
                return true;
            }
            xv1.q("pointer");
            throw null;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 4) {
            if (keyCode != 66 && keyCode != 160) {
                switch (keyCode) {
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        float f = this.x0;
                        WebView webView = this.q0;
                        if (webView == null) {
                            xv1.q("web");
                            throw null;
                        }
                        if (f <= (getResources().getDisplayMetrics().density * 48.0f) + webView.getTop()) {
                            WebView webView2 = this.q0;
                            if (webView2 == null) {
                                xv1.q("web");
                                throw null;
                            }
                            if (!webView2.canScrollVertically(-1)) {
                                z6 z6Var3 = this.r0;
                                if (z6Var3 == null) {
                                    xv1.q("pointer");
                                    throw null;
                                }
                                z6Var3.setVisibility(4);
                                ImageView imageView2 = this.v0;
                                if (imageView2 != null) {
                                    imageView2.requestFocus();
                                    return true;
                                }
                                xv1.q("close");
                                throw null;
                            }
                        }
                        x(0.0f, -1.0f, keyEvent);
                        return true;
                    case 20:
                        x(0.0f, 1.0f, keyEvent);
                        return true;
                    case 21:
                        x(-1.0f, 0.0f, keyEvent);
                        return true;
                    case 22:
                        x(1.0f, 0.0f, keyEvent);
                        return true;
                    case 23:
                        break;
                    default:
                        return super.dispatchKeyEvent(keyEvent);
                }
            }
            if (keyEvent.getRepeatCount() == 0) {
                float f2 = this.w0;
                WebView webView3 = this.q0;
                if (webView3 == null) {
                    xv1.q("web");
                    throw null;
                }
                float left = f2 - webView3.getLeft();
                float f3 = this.x0;
                WebView webView4 = this.q0;
                if (webView4 == null) {
                    xv1.q("web");
                    throw null;
                }
                float top = f3 - webView4.getTop();
                z6 z6Var4 = this.r0;
                if (z6Var4 == null) {
                    xv1.q("pointer");
                    throw null;
                }
                ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(260L);
                duration.addUpdateListener(new y6(z6Var4, i));
                duration.start();
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, left, top, 0);
                motionEventObtain.setSource(4098);
                WebView webView5 = this.q0;
                if (webView5 == null) {
                    xv1.q("web");
                    throw null;
                }
                webView5.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                WebView webView6 = this.q0;
                if (webView6 != null) {
                    webView6.postDelayed(new g6(jUptimeMillis, left, top, this, 1), 60L);
                    return true;
                }
                xv1.q("web");
                throw null;
            }
        } else {
            if (this.B0 == null) {
                WebView webView7 = this.q0;
                if (webView7 == null) {
                    xv1.q("web");
                    throw null;
                }
                if (!webView7.canGoBack()) {
                    finish();
                    return true;
                }
                WebView webView8 = this.q0;
                if (webView8 != null) {
                    webView8.goBack();
                    return true;
                }
                xv1.q("web");
                throw null;
            }
            WebChromeClient.CustomViewCallback customViewCallback = this.C0;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
        }
        return true;
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("url");
        int i = 0;
        if (stringExtra == null || (!k24.u(stringExtra, "https://", false) && !k24.u(stringExtra, "http://", false))) {
            stringExtra = null;
        }
        if (stringExtra == null) {
            finish();
            return;
        }
        c8.a.b();
        float f = getResources().getDisplayMetrics().density;
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-16777216);
        try {
            this.q0 = new WebView(this);
            f8 f8VarW = w();
            WebView webView = this.q0;
            if (webView == null) {
                xv1.q("web");
                throw null;
            }
            f8VarW.a(webView);
            WebView webView2 = this.q0;
            if (webView2 == null) {
                xv1.q("web");
                throw null;
            }
            webView2.setDownloadListener(new x6());
            WebView webView3 = this.q0;
            if (webView3 == null) {
                xv1.q("web");
                throw null;
            }
            webView3.setFocusable(false);
            WebView webView4 = this.q0;
            if (webView4 == null) {
                xv1.q("web");
                throw null;
            }
            webView4.setFocusableInTouchMode(false);
            WebView webView5 = this.q0;
            if (webView5 == null) {
                xv1.q("web");
                throw null;
            }
            int i2 = 1;
            webView5.setWebChromeClient(new m6(this, i2));
            WebView webView6 = this.q0;
            if (webView6 == null) {
                xv1.q("web");
                throw null;
            }
            webView6.setWebViewClient(new p6(this, i2));
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            linearLayout.setBackgroundColor(-233959920);
            int i3 = (int) (10.0f * f);
            linearLayout.setPadding((int) (24.0f * f), i3, (int) (16.0f * f), i3);
            TextView textView = new TextView(this);
            textView.setText(R.string.ad_label);
            textView.setTextColor(-15658735);
            textView.setTextSize(12.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 1));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius((int) (6.0f * f));
            gradientDrawable.setColor(-11930);
            textView.setBackground(gradientDrawable);
            int i4 = (int) (8.0f * f);
            int i5 = (int) (3.0f * f);
            textView.setPadding(i4, i5, i4, i5);
            linearLayout.addView(textView);
            TextView textView2 = new TextView(this);
            textView2.setTextColor(DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
            textView2.setTextSize(15.0f);
            textView2.setMaxLines(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            this.s0 = textView2;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            int i6 = (int) (14.0f * f);
            layoutParams.setMarginStart(i6);
            linearLayout.addView(textView2, layoutParams);
            ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleSmall);
            progressBar.setIndeterminate(true);
            this.t0 = progressBar;
            int i7 = (int) (22.0f * f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i7, i7);
            layoutParams2.setMarginEnd(i6);
            linearLayout.addView(progressBar, layoutParams2);
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.ic_close);
            imageView.setImageTintList(ColorStateList.valueOf(-1));
            int i8 = (int) (9.0f * f);
            imageView.setPadding(i8, i8, i8, i8);
            imageView.setContentDescription(getString(android.R.string.cancel));
            imageView.setFocusable(true);
            imageView.setClickable(true);
            imageView.setOnClickListener(new i(this, 2));
            this.v0 = imageView;
            int i9 = (int) (42.0f * f);
            linearLayout.addView(imageView, new LinearLayout.LayoutParams(i9, i9));
            boolean z = xn4.a;
            ImageView imageView2 = this.v0;
            if (imageView2 == null) {
                xv1.q("close");
                throw null;
            }
            xn4.b(imageView2, 21.0f, false, 8);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            linearLayout2.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            View view = this.q0;
            if (view == null) {
                xv1.q("web");
                throw null;
            }
            linearLayout2.addView(view, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            frameLayout.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
            z6 z6Var = new z6(this);
            z6Var.setFocusable(true);
            z6Var.setFocusableInTouchMode(true);
            this.r0 = z6Var;
            frameLayout.addView(z6Var, new FrameLayout.LayoutParams(-1, -1));
            TextView textView3 = new TextView(this);
            textView3.setText(R.string.ad_page_hint);
            textView3.setTextColor(-1);
            textView3.setTextSize(15.0f);
            textView3.setGravity(17);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(i7);
            gradientDrawable2.setColor(-183365098);
            textView3.setBackground(gradientDrawable2);
            int i10 = (int) (12.0f * f);
            textView3.setPadding(i7, i10, i7, i10);
            this.u0 = textView3;
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 81);
            layoutParams3.bottomMargin = (int) (36.0f * f);
            frameLayout.addView(textView3, layoutParams3);
            TextView textView4 = this.u0;
            if (textView4 == null) {
                xv1.q("hint");
                throw null;
            }
            textView4.postDelayed(new w6(this, i), 5000L);
            setContentView(frameLayout);
            z6 z6Var2 = this.r0;
            if (z6Var2 == null) {
                xv1.q("pointer");
                throw null;
            }
            z6Var2.requestFocus();
            WebView webView7 = this.q0;
            if (webView7 == null) {
                xv1.q("web");
                throw null;
            }
            webView7.post(new w6(this, i2));
            TextView textView5 = this.s0;
            if (textView5 == null) {
                xv1.q("hostText");
                throw null;
            }
            String host = Uri.parse(stringExtra).getHost();
            if (host == null) {
                host = "";
            }
            textView5.setText(host);
            WebView webView8 = this.q0;
            if (webView8 != null) {
                webView8.loadUrl(stringExtra);
            } else {
                xv1.q("web");
                throw null;
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        WebView webView = this.q0;
        if (webView != null) {
            try {
                webView.stopLoading();
                WebView webView2 = this.q0;
                if (webView2 == null) {
                    xv1.q("web");
                    throw null;
                }
                webView2.destroy();
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        super.onDestroy();
    }

    public final f8 w() {
        return (f8) this.A0.getValue();
    }

    public final void x(float f, float f2, KeyEvent keyEvent) {
        float f3;
        long jUptimeMillis = SystemClock.uptimeMillis();
        float f4 = getResources().getDisplayMetrics().density;
        if (keyEvent.getRepeatCount() <= 0 || jUptimeMillis - this.y0 >= 250) {
            f3 = f4 * 14.0f;
        } else {
            f3 = (3.0f * f4) + this.z0;
            float f5 = f4 * 46.0f;
            if (f3 > f5) {
                f3 = f5;
            }
        }
        this.z0 = f3;
        this.y0 = jUptimeMillis;
        WebView webView = this.q0;
        if (webView == null) {
            xv1.q("web");
            throw null;
        }
        float left = webView.getLeft();
        WebView webView2 = this.q0;
        if (webView2 == null) {
            xv1.q("web");
            throw null;
        }
        float right = webView2.getRight();
        WebView webView3 = this.q0;
        if (webView3 == null) {
            xv1.q("web");
            throw null;
        }
        float top = webView3.getTop();
        WebView webView4 = this.q0;
        if (webView4 == null) {
            xv1.q("web");
            throw null;
        }
        float bottom = webView4.getBottom();
        float f6 = this.w0;
        float f7 = this.z0;
        float f8 = (f * f7) + f6;
        float f9 = (f7 * f2) + this.x0;
        float f10 = getResources().getDisplayMetrics().density * 48.0f;
        if (f2 > 0.0f) {
            float f11 = bottom - f10;
            if (f9 > f11) {
                WebView webView5 = this.q0;
                if (webView5 == null) {
                    xv1.q("web");
                    throw null;
                }
                if (webView5.canScrollVertically(1)) {
                    WebView webView6 = this.q0;
                    if (webView6 == null) {
                        xv1.q("web");
                        throw null;
                    }
                    webView6.scrollBy(0, ((int) this.z0) * 2);
                    f9 = f11;
                }
            }
        }
        if (f2 < 0.0f) {
            float f12 = top + f10;
            if (f9 < f12) {
                WebView webView7 = this.q0;
                if (webView7 == null) {
                    xv1.q("web");
                    throw null;
                }
                if (webView7.canScrollVertically(-1)) {
                    WebView webView8 = this.q0;
                    if (webView8 == null) {
                        xv1.q("web");
                        throw null;
                    }
                    webView8.scrollBy(0, (-((int) this.z0)) * 2);
                    f9 = f12;
                }
            }
        }
        if (f > 0.0f) {
            float f13 = right - f10;
            if (f8 > f13) {
                WebView webView9 = this.q0;
                if (webView9 == null) {
                    xv1.q("web");
                    throw null;
                }
                if (webView9.canScrollHorizontally(1)) {
                    WebView webView10 = this.q0;
                    if (webView10 == null) {
                        xv1.q("web");
                        throw null;
                    }
                    webView10.scrollBy(((int) this.z0) * 2, 0);
                    f8 = f13;
                }
            }
        }
        if (f < 0.0f) {
            float f14 = f10 + left;
            if (f8 < f14) {
                WebView webView11 = this.q0;
                if (webView11 == null) {
                    xv1.q("web");
                    throw null;
                }
                if (webView11.canScrollHorizontally(-1)) {
                    WebView webView12 = this.q0;
                    if (webView12 == null) {
                        xv1.q("web");
                        throw null;
                    }
                    webView12.scrollBy((-((int) this.z0)) * 2, 0);
                    f8 = f14;
                }
            }
        }
        this.w0 = q46.c(f8, left + 4.0f, right - 4.0f);
        this.x0 = q46.c(f9, top + 4.0f, bottom - 4.0f);
        z6 z6Var = this.r0;
        if (z6Var == null) {
            xv1.q("pointer");
            throw null;
        }
        z6Var.setVisibility(0);
        z6 z6Var2 = this.r0;
        if (z6Var2 == null) {
            xv1.q("pointer");
            throw null;
        }
        float f15 = this.w0;
        float f16 = this.x0;
        z6Var2.V = f15;
        z6Var2.W = f16;
        z6Var2.invalidate();
    }
}
