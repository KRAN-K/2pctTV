package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.bc6;
import defpackage.c24;
import defpackage.c92;
import defpackage.g5;
import defpackage.g62;
import defpackage.gv0;
import defpackage.j73;
import defpackage.l46;
import defpackage.n;
import defpackage.n3;
import defpackage.p;
import defpackage.pa;
import defpackage.pi3;
import defpackage.pi5;
import defpackage.qj0;
import defpackage.t46;
import defpackage.xv1;
import defpackage.y2;
import defpackage.z16;
import defpackage.zc;
import java.util.List;
import java.util.regex.Pattern;
import org.clipbox.player.R;
import org.clipbox.player.ui.RegisterActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class RegisterActivity extends zc {
    public static final /* synthetic */ int u0 = 0;
    public g5 q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, RegisterActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 18));
        super.attachBaseContext(g62.h(context));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
    
        if (r1.requestFocus() != false) goto L28;
     */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r10) {
        /*
            r9 = this;
            java.lang.String r0 = "event"
            defpackage.xv1.f(r10, r0)
            int r0 = r10.getAction()
            if (r0 != 0) goto L83
            boolean r0 = defpackage.c96.c(r9)
            if (r0 == 0) goto L83
            g5 r0 = r9.q0
            r1 = 0
            if (r0 == 0) goto L7d
            com.google.android.material.appbar.MaterialToolbar r0 = r0.l
            int r2 = r10.getKeyCode()
            r3 = 19
            r4 = 1
            if (r2 != r3) goto L2a
            boolean r2 = defpackage.xn4.a
            boolean r2 = defpackage.xn4.z(r9, r0)
            if (r2 == 0) goto L2a
            goto L7c
        L2a:
            int r2 = r10.getKeyCode()
            r3 = 20
            if (r2 != r3) goto L83
            boolean r2 = defpackage.xn4.a
            android.view.View r2 = r9.getCurrentFocus()
            boolean r2 = defpackage.xn4.o(r2, r0)
            if (r2 == 0) goto L83
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            android.view.Window r3 = r9.getWindow()
            android.view.View r3 = r3.getDecorView()
            r5 = 130(0x82, float:1.82E-43)
            r6 = 0
            r3.addFocusables(r2, r5, r6)
            int r3 = r2.size()
        L55:
            if (r6 >= r3) goto L6f
            java.lang.Object r5 = r2.get(r6)
            int r6 = r6 + 1
            r7 = r5
            android.view.View r7 = (android.view.View) r7
            boolean r8 = r7.isShown()
            if (r8 == 0) goto L55
            boolean r8 = defpackage.xn4.a
            boolean r7 = defpackage.xn4.o(r7, r0)
            if (r7 != 0) goto L55
            r1 = r5
        L6f:
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L83
            r1.setFocusableInTouchMode(r4)
            boolean r0 = r1.requestFocus()
            if (r0 == 0) goto L83
        L7c:
            return r4
        L7d:
            java.lang.String r10 = "binding"
            defpackage.xv1.q(r10)
            throw r1
        L83:
            boolean r10 = super.dispatchKeyEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.RegisterActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_register, (ViewGroup) null, false);
        int i = R.id.confirmPasswordInput;
        EditText editText = (EditText) bc6.a(R.id.confirmPasswordInput, viewInflate);
        if (editText != null) {
            i = R.id.confirmPasswordToggle;
            ImageView imageView = (ImageView) bc6.a(R.id.confirmPasswordToggle, viewInflate);
            if (imageView != null) {
                i = R.id.errorText;
                TextView textView = (TextView) bc6.a(R.id.errorText, viewInflate);
                if (textView != null) {
                    i = R.id.goLoginLink;
                    TextView textView2 = (TextView) bc6.a(R.id.goLoginLink, viewInflate);
                    if (textView2 != null) {
                        i = R.id.passwordInput;
                        EditText editText2 = (EditText) bc6.a(R.id.passwordInput, viewInflate);
                        if (editText2 != null) {
                            i = R.id.passwordToggle;
                            ImageView imageView2 = (ImageView) bc6.a(R.id.passwordToggle, viewInflate);
                            if (imageView2 != null) {
                                i = R.id.registerButton;
                                LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.registerButton, viewInflate);
                                if (linearLayout != null) {
                                    i = R.id.registerLabel;
                                    TextView textView3 = (TextView) bc6.a(R.id.registerLabel, viewInflate);
                                    if (textView3 != null) {
                                        i = R.id.registerProgress;
                                        ProgressBar progressBar = (ProgressBar) bc6.a(R.id.registerProgress, viewInflate);
                                        if (progressBar != null) {
                                            i = R.id.termsNotice;
                                            TextView textView4 = (TextView) bc6.a(R.id.termsNotice, viewInflate);
                                            if (textView4 != null) {
                                                i = R.id.toolbar;
                                                MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.toolbar, viewInflate);
                                                if (materialToolbar != null) {
                                                    i = R.id.usernameInput;
                                                    EditText editText3 = (EditText) bc6.a(R.id.usernameInput, viewInflate);
                                                    if (editText3 != null) {
                                                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                                                        this.q0 = new g5(coordinatorLayout, editText, imageView, textView, textView2, editText2, imageView2, linearLayout, textView3, progressBar, textView4, materialToolbar, editText3);
                                                        setContentView(coordinatorLayout);
                                                        gv0.p(this);
                                                        g5 g5Var = this.q0;
                                                        if (g5Var == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        g5Var.a.post(new j73(this, 4));
                                                        pa.a(this);
                                                        g5 g5Var2 = this.q0;
                                                        if (g5Var2 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        v(g5Var2.l);
                                                        z16 z16VarM = m();
                                                        if (z16VarM != null) {
                                                            z16VarM.n(true);
                                                        }
                                                        g5 g5Var3 = this.q0;
                                                        if (g5Var3 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        final int i2 = 0;
                                                        g5Var3.l.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: oi3
                                                            public final /* synthetic */ RegisterActivity S;

                                                            {
                                                                this.S = this;
                                                            }

                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view) {
                                                                int i3 = i2;
                                                                RegisterActivity registerActivity = this.S;
                                                                switch (i3) {
                                                                    case 0:
                                                                        int i4 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 1:
                                                                        int i5 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.w();
                                                                        return;
                                                                    case 2:
                                                                        int i6 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 3:
                                                                        int i7 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.s0 = !registerActivity.s0;
                                                                        g5 g5Var4 = registerActivity.q0;
                                                                        if (g5Var4 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText4 = g5Var4.f;
                                                                        xv1.e(editText4, "passwordInput");
                                                                        int selectionEnd = editText4.getSelectionEnd();
                                                                        if (registerActivity.s0) {
                                                                            editText4.setInputType(145);
                                                                            g5 g5Var5 = registerActivity.q0;
                                                                            if (g5Var5 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var5.g.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var6 = registerActivity.q0;
                                                                            if (g5Var6 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var6.g.setAlpha(0.9f);
                                                                        } else {
                                                                            editText4.setInputType(129);
                                                                            g5 g5Var7 = registerActivity.q0;
                                                                            if (g5Var7 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var7.g.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var8 = registerActivity.q0;
                                                                            if (g5Var8 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var8.g.setAlpha(0.45f);
                                                                        }
                                                                        int length = editText4.getText().length();
                                                                        if (selectionEnd > length) {
                                                                            selectionEnd = length;
                                                                        }
                                                                        editText4.setSelection(selectionEnd);
                                                                        return;
                                                                    case 4:
                                                                        int i8 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.t0 = !registerActivity.t0;
                                                                        g5 g5Var9 = registerActivity.q0;
                                                                        if (g5Var9 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText5 = g5Var9.b;
                                                                        xv1.e(editText5, "confirmPasswordInput");
                                                                        int selectionEnd2 = editText5.getSelectionEnd();
                                                                        if (registerActivity.t0) {
                                                                            editText5.setInputType(145);
                                                                            g5 g5Var10 = registerActivity.q0;
                                                                            if (g5Var10 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var10.c.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var11 = registerActivity.q0;
                                                                            if (g5Var11 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var11.c.setAlpha(0.9f);
                                                                        } else {
                                                                            editText5.setInputType(129);
                                                                            g5 g5Var12 = registerActivity.q0;
                                                                            if (g5Var12 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var12.c.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var13 = registerActivity.q0;
                                                                            if (g5Var13 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var13.c.setAlpha(0.45f);
                                                                        }
                                                                        int length2 = editText5.getText().length();
                                                                        if (selectionEnd2 > length2) {
                                                                            selectionEnd2 = length2;
                                                                        }
                                                                        editText5.setSelection(selectionEnd2);
                                                                        return;
                                                                    default:
                                                                        int i9 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.z();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        i().a(this, new p(this, 13));
                                                        g5 g5Var4 = this.q0;
                                                        if (g5Var4 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        final int i3 = 1;
                                                        g5Var4.h.setOnClickListener(new View.OnClickListener(this) { // from class: oi3
                                                            public final /* synthetic */ RegisterActivity S;

                                                            {
                                                                this.S = this;
                                                            }

                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view) {
                                                                int i4 = i3;
                                                                RegisterActivity registerActivity = this.S;
                                                                switch (i4) {
                                                                    case 0:
                                                                        int i5 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 1:
                                                                        int i6 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.w();
                                                                        return;
                                                                    case 2:
                                                                        int i7 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 3:
                                                                        int i8 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.s0 = !registerActivity.s0;
                                                                        g5 g5Var5 = registerActivity.q0;
                                                                        if (g5Var5 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText4 = g5Var5.f;
                                                                        xv1.e(editText4, "passwordInput");
                                                                        int selectionEnd = editText4.getSelectionEnd();
                                                                        if (registerActivity.s0) {
                                                                            editText4.setInputType(145);
                                                                            g5 g5Var6 = registerActivity.q0;
                                                                            if (g5Var6 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var6.g.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var7 = registerActivity.q0;
                                                                            if (g5Var7 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var7.g.setAlpha(0.9f);
                                                                        } else {
                                                                            editText4.setInputType(129);
                                                                            g5 g5Var8 = registerActivity.q0;
                                                                            if (g5Var8 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var8.g.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var9 = registerActivity.q0;
                                                                            if (g5Var9 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var9.g.setAlpha(0.45f);
                                                                        }
                                                                        int length = editText4.getText().length();
                                                                        if (selectionEnd > length) {
                                                                            selectionEnd = length;
                                                                        }
                                                                        editText4.setSelection(selectionEnd);
                                                                        return;
                                                                    case 4:
                                                                        int i9 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.t0 = !registerActivity.t0;
                                                                        g5 g5Var10 = registerActivity.q0;
                                                                        if (g5Var10 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText5 = g5Var10.b;
                                                                        xv1.e(editText5, "confirmPasswordInput");
                                                                        int selectionEnd2 = editText5.getSelectionEnd();
                                                                        if (registerActivity.t0) {
                                                                            editText5.setInputType(145);
                                                                            g5 g5Var11 = registerActivity.q0;
                                                                            if (g5Var11 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var11.c.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var12 = registerActivity.q0;
                                                                            if (g5Var12 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var12.c.setAlpha(0.9f);
                                                                        } else {
                                                                            editText5.setInputType(129);
                                                                            g5 g5Var13 = registerActivity.q0;
                                                                            if (g5Var13 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var13.c.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var14 = registerActivity.q0;
                                                                            if (g5Var14 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var14.c.setAlpha(0.45f);
                                                                        }
                                                                        int length2 = editText5.getText().length();
                                                                        if (selectionEnd2 > length2) {
                                                                            selectionEnd2 = length2;
                                                                        }
                                                                        editText5.setSelection(selectionEnd2);
                                                                        return;
                                                                    default:
                                                                        int i10 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.z();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        g5 g5Var5 = this.q0;
                                                        if (g5Var5 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        final int i4 = 2;
                                                        g5Var5.e.setOnClickListener(new View.OnClickListener(this) { // from class: oi3
                                                            public final /* synthetic */ RegisterActivity S;

                                                            {
                                                                this.S = this;
                                                            }

                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view) {
                                                                int i5 = i4;
                                                                RegisterActivity registerActivity = this.S;
                                                                switch (i5) {
                                                                    case 0:
                                                                        int i6 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 1:
                                                                        int i7 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.w();
                                                                        return;
                                                                    case 2:
                                                                        int i8 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 3:
                                                                        int i9 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.s0 = !registerActivity.s0;
                                                                        g5 g5Var6 = registerActivity.q0;
                                                                        if (g5Var6 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText4 = g5Var6.f;
                                                                        xv1.e(editText4, "passwordInput");
                                                                        int selectionEnd = editText4.getSelectionEnd();
                                                                        if (registerActivity.s0) {
                                                                            editText4.setInputType(145);
                                                                            g5 g5Var7 = registerActivity.q0;
                                                                            if (g5Var7 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var7.g.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var8 = registerActivity.q0;
                                                                            if (g5Var8 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var8.g.setAlpha(0.9f);
                                                                        } else {
                                                                            editText4.setInputType(129);
                                                                            g5 g5Var9 = registerActivity.q0;
                                                                            if (g5Var9 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var9.g.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var10 = registerActivity.q0;
                                                                            if (g5Var10 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var10.g.setAlpha(0.45f);
                                                                        }
                                                                        int length = editText4.getText().length();
                                                                        if (selectionEnd > length) {
                                                                            selectionEnd = length;
                                                                        }
                                                                        editText4.setSelection(selectionEnd);
                                                                        return;
                                                                    case 4:
                                                                        int i10 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.t0 = !registerActivity.t0;
                                                                        g5 g5Var11 = registerActivity.q0;
                                                                        if (g5Var11 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText5 = g5Var11.b;
                                                                        xv1.e(editText5, "confirmPasswordInput");
                                                                        int selectionEnd2 = editText5.getSelectionEnd();
                                                                        if (registerActivity.t0) {
                                                                            editText5.setInputType(145);
                                                                            g5 g5Var12 = registerActivity.q0;
                                                                            if (g5Var12 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var12.c.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var13 = registerActivity.q0;
                                                                            if (g5Var13 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var13.c.setAlpha(0.9f);
                                                                        } else {
                                                                            editText5.setInputType(129);
                                                                            g5 g5Var14 = registerActivity.q0;
                                                                            if (g5Var14 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var14.c.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var15 = registerActivity.q0;
                                                                            if (g5Var15 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var15.c.setAlpha(0.45f);
                                                                        }
                                                                        int length2 = editText5.getText().length();
                                                                        if (selectionEnd2 > length2) {
                                                                            selectionEnd2 = length2;
                                                                        }
                                                                        editText5.setSelection(selectionEnd2);
                                                                        return;
                                                                    default:
                                                                        int i11 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.z();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        g5 g5Var6 = this.q0;
                                                        if (g5Var6 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        TextView textView5 = g5Var6.e;
                                                        String string = getString(R.string.account_go_login_action);
                                                        xv1.e(string, "getString(...)");
                                                        String string2 = textView5.getText().toString();
                                                        int iH = c24.H(string2, string, 0, false, 6);
                                                        if (iH >= 0) {
                                                            SpannableString spannableString = new SpannableString(string2);
                                                            int length = string.length() + iH;
                                                            spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(R.color.clipbox_red, getTheme())), iH, length, 33);
                                                            spannableString.setSpan(new StyleSpan(1), iH, length, 33);
                                                            spannableString.setSpan(new UnderlineSpan(), iH, length, 33);
                                                            textView5.setText(spannableString);
                                                        }
                                                        g5 g5Var7 = this.q0;
                                                        if (g5Var7 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        final int i5 = 3;
                                                        g5Var7.g.setOnClickListener(new View.OnClickListener(this) { // from class: oi3
                                                            public final /* synthetic */ RegisterActivity S;

                                                            {
                                                                this.S = this;
                                                            }

                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view) {
                                                                int i6 = i5;
                                                                RegisterActivity registerActivity = this.S;
                                                                switch (i6) {
                                                                    case 0:
                                                                        int i7 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 1:
                                                                        int i8 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.w();
                                                                        return;
                                                                    case 2:
                                                                        int i9 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 3:
                                                                        int i10 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.s0 = !registerActivity.s0;
                                                                        g5 g5Var8 = registerActivity.q0;
                                                                        if (g5Var8 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText4 = g5Var8.f;
                                                                        xv1.e(editText4, "passwordInput");
                                                                        int selectionEnd = editText4.getSelectionEnd();
                                                                        if (registerActivity.s0) {
                                                                            editText4.setInputType(145);
                                                                            g5 g5Var9 = registerActivity.q0;
                                                                            if (g5Var9 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var9.g.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var10 = registerActivity.q0;
                                                                            if (g5Var10 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var10.g.setAlpha(0.9f);
                                                                        } else {
                                                                            editText4.setInputType(129);
                                                                            g5 g5Var11 = registerActivity.q0;
                                                                            if (g5Var11 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var11.g.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var12 = registerActivity.q0;
                                                                            if (g5Var12 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var12.g.setAlpha(0.45f);
                                                                        }
                                                                        int length2 = editText4.getText().length();
                                                                        if (selectionEnd > length2) {
                                                                            selectionEnd = length2;
                                                                        }
                                                                        editText4.setSelection(selectionEnd);
                                                                        return;
                                                                    case 4:
                                                                        int i11 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.t0 = !registerActivity.t0;
                                                                        g5 g5Var13 = registerActivity.q0;
                                                                        if (g5Var13 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText5 = g5Var13.b;
                                                                        xv1.e(editText5, "confirmPasswordInput");
                                                                        int selectionEnd2 = editText5.getSelectionEnd();
                                                                        if (registerActivity.t0) {
                                                                            editText5.setInputType(145);
                                                                            g5 g5Var14 = registerActivity.q0;
                                                                            if (g5Var14 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var14.c.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var15 = registerActivity.q0;
                                                                            if (g5Var15 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var15.c.setAlpha(0.9f);
                                                                        } else {
                                                                            editText5.setInputType(129);
                                                                            g5 g5Var16 = registerActivity.q0;
                                                                            if (g5Var16 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var16.c.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var17 = registerActivity.q0;
                                                                            if (g5Var17 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var17.c.setAlpha(0.45f);
                                                                        }
                                                                        int length3 = editText5.getText().length();
                                                                        if (selectionEnd2 > length3) {
                                                                            selectionEnd2 = length3;
                                                                        }
                                                                        editText5.setSelection(selectionEnd2);
                                                                        return;
                                                                    default:
                                                                        int i12 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.z();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        g5 g5Var8 = this.q0;
                                                        if (g5Var8 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        final int i6 = 4;
                                                        g5Var8.c.setOnClickListener(new View.OnClickListener(this) { // from class: oi3
                                                            public final /* synthetic */ RegisterActivity S;

                                                            {
                                                                this.S = this;
                                                            }

                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view) {
                                                                int i7 = i6;
                                                                RegisterActivity registerActivity = this.S;
                                                                switch (i7) {
                                                                    case 0:
                                                                        int i8 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 1:
                                                                        int i9 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.w();
                                                                        return;
                                                                    case 2:
                                                                        int i10 = RegisterActivity.u0;
                                                                        pa.d(registerActivity);
                                                                        return;
                                                                    case 3:
                                                                        int i11 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.s0 = !registerActivity.s0;
                                                                        g5 g5Var9 = registerActivity.q0;
                                                                        if (g5Var9 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText4 = g5Var9.f;
                                                                        xv1.e(editText4, "passwordInput");
                                                                        int selectionEnd = editText4.getSelectionEnd();
                                                                        if (registerActivity.s0) {
                                                                            editText4.setInputType(145);
                                                                            g5 g5Var10 = registerActivity.q0;
                                                                            if (g5Var10 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var10.g.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var11 = registerActivity.q0;
                                                                            if (g5Var11 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var11.g.setAlpha(0.9f);
                                                                        } else {
                                                                            editText4.setInputType(129);
                                                                            g5 g5Var12 = registerActivity.q0;
                                                                            if (g5Var12 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var12.g.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var13 = registerActivity.q0;
                                                                            if (g5Var13 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var13.g.setAlpha(0.45f);
                                                                        }
                                                                        int length2 = editText4.getText().length();
                                                                        if (selectionEnd > length2) {
                                                                            selectionEnd = length2;
                                                                        }
                                                                        editText4.setSelection(selectionEnd);
                                                                        return;
                                                                    case 4:
                                                                        int i12 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.t0 = !registerActivity.t0;
                                                                        g5 g5Var14 = registerActivity.q0;
                                                                        if (g5Var14 == null) {
                                                                            xv1.q("binding");
                                                                            throw null;
                                                                        }
                                                                        EditText editText5 = g5Var14.b;
                                                                        xv1.e(editText5, "confirmPasswordInput");
                                                                        int selectionEnd2 = editText5.getSelectionEnd();
                                                                        if (registerActivity.t0) {
                                                                            editText5.setInputType(145);
                                                                            g5 g5Var15 = registerActivity.q0;
                                                                            if (g5Var15 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var15.c.setImageResource(R.drawable.ic_visibility);
                                                                            g5 g5Var16 = registerActivity.q0;
                                                                            if (g5Var16 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var16.c.setAlpha(0.9f);
                                                                        } else {
                                                                            editText5.setInputType(129);
                                                                            g5 g5Var17 = registerActivity.q0;
                                                                            if (g5Var17 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var17.c.setImageResource(R.drawable.ic_visibility_off);
                                                                            g5 g5Var18 = registerActivity.q0;
                                                                            if (g5Var18 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            g5Var18.c.setAlpha(0.45f);
                                                                        }
                                                                        int length3 = editText5.getText().length();
                                                                        if (selectionEnd2 > length3) {
                                                                            selectionEnd2 = length3;
                                                                        }
                                                                        editText5.setSelection(selectionEnd2);
                                                                        return;
                                                                    default:
                                                                        int i13 = RegisterActivity.u0;
                                                                        xv1.f(registerActivity, "this$0");
                                                                        registerActivity.z();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        g5 g5Var9 = this.q0;
                                                        if (g5Var9 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        g5Var9.b.setOnEditorActionListener(new y2(this, 5));
                                                        String string3 = getString(R.string.register_terms_notice);
                                                        xv1.e(string3, "getString(...)");
                                                        String string4 = getString(R.string.register_terms_link);
                                                        xv1.e(string4, "getString(...)");
                                                        int iH2 = c24.H(string3, string4, 0, false, 6);
                                                        if (iH2 < 0) {
                                                            g5 g5Var10 = this.q0;
                                                            if (g5Var10 == null) {
                                                                xv1.q("binding");
                                                                throw null;
                                                            }
                                                            g5Var10.k.setText(string3);
                                                            g5 g5Var11 = this.q0;
                                                            if (g5Var11 == null) {
                                                                xv1.q("binding");
                                                                throw null;
                                                            }
                                                            final int i7 = 5;
                                                            g5Var11.k.setOnClickListener(new View.OnClickListener(this) { // from class: oi3
                                                                public final /* synthetic */ RegisterActivity S;

                                                                {
                                                                    this.S = this;
                                                                }

                                                                @Override // android.view.View.OnClickListener
                                                                public final void onClick(View view) {
                                                                    int i8 = i7;
                                                                    RegisterActivity registerActivity = this.S;
                                                                    switch (i8) {
                                                                        case 0:
                                                                            int i9 = RegisterActivity.u0;
                                                                            pa.d(registerActivity);
                                                                            return;
                                                                        case 1:
                                                                            int i10 = RegisterActivity.u0;
                                                                            xv1.f(registerActivity, "this$0");
                                                                            registerActivity.w();
                                                                            return;
                                                                        case 2:
                                                                            int i11 = RegisterActivity.u0;
                                                                            pa.d(registerActivity);
                                                                            return;
                                                                        case 3:
                                                                            int i12 = RegisterActivity.u0;
                                                                            xv1.f(registerActivity, "this$0");
                                                                            registerActivity.s0 = !registerActivity.s0;
                                                                            g5 g5Var12 = registerActivity.q0;
                                                                            if (g5Var12 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            EditText editText4 = g5Var12.f;
                                                                            xv1.e(editText4, "passwordInput");
                                                                            int selectionEnd = editText4.getSelectionEnd();
                                                                            if (registerActivity.s0) {
                                                                                editText4.setInputType(145);
                                                                                g5 g5Var13 = registerActivity.q0;
                                                                                if (g5Var13 == null) {
                                                                                    xv1.q("binding");
                                                                                    throw null;
                                                                                }
                                                                                g5Var13.g.setImageResource(R.drawable.ic_visibility);
                                                                                g5 g5Var14 = registerActivity.q0;
                                                                                if (g5Var14 == null) {
                                                                                    xv1.q("binding");
                                                                                    throw null;
                                                                                }
                                                                                g5Var14.g.setAlpha(0.9f);
                                                                            } else {
                                                                                editText4.setInputType(129);
                                                                                g5 g5Var15 = registerActivity.q0;
                                                                                if (g5Var15 == null) {
                                                                                    xv1.q("binding");
                                                                                    throw null;
                                                                                }
                                                                                g5Var15.g.setImageResource(R.drawable.ic_visibility_off);
                                                                                g5 g5Var16 = registerActivity.q0;
                                                                                if (g5Var16 == null) {
                                                                                    xv1.q("binding");
                                                                                    throw null;
                                                                                }
                                                                                g5Var16.g.setAlpha(0.45f);
                                                                            }
                                                                            int length2 = editText4.getText().length();
                                                                            if (selectionEnd > length2) {
                                                                                selectionEnd = length2;
                                                                            }
                                                                            editText4.setSelection(selectionEnd);
                                                                            return;
                                                                        case 4:
                                                                            int i13 = RegisterActivity.u0;
                                                                            xv1.f(registerActivity, "this$0");
                                                                            registerActivity.t0 = !registerActivity.t0;
                                                                            g5 g5Var17 = registerActivity.q0;
                                                                            if (g5Var17 == null) {
                                                                                xv1.q("binding");
                                                                                throw null;
                                                                            }
                                                                            EditText editText5 = g5Var17.b;
                                                                            xv1.e(editText5, "confirmPasswordInput");
                                                                            int selectionEnd2 = editText5.getSelectionEnd();
                                                                            if (registerActivity.t0) {
                                                                                editText5.setInputType(145);
                                                                                g5 g5Var18 = registerActivity.q0;
                                                                                if (g5Var18 == null) {
                                                                                    xv1.q("binding");
                                                                                    throw null;
                                                                                }
                                                                                g5Var18.c.setImageResource(R.drawable.ic_visibility);
                                                                                g5 g5Var19 = registerActivity.q0;
                                                                                if (g5Var19 == null) {
                                                                                    xv1.q("binding");
                                                                                    throw null;
                                                                                }
                                                                                g5Var19.c.setAlpha(0.9f);
                                                                            } else {
                                                                                editText5.setInputType(129);
                                                                                g5 g5Var110 = registerActivity.q0;
                                                                                if (g5Var110 == null) {
                                                                                    xv1.q("binding");
                                                                                    throw null;
                                                                                }
                                                                                g5Var110.c.setImageResource(R.drawable.ic_visibility_off);
                                                                                g5 g5Var111 = registerActivity.q0;
                                                                                if (g5Var111 == null) {
                                                                                    xv1.q("binding");
                                                                                    throw null;
                                                                                }
                                                                                g5Var111.c.setAlpha(0.45f);
                                                                            }
                                                                            int length3 = editText5.getText().length();
                                                                            if (selectionEnd2 > length3) {
                                                                                selectionEnd2 = length3;
                                                                            }
                                                                            editText5.setSelection(selectionEnd2);
                                                                            return;
                                                                        default:
                                                                            int i14 = RegisterActivity.u0;
                                                                            xv1.f(registerActivity, "this$0");
                                                                            registerActivity.z();
                                                                            return;
                                                                    }
                                                                }
                                                            });
                                                            return;
                                                        }
                                                        int length2 = string4.length() + iH2;
                                                        SpannableString spannableString2 = new SpannableString(string3);
                                                        spannableString2.setSpan(new UnderlineSpan(), iH2, length2, 33);
                                                        spannableString2.setSpan(new pi3(this), iH2, length2, 33);
                                                        g5 g5Var12 = this.q0;
                                                        if (g5Var12 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        g5Var12.k.setText(spannableString2);
                                                        g5 g5Var13 = this.q0;
                                                        if (g5Var13 == null) {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                        g5Var13.k.setMovementMethod(LinkMovementMethod.getInstance());
                                                        g5 g5Var14 = this.q0;
                                                        if (g5Var14 != null) {
                                                            g5Var14.k.setHighlightColor(0);
                                                            return;
                                                        } else {
                                                            xv1.q("binding");
                                                            throw null;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    public final void w() {
        if (this.r0) {
            return;
        }
        g5 g5Var = this.q0;
        qj0 qj0Var = null;
        if (g5Var == null) {
            xv1.q("binding");
            throw null;
        }
        String string = c24.p0(g5Var.m.getText().toString()).toString();
        g5 g5Var2 = this.q0;
        if (g5Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        String string2 = g5Var2.f.getText().toString();
        g5 g5Var3 = this.q0;
        if (g5Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        String string3 = g5Var3.b.getText().toString();
        int iA = t46.a(this, "register_attempts");
        if (iA > 0) {
            String string4 = getString(R.string.msg_too_many_attempts_fmt, Integer.valueOf(iA));
            xv1.e(string4, "getString(...)");
            y(string4);
            return;
        }
        if (c24.J(string) || c24.J(string2)) {
            String string5 = getString(R.string.msg_all_fields_required);
            xv1.e(string5, "getString(...)");
            y(string5);
            return;
        }
        Pattern patternCompile = Pattern.compile("[a-zA-Z0-9_]{3,30}");
        xv1.e(patternCompile, "compile(...)");
        if (!patternCompile.matcher(string).matches()) {
            String string6 = getString(R.string.msg_username_rules);
            xv1.e(string6, "getString(...)");
            y(string6);
            return;
        }
        if (string2.length() < 8) {
            String string7 = getString(R.string.msg_password_min);
            xv1.e(string7, "getString(...)");
            y(string7);
        } else {
            if (!string2.equals(string3)) {
                String string8 = getString(R.string.msg_passwords_no_match);
                xv1.e(string8, "getString(...)");
                y(string8);
                return;
            }
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService(InputMethodManager.class);
            if (inputMethodManager != null) {
                g5 g5Var4 = this.q0;
                if (g5Var4 == null) {
                    xv1.q("binding");
                    throw null;
                }
                inputMethodManager.hideSoftInputFromWindow(g5Var4.a.getWindowToken(), 0);
            }
            x(true);
            l46.c(pi5.a(this), null, new n3(this, string, string2, qj0Var, 4), 3);
        }
    }

    public final void x(boolean z) {
        this.r0 = z;
        g5 g5Var = this.q0;
        if (g5Var == null) {
            xv1.q("binding");
            throw null;
        }
        boolean z2 = !z;
        g5Var.h.setEnabled(z2);
        g5 g5Var2 = this.q0;
        if (g5Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        g5Var2.m.setEnabled(z2);
        g5 g5Var3 = this.q0;
        if (g5Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        g5Var3.f.setEnabled(z2);
        g5 g5Var4 = this.q0;
        if (g5Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        g5Var4.b.setEnabled(z2);
        g5 g5Var5 = this.q0;
        if (g5Var5 == null) {
            xv1.q("binding");
            throw null;
        }
        g5Var5.j.setVisibility(z ? 0 : 8);
        g5 g5Var6 = this.q0;
        if (g5Var6 != null) {
            g5Var6.i.setText(getString(z ? R.string.account_creating : R.string.account_register));
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void y(String str) {
        g5 g5Var = this.q0;
        if (g5Var == null) {
            xv1.q("binding");
            throw null;
        }
        g5Var.d.setText(str);
        g5 g5Var2 = this.q0;
        if (g5Var2 != null) {
            g5Var2.d.setVisibility(0);
        } else {
            xv1.q("binding");
            throw null;
        }
    }

    public final void z() {
        String string = getString(R.string.terms_full);
        xv1.e(string, "getString(...)");
        TextView textView = new TextView(this);
        textView.setText(string);
        textView.setTextSize(13.0f);
        textView.setTextColor(textView.getResources().getColor(R.color.text_secondary, getTheme()));
        int i = (int) (16 * textView.getResources().getDisplayMetrics().density);
        textView.setPadding(i, i, i, i);
        textView.setLineSpacing(0.0f, 1.35f);
        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(textView);
        c92 c92Var = new c92(this, 0);
        c92Var.s(R.string.register_terms_link);
        c92Var.t(scrollView).p(android.R.string.ok, null).m();
    }
}
