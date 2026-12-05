package org.clipbox.player.tv;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.f74;
import defpackage.g62;
import defpackage.i;
import defpackage.l46;
import defpackage.lq2;
import defpackage.o25;
import defpackage.o26;
import defpackage.o56;
import defpackage.p25;
import defpackage.p3;
import defpackage.pi5;
import defpackage.qj0;
import defpackage.tz3;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.yc0;
import defpackage.zc;
import defpackage.zc6;
import org.clipbox.player.R;
import org.clipbox.player.ui.VpnActivity;
import org.clipbox.player.ui.VpnNodesView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvVpnActivity extends zc {
    public static final /* synthetic */ int x0 = 0;
    public VpnNodesView q0;
    public TextView r0;
    public TextView s0;
    public TextView t0;
    public lq2 u0;
    public tz3 v0;
    public Boolean w0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.tv_activity_vpn);
        View viewFindViewById = findViewById(R.id.tvVpnNodes);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (VpnNodesView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvVpnStatus);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.r0 = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tvVpnDetail);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.s0 = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tvVpnLocation);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.t0 = (TextView) viewFindViewById4;
        Bitmap bitmapL = o26.l((int) (240 * getResources().getDisplayMetrics().density), "https://clipbox.mov/api/go/zoog/app-settings");
        if (bitmapL != null) {
            ((ImageView) findViewById(R.id.tvVpnQr)).setImageBitmap(bitmapL);
        }
        TextView textView = (TextView) findViewById(R.id.tvVpnOpen);
        f74 f74Var = VpnActivity.u0;
        if (zc6.k(this) != null) {
            textView.setVisibility(0);
            xn4.b(textView, 14.0f, false, 8);
            textView.setOnClickListener(new i(this, 26));
            textView.post(new yc0(textView, 4));
        }
        if (bundle == null) {
            zc6.c(true);
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStart() {
        super.onStart();
        f74 f74Var = VpnActivity.u0;
        w(zc6.i(this));
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            return;
        }
        lq2 lq2Var = new lq2(this, 1);
        try {
            connectivityManager.registerDefaultNetworkCallback(lq2Var);
            this.u0 = lq2Var;
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onStop() {
        lq2 lq2Var = this.u0;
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
        this.u0 = null;
        super.onStop();
    }

    public final void w(p25 p25Var) {
        boolean z = p25Var.a != o25.R;
        VpnNodesView vpnNodesView = this.q0;
        qj0 qj0Var = null;
        if (vpnNodesView == null) {
            xv1.q("nodes");
            throw null;
        }
        vpnNodesView.setConnected(z);
        TextView textView = this.r0;
        if (textView == null) {
            xv1.q("status");
            throw null;
        }
        textView.setText(z ? R.string.vpn_status_on : R.string.vpn_status_off);
        TextView textView2 = this.r0;
        if (textView2 == null) {
            xv1.q("status");
            throw null;
        }
        textView2.setTextColor(z ? -14498466 : getColor(R.color.clipbox_red));
        TextView textView3 = this.s0;
        if (textView3 == null) {
            xv1.q("detail");
            throw null;
        }
        f74 f74Var = VpnActivity.u0;
        textView3.setText(zc6.e(this, p25Var));
        if (xv1.a(this.w0, Boolean.valueOf(z))) {
            return;
        }
        this.w0 = Boolean.valueOf(z);
        tz3 tz3Var = this.v0;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        this.v0 = l46.c(pi5.a(this), null, new p3(this, qj0Var, 11), 3);
    }
}
