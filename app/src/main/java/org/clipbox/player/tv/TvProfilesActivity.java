package org.clipbox.player.tv;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.crypto.tink.subtle.Base64;
import defpackage.ao4;
import defpackage.br4;
import defpackage.g62;
import defpackage.go4;
import defpackage.ic3;
import defpackage.ix2;
import defpackage.j73;
import defpackage.l46;
import defpackage.p3;
import defpackage.pi5;
import defpackage.pl4;
import defpackage.qw2;
import defpackage.s26;
import defpackage.tb3;
import defpackage.w5;
import defpackage.wa6;
import defpackage.xb3;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.z5;
import defpackage.zc;
import defpackage.zq4;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvProfilesActivity extends zc {
    public static final /* synthetic */ int y0 = 0;
    public LinearLayout q0;
    public TextView r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public int v0;
    public boolean w0;
    public pl4 x0;

    public static qw2 z(TvProfilesActivity tvProfilesActivity, String str, Drawable drawable, int i, boolean z, boolean z2, int i2) {
        boolean z3 = (i2 & 16) == 0;
        boolean z4 = (i2 & 32) != 0 ? false : z2;
        float f = tvProfilesActivity.getResources().getDisplayMetrics().density;
        int i3 = (int) (118 * f);
        LinearLayout linearLayout = new LinearLayout(tvProfilesActivity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(((int) (32 * f)) + i3, -2));
        FrameLayout frameLayout = new FrameLayout(tvProfilesActivity);
        frameLayout.setFocusable(true);
        frameLayout.setClickable(true);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        frameLayout.setBackgroundResource(z3 ? R.drawable.tv_profile_add_bg : R.drawable.tv_profile_card_bg);
        frameLayout.setContentDescription(str);
        if (z3) {
            ImageView imageView = new ImageView(tvProfilesActivity);
            imageView.setImageResource(R.drawable.ic_plus);
            imageView.setImageTintList(ColorStateList.valueOf(tvProfilesActivity.getColor(R.color.tv_text_secondary)));
            int i4 = (int) (44 * f);
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(i4, i4, 17));
        } else {
            ImageView imageView2 = new ImageView(tvProfilesActivity);
            imageView2.setImageDrawable(drawable);
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            frameLayout.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
            if (z4) {
                ImageView imageView3 = new ImageView(tvProfilesActivity);
                imageView3.setImageResource(R.drawable.ic_lock);
                imageView3.setBackgroundResource(R.drawable.profile_lock_badge);
                int i5 = (int) (7 * f);
                imageView3.setPadding(i5, i5, i5, i5);
                imageView3.setImageTintList(ColorStateList.valueOf(-1));
                int i6 = (int) (34 * f);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i6, i6, 8388693);
                int i7 = (int) (8 * f);
                layoutParams.setMargins(0, 0, i7, i7);
                frameLayout.addView(imageView3, layoutParams);
            }
        }
        if (z) {
            View view = new View(tvProfilesActivity);
            view.setBackgroundColor(Integer.MIN_VALUE);
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            ImageView imageView4 = new ImageView(tvProfilesActivity);
            imageView4.setImageResource(R.drawable.ic_edit);
            imageView4.setImageTintList(ColorStateList.valueOf(-1));
            int i8 = (int) (40 * f);
            frameLayout.addView(imageView4, new FrameLayout.LayoutParams(i8, i8, 17));
        }
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(i3, i3));
        TextView textView = new TextView(tvProfilesActivity);
        textView.setText(str);
        textView.setTextSize(18.0f);
        textView.setTextColor(tvProfilesActivity.getColor(R.color.tv_text_secondary));
        textView.setGravity(17);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = (int) (14 * f);
        linearLayout.addView(textView, layoutParams2);
        if (i >= 0) {
            TextView textView2 = new TextView(tvProfilesActivity);
            List list = ix2.a;
            textView2.setText(ix2.i(tvProfilesActivity, i));
            textView2.setMaxLines(1);
            textView2.setEllipsize(truncateAt);
            textView2.setTextSize(12.0f);
            textView2.setTypeface(textView2.getTypeface(), 1);
            textView2.setTextColor(-15000798);
            textView2.setBackgroundResource(R.drawable.profile_kids_badge);
            int i9 = (int) (10 * f);
            textView2.setPadding(i9, (int) (2 * f), i9, (int) (3 * f));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.topMargin = (int) (6 * f);
            linearLayout.addView(textView2, layoutParams3);
        }
        boolean z5 = xn4.a;
        xn4.a(frameLayout, 21.0f, true, new z5(textView, tvProfilesActivity, 23));
        return new qw2(linearLayout, frameLayout);
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new go4(1, this, TvProfilesActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 5));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = 1;
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        }
        setContentView(R.layout.tv_activity_profiles);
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
        pl4 pl4Var = new pl4(imageView, 6);
        ao4.a(pl4Var);
        this.x0 = pl4Var;
        this.t0 = getIntent().getBooleanExtra("profiles_at_start", false);
        ic3 ic3Var = ic3.a;
        this.v0 = ic3.c(this);
        this.s0 = getIntent().getBooleanExtra("profiles_manage", false);
        View viewFindViewById = findViewById(R.id.tvProfilesRow);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvProfilesManage);
        xv1.e(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.r0 = textView;
        xn4.b(textView, 22.0f, false, 8);
        TextView textView2 = this.r0;
        if (textView2 == null) {
            xv1.q("manageButton");
            throw null;
        }
        textView2.setOnClickListener(new br4(this, i));
        if (this.s0 && s26.c(this)) {
            this.s0 = false;
            LinearLayout linearLayout = this.q0;
            if (linearLayout != null) {
                linearLayout.post(new j73(this, 20));
            } else {
                xv1.q("row");
                throw null;
            }
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        pl4 pl4Var = this.x0;
        if (pl4Var != null) {
            ao4 ao4Var = ao4.a;
            ao4.i(pl4Var);
        }
        this.x0 = null;
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (i) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 20:
            case 21:
            case 22:
                this.w0 = true;
                break;
        }
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (i().g) {
            i().d();
            return true;
        }
        if (this.u0) {
            return true;
        }
        if (this.s0) {
            this.s0 = false;
            y(w());
            return true;
        }
        if (this.t0) {
            finishAffinity();
            return true;
        }
        ic3 ic3Var = ic3.a;
        if (ic3.c(this) != this.v0) {
            x();
            return true;
        }
        finish();
        return true;
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        int iC;
        super.onResume();
        if (this.u0) {
            return;
        }
        Integer numW = w();
        if (numW != null) {
            iC = numW.intValue();
        } else {
            ic3 ic3Var = ic3.a;
            iC = ic3.c(this);
        }
        y(Integer.valueOf(iC));
        l46.c(pi5.a(this), null, new p3(this, null, 10), 3);
    }

    public final Integer w() {
        if (!this.w0) {
            ic3 ic3Var = ic3.a;
            return Integer.valueOf(ic3.c(this));
        }
        View currentFocus = getCurrentFocus();
        Object tag = currentFocus != null ? currentFocus.getTag(R.id.tv_profile_id) : null;
        if (tag instanceof Integer) {
            return (Integer) tag;
        }
        return null;
    }

    public final void x() {
        Intent intent = new Intent(this, (Class<?>) wa6.c(this));
        intent.setFlags(intent.getFlags() & (-268468225));
        startActivity(intent);
        finishAffinity();
    }

    public final void y(Integer num) {
        View childAt;
        ic3 ic3Var = ic3.a;
        List<xb3> listE = ic3.e(this);
        int iC = ic3.c(this);
        TextView textView = this.r0;
        if (textView == null) {
            xv1.q("manageButton");
            throw null;
        }
        boolean z = this.s0;
        int i = R.string.profiles_manage;
        textView.setText(getString(z ? R.string.profiles_done : R.string.profiles_manage));
        TextView textView2 = this.r0;
        if (textView2 == null) {
            xv1.q("manageButton");
            throw null;
        }
        int i2 = 0;
        textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(this.s0 ? R.drawable.ic_check : R.drawable.ic_edit, 0, 0, 0);
        boolean booleanExtra = getIntent().getBooleanExtra("profiles_welcome", false);
        TextView textView3 = (TextView) findViewById(R.id.tvProfilesTitle);
        if (booleanExtra) {
            i = R.string.profiles_welcome_title;
        } else if (!this.s0) {
            i = R.string.profiles_who_title;
        }
        textView3.setText(getString(i));
        findViewById(R.id.tvProfilesSubtitle).setVisibility(booleanExtra ? 0 : 8);
        LinearLayout linearLayout = this.q0;
        if (linearLayout == null) {
            xv1.q("row");
            throw null;
        }
        linearLayout.removeAllViews();
        View view = null;
        for (xb3 xb3Var : listE) {
            String str = xb3Var.b;
            int i3 = xb3Var.a;
            List list = tb3.a;
            Drawable drawableB = tb3.b(this, xb3Var);
            int i4 = xb3Var.d;
            boolean z2 = this.s0;
            ic3 ic3Var2 = ic3.a;
            qw2 qw2VarZ = z(this, str, drawableB, i4, z2, ic3.j(this, xb3Var), 16);
            View view2 = (View) qw2VarZ.R;
            View view3 = (View) qw2VarZ.S;
            view3.setTag(R.id.tv_profile_id, Integer.valueOf(i3));
            view3.setOnClickListener(new zq4(this, xb3Var, 1));
            LinearLayout linearLayout2 = this.q0;
            if (linearLayout2 == null) {
                xv1.q("row");
                throw null;
            }
            linearLayout2.addView(view2);
            if (i3 == (num != null ? num.intValue() : iC)) {
                view = view3;
            }
        }
        int size = listE.size();
        ic3 ic3Var3 = ic3.a;
        if (size < ic3.k(this)) {
            String string = getString(R.string.profiles_add);
            xv1.e(string, "getString(...)");
            qw2 qw2VarZ2 = z(this, string, null, -1, false, false, 32);
            View view4 = (View) qw2VarZ2.R;
            View view5 = (View) qw2VarZ2.S;
            view5.setTag(R.id.tv_profile_id, -100);
            view5.setOnClickListener(new br4(this, i2));
            LinearLayout linearLayout3 = this.q0;
            if (linearLayout3 == null) {
                xv1.q("row");
                throw null;
            }
            linearLayout3.addView(view4);
            if (num != null && num.intValue() == -100) {
                view = view5;
            }
        }
        TextView textView4 = this.r0;
        if (textView4 == null) {
            xv1.q("manageButton");
            throw null;
        }
        textView4.setVisibility(ic3.i(this) ? 0 : 8);
        if (view == null) {
            LinearLayout linearLayout4 = this.q0;
            if (linearLayout4 == null) {
                xv1.q("row");
                throw null;
            }
            View childAt2 = linearLayout4.getChildAt(0);
            childAt = childAt2 != null ? ((LinearLayout) childAt2).getChildAt(0) : null;
        } else {
            childAt = view;
        }
        if (childAt != null) {
            childAt.post(new w5(20, childAt));
        }
    }
}
