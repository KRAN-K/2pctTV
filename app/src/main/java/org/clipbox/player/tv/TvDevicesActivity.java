package org.clipbox.player.tv;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.ao4;
import defpackage.g62;
import defpackage.ic3;
import defpackage.j93;
import defpackage.l46;
import defpackage.le4;
import defpackage.mn4;
import defpackage.n;
import defpackage.oi1;
import defpackage.pi5;
import defpackage.pl4;
import defpackage.s26;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvDevicesActivity extends zc {
    public static final /* synthetic */ int u0 = 0;
    public LinearLayout q0;
    public TextView r0;
    public pl4 s0;
    public boolean t0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, TvDevicesActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 29));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        }
        setContentView(R.layout.tv_activity_devices);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        ImageView imageView = (ImageView) findViewById(R.id.tvBackdrop);
        ao4 ao4Var = ao4.a;
        Bitmap bitmapE = ao4.e();
        if (bitmapE != null) {
            imageView.setImageBitmap(bitmapE);
        }
        pl4 pl4Var = new pl4(imageView, 2);
        ao4.a(pl4Var);
        this.s0 = pl4Var;
        View viewFindViewById = findViewById(R.id.tvDevicesList);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvDevicesSummary);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.r0 = (TextView) viewFindViewById2;
        w();
        ic3 ic3Var = ic3.a;
        if (ic3.b(this) < 0 || SystemClock.elapsedRealtime() < s26.a) {
            this.t0 = ic3.b(this) >= 0;
        } else {
            oi1.p(this, new mn4(this, 0), new mn4(this, 1), 4);
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        pl4 pl4Var = this.s0;
        if (pl4Var != null) {
            ao4 ao4Var = ao4.a;
            ao4.i(pl4Var);
        }
        this.s0 = null;
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.t0) {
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
        View viewFindViewById = findViewById(R.id.tvDevicesLoading);
        viewFindViewById.setVisibility(0);
        l46.c(pi5.a(this), null, new le4(strD, viewFindViewById, this, null, 6), 3);
    }
}
