package org.clipbox.player.tv;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.leanback.widget.VerticalGridView;
import defpackage.ao4;
import defpackage.df6;
import defpackage.dm3;
import defpackage.g62;
import defpackage.ic0;
import defpackage.il4;
import defpackage.j73;
import defpackage.jc0;
import defpackage.jl4;
import defpackage.kl4;
import defpackage.n;
import defpackage.nj5;
import defpackage.o56;
import defpackage.ol4;
import defpackage.on1;
import defpackage.pl4;
import defpackage.ql4;
import defpackage.s66;
import defpackage.t00;
import defpackage.u80;
import defpackage.x60;
import defpackage.x86;
import defpackage.xn4;
import defpackage.xo2;
import defpackage.xv1;
import defpackage.zc;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvAboutActivity extends zc {
    public static final /* synthetic */ int x0 = 0;
    public VerticalGridView q0;
    public View r0;
    public xo2 t0;
    public pl4 w0;
    public final ArrayList s0 = new ArrayList();
    public final HashMap u0 = new HashMap();
    public final HashMap v0 = new HashMap();

    public static final void w(TvAboutActivity tvAboutActivity, String str, String str2) {
        Object objA;
        try {
            InputStream inputStreamOpen = tvAboutActivity.getAssets().open(str);
            xv1.e(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, u80.a), 8192);
            try {
                objA = x86.c(bufferedReader);
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        Object string = tvAboutActivity.getString(R.string.attr_license_unavailable);
        xv1.e(string, "getString(...)");
        if (objA instanceof dm3) {
            objA = string;
        }
        df6.r(tvAboutActivity, str2, (String) objA, null, null, null, null, null, null, null, null, 4088);
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, TvAboutActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 26));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object objA;
        super.onCreate(bundle);
        int i = 1;
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else {
            getWindow().setFlags(512, 512);
        }
        setContentView(R.layout.tv_activity_about);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        View viewFindViewById = findViewById(R.id.tvAboutList);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (VerticalGridView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvTopScrim);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.r0 = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.tvBackdrop);
        ao4 ao4Var = ao4.a;
        Bitmap bitmapE = ao4.e();
        if (bitmapE != null) {
            imageView.setImageBitmap(bitmapE);
        }
        int i2 = 0;
        pl4 pl4Var = new pl4(imageView, 0);
        ao4.a(pl4Var);
        this.w0 = pl4Var;
        ArrayList arrayList = this.s0;
        arrayList.clear();
        Intent intent = getIntent();
        int i3 = 3;
        if (intent == null || !intent.getBooleanExtra("tv_about_attributions", false)) {
            String string = getString(R.string.app_name);
            xv1.e(string, "getString(...)");
            String string2 = getString(R.string.about_version_fmt, "1.6.3.2", 1632);
            xv1.e(string2, "getString(...)");
            arrayList.add(new kl4(string, string2, false));
            arrayList.add(jl4.a);
            String string3 = getString(R.string.about_credits_title);
            xv1.e(string3, "getString(...)");
            Spanned spannedA = on1.a(nj5.d(getString(R.string.about_credits_body)), 63);
            xv1.e(spannedA, "fromHtml(...)");
            arrayList.add(new kl4(string3, spannedA, false));
            String string4 = getString(R.string.about_changelog_title);
            xv1.e(string4, "getString(...)");
            try {
                InputStream inputStreamOpen = getAssets().open("changelog.md");
                xv1.e(inputStreamOpen, "open(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, u80.a), 8192);
                try {
                    String strC = x86.c(bufferedReader);
                    bufferedReader.close();
                    objA = on1.a(nj5.d(strC), 63);
                    xv1.e(objA, "fromHtml(...)");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        s66.a(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                objA = o56.a(th3);
            }
            if (objA instanceof dm3) {
                objA = "";
            }
            arrayList.add(new kl4(string4, (CharSequence) objA, true));
            String string5 = getString(R.string.about_legal_title);
            xv1.e(string5, "getString(...)");
            String string6 = getString(R.string.about_disclaimer_short);
            xv1.e(string6, "getString(...)");
            arrayList.add(new kl4(string5, string6, false));
            String string7 = getString(R.string.about_disclaimer_title);
            xv1.e(string7, "getString(...)");
            String string8 = getString(R.string.about_disclaimer_long);
            xv1.e(string8, "getString(...)");
            arrayList.add(new kl4(string7, string8, true));
            String string9 = getString(R.string.about_terms_title);
            xv1.e(string9, "getString(...)");
            String string10 = getString(R.string.terms_full);
            xv1.e(string10, "getString(...)");
            arrayList.add(new kl4(string9, string10, true));
            String string11 = getString(R.string.about_privacy_title);
            xv1.e(string11, "getString(...)");
            String string12 = getString(R.string.about_privacy_subtitle);
            xv1.e(string12, "getString(...)");
            arrayList.add(new il4(string11, string12, new ol4(this, 2)));
            String string13 = getString(R.string.about_attributions_title);
            xv1.e(string13, "getString(...)");
            String string14 = getString(R.string.about_attributions_subtitle);
            xv1.e(string14, "getString(...)");
            arrayList.add(new il4(string13, string14, new ol4(this, i3)));
        } else {
            String string15 = getString(R.string.attr_section_data);
            xv1.e(string15, "getString(...)");
            arrayList.add(new kl4(string15, ic0.a0(jc0.v(getString(R.string.attr_tmdb_detail), getString(R.string.attr_tmdb_disclaimer), getString(R.string.attr_opensubs_text), getString(R.string.attr_skip_text)), "\n\n", null, null, null, 62), false));
            String string16 = getString(R.string.attr_section_libs);
            xv1.e(string16, "getString(...)");
            String strZ = t00.z("Google Cast SDK — ", getString(R.string.attr_cast_license));
            String string17 = getString(R.string.attr_cast_trademark);
            xv1.e(string17, "getString(...)");
            arrayList.add(new kl4(string16, ic0.a0(jc0.v("ExoPlayer / Media3", "AndroidX, including Leanback", strZ, string17), "\n", null, null, null, 62), false));
            String string18 = getString(R.string.attr_section_licenses);
            xv1.e(string18, "getString(...)");
            arrayList.add(new il4(string18, "Apache License 2.0", new ol4(this, i2)));
            String string19 = getString(R.string.attr_section_licenses);
            xv1.e(string19, "getString(...)");
            arrayList.add(new il4(string19, "BSD 3-Clause License", new ol4(this, i)));
        }
        xo2 xo2Var = new xo2(this, i);
        this.t0 = xo2Var;
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView.setAdapter(xo2Var);
        VerticalGridView verticalGridView2 = this.q0;
        if (verticalGridView2 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView2.setFocusable(false);
        VerticalGridView verticalGridView3 = this.q0;
        if (verticalGridView3 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView3.setFocusableInTouchMode(false);
        VerticalGridView verticalGridView4 = this.q0;
        if (verticalGridView4 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView4.setDescendantFocusability(262144);
        VerticalGridView verticalGridView5 = this.q0;
        if (verticalGridView5 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView5.setWindowAlignment(3);
        VerticalGridView verticalGridView6 = this.q0;
        if (verticalGridView6 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView6.setWindowAlignmentOffsetPercent(20.0f);
        VerticalGridView verticalGridView7 = this.q0;
        if (verticalGridView7 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView7.setItemAlignmentOffsetPercent(0.0f);
        VerticalGridView verticalGridView8 = this.q0;
        if (verticalGridView8 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView8.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.tv_safe_vertical));
        VerticalGridView verticalGridView9 = this.q0;
        if (verticalGridView9 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView9.j(new x60(this, i3));
        VerticalGridView verticalGridView10 = this.q0;
        if (verticalGridView10 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView10.setOnChildViewHolderSelectedListener(new ql4());
        VerticalGridView verticalGridView11 = this.q0;
        if (verticalGridView11 != null) {
            verticalGridView11.post(new j73(this, 16));
        } else {
            xv1.q("list");
            throw null;
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        pl4 pl4Var = this.w0;
        if (pl4Var != null) {
            ao4 ao4Var = ao4.a;
            ao4.i(pl4Var);
        }
        this.w0 = null;
        super.onDestroy();
    }
}
