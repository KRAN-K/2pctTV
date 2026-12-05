package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.bc6;
import defpackage.dp0;
import defpackage.g62;
import defpackage.i;
import defpackage.ic3;
import defpackage.j93;
import defpackage.jl2;
import defpackage.l46;
import defpackage.n;
import defpackage.p;
import defpackage.pa;
import defpackage.pi5;
import defpackage.qj0;
import defpackage.rq;
import defpackage.s26;
import defpackage.v01;
import defpackage.wu0;
import defpackage.xv1;
import defpackage.z16;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class DevicesActivity extends zc {
    public static final /* synthetic */ int s0 = 0;
    public jl2 q0;
    public boolean r0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, DevicesActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 7));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_devices, (ViewGroup) null, false);
        int i = R.id.devicesScroll;
        NestedScrollView nestedScrollView = (NestedScrollView) bc6.a(R.id.devicesScroll, viewInflate);
        if (nestedScrollView != null) {
            i = R.id.list;
            LinearLayout linearLayout = (LinearLayout) bc6.a(R.id.list, viewInflate);
            if (linearLayout != null) {
                i = R.id.loading;
                ProgressBar progressBar = (ProgressBar) bc6.a(R.id.loading, viewInflate);
                if (progressBar != null) {
                    i = R.id.summary;
                    TextView textView = (TextView) bc6.a(R.id.summary, viewInflate);
                    if (textView != null) {
                        i = R.id.toolbar;
                        MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.toolbar, viewInflate);
                        if (materialToolbar != null) {
                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                            this.q0 = new jl2(coordinatorLayout, nestedScrollView, linearLayout, progressBar, textView, materialToolbar);
                            setContentView(coordinatorLayout);
                            pa.a(this);
                            jl2 jl2Var = this.q0;
                            if (jl2Var == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            v((MaterialToolbar) jl2Var.f);
                            z16 z16VarM = m();
                            if (z16VarM != null) {
                                z16VarM.n(true);
                            }
                            jl2 jl2Var2 = this.q0;
                            if (jl2Var2 == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            ((MaterialToolbar) jl2Var2.f).setNavigationOnClickListener(new i(this, 6));
                            i().a(this, new p(this, 5));
                            jl2 jl2Var3 = this.q0;
                            if (jl2Var3 == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            ((CoordinatorLayout) jl2Var3.a).post(new dp0(this, 9));
                            w();
                            ic3 ic3Var = ic3.a;
                            if (ic3.b(this) < 0 || SystemClock.elapsedRealtime() < s26.a) {
                                this.r0 = ic3.b(this) >= 0;
                                return;
                            } else {
                                v01.o(this, new wu0(this, 0), new wu0(this, 1), 4);
                                return;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.r0) {
            ic3 ic3Var = ic3.a;
            if (ic3.b(this) >= 0) {
                s26.a = SystemClock.elapsedRealtime() + 60000;
            }
        }
    }

    public final void w() {
        String strD = j93.a.d(this);
        if (strD == null) {
            finish();
            return;
        }
        jl2 jl2Var = this.q0;
        qj0 qj0Var = null;
        if (jl2Var == null) {
            xv1.q("binding");
            throw null;
        }
        ((ProgressBar) jl2Var.d).setVisibility(0);
        l46.c(pi5.a(this), null, new rq(strD, this, qj0Var, 9), 3);
    }
}
