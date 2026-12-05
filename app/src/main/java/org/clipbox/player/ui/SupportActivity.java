package org.clipbox.player.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.c24;
import defpackage.c96;
import defpackage.df6;
import defpackage.em3;
import defpackage.f6;
import defpackage.g62;
import defpackage.hj0;
import defpackage.jl2;
import defpackage.k24;
import defpackage.my3;
import defpackage.n;
import defpackage.o56;
import defpackage.p;
import defpackage.p6;
import defpackage.pu4;
import defpackage.t00;
import defpackage.xv1;
import defpackage.zc;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.ui.SupportActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SupportActivity extends zc {
    public static final /* synthetic */ int v0 = 0;
    public jl2 q0;
    public boolean r0;
    public String s0 = "";
    public String t0 = TranslateLanguage.ENGLISH;
    public boolean u0;

    public static final boolean w(SupportActivity supportActivity, Uri uri) {
        String host;
        if (k24.n(uri.getScheme(), "https") && (host = uri.getHost()) != null) {
            String lowerCase = host.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("clipbox.mov") || k24.m(lowerCase, ".clipbox.mov", false)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, SupportActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 22));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            jl2 jl2VarN = jl2.n(getLayoutInflater());
            this.q0 = jl2VarN;
            setContentView((CoordinatorLayout) jl2VarN.a);
            jl2 jl2Var = this.q0;
            if (jl2Var == null) {
                xv1.q("binding");
                throw null;
            }
            v((MaterialToolbar) jl2Var.e);
            jl2 jl2Var2 = this.q0;
            if (jl2Var2 == null) {
                xv1.q("binding");
                throw null;
            }
            final int i = 0;
            ((MaterialToolbar) jl2Var2.e).setNavigationOnClickListener(new View.OnClickListener(this) { // from class: q44
                public final /* synthetic */ SupportActivity S;

                {
                    this.S = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = i;
                    SupportActivity supportActivity = this.S;
                    switch (i2) {
                        case 0:
                            int i3 = SupportActivity.v0;
                            supportActivity.finish();
                            break;
                        default:
                            int i4 = SupportActivity.v0;
                            supportActivity.x();
                            break;
                    }
                }
            });
            jl2 jl2Var3 = this.q0;
            if (jl2Var3 == null) {
                xv1.q("binding");
                throw null;
            }
            WebSettings settings = ((WebView) jl2Var3.f).getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setLoadWithOverviewMode(false);
            settings.setUseWideViewPort(true);
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
            settings.setSupportMultipleWindows(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setMixedContentMode(1);
            settings.setMediaPlaybackRequiresUserGesture(true);
            jl2 jl2Var4 = this.q0;
            if (jl2Var4 == null) {
                xv1.q("binding");
                throw null;
            }
            ((WebView) jl2Var4.f).setBackgroundColor(hj0.a(this, R.color.background));
            jl2 jl2Var5 = this.q0;
            if (jl2Var5 == null) {
                xv1.q("binding");
                throw null;
            }
            ((WebView) jl2Var5.f).setFocusable(true);
            jl2 jl2Var6 = this.q0;
            if (jl2Var6 == null) {
                xv1.q("binding");
                throw null;
            }
            ((WebView) jl2Var6.f).setFocusableInTouchMode(true);
            boolean zC = c96.c(this);
            this.u0 = zC;
            if (zC) {
                jl2 jl2Var7 = this.q0;
                if (jl2Var7 == null) {
                    xv1.q("binding");
                    throw null;
                }
                MaterialToolbar materialToolbar = (MaterialToolbar) jl2Var7.e;
                materialToolbar.post(new my3(this, materialToolbar, 1));
                jl2 jl2Var8 = this.q0;
                if (jl2Var8 == null) {
                    xv1.q("binding");
                    throw null;
                }
                ((WebView) jl2Var8.f).requestFocus();
            }
            jl2 jl2Var9 = this.q0;
            if (jl2Var9 == null) {
                xv1.q("binding");
                throw null;
            }
            String userAgentString = ((WebView) jl2Var9.f).getSettings().getUserAgentString();
            if (userAgentString == null) {
                userAgentString = "";
            }
            this.s0 = userAgentString;
            String lowerCase = c24.j0(g62.b(this), '-').toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            StringBuilder sb = new StringBuilder();
            int length = lowerCase.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = lowerCase.charAt(i2);
                if ('a' <= cCharAt && cCharAt < '{') {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            xv1.e(string, "toString(...)");
            String strM0 = c24.m0(2, string);
            if (strM0.length() == 0) {
                strM0 = TranslateLanguage.ENGLISH;
            }
            this.t0 = strM0;
            jl2 jl2Var10 = this.q0;
            if (jl2Var10 == null) {
                xv1.q("binding");
                throw null;
            }
            ((WebView) jl2Var10.f).setWebViewClient(new p6(this, 2));
            jl2 jl2Var11 = this.q0;
            if (jl2Var11 == null) {
                xv1.q("binding");
                throw null;
            }
            ((WebView) jl2Var11.f).setDownloadListener(new f6(this, 2));
            jl2 jl2Var12 = this.q0;
            if (jl2Var12 == null) {
                xv1.q("binding");
                throw null;
            }
            final int i3 = 1;
            ((MaterialButton) jl2Var12.d).setOnClickListener(new View.OnClickListener(this) { // from class: q44
                public final /* synthetic */ SupportActivity S;

                {
                    this.S = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    SupportActivity supportActivity = this.S;
                    switch (i4) {
                        case 0:
                            int i5 = SupportActivity.v0;
                            supportActivity.finish();
                            break;
                        default:
                            int i6 = SupportActivity.v0;
                            supportActivity.x();
                            break;
                    }
                }
            });
            i().a(this, new p(this, 16));
            if (bundle == null) {
                x();
                return;
            }
            jl2 jl2Var13 = this.q0;
            if (jl2Var13 == null) {
                xv1.q("binding");
                throw null;
            }
            ((WebView) jl2Var13.f).restoreState(bundle);
        } catch (RuntimeException unused) {
            Uri uri = Uri.parse(z());
            xv1.e(uri, "parse(...)");
            y(uri);
            finish();
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        jl2 jl2Var = this.q0;
        if (jl2Var == null) {
            xv1.q("binding");
            throw null;
        }
        ViewParent parent = ((WebView) jl2Var.f).getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            jl2 jl2Var2 = this.q0;
            if (jl2Var2 == null) {
                xv1.q("binding");
                throw null;
            }
            viewGroup.removeView((WebView) jl2Var2.f);
        }
        jl2 jl2Var3 = this.q0;
        if (jl2Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        ((WebView) jl2Var3.f).destroy();
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        jl2 jl2Var = this.q0;
        if (jl2Var != null) {
            ((WebView) jl2Var.f).onPause();
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        jl2 jl2Var = this.q0;
        if (jl2Var != null) {
            ((WebView) jl2Var.f).onResume();
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    @Override // defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        xv1.f(bundle, "outState");
        super.onSaveInstanceState(bundle);
        jl2 jl2Var = this.q0;
        if (jl2Var != null) {
            ((WebView) jl2Var.f).saveState(bundle);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void x() {
        this.r0 = false;
        jl2 jl2Var = this.q0;
        if (jl2Var == null) {
            xv1.q("binding");
            throw null;
        }
        ((LinearLayout) jl2Var.b).setVisibility(8);
        jl2 jl2Var2 = this.q0;
        if (jl2Var2 != null) {
            ((WebView) jl2Var2.f).loadUrl(z());
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void y(Uri uri) {
        Object objA;
        try {
            startActivity(new Intent("android.intent.action.VIEW", uri).addFlags(268435456));
            objA = pu4.a;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (em3.a(objA) != null) {
            df6.o(this, R.string.support_no_browser, false);
        }
    }

    public final String z() {
        Locale locale = getResources().getConfiguration().getLocales().get(0);
        String language = locale.getLanguage();
        if (language != null) {
            int iHashCode = language.hashCode();
            if (iHashCode != 3365) {
                if (iHashCode != 3374) {
                    if (iHashCode != 3521) {
                        if (iHashCode == 3886 && language.equals(TranslateLanguage.CHINESE)) {
                            language = (k24.n(locale.getCountry(), "TW") || k24.n(locale.getCountry(), "HK") || xv1.a(locale.getScript(), "Hant")) ? "zh-TW" : "zh-CN";
                        }
                    } else if (language.equals(TranslateLanguage.NORWEGIAN)) {
                        language = "nb";
                    }
                } else if (language.equals("iw")) {
                    language = TranslateLanguage.HEBREW;
                }
            } else if (language.equals("in")) {
                language = TranslateLanguage.INDONESIAN;
            }
        }
        return t00.z("https://clipbox.mov/support?lang=", Uri.encode(language));
    }
}
