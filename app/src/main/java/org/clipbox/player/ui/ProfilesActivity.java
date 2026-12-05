package org.clipbox.player.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import defpackage.bf1;
import defpackage.g62;
import defpackage.ic3;
import defpackage.ix2;
import defpackage.kc3;
import defpackage.l46;
import defpackage.lc3;
import defpackage.n;
import defpackage.p;
import defpackage.p3;
import defpackage.pi5;
import defpackage.s26;
import defpackage.tb3;
import defpackage.v01;
import defpackage.wa6;
import defpackage.xb3;
import defpackage.xv1;
import defpackage.yv;
import defpackage.zc;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.ProfilesActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfilesActivity extends zc {
    public static final /* synthetic */ int w0 = 0;
    public GridLayout q0;
    public MaterialButton r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public int v0;

    public static LinearLayout y(ProfilesActivity profilesActivity, String str, Drawable drawable, int i, int i2, boolean z, boolean z2, bf1 bf1Var, int i3) {
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) != 0 ? false : z2;
        float f = profilesActivity.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(profilesActivity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        GridLayout.LayoutParams layoutParams = new GridLayout.LayoutParams();
        layoutParams.width = ((int) (28 * f)) + i2;
        layoutParams.setMargins(0, 0, 0, (int) (22 * f));
        linearLayout.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(profilesActivity);
        frameLayout.setClickable(true);
        frameLayout.setFocusable(true);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        frameLayout.setBackgroundResource(z3 ? R.drawable.profile_add_bg : R.drawable.profile_card_bg);
        frameLayout.setForeground(profilesActivity.getDrawable(R.drawable.profile_card_ripple));
        frameLayout.setContentDescription(str);
        frameLayout.setOnClickListener(new yv(bf1Var, 9));
        if (z3) {
            ImageView imageView = new ImageView(profilesActivity);
            imageView.setImageResource(R.drawable.ic_plus);
            imageView.setImageTintList(ColorStateList.valueOf(profilesActivity.getColor(R.color.text_secondary)));
            int i4 = (int) (40 * f);
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(i4, i4, 17));
        } else {
            ImageView imageView2 = new ImageView(profilesActivity);
            imageView2.setImageDrawable(drawable);
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            frameLayout.addView(imageView2, new FrameLayout.LayoutParams(-1, -1));
            if (z4) {
                ImageView imageView3 = new ImageView(profilesActivity);
                imageView3.setImageResource(R.drawable.ic_lock);
                imageView3.setBackgroundResource(R.drawable.profile_lock_badge);
                int i5 = (int) (6 * f);
                imageView3.setPadding(i5, i5, i5, i5);
                imageView3.setImageTintList(ColorStateList.valueOf(-1));
                int i6 = (int) (30 * f);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i6, i6, 8388693);
                int i7 = (int) (7 * f);
                layoutParams2.setMargins(0, 0, i7, i7);
                frameLayout.addView(imageView3, layoutParams2);
            }
        }
        if (z) {
            View view = new View(profilesActivity);
            view.setBackgroundColor(Integer.MIN_VALUE);
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            ImageView imageView4 = new ImageView(profilesActivity);
            imageView4.setImageResource(R.drawable.ic_edit);
            imageView4.setImageTintList(ColorStateList.valueOf(-1));
            int i8 = (int) (34 * f);
            frameLayout.addView(imageView4, new FrameLayout.LayoutParams(i8, i8, 17));
        }
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(i2, i2));
        TextView textView = new TextView(profilesActivity);
        textView.setText(str);
        textView.setTextSize(15.0f);
        textView.setTextColor(profilesActivity.getColor(R.color.text_primary));
        textView.setGravity(17);
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = (int) (10 * f);
        linearLayout.addView(textView, layoutParams3);
        if (i >= 0) {
            TextView textView2 = new TextView(profilesActivity);
            List list = ix2.a;
            textView2.setText(ix2.i(profilesActivity, i));
            textView2.setMaxLines(1);
            textView2.setEllipsize(truncateAt);
            textView2.setTextSize(11.0f);
            textView2.setTypeface(textView2.getTypeface(), 1);
            textView2.setTextColor(-15000798);
            textView2.setBackgroundResource(R.drawable.profile_kids_badge);
            int i9 = (int) (9 * f);
            textView2.setPadding(i9, (int) (1 * f), i9, (int) (2 * f));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.topMargin = (int) (5 * f);
            linearLayout.addView(textView2, layoutParams4);
        }
        return linearLayout;
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, ProfilesActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 17));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xv1.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (this.u0) {
            return;
        }
        x();
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_profiles);
        final int i = 0;
        this.t0 = getIntent().getBooleanExtra("profiles_at_start", false);
        this.s0 = getIntent().getBooleanExtra("profiles_manage", false);
        ic3 ic3Var = ic3.a;
        this.v0 = ic3.c(this);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.toolbar);
        if (!this.t0) {
            materialToolbar.setNavigationIcon(R.drawable.ic_arrow_back);
            materialToolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: jc3
                public final /* synthetic */ ProfilesActivity S;

                {
                    this.S = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = i;
                    ProfilesActivity profilesActivity = this.S;
                    switch (i2) {
                        case 0:
                            int i3 = ProfilesActivity.w0;
                            if (profilesActivity.t0) {
                                profilesActivity.finishAffinity();
                            } else if (ic3.c(profilesActivity) == profilesActivity.v0) {
                                profilesActivity.finish();
                            } else {
                                profilesActivity.w();
                            }
                            break;
                        default:
                            int i4 = ProfilesActivity.w0;
                            if (profilesActivity.s0 && profilesActivity.getIntent().getBooleanExtra("profiles_welcome", false)) {
                                profilesActivity.finish();
                            } else if (!profilesActivity.s0) {
                                v01.o(profilesActivity, null, new kc3(profilesActivity, 0), 2);
                            } else {
                                profilesActivity.s0 = false;
                                profilesActivity.x();
                            }
                            break;
                    }
                }
            });
        }
        View viewFindViewById = findViewById(R.id.profilesGrid);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (GridLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.profilesManage);
        xv1.e(viewFindViewById2, "findViewById(...)");
        MaterialButton materialButton = (MaterialButton) viewFindViewById2;
        this.r0 = materialButton;
        final int i2 = 1;
        materialButton.setOnClickListener(new View.OnClickListener(this) { // from class: jc3
            public final /* synthetic */ ProfilesActivity S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ProfilesActivity profilesActivity = this.S;
                switch (i3) {
                    case 0:
                        int i4 = ProfilesActivity.w0;
                        if (profilesActivity.t0) {
                            profilesActivity.finishAffinity();
                        } else if (ic3.c(profilesActivity) == profilesActivity.v0) {
                            profilesActivity.finish();
                        } else {
                            profilesActivity.w();
                        }
                        break;
                    default:
                        int i5 = ProfilesActivity.w0;
                        if (profilesActivity.s0 && profilesActivity.getIntent().getBooleanExtra("profiles_welcome", false)) {
                            profilesActivity.finish();
                        } else if (!profilesActivity.s0) {
                            v01.o(profilesActivity, null, new kc3(profilesActivity, 0), 2);
                        } else {
                            profilesActivity.s0 = false;
                            profilesActivity.x();
                        }
                        break;
                }
            }
        });
        if (this.s0 && s26.c(this)) {
            this.s0 = false;
            v01.o(this, null, new kc3(this, i2), 2);
        }
        i().a(this, new p(this, 12));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.u0) {
            return;
        }
        x();
        l46.c(pi5.a(this), null, new p3(this, null, 6), 3);
    }

    public final void w() {
        Intent intent = new Intent(this, (Class<?>) wa6.c(this));
        intent.setFlags(intent.getFlags() & (-268468225));
        startActivity(intent);
        finishAffinity();
    }

    public final void x() {
        ic3 ic3Var = ic3.a;
        List<xb3> listE = ic3.e(this);
        boolean booleanExtra = getIntent().getBooleanExtra("profiles_welcome", false);
        TextView textView = (TextView) findViewById(R.id.profilesTitle);
        int i = R.string.profiles_manage;
        textView.setText(getString(booleanExtra ? R.string.profiles_welcome_title : this.s0 ? R.string.profiles_manage : R.string.profiles_who_title));
        findViewById(R.id.profilesSubtitle).setVisibility(booleanExtra ? 0 : 8);
        MaterialButton materialButton = this.r0;
        if (materialButton == null) {
            xv1.q("manage");
            throw null;
        }
        if (this.s0) {
            i = R.string.profiles_done;
        }
        materialButton.setText(getString(i));
        MaterialButton materialButton2 = this.r0;
        if (materialButton2 == null) {
            xv1.q("manage");
            throw null;
        }
        materialButton2.setIconResource(this.s0 ? R.drawable.ic_check : R.drawable.ic_edit);
        MaterialButton materialButton3 = this.r0;
        if (materialButton3 == null) {
            xv1.q("manage");
            throw null;
        }
        materialButton3.setVisibility(ic3.i(this) ? 0 : 8);
        float f = getResources().getDisplayMetrics().density;
        int i2 = getResources().getConfiguration().screenWidthDp;
        int size = listE.size() + (listE.size() < ic3.k(this) ? 1 : 0);
        GridLayout gridLayout = this.q0;
        if (gridLayout == null) {
            xv1.q("grid");
            throw null;
        }
        gridLayout.removeAllViews();
        GridLayout gridLayout2 = this.q0;
        if (gridLayout2 == null) {
            xv1.q("grid");
            throw null;
        }
        int i3 = 2;
        gridLayout2.setColumnCount(Math.min(i2 >= 520 ? 3 : 2, Math.max(1, size)));
        float f2 = (i2 >= 520 ? 118 : 104) * f;
        for (xb3 xb3Var : listE) {
            GridLayout gridLayout3 = this.q0;
            if (gridLayout3 == null) {
                xv1.q("grid");
                throw null;
            }
            String str = xb3Var.b;
            List list = tb3.a;
            boolean z = this.s0;
            ic3 ic3Var2 = ic3.a;
            gridLayout3.addView(y(this, str, tb3.b(this, xb3Var), xb3Var.d, (int) f2, z, ic3.j(this, xb3Var), new lc3(this, xb3Var, i3), 32));
        }
        int size2 = listE.size();
        ic3 ic3Var3 = ic3.a;
        if (size2 < ic3.k(this)) {
            GridLayout gridLayout4 = this.q0;
            if (gridLayout4 == null) {
                xv1.q("grid");
                throw null;
            }
            String string = getString(R.string.profiles_add);
            xv1.e(string, "getString(...)");
            gridLayout4.addView(y(this, string, null, -1, (int) f2, false, false, new kc3(this, 4), 64));
        }
    }
}
