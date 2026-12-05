package org.clipbox.player.ui;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a66;
import defpackage.ap3;
import defpackage.b11;
import defpackage.bf1;
import defpackage.di5;
import defpackage.dp3;
import defpackage.ep3;
import defpackage.f56;
import defpackage.f74;
import defpackage.fa3;
import defpackage.fp3;
import defpackage.ha3;
import defpackage.hn3;
import defpackage.j5;
import defpackage.j73;
import defpackage.jr;
import defpackage.li2;
import defpackage.mz0;
import defpackage.nz4;
import defpackage.p00;
import defpackage.q5;
import defpackage.q82;
import defpackage.qw2;
import defpackage.s70;
import defpackage.u22;
import defpackage.v66;
import defpackage.vn0;
import defpackage.w30;
import defpackage.xa3;
import defpackage.xt2;
import defpackage.xv1;
import defpackage.y;
import defpackage.yf3;
import defpackage.yv;
import defpackage.zc;
import defpackage.zz;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.clipbox.player.R;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ScanQrActivity extends zc {
    public static final /* synthetic */ int E0 = 0;
    public ha3 q0;
    public TextView r0;
    public LinearLayout s0;
    public ImageView t0;
    public u22 u0;
    public boolean v0;
    public ExecutorService x0;
    public long y0;
    public final AtomicBoolean w0 = new AtomicBoolean(false);
    public final q5 z0 = k(new ap3(this), new j5(3));
    public final f74 A0 = di5.e(new fp3(this, 2));
    public final hn3 B0 = new hn3(1);
    public final Object C0 = q82.e(new qw2(vn0.S, v66.p(jr.R)), new qw2(vn0.T, Boolean.TRUE));
    public final j73 D0 = new j73(this, 5);

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(-16777216);
        getWindow().setNavigationBarColor(-16777216);
        final float f = getResources().getDisplayMetrics().density;
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-16777216);
        ha3 ha3Var = new ha3(this);
        ha3Var.setScaleType(fa3.FILL_CENTER);
        this.q0 = ha3Var;
        frameLayout.addView(ha3Var, new FrameLayout.LayoutParams(-1, -1));
        dp3 dp3Var = new dp3(this);
        frameLayout.addView(dp3Var, new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(this);
        textView.setText(((Boolean) this.A0.getValue()).booleanValue() ? R.string.voucher_scan_hint : R.string.pair_scan_hint);
        textView.setTextColor(-1);
        textView.setTextSize(16.0f);
        textView.setGravity(17);
        textView.setShadowLayer(8.0f, 0.0f, 1.0f, -1728053248);
        int i = (int) (32 * f);
        textView.setPadding(i, 0, i, 0);
        this.r0 = textView;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-1, -2, 17));
        dp3Var.R = new ep3(this, frameLayout, f);
        String string = getString(android.R.string.cancel);
        xv1.e(string, "getString(...)");
        ImageView imageViewW = w(R.drawable.ic_close, new fp3(this, 1), string);
        String string2 = getString(R.string.pair_scan_torch);
        xv1.e(string2, "getString(...)");
        ImageView imageViewW2 = w(R.drawable.ic_torch, new fp3(this, 0), string2);
        this.t0 = imageViewW2;
        imageViewW2.setVisibility(8);
        final FrameLayout frameLayout2 = new FrameLayout(this);
        int i2 = (int) (48 * f);
        frameLayout2.addView(imageViewW, new FrameLayout.LayoutParams(i2, i2, 8388611));
        ImageView imageView = this.t0;
        if (imageView == null) {
            xv1.q("torch");
            throw null;
        }
        frameLayout2.addView(imageView, new FrameLayout.LayoutParams(i2, i2, 8388613));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -2, 48));
        final TextView textView2 = new TextView(this);
        textView2.setText(R.string.pair_scan_type_instead);
        textView2.setTextColor(-1);
        textView2.setTextSize(15.0f);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView2.setBackgroundResource(R.drawable.scan_pill_bg);
        int i3 = (int) (22 * f);
        int i4 = (int) (12 * f);
        textView2.setPadding(i3, i4, i3, i4);
        textView2.setClickable(true);
        textView2.setFocusable(true);
        final int i5 = 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: bp3
            public final /* synthetic */ ScanQrActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Exception {
                int i6 = i5;
                ScanQrActivity scanQrActivity = this.S;
                switch (i6) {
                    case 0:
                        int i7 = ScanQrActivity.E0;
                        scanQrActivity.setResult(2);
                        scanQrActivity.finish();
                        break;
                    default:
                        int i8 = ScanQrActivity.E0;
                        if (scanQrActivity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                            scanQrActivity.z0.a("android.permission.CAMERA");
                        } else {
                            try {
                                scanQrActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", scanQrActivity.getPackageName(), null)));
                            } catch (Throwable th) {
                                o56.a(th);
                            }
                        }
                        break;
                }
            }
        });
        frameLayout.addView(textView2, new FrameLayout.LayoutParams(-2, -2, 81));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i6 = (int) (36 * f);
        linearLayout.setPadding(i6, i6, i6, i6);
        linearLayout.setVisibility(8);
        ImageView imageView2 = new ImageView(linearLayout.getContext());
        imageView2.setImageResource(R.drawable.ic_qr_scan);
        imageView2.setAlpha(0.85f);
        int i7 = (int) (56 * f);
        linearLayout.addView(imageView2, new LinearLayout.LayoutParams(i7, i7));
        TextView textView3 = new TextView(linearLayout.getContext());
        textView3.setText(R.string.pair_scan_no_camera);
        textView3.setTextColor(-1);
        textView3.setTextSize(16.0f);
        textView3.setGravity(17);
        textView3.setLineSpacing(0.0f, 1.25f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) (18 * f);
        linearLayout.addView(textView3, layoutParams);
        TextView textView4 = new TextView(linearLayout.getContext());
        textView4.setText(R.string.pair_scan_allow);
        textView4.setTextColor(-15658735);
        textView4.setTextSize(15.0f);
        textView4.setGravity(17);
        textView4.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView4.setBackgroundResource(R.drawable.scan_pill_white);
        int i8 = (int) (24 * f);
        textView4.setPadding(i8, i4, i8, i4);
        textView4.setClickable(true);
        textView4.setFocusable(true);
        final int i9 = 1;
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: bp3
            public final /* synthetic */ ScanQrActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Exception {
                int i10 = i9;
                ScanQrActivity scanQrActivity = this.S;
                switch (i10) {
                    case 0:
                        int i11 = ScanQrActivity.E0;
                        scanQrActivity.setResult(2);
                        scanQrActivity.finish();
                        break;
                    default:
                        int i12 = ScanQrActivity.E0;
                        if (scanQrActivity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                            scanQrActivity.z0.a("android.permission.CAMERA");
                        } else {
                            try {
                                scanQrActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", scanQrActivity.getPackageName(), null)));
                            } catch (Throwable th) {
                                o56.a(th);
                            }
                        }
                        break;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = i8;
        linearLayout.addView(textView4, layoutParams2);
        this.s0 = linearLayout;
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        setContentView(frameLayout);
        nz4.u(frameLayout, new xt2() { // from class: cp3
            @Override // defpackage.xt2
            public final r55 E(View view, r55 r55Var) {
                int i10 = ScanQrActivity.E0;
                xv1.f(view, "<anonymous parameter 0>");
                bv1 bv1VarF = r55Var.a.f(7);
                xv1.e(bv1VarF, "getInsets(...)");
                float f2 = f;
                int i11 = (int) (12 * f2);
                FrameLayout frameLayout3 = frameLayout2;
                ViewGroup.LayoutParams layoutParams3 = frameLayout3.getLayoutParams();
                xv1.d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams3).setMargins(i11, bv1VarF.b + i11, i11, 0);
                TextView textView5 = textView2;
                ViewGroup.LayoutParams layoutParams4 = textView5.getLayoutParams();
                xv1.d(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = bv1VarF.d + ((int) (28 * f2));
                frameLayout3.requestLayout();
                textView5.requestLayout();
                return r55Var;
            }
        });
        if (yf3.a(this, "android.permission.CAMERA") == 0) {
            y();
        } else {
            this.z0.a("android.permission.CAMERA");
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ExecutorService executorService = this.x0;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        LinearLayout linearLayout = this.s0;
        if (linearLayout == null) {
            xv1.q("blocked");
            throw null;
        }
        if (linearLayout.getVisibility() == 0 && yf3.a(this, "android.permission.CAMERA") == 0) {
            y();
        }
    }

    public final ImageView w(int i, bf1 bf1Var, String str) {
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(i);
        imageView.setImageTintList(ColorStateList.valueOf(-1));
        imageView.setBackgroundResource(R.drawable.scan_round_bg);
        int i2 = (int) (12 * imageView.getResources().getDisplayMetrics().density);
        imageView.setPadding(i2, i2, i2, i2);
        imageView.setContentDescription(str);
        imageView.setClickable(true);
        imageView.setFocusable(true);
        imageView.setOnClickListener(new yv(bf1Var, 10));
        return imageView;
    }

    public final void x() {
        LinearLayout linearLayout = this.s0;
        if (linearLayout == null) {
            xv1.q("blocked");
            throw null;
        }
        linearLayout.setVisibility(0);
        LinearLayout linearLayout2 = this.s0;
        if (linearLayout2 == null) {
            xv1.q("blocked");
            throw null;
        }
        linearLayout2.setBackgroundColor(-16777216);
        TextView textView = this.r0;
        if (textView != null) {
            textView.setVisibility(8);
        } else {
            xv1.q("hint");
            throw null;
        }
    }

    public final void y() {
        zz zzVarA;
        LinearLayout linearLayout = this.s0;
        if (linearLayout == null) {
            xv1.q("blocked");
            throw null;
        }
        linearLayout.setVisibility(8);
        TextView textView = this.r0;
        if (textView == null) {
            xv1.q("hint");
            throw null;
        }
        textView.setVisibility(0);
        xa3 xa3Var = xa3.g;
        synchronized (xa3Var.a) {
            zzVarA = xa3Var.b;
            if (zzVarA == null) {
                zzVarA = f56.a(new p00(xa3Var, new w30(this), 23));
                xa3Var.b = zzVarA;
            }
        }
        li2 li2Var = new li2(new y(this, 12), 6);
        s70 s70VarH = di5.h(zzVarA, new b11(li2Var, 5), a66.a());
        s70VarH.a(new mz0(this, s70VarH, 27), yf3.c(this));
    }
}
