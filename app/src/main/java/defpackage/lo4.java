package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.leanback.widget.HorizontalGridView;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.g;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvCategoryActivity;
import org.clipbox.player.tv.TvDetailActivity;
import org.clipbox.player.tv.TvMyListActivity;
import org.clipbox.player.tv.TvSearchActivity;
import org.clipbox.player.tv.widget.TvFadingGridView;
import org.clipbox.player.tv.widget.TvNavBar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lo4 extends zc {
    public static final /* synthetic */ int j1 = 0;
    public tz3 D0;
    public EditText E0;
    public View F0;
    public TextView G0;
    public cx I0;
    public String J0;
    public String K0;
    public TextView N0;
    public TextView O0;
    public TextView P0;
    public TextView Q0;
    public TextView R0;
    public rq4 S0;
    public pm4 T0;
    public int W0;
    public int X0;
    public tz3 Y0;
    public boolean a1;
    public String b1;
    public boolean c1;
    public int d1;
    public boolean e1;
    public View f1;
    public Set g1;
    public Integer h1;
    public boolean i1;
    public VerticalGridView q0;
    public TvNavBar r0;
    public HorizontalGridView s0;
    public TextView t0;
    public TextView u0;
    public ImageView v0;
    public FrameLayout w0;
    public VerticalGridView x0;
    public ImageView y0;
    public ImageView z0;
    public final ArrayList A0 = new ArrayList();
    public final ArrayList B0 = new ArrayList();
    public String C0 = "";
    public ax H0 = ax.R;
    public bx L0 = new bx(true, true);
    public final ArrayList M0 = new ArrayList();
    public String U0 = "";
    public int V0 = 5;
    public int Z0 = 1;

    public static final void A0(LinearLayout linearLayout, TextView textView, lo4 lo4Var, TextView textView2) {
        linearLayout.addView(textView2, linearLayout.indexOfChild(textView));
        lo4Var.M0.add(textView2);
    }

    public static boolean E(View view) {
        xv1.f(view, "v");
        EditText editText = view instanceof EditText ? (EditText) view : null;
        if (editText != null) {
            return editText.getSelectionStart() <= 0 && editText.getSelectionEnd() <= 0;
        }
        return true;
    }

    public static final void O(lo4 lo4Var, int i, int i2) {
        View view;
        if (lo4Var.U().getSelectedPosition() != i) {
            lo4Var.U().setSelectedPosition(i);
        }
        g gVarI = lo4Var.U().I(i);
        View viewFindViewById = (gVarI == null || (view = gVarI.itemView) == null) ? null : view.findViewById(R.id.tvCell);
        if (viewFindViewById != null) {
            viewFindViewById.requestFocus();
        } else if (i2 > 0) {
            lo4Var.U().postDelayed(new do4(i2, lo4Var, i, 0), 40L);
        }
    }

    public static final void S(lo4 lo4Var, int i, int i2) {
        View view;
        HorizontalGridView horizontalGridView = lo4Var.s0;
        if (horizontalGridView == null) {
            xv1.q("tabsView");
            throw null;
        }
        g gVarI = horizontalGridView.I(i);
        View viewFindViewById = (gVarI == null || (view = gVarI.itemView) == null) ? null : view.findViewById(R.id.tvCell);
        if (viewFindViewById == null || !viewFindViewById.requestFocus()) {
            if (i2 > 0) {
                HorizontalGridView horizontalGridView2 = lo4Var.s0;
                if (horizontalGridView2 != null) {
                    horizontalGridView2.postDelayed(new do4(i2, lo4Var, i, 1), 40L);
                    return;
                } else {
                    xv1.q("tabsView");
                    throw null;
                }
            }
            HorizontalGridView horizontalGridView3 = lo4Var.s0;
            if (horizontalGridView3 == null) {
                xv1.q("tabsView");
                throw null;
            }
            int childCount = horizontalGridView3.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                HorizontalGridView horizontalGridView4 = lo4Var.s0;
                if (horizontalGridView4 == null) {
                    xv1.q("tabsView");
                    throw null;
                }
                View childAt = horizontalGridView4.getChildAt(i3);
                View viewFindViewById2 = childAt != null ? childAt.findViewById(R.id.tvCell) : null;
                if (viewFindViewById2 != null && viewFindViewById2.requestFocus()) {
                    return;
                }
            }
        }
    }

    public static String c0(TmdbMovie tmdbMovie) {
        return t00.l(tmdbMovie.getId(), "_", xv1.a(tmdbMovie.getMediaType(), "tv") ? "tv" : "movie");
    }

    public static final void u0(lo4 lo4Var, TextView textView, boolean z) {
        if (textView == null) {
            return;
        }
        textView.setBackgroundResource(z ? R.drawable.tv_chip_selected : R.drawable.tv_chip_idle);
        textView.setTextColor(lo4Var.getColor(z ? R.color.tv_text_on_light : R.color.tv_text_primary));
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(z ? R.drawable.ic_check : 0, 0, 0, 0);
        ka4.f(textView, ColorStateList.valueOf(textView.getCurrentTextColor()));
    }

    public boolean A() {
        return false;
    }

    public boolean B() {
        return false;
    }

    public final void B0() {
        String strF;
        EditText editText = this.E0;
        ArrayList arrayList = this.B0;
        if (editText != null) {
            int i = (arrayList.isEmpty() && c24.J(this.C0)) ? 8 : 0;
            View view = this.F0;
            if (view == null) {
                Object parent = editText.getParent();
                view = parent instanceof View ? (View) parent : null;
                if (view == null) {
                    view = editText;
                }
            }
            if (view.getVisibility() != i) {
                view.setVisibility(i);
                editText.setVisibility(i);
            }
        }
        String string = c24.p0(this.C0).toString();
        if (!this.A0.isEmpty()) {
            strF = "";
        } else if (!c24.J(string) && !arrayList.isEmpty()) {
            strF = getString(R.string.tv_filter_no_matches, string);
            xv1.e(strF, "getString(...)");
        } else if (!arrayList.isEmpty() && (this.I0 != null || !this.L0.a())) {
            strF = getString(R.string.browse_no_matches);
            xv1.e(strF, "getString(...)");
        } else if (this.e1) {
            strF = getString(R.string.detail_failed_load);
            xv1.e(strF, "getString(...)");
        } else {
            strF = F();
        }
        TextView textView = this.u0;
        if (textView == null) {
            xv1.q("emptyView");
            throw null;
        }
        textView.setText(strF);
        TextView textView2 = this.u0;
        if (textView2 != null) {
            textView2.setVisibility(c24.J(strF) ? 8 : 0);
        } else {
            xv1.q("emptyView");
            throw null;
        }
    }

    public final void C(boolean z, boolean z2) {
        this.d1 = 0;
        this.c1 = z2;
        if (z) {
            w0();
            return;
        }
        x();
        if (!z2) {
            N(0);
        }
        J();
    }

    public final void C0() {
        Set set = this.g1;
        if (set == null) {
            return;
        }
        List listV = jc0.v(getString(R.string.tv_select_remove), getString(R.string.tv_select_all), getString(R.string.tv_select_done));
        String string = getString(R.string.tv_selected_count_fmt, Integer.valueOf(set.size()));
        xv1.e(string, "getString(...)");
        v01.A(this, string, listV, -1, null, null, null, new z5(set, this, 16), 240);
    }

    public boolean D() {
        return false;
    }

    public boolean D0() {
        return true;
    }

    public boolean E0() {
        return this instanceof TvCategoryActivity;
    }

    public abstract String F();

    public boolean F0() {
        return false;
    }

    public final void G() {
        this.g1 = null;
        rq4 rq4Var = this.S0;
        if (rq4Var == null) {
            xv1.q("adapter");
            throw null;
        }
        rq4Var.c = null;
        rq4Var.notifyDataSetChanged();
        s0();
    }

    public Set G0() {
        return n21.R;
    }

    public boolean H() {
        Boolean boolM = M();
        return (boolM == null && (boolM = Q()) == null && (boolM = R()) == null) ? N(0) : boolM.booleanValue();
    }

    public int H0(String str) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        return 0;
    }

    public List I(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "m");
        return j21.R;
    }

    public abstract List I0();

    public final void J() {
        int i;
        if (!r0() || this.a1 || w() || this.A0.size() >= this.V0 * 3 || (i = this.d1) >= 10) {
            return;
        }
        this.d1 = i + 1;
        U().post(new bo4(this, 1));
    }

    public boolean J0() {
        return false;
    }

    public boolean K() {
        return false;
    }

    public final void K0() {
        View view = this.f1;
        if (view == null) {
            return;
        }
        view.setVisibility((d0() == null || this.g1 != null) ? 8 : 0);
        view.setOnClickListener(new co4(this, 3));
        ImageView imageView = this.y0;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(view.getVisibility() == 0 ? (int) (4 * getResources().getDisplayMetrics().density) : getResources().getDimensionPixelSize(R.dimen.tv_safe_horizontal));
            ImageView imageView2 = this.y0;
            if (imageView2 != null) {
                imageView2.setLayoutParams(marginLayoutParams);
            }
        }
        ImageView imageView3 = this.y0;
        if (imageView3 == null) {
            return;
        }
        imageView3.setNextFocusRightId(view.getVisibility() == 0 ? view.getId() : -1);
    }

    public boolean L() {
        return this instanceof TvCategoryActivity;
    }

    public boolean L0() {
        return this instanceof TvMyListActivity;
    }

    public final Boolean M() {
        EditText editText = this.E0;
        if (editText != null && editText.isShown() && editText.requestFocus()) {
            return Boolean.TRUE;
        }
        return null;
    }

    public final boolean N(int i) {
        rq4 rq4Var = this.S0;
        if (rq4Var == null) {
            xv1.q("adapter");
            throw null;
        }
        if (rq4Var.getItemCount() == 0 || U().getVisibility() != 0) {
            return false;
        }
        U().post(new eo4(this, i, 1));
        return true;
    }

    public final Boolean P() {
        if (W().s0) {
            return Boolean.TRUE;
        }
        if (W().f()) {
            return Boolean.TRUE;
        }
        W().post(new bo4(this, 0));
        return Boolean.TRUE;
    }

    public final Boolean Q() {
        Object obj;
        ArrayList arrayList = this.M0;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!((TextView) obj).isShown());
        TextView textView = (TextView) obj;
        if (textView != null && textView.requestFocus()) {
            return Boolean.TRUE;
        }
        return null;
    }

    public final Boolean R() {
        HorizontalGridView horizontalGridView = this.s0;
        if (horizontalGridView == null) {
            xv1.q("tabsView");
            throw null;
        }
        if (horizontalGridView.getVisibility() == 0) {
            pm4 pm4Var = this.T0;
            if ((pm4Var != null ? pm4Var.f.size() : 0) != 0) {
                Iterator it = I0().iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (xv1.a(((qw2) it.next()).R, this.U0)) {
                        break;
                    }
                    i++;
                }
                int i2 = i >= 0 ? i : 0;
                HorizontalGridView horizontalGridView2 = this.s0;
                if (horizontalGridView2 == null) {
                    xv1.q("tabsView");
                    throw null;
                }
                horizontalGridView2.setSelectedPosition(i2);
                HorizontalGridView horizontalGridView3 = this.s0;
                if (horizontalGridView3 != null) {
                    horizontalGridView3.post(new eo4(this, i2, 0));
                    return Boolean.TRUE;
                }
                xv1.q("tabsView");
                throw null;
            }
        }
        return null;
    }

    public final int T() {
        VerticalGridView verticalGridViewU;
        View viewE;
        View currentFocus = getCurrentFocus();
        if (currentFocus == null) {
            return U().getSelectedPosition();
        }
        VerticalGridView verticalGridViewU2 = U();
        View viewE2 = verticalGridViewU2.E(currentFocus);
        g gVarM = viewE2 == null ? null : verticalGridViewU2.M(viewE2);
        if (gVarM == null) {
            Object parent = currentFocus.getParent();
            View view = parent instanceof View ? (View) parent : null;
            gVarM = (view == null || (viewE = (verticalGridViewU = U()).E(view)) == null) ? null : verticalGridViewU.M(viewE);
        }
        if (gVarM != null) {
            Integer numValueOf = Integer.valueOf(gVarM.getBindingAdapterPosition());
            Integer num = numValueOf.intValue() != -1 ? numValueOf : null;
            if (num != null) {
                return num.intValue();
            }
        }
        return U().getSelectedPosition();
    }

    public final VerticalGridView U() {
        VerticalGridView verticalGridView = this.q0;
        if (verticalGridView != null) {
            return verticalGridView;
        }
        xv1.q("grid");
        throw null;
    }

    public final FrameLayout V() {
        FrameLayout frameLayout = this.w0;
        if (frameLayout != null) {
            return frameLayout;
        }
        xv1.q("headerExtra");
        throw null;
    }

    public final TvNavBar W() {
        TvNavBar tvNavBar = this.r0;
        if (tvNavBar != null) {
            return tvNavBar;
        }
        xv1.q("nav");
        throw null;
    }

    public final VerticalGridView X() {
        VerticalGridView verticalGridView = this.x0;
        if (verticalGridView != null) {
            return verticalGridView;
        }
        xv1.q("overlayList");
        throw null;
    }

    public qw2 Y() {
        return null;
    }

    public boolean Z() {
        return false;
    }

    public final TextView a0(String str, boolean z) {
        float f = getResources().getDisplayMetrics().density;
        TextView textView = new TextView(this);
        textView.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, textView.getResources().getDimensionPixelSize(R.dimen.tv_filter_height));
        layoutParams.setMarginStart((int) (14 * f));
        int i = (int) (8 * f);
        layoutParams.topMargin = i;
        textView.setLayoutParams(layoutParams);
        textView.setBackgroundResource(R.drawable.tv_chip_idle);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setGravity(16);
        textView.setPadding((int) (20 * f), 0, (int) ((z ? 14 : 20) * f), 0);
        textView.setTextColor(getColor(R.color.tv_text_primary));
        textView.setTextSize(16.0f);
        textView.setMaxLines(1);
        textView.setText(str);
        textView.setCompoundDrawablePadding(i);
        if (z) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_chevron_down, 0);
            ka4.f(textView, ColorStateList.valueOf(getColor(R.color.tv_text_secondary)));
        }
        xn4.b(textView, 24.0f, false, 8);
        return textView;
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new go4(1, this, lo4.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 0));
        super.attachBaseContext(g62.h(context));
    }

    public String b0() {
        qw2 qw2Var = (qw2) ic0.V(I0());
        String str = qw2Var != null ? (String) qw2Var.R : null;
        return str == null ? "" : str;
    }

    public bf1 d0() {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0179, code lost:
    
        if (r17 != false) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01c1, code lost:
    
        if (r7 == true) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0297, code lost:
    
        if (r2.equals(java.lang.Boolean.TRUE) != false) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x02de, code lost:
    
        if (r8 != false) goto L233;
     */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchKeyEvent(android.view.KeyEvent r20) {
        /*
            Method dump skipped, instruction units count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo4.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public abstract Object e0(int i, String str, qj0 qj0Var);

    public Object f0(qj0 qj0Var) {
        return j21.R;
    }

    public final void g0(boolean z) {
        this.Y0 = l46.c(pi5.a(this), null, new ud4(this, this.U0, z, this.Z0, (qj0) null), 3);
    }

    public final void h0() {
        if (!r0() || this.a1) {
            return;
        }
        tz3 tz3Var = this.Y0;
        if (tz3Var == null || !tz3Var.a()) {
            rq4 rq4Var = this.S0;
            if (rq4Var == null) {
                xv1.q("adapter");
                throw null;
            }
            if (U().getSelectedPosition() >= rq4Var.getItemCount() - (this.V0 * 2)) {
                g0(false);
            }
        }
    }

    public boolean i0() {
        return this instanceof TvMyListActivity;
    }

    public abstract String j0();

    public boolean k0() {
        return false;
    }

    public boolean l0(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "m");
        return false;
    }

    public void o0(String str) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
    }

    /* JADX WARN: Code duplicated, block: B:129:0x04b8  */
    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        float f;
        String string;
        String string2;
        super.onCreate(bundle);
        int i2 = 1;
        xn4.a = true;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        } else {
            getWindow().setFlags(512, 512);
        }
        setContentView(R.layout.tv_activity_grid);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        View viewFindViewById = findViewById(R.id.tvGrid);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (VerticalGridView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvNav);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.r0 = (TvNavBar) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tvGridTabs);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.s0 = (HorizontalGridView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tvGridTitle);
        xv1.e(viewFindViewById4, "findViewById(...)");
        this.t0 = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tvGridEmpty);
        xv1.e(viewFindViewById5, "findViewById(...)");
        this.u0 = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tvBackdrop);
        xv1.e(viewFindViewById6, "findViewById(...)");
        this.v0 = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tvGridHeaderExtra);
        xv1.e(viewFindViewById7, "findViewById(...)");
        this.w0 = (FrameLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tvGridOverlay);
        xv1.e(viewFindViewById8, "findViewById(...)");
        this.x0 = (VerticalGridView) viewFindViewById8;
        TextView textView = this.t0;
        if (textView == null) {
            xv1.q("titleView");
            throw null;
        }
        textView.setText(q0());
        TvNavBar tvNavBarW = W();
        TextView textView2 = this.t0;
        if (textView2 == null) {
            xv1.q("titleView");
            throw null;
        }
        tvNavBarW.j(textView2);
        TvNavBar tvNavBarW2 = W();
        TextView textView3 = this.t0;
        if (textView3 == null) {
            xv1.q("titleView");
            throw null;
        }
        Object parent = textView3.getParent();
        tvNavBarW2.g(parent instanceof View ? (View) parent : null);
        TextView textView4 = this.u0;
        if (textView4 == null) {
            xv1.q("emptyView");
            throw null;
        }
        textView4.setText(F());
        ao4 ao4Var = ao4.a;
        Bitmap bitmapE = ao4.e();
        if (bitmapE != null) {
            ImageView imageView = this.v0;
            if (imageView == null) {
                xv1.q("backdrop");
                throw null;
            }
            imageView.setImageBitmap(bitmapE);
        }
        W().l(ea6.a(), j0(), new jo4(this, 3), new jo4(this, 4));
        List listI0 = I0();
        int i3 = 6;
        int i4 = 7;
        int i5 = 5;
        int i6 = 0;
        if (listI0.isEmpty()) {
            HorizontalGridView horizontalGridView = this.s0;
            if (horizontalGridView == null) {
                xv1.q("tabsView");
                throw null;
            }
            horizontalGridView.setVisibility((F0() || d0() != null) ? 4 : 8);
            f = 0.0f;
            i = R.dimen.tv_safe_horizontal;
        } else {
            HorizontalGridView horizontalGridView2 = this.s0;
            if (horizontalGridView2 == null) {
                xv1.q("tabsView");
                throw null;
            }
            horizontalGridView2.setVisibility(0);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.tv_focus_room);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.tv_safe_horizontal);
            HorizontalGridView horizontalGridView3 = this.s0;
            if (horizontalGridView3 == null) {
                xv1.q("tabsView");
                throw null;
            }
            int i7 = dimensionPixelSize2 - dimensionPixelSize;
            horizontalGridView3.setPadding(i7, 0, i7, 0);
            HorizontalGridView horizontalGridView4 = this.s0;
            if (horizontalGridView4 == null) {
                xv1.q("tabsView");
                throw null;
            }
            horizontalGridView4.setWindowAlignment(3);
            HorizontalGridView horizontalGridView5 = this.s0;
            if (horizontalGridView5 == null) {
                xv1.q("tabsView");
                throw null;
            }
            horizontalGridView5.setWindowAlignmentOffsetPercent(-1.0f);
            HorizontalGridView horizontalGridView6 = this.s0;
            if (horizontalGridView6 == null) {
                xv1.q("tabsView");
                throw null;
            }
            horizontalGridView6.setWindowAlignmentOffset(i7);
            HorizontalGridView horizontalGridView7 = this.s0;
            if (horizontalGridView7 == null) {
                xv1.q("tabsView");
                throw null;
            }
            horizontalGridView7.setItemAlignmentOffsetPercent(0.0f);
            String strB0 = b0();
            if (c24.J(strB0)) {
                strB0 = (String) ((qw2) ic0.U(listI0)).R;
            }
            jo4 jo4Var = new jo4(this, i5);
            int i8 = F0() ? R.id.tvGridSelect : 0;
            Set setG0 = G0();
            jo4 jo4Var2 = new jo4(this, i3);
            jo4 jo4Var3 = new jo4(this, i4);
            i = R.dimen.tv_safe_horizontal;
            String str = strB0;
            f = 0.0f;
            pm4 pm4Var = new pm4(listI0, str, jo4Var, i8, setG0, jo4Var2, jo4Var3);
            this.T0 = pm4Var;
            HorizontalGridView horizontalGridView8 = this.s0;
            if (horizontalGridView8 == null) {
                xv1.q("tabsView");
                throw null;
            }
            horizontalGridView8.setAdapter(pm4Var);
        }
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.tv_focus_room);
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.tv_focus_inset);
        int dimensionPixelSize5 = getResources().getDimensionPixelSize(i);
        int i9 = getResources().getDisplayMetrics().widthPixels;
        int i10 = TvNavBar.C0;
        int i11 = 2;
        int iC = (i9 - ga6.c(this)) - ((dimensionPixelSize5 - dimensionPixelSize3) * 2);
        j93 j93Var = j93.a;
        boolean zP0 = j93.p0(this);
        int iR = j93.R(this, zP0 ? 262.5f : 150.0f);
        if (iR < 1) {
            iR = 1;
        }
        int iD = q46.d(iC / iR, 3, 7);
        this.V0 = iD;
        int i12 = (iC / iD) - ((dimensionPixelSize3 + dimensionPixelSize4) * 2);
        if (i12 < 1) {
            i12 = 1;
        }
        this.W0 = i12;
        this.X0 = (int) (i12 * (zP0 ? 0.5625f : 1.5f));
        this.S0 = new rq4(this.A0, new qw2(Integer.valueOf(this.W0), Integer.valueOf(this.X0)), null, new jo4(this, i2), new jo4(this, i11), 12);
        ImageView imageView2 = (ImageView) findViewById(R.id.tvGridSelect);
        this.y0 = imageView2;
        if (imageView2 != null) {
            imageView2.setVisibility(F0() ? 0 : 8);
            xn4.b(imageView2, 26.0f, false, 12);
            imageView2.setNextFocusLeftId(R.id.tvGridTabs);
            imageView2.setNextFocusDownId(R.id.tvGrid);
            imageView2.setOnClickListener(new co4(this, i2));
        }
        View viewFindViewById9 = findViewById(R.id.tvGridListSettings);
        if (viewFindViewById9 != null) {
            xn4.b(viewFindViewById9, 26.0f, false, 12);
            viewFindViewById9.setNextFocusLeftId(R.id.tvGridSelect);
            viewFindViewById9.setNextFocusRightId(viewFindViewById9.getId());
            viewFindViewById9.setNextFocusDownId(R.id.tvGrid);
        } else {
            viewFindViewById9 = null;
        }
        this.f1 = viewFindViewById9;
        K0();
        y();
        ImageView imageView3 = (ImageView) findViewById(R.id.tvGridSelectCancel);
        this.z0 = imageView3;
        if (imageView3 != null) {
            xn4.b(imageView3, 26.0f, false, 12);
            imageView3.setNextFocusLeftId(R.id.tvGridTabs);
            imageView3.setNextFocusRightId(R.id.tvGridSelect);
            imageView3.setNextFocusDownId(R.id.tvGrid);
            imageView3.setOnClickListener(new co4(this, i11));
        }
        U().setNumColumns(this.V0);
        VerticalGridView verticalGridViewU = U();
        rq4 rq4Var = this.S0;
        if (rq4Var == null) {
            xv1.q("adapter");
            throw null;
        }
        verticalGridViewU.setAdapter(rq4Var);
        U().setItemAnimator(null);
        U().setFocusable(false);
        U().setFocusableInTouchMode(false);
        U().setDescendantFocusability(262144);
        U().setWindowAlignment(3);
        U().setWindowAlignmentOffsetPercent(-1.0f);
        U().setWindowAlignmentOffset(getResources().getDimensionPixelSize(R.dimen.tv_focus_room_v));
        U().setItemAlignmentOffsetPercent(f);
        int dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.tv_safe_horizontal) - getResources().getDimensionPixelSize(R.dimen.tv_focus_room);
        U().setPadding(dimensionPixelSize6, getResources().getDimensionPixelSize(R.dimen.tv_focus_room_v), dimensionPixelSize6, getResources().getDimensionPixelSize(R.dimen.tv_safe_vertical));
        VerticalGridView verticalGridViewU2 = U();
        TvFadingGridView tvFadingGridView = verticalGridViewU2 instanceof TvFadingGridView ? (TvFadingGridView) verticalGridViewU2 : null;
        if (tvFadingGridView != null) {
            tvFadingGridView.setFadePx(U().getPaddingTop());
            tvFadingGridView.setFadeRowsOut(true);
        }
        boolean z = xn4.a;
        xn4.r(U());
        xn4.r(X());
        U().j(new x60(this, 5));
        i().a(this, new p(this, 20));
        this.U0 = b0();
        if (L() || E0() || i0() || L0() || Z()) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.tv_grid_header, (ViewGroup) V(), false);
            V().addView(viewInflate);
            V().setVisibility(0);
            View viewFindViewById10 = viewInflate.findViewById(R.id.tvFilterPanel);
            this.F0 = viewFindViewById10;
            if (L()) {
                EditText editText = (EditText) viewInflate.findViewById(R.id.tvFilterField);
                this.E0 = editText;
                xv1.c(editText);
                xn4.f(editText, 24.0f);
                editText.addTextChangedListener(new y60(this, 4));
                editText.setOnEditorActionListener(new y2(this, 8));
                viewFindViewById10.setVisibility(8);
            } else {
                viewFindViewById10.setVisibility(8);
            }
            TextView textView5 = (TextView) viewInflate.findViewById(R.id.tvGridSort);
            LinearLayout linearLayout = (LinearLayout) viewInflate;
            if (i0()) {
                String string3 = getString(R.string.search_filter_movies);
                xv1.e(string3, "getString(...)");
                TextView textViewA0 = a0(string3, false);
                textViewA0.setOnClickListener(new co4(this, 4));
                A0(linearLayout, textView5, this, textViewA0);
                this.N0 = textViewA0;
                String string4 = getString(R.string.search_filter_series);
                xv1.e(string4, "getString(...)");
                TextView textViewA1 = a0(string4, false);
                textViewA1.setOnClickListener(new co4(this, 5));
                A0(linearLayout, textView5, this, textViewA1);
                this.O0 = textViewA1;
                t0();
            }
            if (Z()) {
                TextView textViewA2 = a0("", true);
                textViewA2.setOnClickListener(new co4(this, 6));
                A0(linearLayout, textView5, this, textViewA2);
                this.P0 = textViewA2;
                String str2 = this.b1;
                if (str2 == null) {
                    string2 = getString(R.string.browse_genre);
                } else {
                    string2 = this.K0 != null ? str2 : null;
                    if (string2 == null) {
                        string2 = getString(R.string.browse_genre);
                    }
                }
                textViewA2.setText(string2);
            }
            if (L0()) {
                TextView textViewA3 = a0("", true);
                textViewA3.setOnClickListener(new co4(this, i4));
                A0(linearLayout, textView5, this, textViewA3);
                this.Q0 = textViewA3;
                v0();
            }
            if (D()) {
                TextView textViewA4 = a0("", true);
                textViewA4.setOnClickListener(new co4(this, 8));
                A0(linearLayout, textView5, this, textViewA4);
                this.R0 = textViewA4;
                String str3 = this.J0;
                if (str3 == null || (string = ex.b(this, str3)) == null) {
                    string = getString(R.string.browse_country);
                }
                textViewA4.setText(string);
            }
            if (E0()) {
                this.G0 = textView5;
                xv1.c(textView5);
                xn4.b(textView5, 24.0f, false, 8);
                textView5.setVisibility(0);
                TextView textView6 = this.G0;
                if (textView6 != null) {
                    textView6.setText((CharSequence) ex.e(this).get(this.H0.ordinal()));
                }
                textView5.setOnClickListener(new co4(this, i6));
                this.M0.add(textView5);
            }
        }
        y();
        n0();
        if (this instanceof TvSearchActivity) {
            return;
        }
        w0();
    }

    @Override // defpackage.zc, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.r0 != null) {
            W().i();
        }
        if (this instanceof TvMyListActivity) {
            w0();
        }
    }

    public void p0(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "m");
        Intent intent = new Intent(this, (Class<?>) TvDetailActivity.class);
        intent.putExtra("tv_detail_id", tmdbMovie.getId());
        intent.putExtra("tv_detail_type", tmdbMovie.getMediaType());
        intent.putExtra("tv_detail_title", tmdbMovie.getTitle());
        intent.putExtra("tv_detail_backdrop", tmdbMovie.getBackdropPath());
        startActivity(intent);
    }

    public abstract String q0();

    public boolean r0() {
        return !(this instanceof TvMyListActivity);
    }

    public final void s0() {
        Set set = this.g1;
        TextView textView = this.t0;
        if (textView == null) {
            xv1.q("titleView");
            throw null;
        }
        textView.setText(set == null ? q0() : getString(R.string.tv_selected_count_fmt, Integer.valueOf(set.size())));
        ImageView imageView = this.y0;
        if (imageView != null) {
            imageView.setImageResource(set == null ? R.drawable.ic_trash : R.drawable.ic_trash_open);
        }
        ImageView imageView2 = this.z0;
        int i = 0;
        if (imageView2 != null) {
            imageView2.setVisibility((set == null || !F0()) ? 8 : 0);
        }
        ImageView imageView3 = this.y0;
        int i2 = R.id.tvGridSelectCancel;
        if (imageView3 != null) {
            imageView3.setNextFocusLeftId(set == null ? R.id.tvGridTabs : R.id.tvGridSelectCancel);
        }
        pm4 pm4Var = this.T0;
        if (pm4Var != null) {
            if (set == null) {
                i2 = R.id.tvGridSelect;
            }
            ArrayList arrayList = pm4Var.f;
            if (pm4Var.h != i2) {
                pm4Var.h = i2;
                if (!arrayList.isEmpty()) {
                    pm4Var.notifyItemChanged(arrayList.size() - 1);
                }
            }
        }
        K0();
        Iterator it = I0().iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (xv1.a(((qw2) it.next()).R, this.U0)) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            HorizontalGridView horizontalGridView = this.s0;
            if (horizontalGridView == null) {
                xv1.q("tabsView");
                throw null;
            }
            if (horizontalGridView.getVisibility() == 0) {
                HorizontalGridView horizontalGridView2 = this.s0;
                if (horizontalGridView2 != null) {
                    horizontalGridView2.setSelectedPosition(i);
                } else {
                    xv1.q("tabsView");
                    throw null;
                }
            }
        }
    }

    public final void t0() {
        u0(this, this.N0, this.L0.a);
        u0(this, this.O0, this.L0.b);
    }

    public final void v0() {
        Object obj;
        String string;
        cx cxVar = this.I0;
        TextView textView = this.Q0;
        if (textView == null) {
            return;
        }
        if (cxVar == null) {
            string = getString(R.string.browse_year);
        } else {
            ArrayList arrayListF = ex.f(this);
            int size = arrayListF.size();
            int i = 0;
            do {
                if (i >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayListF.get(i);
                    i++;
                }
            } while (!xv1.a(((qw2) obj).S, cxVar));
            qw2 qw2Var = (qw2) obj;
            if (qw2Var == null || (string = (String) qw2Var.R) == null) {
                string = getString(R.string.browse_year);
                xv1.e(string, "getString(...)");
            }
        }
        textView.setText(string);
    }

    public final boolean w() {
        if (!c24.J(this.C0) && !K()) {
            return false;
        }
        if (B() || (this.H0 == ax.R && this.I0 == null)) {
            return J0() || this.L0.a();
        }
        return false;
    }

    public final void w0() {
        this.d1 = 0;
        tz3 tz3Var = this.Y0;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        this.A0.clear();
        this.B0.clear();
        rq4 rq4Var = this.S0;
        if (rq4Var == null) {
            xv1.q("adapter");
            throw null;
        }
        rq4Var.notifyDataSetChanged();
        this.Z0 = 1;
        this.a1 = false;
        this.e1 = false;
        TextView textView = this.u0;
        if (textView == null) {
            xv1.q("emptyView");
            throw null;
        }
        textView.setText(getString(R.string.tv_refreshing));
        TextView textView2 = this.u0;
        if (textView2 == null) {
            xv1.q("emptyView");
            throw null;
        }
        textView2.setVisibility(0);
        g0(true);
    }

    public final void x() {
        String string = c24.p0(this.C0).toString();
        boolean zJ = c24.J(string);
        ArrayList arrayList = this.B0;
        if (!zJ && !K()) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (c24.w(((TmdbMovie) obj).getTitle(), string, true)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        ArrayList arrayList3 = this.A0;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        List list = ex.a;
        arrayList3.addAll(ex.a(arrayList, B() ? ax.R : this.H0, B() ? null : this.I0, J0() ? new bx(true, true) : this.L0));
        jv0 jv0VarC = ft4.c(new a70(arrayList4, this, 2), true);
        rq4 rq4Var = this.S0;
        if (rq4Var == null) {
            xv1.q("adapter");
            throw null;
        }
        jv0VarC.a(rq4Var);
        B0();
    }

    public bf1 x0(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "movie");
        return null;
    }

    public final void y() {
        Object objPrevious;
        ImageView imageView = this.y0;
        if (imageView != null) {
            imageView.setVisibility(F0() ? 0 : 8);
        }
        int i = D0() ? 0 : 8;
        ArrayList arrayList = this.M0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((TextView) obj).setVisibility(i);
        }
        if (I0().isEmpty()) {
            ImageView imageView2 = this.y0;
            if (imageView2 == null || imageView2.getVisibility() != 0) {
                imageView2 = null;
            }
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                ((TextView) obj2).setNextFocusDownId(imageView2 != null ? imageView2.getId() : -1);
            }
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (((TextView) objPrevious).getVisibility() != 0);
            TextView textView = (TextView) objPrevious;
            if (textView != null) {
                if (imageView2 != null) {
                    imageView2.setNextFocusUpId(textView.getId());
                }
                View view = this.f1;
                if (view != null) {
                    view.setNextFocusUpId(textView.getId());
                }
            }
        }
        qw2 qw2VarY = Y();
        rq4 rq4Var = this.S0;
        if (rq4Var == null) {
            xv1.q("adapter");
            throw null;
        }
        boolean z = rq4Var.d != null;
        rq4Var.i = qw2VarY != null ? (String) qw2VarY.R : null;
        rq4Var.j = qw2VarY != null ? ((Number) qw2VarY.S).intValue() : 0;
        rq4 rq4Var2 = this.S0;
        if (rq4Var2 == null) {
            xv1.q("adapter");
            throw null;
        }
        rq4Var2.d = qw2VarY != null ? new fo4(this, 0) : null;
        if (z != (qw2VarY != null)) {
            rq4Var2.notifyDataSetChanged();
        }
    }

    public boolean z(View view) {
        xv1.f(view, "v");
        return false;
    }

    public final void z0(boolean z) {
        HorizontalGridView horizontalGridView = this.s0;
        if (horizontalGridView != null) {
            horizontalGridView.setVisibility(z ? 0 : 8);
        } else {
            xv1.q("tabsView");
            throw null;
        }
    }

    public void m0() {
    }

    public void n0() {
    }

    public void y0(Set set) {
    }
}
