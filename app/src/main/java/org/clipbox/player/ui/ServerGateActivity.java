package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.bc6;
import defpackage.df6;
import defpackage.g62;
import defpackage.i;
import defpackage.l46;
import defpackage.n;
import defpackage.pa;
import defpackage.pi5;
import defpackage.ps3;
import defpackage.qc0;
import defpackage.qj0;
import defpackage.s60;
import defpackage.s81;
import defpackage.tz3;
import defpackage.wf;
import defpackage.xv1;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ServerGateActivity extends zc {
    public static final /* synthetic */ int t0 = 0;
    public qc0 q0;
    public tz3 r0;
    public boolean s0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, ServerGateActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 20));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_server_gate, (ViewGroup) null, false);
        int i = R.id.gateIcon;
        ImageView imageView = (ImageView) bc6.a(R.id.gateIcon, viewInflate);
        if (imageView != null) {
            i = R.id.gateMessage;
            TextView textView = (TextView) bc6.a(R.id.gateMessage, viewInflate);
            if (textView != null) {
                i = R.id.gateTitle;
                TextView textView2 = (TextView) bc6.a(R.id.gateTitle, viewInflate);
                if (textView2 != null) {
                    i = R.id.retryButton;
                    LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.retryButton, viewInflate);
                    if (linearLayout != null) {
                        FrameLayout frameLayout = (FrameLayout) viewInflate;
                        this.q0 = new qc0(frameLayout, imageView, textView, textView2, linearLayout, 3);
                        setContentView(frameLayout);
                        if (!wf.d(this).isEmpty()) {
                            df6.o(this, R.string.tamper_blocked, true);
                            finishAffinity();
                            return;
                        }
                        qc0 qc0Var = this.q0;
                        if (qc0Var == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        ((FrameLayout) qc0Var.S).post(new ps3(this, 0));
                        qc0 qc0Var2 = this.q0;
                        if (qc0Var2 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        ((LinearLayout) qc0Var2.W).setOnClickListener(new i(this, 19));
                        w();
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        y();
        super.onDestroy();
    }

    public final void w() {
        qc0 qc0Var = this.q0;
        qj0 qj0Var = null;
        if (qc0Var == null) {
            xv1.q("binding");
            throw null;
        }
        ((TextView) qc0Var.U).setVisibility(8);
        qc0 qc0Var2 = this.q0;
        if (qc0Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        ((LinearLayout) qc0Var2.W).setVisibility(8);
        tz3 tz3Var = this.r0;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        String string = getString(R.string.gate_connecting);
        xv1.e(string, "getString(...)");
        this.r0 = l46.c(pi5.a(this), null, new s60(this, string, qj0Var, 10), 3);
        this.s0 = true;
        x();
        l46.c(pi5.a(this), null, new s81(this, null), 3);
    }

    public final void x() {
        if (this.s0) {
            float f = getResources().getDisplayMetrics().density;
            qc0 qc0Var = this.q0;
            if (qc0Var != null) {
                ((ImageView) qc0Var.T).animate().translationY(f * (-14.0f)).scaleX(1.06f).scaleY(0.94f).setDuration(pa.b(300L)).setInterpolator(new DecelerateInterpolator()).withEndAction(new ps3(this, 1)).start();
            } else {
                xv1.q("binding");
                throw null;
            }
        }
    }

    public final void y() {
        this.s0 = false;
        tz3 tz3Var = this.r0;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        this.r0 = null;
        qc0 qc0Var = this.q0;
        if (qc0Var != null) {
            ((ImageView) qc0Var.T).animate().cancel();
        }
    }
}
