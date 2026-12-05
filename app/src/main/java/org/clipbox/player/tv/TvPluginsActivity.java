package org.clipbox.player.tv;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import defpackage.a83;
import defpackage.ao4;
import defpackage.b83;
import defpackage.c24;
import defpackage.c83;
import defpackage.ea6;
import defpackage.fp;
import defpackage.g62;
import defpackage.go4;
import defpackage.gq4;
import defpackage.iq4;
import defpackage.jq4;
import defpackage.ko4;
import defpackage.kq4;
import defpackage.m3;
import defpackage.nq4;
import defpackage.oj;
import defpackage.oq4;
import defpackage.p;
import defpackage.pl4;
import defpackage.xn4;
import defpackage.xo2;
import defpackage.xv1;
import defpackage.zc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TvPluginsActivity extends zc {
    public static final /* synthetic */ int v0 = 0;
    public VerticalGridView q0;
    public TvNavBar r0;
    public final ArrayList s0 = new ArrayList();
    public xo2 t0;
    public pl4 u0;

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new go4(1, this, TvPluginsActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 2));
        super.attachBaseContext(g62.h(context));
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else {
            getWindow().setFlags(512, 512);
        }
        setContentView(R.layout.tv_activity_plugins);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        View viewFindViewById = findViewById(R.id.tvPluginsList);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (VerticalGridView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvNav);
        xv1.e(viewFindViewById2, "findViewById(...)");
        TvNavBar tvNavBar = (TvNavBar) viewFindViewById2;
        this.r0 = tvNavBar;
        View viewFindViewById3 = findViewById(R.id.tvPluginsTitle);
        xv1.e(viewFindViewById3, "findViewById(...)");
        tvNavBar.j((TextView) viewFindViewById3);
        TvNavBar tvNavBar2 = this.r0;
        if (tvNavBar2 == null) {
            xv1.q("nav");
            throw null;
        }
        View viewFindViewById4 = findViewById(R.id.tvPluginsTitle);
        Object parent = viewFindViewById4 != null ? viewFindViewById4.getParent() : null;
        tvNavBar2.g(parent instanceof View ? (View) parent : null);
        ImageView imageView = (ImageView) findViewById(R.id.tvBackdrop);
        ao4 ao4Var = ao4.a;
        Bitmap bitmapE = ao4.e();
        if (bitmapE != null) {
            imageView.setImageBitmap(bitmapE);
        }
        pl4 pl4Var = new pl4(imageView, 3);
        ao4.a(pl4Var);
        this.u0 = pl4Var;
        TvNavBar tvNavBar3 = this.r0;
        if (tvNavBar3 == null) {
            xv1.q("nav");
            throw null;
        }
        tvNavBar3.l(ea6.a(), "settings", null, new oq4(this, 1));
        xo2 xo2Var = new xo2(this, 2);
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
        verticalGridView6.setWindowAlignmentOffsetPercent(25.0f);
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
        w();
        xo2 xo2Var2 = this.t0;
        if (xo2Var2 == null) {
            xv1.q("adapter");
            throw null;
        }
        xo2Var2.notifyDataSetChanged();
        VerticalGridView verticalGridView9 = this.q0;
        if (verticalGridView9 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView9.post(new gq4(this, 0));
        i().a(this, new p(this, 22));
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        pl4 pl4Var = this.u0;
        if (pl4Var != null) {
            ao4 ao4Var = ao4.a;
            ao4.i(pl4Var);
        }
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        y();
    }

    public final void w() {
        ArrayList arrayList = this.s0;
        arrayList.clear();
        String string = getString(R.string.plugins_section_builtin);
        xv1.e(string, "getString(...)");
        arrayList.add(new jq4(string));
        String string2 = getString(R.string.plugins_builtin_title);
        xv1.e(string2, "getString(...)");
        String string3 = getString(R.string.plugins_builtin_summary);
        xv1.e(string3, "getString(...)");
        arrayList.add(new kq4(string2, string3, new nq4(this, 0), new oq4(this, 0)));
        String string4 = getString(R.string.plugins_section_external);
        xv1.e(string4, "getString(...)");
        arrayList.add(new jq4(string4));
        List listG = c83.g(this);
        Iterator it = listG.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a83 a83Var = (a83) it.next();
            String string5 = a83Var.b;
            String str = a83Var.c;
            if (c24.J(string5)) {
                string5 = getString(R.string.plugins_section_external);
                xv1.e(string5, "getString(...)");
            }
            if (!c24.J(str)) {
                string5 = getString(R.string.plugins_repo_name_version, string5, str);
                xv1.e(string5, "getString(...)");
            }
            arrayList.add(new jq4(string5));
            for (b83 b83Var : a83Var.d) {
                String str2 = b83Var.b;
                if (c24.J(str2)) {
                    str2 = b83Var.a;
                }
                arrayList.add(new kq4(str2, b83Var.c, new m3(this, b83Var, a83Var, 21), new fp(this, a83Var, b83Var, 14)));
            }
            String string6 = getString(R.string.plugins_remove_repo);
            xv1.e(string6, "getString(...)");
            arrayList.add(new iq4(string6, "", R.drawable.ic_trash, new ko4(this, a83Var, 4)));
        }
        String string7 = getString(R.string.plugins_add_repo);
        xv1.e(string7, "getString(...)");
        String string8 = listG.isEmpty() ? getString(R.string.plugins_none) : "";
        xv1.c(string8);
        arrayList.add(new iq4(string7, string8, R.drawable.ic_plus, new nq4(this, 1)));
    }

    public final void x() {
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView.setSelectedPosition(1);
        VerticalGridView verticalGridView2 = this.q0;
        if (verticalGridView2 != null) {
            verticalGridView2.post(new gq4(this, 1));
        } else {
            xv1.q("list");
            throw null;
        }
    }

    public final void y() {
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView == null) {
            xv1.q("list");
            throw null;
        }
        int selectedPosition = verticalGridView.getSelectedPosition();
        boolean z = xn4.a;
        View currentFocus = getCurrentFocus();
        VerticalGridView verticalGridView2 = this.q0;
        if (verticalGridView2 == null) {
            xv1.q("list");
            throw null;
        }
        boolean zO = xn4.o(currentFocus, verticalGridView2);
        w();
        xo2 xo2Var = this.t0;
        if (xo2Var == null) {
            xv1.q("adapter");
            throw null;
        }
        xo2Var.notifyDataSetChanged();
        if (selectedPosition < 0 || selectedPosition >= this.s0.size()) {
            return;
        }
        VerticalGridView verticalGridView3 = this.q0;
        if (verticalGridView3 == null) {
            xv1.q("list");
            throw null;
        }
        verticalGridView3.setSelectedPosition(selectedPosition);
        if (zO) {
            VerticalGridView verticalGridView4 = this.q0;
            if (verticalGridView4 != null) {
                verticalGridView4.post(new oj(this, selectedPosition, 9));
            } else {
                xv1.q("list");
                throw null;
            }
        }
    }
}
