package org.clipbox.player.ui;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import defpackage.bc6;
import defpackage.di5;
import defpackage.f74;
import defpackage.g62;
import defpackage.ic4;
import defpackage.l46;
import defpackage.lq2;
import defpackage.n25;
import defpackage.o25;
import defpackage.o56;
import defpackage.p;
import defpackage.p25;
import defpackage.p3;
import defpackage.pa;
import defpackage.pi5;
import defpackage.qj0;
import defpackage.tz3;
import defpackage.u4;
import defpackage.xv1;
import defpackage.zc;
import defpackage.zc6;
import org.clipbox.player.R;
import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class VpnActivity extends zc {
    public static final f74 u0 = di5.e(ic4.n0);
    public u4 q0;
    public lq2 r0;
    public tz3 s0;
    public Boolean t0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_vpn, (ViewGroup) null, false);
        int i = R.id.toolbar;
        MaterialToolbar materialToolbar = (MaterialToolbar) bc6.a(R.id.toolbar, viewInflate);
        if (materialToolbar != null) {
            i = R.id.vpnButton;
            MaterialButton materialButton = (MaterialButton) bc6.a(R.id.vpnButton, viewInflate);
            if (materialButton != null) {
                i = R.id.vpnCode;
                TextView textView = (TextView) bc6.a(R.id.vpnCode, viewInflate);
                if (textView != null) {
                    i = R.id.vpnDetail;
                    TextView textView2 = (TextView) bc6.a(R.id.vpnDetail, viewInflate);
                    if (textView2 != null) {
                        i = R.id.vpnLocation;
                        TextView textView3 = (TextView) bc6.a(R.id.vpnLocation, viewInflate);
                        if (textView3 != null) {
                            i = R.id.vpnNodes;
                            VpnNodesView vpnNodesView = (VpnNodesView) bc6.a(R.id.vpnNodes, viewInflate);
                            if (vpnNodesView != null) {
                                i = R.id.vpnScroll;
                                if (((NestedScrollView) bc6.a(R.id.vpnScroll, viewInflate)) != null) {
                                    i = R.id.vpnStatus;
                                    TextView textView4 = (TextView) bc6.a(R.id.vpnStatus, viewInflate);
                                    if (textView4 != null) {
                                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                                        this.q0 = new u4(coordinatorLayout, materialToolbar, materialButton, textView, textView2, textView3, vpnNodesView, textView4);
                                        setContentView(coordinatorLayout);
                                        pa.a(this);
                                        u4 u4Var = this.q0;
                                        if (u4Var == null) {
                                            xv1.q("binding");
                                            throw null;
                                        }
                                        final int i2 = 0;
                                        u4Var.b.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: m25
                                            public final /* synthetic */ VpnActivity S;

                                            {
                                                this.S = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                Object objA;
                                                int i3 = i2;
                                                VpnActivity vpnActivity = this.S;
                                                switch (i3) {
                                                    case 0:
                                                        f74 f74Var = VpnActivity.u0;
                                                        pa.d(vpnActivity);
                                                        break;
                                                    default:
                                                        f74 f74Var2 = VpnActivity.u0;
                                                        Intent intentK = zc6.k(vpnActivity);
                                                        Object objA2 = pu4.a;
                                                        if (intentK != null) {
                                                            try {
                                                                vpnActivity.startActivity(intentK);
                                                                objA = objA2;
                                                            } catch (Throwable th) {
                                                                objA = o56.a(th);
                                                            }
                                                            if (!(objA instanceof dm3)) {
                                                            }
                                                        }
                                                        try {
                                                            vpnActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://clipbox.mov/api/go/zoog/app-settings")));
                                                        } catch (Throwable th2) {
                                                            objA2 = o56.a(th2);
                                                        }
                                                        if (em3.a(objA2) != null) {
                                                            df6.p(vpnActivity, "https://clipbox.mov/api/go/zoog/app-settings", true);
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        i().a(this, new p(this, 24));
                                        u4 u4Var2 = this.q0;
                                        if (u4Var2 == null) {
                                            xv1.q("binding");
                                            throw null;
                                        }
                                        u4Var2.a.post(new n25(this, 0));
                                        u4 u4Var3 = this.q0;
                                        if (u4Var3 == null) {
                                            xv1.q("binding");
                                            throw null;
                                        }
                                        final int i3 = 1;
                                        ((MaterialButton) u4Var3.d).setOnClickListener(new View.OnClickListener(this) { // from class: m25
                                            public final /* synthetic */ VpnActivity S;

                                            {
                                                this.S = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                Object objA;
                                                int i4 = i3;
                                                VpnActivity vpnActivity = this.S;
                                                switch (i4) {
                                                    case 0:
                                                        f74 f74Var = VpnActivity.u0;
                                                        pa.d(vpnActivity);
                                                        break;
                                                    default:
                                                        f74 f74Var2 = VpnActivity.u0;
                                                        Intent intentK = zc6.k(vpnActivity);
                                                        Object objA2 = pu4.a;
                                                        if (intentK != null) {
                                                            try {
                                                                vpnActivity.startActivity(intentK);
                                                                objA = objA2;
                                                            } catch (Throwable th) {
                                                                objA = o56.a(th);
                                                            }
                                                            if (!(objA instanceof dm3)) {
                                                            }
                                                        }
                                                        try {
                                                            vpnActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://clipbox.mov/api/go/zoog/app-settings")));
                                                        } catch (Throwable th2) {
                                                            objA2 = o56.a(th2);
                                                        }
                                                        if (em3.a(objA2) != null) {
                                                            df6.p(vpnActivity, "https://clipbox.mov/api/go/zoog/app-settings", true);
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        if (bundle == null) {
                                            zc6.c(false);
                                            return;
                                        }
                                        return;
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

    @Override // defpackage.zc, android.app.Activity
    public final void onStart() {
        super.onStart();
        w(zc6.i(this));
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            return;
        }
        lq2 lq2Var = new lq2(this, 2);
        try {
            connectivityManager.registerDefaultNetworkCallback(lq2Var);
            this.r0 = lq2Var;
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStop() {
        lq2 lq2Var = this.r0;
        if (lq2Var != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(lq2Var);
                }
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        this.r0 = null;
        super.onStop();
    }

    public final void w(p25 p25Var) {
        o25 o25Var = p25Var.a;
        boolean z = o25Var != o25.R;
        u4 u4Var = this.q0;
        qj0 qj0Var = null;
        if (u4Var == null) {
            xv1.q("binding");
            throw null;
        }
        ((VpnNodesView) u4Var.g).setConnected(z);
        u4 u4Var2 = this.q0;
        if (u4Var2 == null) {
            xv1.q("binding");
            throw null;
        }
        ((TextView) u4Var2.h).setText(z ? R.string.vpn_status_on : R.string.vpn_status_off);
        u4 u4Var3 = this.q0;
        if (u4Var3 == null) {
            xv1.q("binding");
            throw null;
        }
        ((TextView) u4Var3.h).setTextColor(z ? -14498466 : getColor(R.color.clipbox_red));
        u4 u4Var4 = this.q0;
        if (u4Var4 == null) {
            xv1.q("binding");
            throw null;
        }
        ((TextView) u4Var4.e).setText(zc6.e(this, p25Var));
        u4 u4Var5 = this.q0;
        if (u4Var5 == null) {
            xv1.q("binding");
            throw null;
        }
        ((MaterialButton) u4Var5.d).setText(zc6.k(this) != null ? R.string.vpn_open : R.string.vpn_get);
        u4 u4Var6 = this.q0;
        if (u4Var6 == null) {
            xv1.q("binding");
            throw null;
        }
        u4Var6.c.setVisibility(o25Var == o25.S ? 8 : 0);
        if (xv1.a(this.t0, Boolean.valueOf(z))) {
            return;
        }
        this.t0 = Boolean.valueOf(z);
        tz3 tz3Var = this.s0;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        this.s0 = l46.c(pi5.a(this), null, new p3(this, qj0Var, 12), 3);
    }
}
