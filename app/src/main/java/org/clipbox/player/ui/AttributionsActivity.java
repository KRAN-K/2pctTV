package org.clipbox.player.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.bc6;
import defpackage.d3;
import defpackage.dm3;
import defpackage.g62;
import defpackage.gv0;
import defpackage.j9;
import defpackage.n;
import defpackage.o56;
import defpackage.p;
import defpackage.pa;
import defpackage.s66;
import defpackage.u80;
import defpackage.w4;
import defpackage.x86;
import defpackage.xv1;
import defpackage.zc;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.AttributionsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AttributionsActivity extends zc {
    public static final /* synthetic */ int q0 = 0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, AttributionsActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 2));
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
            r0 = 2131361924(0x7f0a0084, float:1.8343614E38)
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
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.AttributionsActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_attributions, (ViewGroup) null, false);
        int i = R.id.attributionsScroll;
        if (((NestedScrollView) bc6.a(R.id.attributionsScroll, viewInflate)) != null) {
            i = R.id.attributionsToolbar;
            MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.attributionsToolbar, viewInflate);
            if (materialToolbar != null) {
                i = R.id.rowLicenseApache;
                LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.rowLicenseApache, viewInflate);
                if (linearLayout != null) {
                    i = R.id.rowLicenseBsd;
                    LinearLayout linearLayout2 = (LinearLayout) bc6.a(R.id.rowLicenseBsd, viewInflate);
                    if (linearLayout2 != null) {
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                        w4 w4Var = new w4(coordinatorLayout, materialToolbar, linearLayout, linearLayout2);
                        setContentView(coordinatorLayout);
                        gv0.p(this);
                        coordinatorLayout.post(new d3(w4Var, 7));
                        pa.a(this);
                        final int i2 = 0;
                        materialToolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: ri
                            public final /* synthetic */ AttributionsActivity S;

                            {
                                this.S = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i3 = i2;
                                AttributionsActivity attributionsActivity = this.S;
                                switch (i3) {
                                    case 0:
                                        int i4 = AttributionsActivity.q0;
                                        pa.d(attributionsActivity);
                                        break;
                                    case 1:
                                        int i5 = AttributionsActivity.q0;
                                        xv1.f(attributionsActivity, "this$0");
                                        attributionsActivity.w("licenses/apache2.txt", "Apache License 2.0");
                                        break;
                                    default:
                                        int i6 = AttributionsActivity.q0;
                                        xv1.f(attributionsActivity, "this$0");
                                        attributionsActivity.w("licenses/bsd3.txt", "BSD 3-Clause License");
                                        break;
                                }
                            }
                        });
                        i().a(this, new p(this, 2));
                        final int i3 = 1;
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ri
                            public final /* synthetic */ AttributionsActivity S;

                            {
                                this.S = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i4 = i3;
                                AttributionsActivity attributionsActivity = this.S;
                                switch (i4) {
                                    case 0:
                                        int i5 = AttributionsActivity.q0;
                                        pa.d(attributionsActivity);
                                        break;
                                    case 1:
                                        int i6 = AttributionsActivity.q0;
                                        xv1.f(attributionsActivity, "this$0");
                                        attributionsActivity.w("licenses/apache2.txt", "Apache License 2.0");
                                        break;
                                    default:
                                        int i7 = AttributionsActivity.q0;
                                        xv1.f(attributionsActivity, "this$0");
                                        attributionsActivity.w("licenses/bsd3.txt", "BSD 3-Clause License");
                                        break;
                                }
                            }
                        });
                        final int i4 = 2;
                        linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: ri
                            public final /* synthetic */ AttributionsActivity S;

                            {
                                this.S = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i5 = i4;
                                AttributionsActivity attributionsActivity = this.S;
                                switch (i5) {
                                    case 0:
                                        int i6 = AttributionsActivity.q0;
                                        pa.d(attributionsActivity);
                                        break;
                                    case 1:
                                        int i7 = AttributionsActivity.q0;
                                        xv1.f(attributionsActivity, "this$0");
                                        attributionsActivity.w("licenses/apache2.txt", "Apache License 2.0");
                                        break;
                                    default:
                                        int i8 = AttributionsActivity.q0;
                                        xv1.f(attributionsActivity, "this$0");
                                        attributionsActivity.w("licenses/bsd3.txt", "BSD 3-Clause License");
                                        break;
                                }
                            }
                        });
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    public final void w(String str, String str2) {
        Object objA;
        try {
            InputStream inputStreamOpen = getAssets().open(str);
            xv1.e(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, u80.a), 8192);
            try {
                objA = x86.c(bufferedReader);
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        Object string = getString(R.string.attr_license_unavailable);
        xv1.e(string, "getString(...)");
        if (objA instanceof dm3) {
            objA = string;
        }
        ScrollView scrollView = new ScrollView(this);
        TextView textView = new TextView(this);
        textView.setText((String) objA);
        textView.setTextSize(12.0f);
        textView.setTextColor(-3355444);
        textView.setTypeface(Typeface.MONOSPACE);
        int i = (int) (textView.getResources().getDisplayMetrics().density * 16);
        textView.setPadding(i, i, i, i);
        textView.setTextIsSelectable(true);
        scrollView.addView(textView);
        new j9(this).setTitle(str2).setView(scrollView).setPositiveButton(android.R.string.ok, null).m();
    }
}
