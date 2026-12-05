package org.clipbox.player.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.as3;
import defpackage.bc6;
import defpackage.c24;
import defpackage.c96;
import defpackage.g;
import defpackage.g62;
import defpackage.gv0;
import defpackage.h;
import defpackage.i;
import defpackage.ix3;
import defpackage.j;
import defpackage.j9;
import defpackage.k;
import defpackage.n;
import defpackage.o;
import defpackage.o56;
import defpackage.p;
import defpackage.pa;
import defpackage.r;
import defpackage.s;
import defpackage.s66;
import defpackage.u4;
import defpackage.u80;
import defpackage.x86;
import defpackage.xv1;
import defpackage.z16;
import defpackage.zc;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.AboutActivity;
import org.clipbox.player.ui.AttributionsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AboutActivity extends zc {
    public static final /* synthetic */ int q0 = 0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, AboutActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 0));
        super.attachBaseContext(g62.h(context));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r4.requestFocus() != false) goto L27;
     */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            defpackage.xv1.f(r9, r0)
            int r0 = r9.getAction()
            if (r0 != 0) goto L7e
            boolean r0 = defpackage.c96.c(r8)
            if (r0 == 0) goto L7e
            r0 = 2131361806(0x7f0a000e, float:1.8343375E38)
            android.view.View r0 = r8.findViewById(r0)
            int r1 = r9.getKeyCode()
            r2 = 19
            r3 = 1
            if (r1 != r2) goto L2a
            boolean r1 = defpackage.xn4.a
            boolean r1 = defpackage.xn4.z(r8, r0)
            if (r1 == 0) goto L2a
            goto L7d
        L2a:
            int r1 = r9.getKeyCode()
            r2 = 20
            if (r1 != r2) goto L7e
            boolean r1 = defpackage.xn4.a
            android.view.View r1 = r8.getCurrentFocus()
            boolean r1 = defpackage.xn4.o(r1, r0)
            if (r1 == 0) goto L7e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.view.Window r2 = r8.getWindow()
            android.view.View r2 = r2.getDecorView()
            r4 = 130(0x82, float:1.82E-43)
            r5 = 0
            r2.addFocusables(r1, r4, r5)
            int r2 = r1.size()
        L55:
            if (r5 >= r2) goto L6f
            java.lang.Object r4 = r1.get(r5)
            int r5 = r5 + 1
            r6 = r4
            android.view.View r6 = (android.view.View) r6
            boolean r7 = r6.isShown()
            if (r7 == 0) goto L55
            boolean r7 = defpackage.xn4.a
            boolean r6 = defpackage.xn4.o(r6, r0)
            if (r6 != 0) goto L55
            goto L70
        L6f:
            r4 = 0
        L70:
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L7e
            r4.setFocusableInTouchMode(r3)
            boolean r0 = r4.requestFocus()
            if (r0 == 0) goto L7e
        L7d:
            return r3
        L7e:
            boolean r9 = super.dispatchKeyEvent(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.AboutActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01f0 A[PHI: r5
  0x01f0: PHI (r5v6 int) = (r5v5 int), (r5v7 int), (r5v8 int) binds: [B:11:0x004b, B:13:0x0056, B:51:0x01ef] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final int i = 0;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_about, (ViewGroup) null, false);
        int i2 = R.id.aboutToolbar;
        MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.aboutToolbar, viewInflate);
        if (materialToolbar != null) {
            i2 = R.id.appVersion;
            TextView textView = (TextView) bc6.a(R.id.appVersion, viewInflate);
            if (textView != null) {
                i2 = R.id.changelogScroll;
                ScrollView scrollView = (ScrollView) bc6.a(R.id.changelogScroll, viewInflate);
                if (scrollView != null) {
                    i2 = R.id.changelogScrollIndicator;
                    if (((ImageView) bc6.a(R.id.changelogScrollIndicator, viewInflate)) != null) {
                        int i3 = R.id.changelogText;
                        TextView textView2 = (TextView) bc6.a(R.id.changelogText, viewInflate);
                        if (textView2 != null) {
                            i3 = R.id.mainScroll;
                            if (((ScrollView) bc6.a(R.id.mainScroll, viewInflate)) == null) {
                                i2 = i3;
                            } else if (((ImageView) bc6.a(R.id.mainScrollIndicator, viewInflate)) != null) {
                                LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.readFullDisclaimer, viewInflate);
                                if (linearLayout == null) {
                                    i2 = R.id.readFullDisclaimer;
                                } else if (((LinearLayout) bc6.a(R.id.rowAttributions, viewInflate)) != null) {
                                    int i4 = R.id.rowPrivacy;
                                    LinearLayout linearLayout2 = (LinearLayout) bc6.a(R.id.rowPrivacy, viewInflate);
                                    if (linearLayout2 != null) {
                                        i4 = R.id.rowTerms;
                                        LinearLayout linearLayout3 = (LinearLayout) bc6.a(R.id.rowTerms, viewInflate);
                                        if (linearLayout3 != null) {
                                            i4 = R.id.socialsRow;
                                            LinearLayout linearLayout4 = (LinearLayout) bc6.a(R.id.socialsRow, viewInflate);
                                            if (linearLayout4 != null) {
                                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                                                final u4 u4Var = new u4(coordinatorLayout, materialToolbar, textView, scrollView, textView2, linearLayout, linearLayout2, linearLayout3, linearLayout4);
                                                setContentView(coordinatorLayout);
                                                gv0.p(this);
                                                coordinatorLayout.post(new g(u4Var, this, i));
                                                pa.a(this);
                                                try {
                                                    InputStream inputStreamOpen = getAssets().open("changelog.md");
                                                    xv1.e(inputStreamOpen, "open(...)");
                                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, u80.a), 8192);
                                                    try {
                                                        String strC = x86.c(bufferedReader);
                                                        bufferedReader.close();
                                                        String string = c24.p0(as3.j(as3.f(c24.M(strC), o.S), "\n", null, 62)).toString();
                                                        if (!c24.J(string)) {
                                                            textView2.setText(string);
                                                        }
                                                    } catch (Throwable th) {
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th2) {
                                                            s66.a(bufferedReader, th);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    o56.a(th3);
                                                }
                                                v(u4Var.b);
                                                z16 z16VarM = m();
                                                final int i5 = 1;
                                                if (z16VarM != null) {
                                                    z16VarM.n(true);
                                                }
                                                z16 z16VarM2 = m();
                                                if (z16VarM2 != null) {
                                                    z16VarM2.o();
                                                }
                                                i().a(this, new p(this, i));
                                                u4Var.c.setText(getString(R.string.about_version_fmt, "1.6.3.2", 1632));
                                                List list = ix3.a;
                                                ix3.a((LinearLayout) u4Var.h);
                                                scrollView.setOnTouchListener(new k(0));
                                                findViewById(R.id.rowAttributions).setOnClickListener(new View.OnClickListener(this) { // from class: l
                                                    public final /* synthetic */ AboutActivity S;

                                                    {
                                                        this.S = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        Object objA;
                                                        int i6 = i;
                                                        AboutActivity aboutActivity = this.S;
                                                        switch (i6) {
                                                            case 0:
                                                                int i7 = AboutActivity.q0;
                                                                f74 f74Var = pa.a;
                                                                pa.f(aboutActivity, new Intent(aboutActivity, (Class<?>) AttributionsActivity.class));
                                                                break;
                                                            case 1:
                                                                int i8 = AboutActivity.q0;
                                                                xv1.f(aboutActivity, "this$0");
                                                                aboutActivity.w(R.string.about_disclaimer_title, R.string.about_disclaimer_long);
                                                                break;
                                                            case 2:
                                                                int i9 = AboutActivity.q0;
                                                                xv1.f(aboutActivity, "this$0");
                                                                aboutActivity.w(R.string.about_terms_title, R.string.terms_full);
                                                                break;
                                                            default:
                                                                int i10 = AboutActivity.q0;
                                                                try {
                                                                    aboutActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://clipbox.mov/privacy")));
                                                                    objA = pu4.a;
                                                                } catch (Throwable th4) {
                                                                    objA = o56.a(th4);
                                                                }
                                                                if (em3.a(objA) != null) {
                                                                    df6.o(aboutActivity, R.string.error_no_browser, false);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                ((LinearLayout) u4Var.e).setOnClickListener(new View.OnClickListener(this) { // from class: l
                                                    public final /* synthetic */ AboutActivity S;

                                                    {
                                                        this.S = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        Object objA;
                                                        int i6 = i5;
                                                        AboutActivity aboutActivity = this.S;
                                                        switch (i6) {
                                                            case 0:
                                                                int i7 = AboutActivity.q0;
                                                                f74 f74Var = pa.a;
                                                                pa.f(aboutActivity, new Intent(aboutActivity, (Class<?>) AttributionsActivity.class));
                                                                break;
                                                            case 1:
                                                                int i8 = AboutActivity.q0;
                                                                xv1.f(aboutActivity, "this$0");
                                                                aboutActivity.w(R.string.about_disclaimer_title, R.string.about_disclaimer_long);
                                                                break;
                                                            case 2:
                                                                int i9 = AboutActivity.q0;
                                                                xv1.f(aboutActivity, "this$0");
                                                                aboutActivity.w(R.string.about_terms_title, R.string.terms_full);
                                                                break;
                                                            default:
                                                                int i10 = AboutActivity.q0;
                                                                try {
                                                                    aboutActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://clipbox.mov/privacy")));
                                                                    objA = pu4.a;
                                                                } catch (Throwable th4) {
                                                                    objA = o56.a(th4);
                                                                }
                                                                if (em3.a(objA) != null) {
                                                                    df6.o(aboutActivity, R.string.error_no_browser, false);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                final int i6 = 2;
                                                ((LinearLayout) u4Var.g).setOnClickListener(new View.OnClickListener(this) { // from class: l
                                                    public final /* synthetic */ AboutActivity S;

                                                    {
                                                        this.S = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        Object objA;
                                                        int i7 = i6;
                                                        AboutActivity aboutActivity = this.S;
                                                        switch (i7) {
                                                            case 0:
                                                                int i8 = AboutActivity.q0;
                                                                f74 f74Var = pa.a;
                                                                pa.f(aboutActivity, new Intent(aboutActivity, (Class<?>) AttributionsActivity.class));
                                                                break;
                                                            case 1:
                                                                int i9 = AboutActivity.q0;
                                                                xv1.f(aboutActivity, "this$0");
                                                                aboutActivity.w(R.string.about_disclaimer_title, R.string.about_disclaimer_long);
                                                                break;
                                                            case 2:
                                                                int i10 = AboutActivity.q0;
                                                                xv1.f(aboutActivity, "this$0");
                                                                aboutActivity.w(R.string.about_terms_title, R.string.terms_full);
                                                                break;
                                                            default:
                                                                int i11 = AboutActivity.q0;
                                                                try {
                                                                    aboutActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://clipbox.mov/privacy")));
                                                                    objA = pu4.a;
                                                                } catch (Throwable th4) {
                                                                    objA = o56.a(th4);
                                                                }
                                                                if (em3.a(objA) != null) {
                                                                    df6.o(aboutActivity, R.string.error_no_browser, false);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                final int i7 = 3;
                                                ((LinearLayout) u4Var.f).setOnClickListener(new View.OnClickListener(this) { // from class: l
                                                    public final /* synthetic */ AboutActivity S;

                                                    {
                                                        this.S = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        Object objA;
                                                        int i8 = i7;
                                                        AboutActivity aboutActivity = this.S;
                                                        switch (i8) {
                                                            case 0:
                                                                int i9 = AboutActivity.q0;
                                                                f74 f74Var = pa.a;
                                                                pa.f(aboutActivity, new Intent(aboutActivity, (Class<?>) AttributionsActivity.class));
                                                                break;
                                                            case 1:
                                                                int i10 = AboutActivity.q0;
                                                                xv1.f(aboutActivity, "this$0");
                                                                aboutActivity.w(R.string.about_disclaimer_title, R.string.about_disclaimer_long);
                                                                break;
                                                            case 2:
                                                                int i11 = AboutActivity.q0;
                                                                xv1.f(aboutActivity, "this$0");
                                                                aboutActivity.w(R.string.about_terms_title, R.string.terms_full);
                                                                break;
                                                            default:
                                                                int i12 = AboutActivity.q0;
                                                                try {
                                                                    aboutActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://clipbox.mov/privacy")));
                                                                    objA = pu4.a;
                                                                } catch (Throwable th4) {
                                                                    objA = o56.a(th4);
                                                                }
                                                                if (em3.a(objA) != null) {
                                                                    df6.o(aboutActivity, R.string.error_no_browser, false);
                                                                }
                                                                break;
                                                        }
                                                    }
                                                });
                                                final boolean zC = c96.c(this);
                                                ImageView imageView = (ImageView) findViewById(R.id.changelogScrollIndicator);
                                                imageView.setOnClickListener(new View.OnClickListener() { // from class: m
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        int i8 = AboutActivity.q0;
                                                        u4 u4Var2 = u4Var;
                                                        xv1.f(u4Var2, "$binding");
                                                        ScrollView scrollView2 = (ScrollView) u4Var2.d;
                                                        if (!zC || scrollView2.canScrollVertically(1)) {
                                                            scrollView2.smoothScrollBy(0, scrollView2.getHeight());
                                                        } else {
                                                            scrollView2.smoothScrollTo(0, 0);
                                                        }
                                                    }
                                                });
                                                r rVar = new r(i, u4Var, imageView, zC);
                                                scrollView.setOnScrollChangeListener(new j(rVar, i5));
                                                scrollView.getViewTreeObserver().addOnGlobalLayoutListener(new h(rVar, i));
                                                ScrollView scrollView2 = (ScrollView) findViewById(R.id.mainScroll);
                                                ImageView imageView2 = (ImageView) findViewById(R.id.mainScrollIndicator);
                                                imageView2.setOnClickListener(new i(scrollView2, 0));
                                                s sVar = new s(scrollView2, imageView2, i);
                                                scrollView2.setOnScrollChangeListener(new j(sVar, i));
                                                scrollView2.getViewTreeObserver().addOnGlobalLayoutListener(new h(sVar, i5));
                                                return;
                                            }
                                        }
                                    }
                                    i2 = i4;
                                } else {
                                    i3 = R.id.rowAttributions;
                                    i2 = i3;
                                }
                            } else {
                                i2 = R.id.mainScrollIndicator;
                            }
                        } else {
                            i2 = i3;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    @Override // defpackage.zc
    public final boolean u() {
        pa.d(this);
        return true;
    }

    public final void w(int i, int i2) {
        float f = getResources().getDisplayMetrics().density;
        TextView textView = new TextView(this);
        textView.setText(i2);
        textView.setTextSize(13.0f);
        textView.setTextColor(textView.getResources().getColor(R.color.text_secondary, getTheme()));
        textView.setLineSpacing(0.0f, 1.3f);
        int i3 = (int) (24 * f);
        int i4 = (int) (8 * f);
        textView.setPadding(i3, i4, i3, i4);
        textView.setTextIsSelectable(true);
        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(textView);
        int i5 = gv0.a;
        gv0.a(scrollView);
        j9 j9Var = new j9(this);
        j9Var.l(i);
        gv0.g(j9Var.setView(scrollView).setPositiveButton(android.R.string.ok, null).m());
    }
}
