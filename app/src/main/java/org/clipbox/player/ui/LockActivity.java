package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.bc6;
import defpackage.c24;
import defpackage.g62;
import defpackage.i;
import defpackage.l46;
import defpackage.l62;
import defpackage.mj3;
import defpackage.n;
import defpackage.pi5;
import defpackage.qc0;
import defpackage.qj0;
import defpackage.rq;
import defpackage.t46;
import defpackage.xv1;
import defpackage.y2;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class LockActivity extends zc {
    public static final /* synthetic */ int s0 = 0;
    public qc0 q0;
    public final Handler r0 = new Handler(Looper.getMainLooper());

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, LockActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 11));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        qj0 qj0Var = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_lock, (ViewGroup) null, false);
        int i = R.id.lockSubtitle;
        TextView textView = (TextView) bc6.a(R.id.lockSubtitle, viewInflate);
        if (textView != null) {
            i = R.id.passwordInput;
            TextInputEditText textInputEditText = (TextInputEditText) bc6.a(R.id.passwordInput, viewInflate);
            if (textInputEditText != null) {
                i = R.id.passwordLayout;
                TextInputLayout textInputLayout = (TextInputLayout) bc6.a(R.id.passwordLayout, viewInflate);
                if (textInputLayout != null) {
                    i = R.id.unlockButton;
                    MaterialButton materialButton = (MaterialButton) bc6.a(R.id.unlockButton, viewInflate);
                    if (materialButton != null) {
                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                        this.q0 = new qc0(linearLayout, textView, textInputEditText, textInputLayout, materialButton, 2);
                        setContentView(linearLayout);
                        qc0 qc0Var = this.q0;
                        if (qc0Var == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        ((LinearLayout) qc0Var.S).post(new l62(this, 1));
                        String string2 = c24.p0(mj3.d(this).j).toString();
                        qc0 qc0Var2 = this.q0;
                        if (qc0Var2 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        TextView textView2 = (TextView) qc0Var2.T;
                        if (string2.length() == 0) {
                            string = getString(R.string.lock_welcome);
                            xv1.e(string, "getString(...)");
                        } else {
                            string = string2;
                        }
                        textView2.setText(string);
                        if (string2.length() > 0) {
                            l46.c(pi5.a(this), null, new rq(12, qj0Var, this, string2), 3);
                        }
                        qc0 qc0Var3 = this.q0;
                        if (qc0Var3 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        ((MaterialButton) qc0Var3.W).setOnClickListener(new i(this, 10));
                        qc0 qc0Var4 = this.q0;
                        if (qc0Var4 != null) {
                            ((TextInputEditText) qc0Var4.U).setOnEditorActionListener(new y2(this, 3));
                            return;
                        } else {
                            xv1.q("binding");
                            throw null;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.r0.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (t46.a(this, "app_lock") > 0) {
            w();
        }
    }

    public final void w() {
        int iA = t46.a(this, "app_lock");
        if (iA <= 0) {
            qc0 qc0Var = this.q0;
            if (qc0Var == null) {
                xv1.q("binding");
                throw null;
            }
            ((TextInputLayout) qc0Var.V).setError(null);
            qc0 qc0Var2 = this.q0;
            if (qc0Var2 != null) {
                ((MaterialButton) qc0Var2.W).setEnabled(true);
                return;
            } else {
                xv1.q("binding");
                throw null;
            }
        }
        qc0 qc0Var3 = this.q0;
        if (qc0Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        ((TextInputLayout) qc0Var3.V).setError(getString(R.string.msg_too_many_attempts_fmt, Integer.valueOf(iA)));
        qc0 qc0Var4 = this.q0;
        if (qc0Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        ((MaterialButton) qc0Var4.W).setEnabled(false);
        this.r0.postDelayed(new l62(this, 0), 1000L);
    }
}
