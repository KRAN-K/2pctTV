package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.a70;
import defpackage.ax;
import defpackage.bk;
import defpackage.bx;
import defpackage.c24;
import defpackage.c96;
import defpackage.cx;
import defpackage.d3;
import defpackage.df1;
import defpackage.di5;
import defpackage.e60;
import defpackage.ex;
import defpackage.f74;
import defpackage.ft4;
import defpackage.g;
import defpackage.g62;
import defpackage.gv0;
import defpackage.h;
import defpackage.h60;
import defpackage.hj0;
import defpackage.i;
import defpackage.j21;
import defpackage.j93;
import defpackage.jc0;
import defpackage.jv0;
import defpackage.k60;
import defpackage.kk2;
import defpackage.l46;
import defpackage.l7;
import defpackage.lc4;
import defpackage.me4;
import defpackage.n;
import defpackage.oj;
import defpackage.p00;
import defpackage.p60;
import defpackage.pa;
import defpackage.pi5;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.s60;
import defpackage.t60;
import defpackage.t83;
import defpackage.tz3;
import defpackage.u60;
import defpackage.v5;
import defpackage.v60;
import defpackage.w60;
import defpackage.wh3;
import defpackage.x60;
import defpackage.xn4;
import defpackage.xv1;
import defpackage.y2;
import defpackage.y60;
import defpackage.yi1;
import defpackage.z5;
import defpackage.z60;
import defpackage.zc;
import defpackage.zj2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.util.AutoFitGridLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CategoryActivity extends zc {
    public static ArrayList Z0;
    public int A0;
    public p60 C0;
    public RecyclerView D0;
    public ImageView E0;
    public cx H0;
    public String I0;
    public String J0;
    public String K0;
    public String N0;
    public boolean O0;
    public int Q0;
    public TextView S0;
    public int V0;
    public int X0;
    public boolean s0;
    public int v0;
    public tz3 w0;
    public boolean x0;
    public final ArrayList q0 = new ArrayList();
    public int r0 = 1;
    public String t0 = "trending";
    public String u0 = "";
    public final LinkedHashSet y0 = new LinkedHashSet();
    public String z0 = "";
    public int B0 = 1;
    public final ArrayList F0 = new ArrayList();
    public ax G0 = ax.R;
    public bx L0 = new bx(true, true);
    public final f74 M0 = di5.e(new w60(this, 1));
    public int P0 = -1;
    public final f74 R0 = di5.e(new w60(this, 2));
    public final int T0 = 90;
    public final int U0 = 2;
    public final int W0 = 2;
    public final int Y0 = 4;

    public static final TextView N(CategoryActivity categoryActivity, float f, boolean z, LinearLayout linearLayout, boolean z2) {
        TextView textView = new TextView(categoryActivity);
        textView.setTextSize(14.0f);
        textView.setTextColor(hj0.a(textView.getContext(), R.color.text_primary));
        textView.setBackgroundResource(R.drawable.bg_season_chip);
        int i = (int) (8 * f);
        textView.setPadding((int) (16 * f), i, (int) ((z2 ? 10 : 16) * f), i);
        textView.setGravity(16);
        textView.setCompoundDrawablePadding((int) (6 * f));
        if (z2) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.ic_chevron_down, 0);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = (int) (4 * f);
        layoutParams.setMarginStart(i2);
        layoutParams.setMarginEnd(i2);
        textView.setLayoutParams(layoutParams);
        if (z) {
            textView.setFocusable(true);
            xn4.b(textView, 18.0f, false, 8);
        }
        linearLayout.addView(textView);
        return textView;
    }

    public static final void O(TextView textView, CategoryActivity categoryActivity, TextView textView2) {
        textView.setText(categoryActivity.getString(R.string.search_filter_movies));
        textView2.setText(categoryActivity.getString(R.string.search_filter_series));
        textView.setSelected(categoryActivity.L0.a);
        textView2.setSelected(categoryActivity.L0.b);
        boolean z = categoryActivity.L0.a;
        int i = R.drawable.ic_check;
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(z ? R.drawable.ic_check : 0, 0, 0, 0);
        if (!categoryActivity.L0.b) {
            i = 0;
        }
        textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(i, 0, 0, 0);
    }

    public static final void P(TextView textView, CategoryActivity categoryActivity) {
        String string;
        String str = categoryActivity.I0;
        if (str == null || (string = ex.b(categoryActivity, str)) == null) {
            string = categoryActivity.getString(R.string.browse_country);
        }
        textView.setText(string);
        textView.setSelected(categoryActivity.I0 != null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x000d  */
    public static final void Q(TextView textView, CategoryActivity categoryActivity) {
        String string = categoryActivity.K0;
        if (string == null) {
            string = categoryActivity.getString(R.string.browse_genre);
        } else {
            if (categoryActivity.J0 == null) {
                string = null;
            }
            if (string == null) {
                string = categoryActivity.getString(R.string.browse_genre);
            }
        }
        textView.setText(string);
        textView.setSelected(categoryActivity.J0 != null);
    }

    public static final void R(TextView textView, ArrayList arrayList, CategoryActivity categoryActivity) {
        Object obj;
        String string;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (xv1.a(((qw2) obj).S, categoryActivity.H0) && categoryActivity.H0 != null) {
                break;
            }
        }
        qw2 qw2Var = (qw2) obj;
        if (qw2Var == null || (string = (String) qw2Var.R) == null) {
            string = categoryActivity.getString(R.string.browse_year);
        }
        textView.setText(string);
        textView.setSelected(categoryActivity.H0 != null);
    }

    public static final void S(CategoryActivity categoryActivity) {
        if (categoryActivity.B()) {
            categoryActivity.I(false);
            RecyclerView recyclerView = categoryActivity.D0;
            if (recyclerView != null) {
                recyclerView.i0(0);
                return;
            } else {
                xv1.q("rv");
                throw null;
            }
        }
        if (categoryActivity.C() == null) {
            categoryActivity.J();
            return;
        }
        categoryActivity.J0 = null;
        categoryActivity.K0 = null;
        categoryActivity.M();
        categoryActivity.J();
    }

    public final boolean A() {
        return E() && c24.J(this.u0);
    }

    public final boolean B() {
        return xv1.a(this.t0, "recommended");
    }

    public final qw2 C() {
        return (qw2) this.M0.getValue();
    }

    public final qw2 D() {
        qw2 qw2VarC = C();
        if (qw2VarC != null) {
            qw2 qw2Var = (qw2) qw2VarC.R;
            qw2 qw2Var2 = (qw2) qw2VarC.S;
            bx bxVar = this.L0;
            boolean z = bxVar.a;
            if (z && !bxVar.b) {
                return qw2Var;
            }
            if (bxVar.b && !z) {
                return qw2Var2;
            }
        }
        return null;
    }

    public final boolean E() {
        me4 me4Var = me4.a;
        return me4.s(this.A0, this.t0) != null;
    }

    public final void F(p60 p60Var) {
        this.s0 = true;
        l46.c(pi5.a(this), null, new s60(this, this.v0, p60Var, (qj0) null, 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    public final boolean G(int i) {
        View currentFocus;
        int i2;
        View viewS;
        RecyclerView recyclerView;
        if (this.D0 != null && (currentFocus = getCurrentFocus()) != null) {
            boolean z = xn4.a;
            RecyclerView recyclerView2 = this.D0;
            if (recyclerView2 == null) {
                xv1.q("rv");
                throw null;
            }
            if (xn4.o(currentFocus, recyclerView2)) {
                RecyclerView recyclerView3 = this.D0;
                if (recyclerView3 == null) {
                    xv1.q("rv");
                    throw null;
                }
                e layoutManager = recyclerView3.getLayoutManager();
                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                if (gridLayoutManager != null) {
                    RecyclerView recyclerView4 = this.D0;
                    if (recyclerView4 == null) {
                        xv1.q("rv");
                        throw null;
                    }
                    View viewE = recyclerView4.E(currentFocus);
                    if (viewE != null) {
                        if (this.D0 == null) {
                            xv1.q("rv");
                            throw null;
                        }
                        int iL = RecyclerView.L(viewE);
                        if (iL != -1) {
                            int i3 = gridLayoutManager.F;
                            if (i3 < 1) {
                                i3 = 1;
                            }
                            RecyclerView recyclerView5 = this.D0;
                            if (recyclerView5 == null) {
                                xv1.q("rv");
                                throw null;
                            }
                            c adapter = recyclerView5.getAdapter();
                            int itemCount = (adapter != null ? adapter.getItemCount() : 0) - 1;
                            if (itemCount >= 0) {
                                wh3 wh3Var = new wh3();
                                int i4 = (i * i3) + iL;
                                wh3Var.R = i4;
                                if (i <= 0 || i4 <= itemCount) {
                                    i2 = wh3Var.R;
                                    if (i2 >= 0 && i2 <= itemCount) {
                                        viewS = gridLayoutManager.s(i2);
                                        if (viewS == null && viewS.requestFocus()) {
                                            return true;
                                        }
                                        gridLayoutManager.F0(wh3Var.R);
                                        recyclerView = this.D0;
                                        if (recyclerView != null) {
                                            recyclerView.post(new g(gridLayoutManager, wh3Var, 16));
                                            return true;
                                        }
                                        xv1.q("rv");
                                        throw null;
                                    }
                                } else if (iL / i3 != itemCount / i3) {
                                    wh3Var.R = itemCount;
                                    i2 = wh3Var.R;
                                    if (i2 >= 0) {
                                        viewS = gridLayoutManager.s(i2);
                                        if (viewS == null) {
                                        }
                                        gridLayoutManager.F0(wh3Var.R);
                                        recyclerView = this.D0;
                                        if (recyclerView != null) {
                                            recyclerView.post(new g(gridLayoutManager, wh3Var, 16));
                                            return true;
                                        }
                                        xv1.q("rv");
                                        throw null;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void H() {
        TextView textView = this.S0;
        if (textView != null) {
            textView.setText((CharSequence) ex.e(this).get(this.G0.ordinal()));
        }
        TextView textView2 = this.S0;
        if (textView2 == null) {
            return;
        }
        textView2.setSelected(this.G0 != ax.R);
    }

    public final void I(boolean z) {
        List list = ex.a;
        List listA = ex.a(this.F0, A() ? ax.R : this.G0, A() ? null : this.H0, B() ? this.L0 : new bx(true, true));
        ArrayList arrayList = this.q0;
        if (z) {
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        if (((TmdbMovie) obj).getId() == -1) {
                        }
                    }
                }
            }
            jv0 jv0VarC = ft4.c(new a70(new ArrayList(arrayList), listA, 0), false);
            arrayList.clear();
            arrayList.addAll(listA);
            p60 p60Var = this.C0;
            if (p60Var != null) {
                jv0VarC.a(p60Var);
                return;
            } else {
                xv1.q("gridAdapter");
                throw null;
            }
        }
        arrayList.clear();
        arrayList.addAll(listA);
        p60 p60Var2 = this.C0;
        if (p60Var2 != null) {
            p60Var2.notifyDataSetChanged();
        } else {
            xv1.q("gridAdapter");
            throw null;
        }
    }

    public final void J() {
        this.v0++;
        this.r0 = 1;
        this.X0 = 0;
        this.V0 = 0;
        this.B0 = 1;
        this.F0.clear();
        this.q0.clear();
        p60 p60Var = this.C0;
        if (p60Var == null) {
            xv1.q("gridAdapter");
            throw null;
        }
        p60Var.notifyDataSetChanged();
        RecyclerView recyclerView = this.D0;
        if (recyclerView == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView.i0(0);
        p60 p60Var2 = this.C0;
        if (p60Var2 != null) {
            F(p60Var2);
        } else {
            xv1.q("gridAdapter");
            throw null;
        }
    }

    public final void K(int i) {
        int i2;
        RecyclerView recyclerView;
        View viewS;
        if (c96.c(this) && (i2 = this.P0) >= 0 && (recyclerView = this.D0) != null) {
            c adapter = recyclerView.getAdapter();
            if (i2 >= (adapter != null ? adapter.getItemCount() : 0)) {
                this.P0 = -1;
                return;
            }
            RecyclerView recyclerView2 = this.D0;
            if (recyclerView2 == null) {
                xv1.q("rv");
                throw null;
            }
            e layoutManager = recyclerView2.getLayoutManager();
            if (layoutManager != null && (viewS = layoutManager.s(i2)) != null && viewS.requestFocus()) {
                this.P0 = -1;
                return;
            }
            if (i >= 4) {
                this.P0 = -1;
                return;
            }
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            if (gridLayoutManager != null) {
                gridLayoutManager.s1(i2, this.Q0);
            }
            RecyclerView recyclerView3 = this.D0;
            if (recyclerView3 != null) {
                recyclerView3.post(new oj(this, i, 3));
            } else {
                xv1.q("rv");
                throw null;
            }
        }
    }

    public final String L() {
        LinkedHashSet linkedHashSet = this.y0;
        if (linkedHashSet.isEmpty()) {
            String string = getString(R.string.select_items_to_remove);
            xv1.e(string, "getString(...)");
            return string;
        }
        String string2 = getString(R.string.items_selected_fmt, Integer.valueOf(linkedHashSet.size()));
        xv1.e(string2, "getString(...)");
        return string2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    public final void M() {
        LinearLayout linearLayout;
        String str;
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) findViewById(R.id.shelfScroll);
        if (horizontalScrollView == null || (linearLayout = (LinearLayout) findViewById(R.id.shelfRow)) == null) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        boolean zC = c96.c(this);
        linearLayout.removeAllViews();
        final int i = 1;
        final int i2 = 0;
        if (this.N0 == null) {
            e60 e60Var = e60.a;
            String str2 = this.t0;
            xv1.f(str2, "kind");
            if (str2.equals("trending") || B() || C() != null) {
                final TextView textViewN = N(this, f, zC, linearLayout, false);
                final TextView textViewN2 = N(this, f, zC, linearLayout, false);
                O(textViewN, this, textViewN2);
                textViewN.setOnClickListener(new View.OnClickListener(this) { // from class: f60
                    public final /* synthetic */ CategoryActivity S;

                    {
                        this.S = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = i2;
                        TextView textView = textViewN2;
                        TextView textView2 = textViewN;
                        CategoryActivity categoryActivity = this.S;
                        switch (i3) {
                            case 0:
                                ArrayList arrayList = CategoryActivity.Z0;
                                categoryActivity.L0 = categoryActivity.L0.b();
                                CategoryActivity.O(textView2, categoryActivity, textView);
                                CategoryActivity.S(categoryActivity);
                                break;
                            default:
                                ArrayList arrayList2 = CategoryActivity.Z0;
                                categoryActivity.L0 = categoryActivity.L0.c();
                                CategoryActivity.O(textView2, categoryActivity, textView);
                                CategoryActivity.S(categoryActivity);
                                break;
                        }
                    }
                });
                textViewN2.setOnClickListener(new View.OnClickListener(this) { // from class: f60
                    public final /* synthetic */ CategoryActivity S;

                    {
                        this.S = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = i;
                        TextView textView = textViewN2;
                        TextView textView2 = textViewN;
                        CategoryActivity categoryActivity = this.S;
                        switch (i3) {
                            case 0:
                                ArrayList arrayList = CategoryActivity.Z0;
                                categoryActivity.L0 = categoryActivity.L0.b();
                                CategoryActivity.O(textView2, categoryActivity, textView);
                                CategoryActivity.S(categoryActivity);
                                break;
                            default:
                                ArrayList arrayList2 = CategoryActivity.Z0;
                                categoryActivity.L0 = categoryActivity.L0.c();
                                CategoryActivity.O(textView2, categoryActivity, textView);
                                CategoryActivity.S(categoryActivity);
                                break;
                        }
                    }
                });
            }
        }
        if (E()) {
            TextView textViewN3 = N(this, f, zC, linearLayout, true);
            Q(textViewN3, this);
            textViewN3.setOnClickListener(new v5(this, textViewN3, 3));
        }
        e60 e60Var2 = e60.a;
        String str3 = this.t0;
        xv1.f(str3, "kind");
        if (str3.equals("trending") || B()) {
            final TextView textViewN4 = N(this, f, zC, linearLayout, true);
            final ArrayList arrayListF = ex.f(this);
            R(textViewN4, arrayListF, this);
            textViewN4.setOnClickListener(new View.OnClickListener(this) { // from class: g60
                public final /* synthetic */ CategoryActivity S;

                {
                    this.S = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    int i4 = -1;
                    int i5 = 0;
                    TextView textView = textViewN4;
                    ArrayList arrayList = arrayListF;
                    CategoryActivity categoryActivity = this.S;
                    switch (i3) {
                        case 0:
                            ArrayList arrayList2 = CategoryActivity.Z0;
                            xv1.c(view);
                            ArrayList arrayList3 = new ArrayList(kc0.B(arrayList, 10));
                            int size = arrayList.size();
                            int i6 = 0;
                            while (i6 < size) {
                                Object obj = arrayList.get(i6);
                                i6++;
                                arrayList3.add((String) ((qw2) obj).R);
                            }
                            int size2 = arrayList.size();
                            int i7 = 0;
                            while (i7 < size2) {
                                Object obj2 = arrayList.get(i7);
                                i7++;
                                if (xv1.a(((qw2) obj2).S, categoryActivity.H0)) {
                                    i4 = i5;
                                    categoryActivity.y(view, arrayList3, i4, new b70(categoryActivity, arrayList, textView, 1));
                                } else {
                                    i5++;
                                }
                                break;
                            }
                            categoryActivity.y(view, arrayList3, i4, new b70(categoryActivity, arrayList, textView, 1));
                            break;
                        default:
                            ArrayList arrayList4 = CategoryActivity.Z0;
                            xv1.c(view);
                            ArrayList arrayList5 = new ArrayList(kc0.B(arrayList, 10));
                            int size3 = arrayList.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                Object obj3 = arrayList.get(i8);
                                i8++;
                                arrayList5.add((String) ((qw2) obj3).R);
                            }
                            int size4 = arrayList.size();
                            int i9 = 0;
                            while (i9 < size4) {
                                Object obj4 = arrayList.get(i9);
                                i9++;
                                if (xv1.a(((qw2) obj4).S, categoryActivity.I0)) {
                                    i4 = i5;
                                    categoryActivity.y(view, arrayList5, i4, new b70(categoryActivity, arrayList, textView, 2));
                                } else {
                                    i5++;
                                }
                                break;
                            }
                            categoryActivity.y(view, arrayList5, i4, new b70(categoryActivity, arrayList, textView, 2));
                            break;
                    }
                }
            });
        } else if (E()) {
            me4 me4Var = me4.a;
            String str4 = this.t0;
            int i3 = this.A0;
            xv1.f(str4, "kind");
            lc4 lc4VarS = me4.s(i3, str4);
            if (lc4VarS == null || (str = lc4VarS.b) == null || !c24.w(str, "_date.", false)) {
                final TextView textViewN5 = N(this, f, zC, linearLayout, true);
                final ArrayList arrayListF2 = ex.f(this);
                R(textViewN5, arrayListF2, this);
                textViewN5.setOnClickListener(new View.OnClickListener(this) { // from class: g60
                    public final /* synthetic */ CategoryActivity S;

                    {
                        this.S = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i2;
                        int i5 = -1;
                        int i6 = 0;
                        TextView textView = textViewN5;
                        ArrayList arrayList = arrayListF2;
                        CategoryActivity categoryActivity = this.S;
                        switch (i4) {
                            case 0:
                                ArrayList arrayList2 = CategoryActivity.Z0;
                                xv1.c(view);
                                ArrayList arrayList3 = new ArrayList(kc0.B(arrayList, 10));
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    arrayList3.add((String) ((qw2) obj).R);
                                }
                                int size2 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    if (xv1.a(((qw2) obj2).S, categoryActivity.H0)) {
                                        i5 = i6;
                                        categoryActivity.y(view, arrayList3, i5, new b70(categoryActivity, arrayList, textView, 1));
                                    } else {
                                        i6++;
                                    }
                                    break;
                                }
                                categoryActivity.y(view, arrayList3, i5, new b70(categoryActivity, arrayList, textView, 1));
                                break;
                            default:
                                ArrayList arrayList4 = CategoryActivity.Z0;
                                xv1.c(view);
                                ArrayList arrayList5 = new ArrayList(kc0.B(arrayList, 10));
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj3 = arrayList.get(i9);
                                    i9++;
                                    arrayList5.add((String) ((qw2) obj3).R);
                                }
                                int size4 = arrayList.size();
                                int i10 = 0;
                                while (i10 < size4) {
                                    Object obj4 = arrayList.get(i10);
                                    i10++;
                                    if (xv1.a(((qw2) obj4).S, categoryActivity.I0)) {
                                        i5 = i6;
                                        categoryActivity.y(view, arrayList5, i5, new b70(categoryActivity, arrayList, textView, 2));
                                    } else {
                                        i6++;
                                    }
                                    break;
                                }
                                categoryActivity.y(view, arrayList5, i5, new b70(categoryActivity, arrayList, textView, 2));
                                break;
                        }
                    }
                });
            }
        }
        if (E()) {
            final TextView textViewN6 = N(this, f, zC, linearLayout, true);
            final ArrayList arrayListC = ex.c(this);
            P(textViewN6, this);
            textViewN6.setOnClickListener(new View.OnClickListener(this) { // from class: g60
                public final /* synthetic */ CategoryActivity S;

                {
                    this.S = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i;
                    int i5 = -1;
                    int i6 = 0;
                    TextView textView = textViewN6;
                    ArrayList arrayList = arrayListC;
                    CategoryActivity categoryActivity = this.S;
                    switch (i4) {
                        case 0:
                            ArrayList arrayList2 = CategoryActivity.Z0;
                            xv1.c(view);
                            ArrayList arrayList3 = new ArrayList(kc0.B(arrayList, 10));
                            int size = arrayList.size();
                            int i7 = 0;
                            while (i7 < size) {
                                Object obj = arrayList.get(i7);
                                i7++;
                                arrayList3.add((String) ((qw2) obj).R);
                            }
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (i8 < size2) {
                                Object obj2 = arrayList.get(i8);
                                i8++;
                                if (xv1.a(((qw2) obj2).S, categoryActivity.H0)) {
                                    i5 = i6;
                                    categoryActivity.y(view, arrayList3, i5, new b70(categoryActivity, arrayList, textView, 1));
                                } else {
                                    i6++;
                                }
                                break;
                            }
                            categoryActivity.y(view, arrayList3, i5, new b70(categoryActivity, arrayList, textView, 1));
                            break;
                        default:
                            ArrayList arrayList4 = CategoryActivity.Z0;
                            xv1.c(view);
                            ArrayList arrayList5 = new ArrayList(kc0.B(arrayList, 10));
                            int size3 = arrayList.size();
                            int i9 = 0;
                            while (i9 < size3) {
                                Object obj3 = arrayList.get(i9);
                                i9++;
                                arrayList5.add((String) ((qw2) obj3).R);
                            }
                            int size4 = arrayList.size();
                            int i10 = 0;
                            while (i10 < size4) {
                                Object obj4 = arrayList.get(i10);
                                i10++;
                                if (xv1.a(((qw2) obj4).S, categoryActivity.I0)) {
                                    i5 = i6;
                                    categoryActivity.y(view, arrayList5, i5, new b70(categoryActivity, arrayList, textView, 2));
                                } else {
                                    i6++;
                                }
                                break;
                            }
                            categoryActivity.y(view, arrayList5, i5, new b70(categoryActivity, arrayList, textView, 2));
                            break;
                    }
                }
            });
        }
        if (zC) {
            TextView textViewN7 = N(this, f, zC, linearLayout, true);
            this.S0 = textViewN7;
            H();
            textViewN7.setOnClickListener(new h60(this, i2));
        }
        this.O0 = false;
        horizontalScrollView.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    public final void T() {
        boolean z;
        if (this.E0 == null) {
            return;
        }
        RecyclerView recyclerView = this.D0;
        if (recyclerView == null) {
            xv1.q("rv");
            throw null;
        }
        if (recyclerView.canScrollVertically(1)) {
            RecyclerView recyclerView2 = this.D0;
            if (recyclerView2 == null) {
                xv1.q("rv");
                throw null;
            }
            z = ((float) recyclerView2.computeVerticalScrollOffset()) < ((float) 48) * getResources().getDisplayMetrics().density;
        }
        ImageView imageView = this.E0;
        if (imageView == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        if (xv1.a(imageView.getTag(), Boolean.valueOf(z))) {
            return;
        }
        ImageView imageView2 = this.E0;
        if (imageView2 == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        imageView2.setTag(Boolean.valueOf(z));
        ImageView imageView3 = this.E0;
        if (imageView3 == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        imageView3.animate().cancel();
        if (!z) {
            ImageView imageView4 = this.E0;
            if (imageView4 != null) {
                imageView4.animate().alpha(0.0f).setDuration(150L).withEndAction(new d3(this, 20)).start();
                return;
            } else {
                xv1.q("scrollIndicator");
                throw null;
            }
        }
        ImageView imageView5 = this.E0;
        if (imageView5 == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        if (imageView5.getVisibility() != 0) {
            ImageView imageView6 = this.E0;
            if (imageView6 == null) {
                xv1.q("scrollIndicator");
                throw null;
            }
            imageView6.setAlpha(0.0f);
            ImageView imageView7 = this.E0;
            if (imageView7 == null) {
                xv1.q("scrollIndicator");
                throw null;
            }
            imageView7.setVisibility(0);
        }
        ImageView imageView8 = this.E0;
        if (imageView8 != null) {
            imageView8.animate().alpha(0.9f).setDuration(150L).start();
        } else {
            xv1.q("scrollIndicator");
            throw null;
        }
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, CategoryActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 5));
        super.attachBaseContext(g62.h(context));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:44:0x0099  */
    /* JADX WARN: Code duplicated, block: B:45:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00cc, code lost:
    
        if (G(1) != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x011e, code lost:
    
        if (defpackage.xn4.l(r0) != false) goto L94;
     */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r9) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.CategoryActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v18, types: [j21] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MaterialToolbar materialToolbar;
        ?? arrayList;
        final int i = 0;
        if (c96.c(this)) {
            setRequestedOrientation(0);
        }
        boolean zC = c96.c(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_category);
        int i2 = 4;
        findViewById(android.R.id.content).post(new bk(i2, this, zC));
        pa.a(this);
        String stringExtra = getIntent().getStringExtra("title");
        if (stringExtra == null) {
            stringExtra = "Category";
        }
        String stringExtra2 = getIntent().getStringExtra("kind");
        if (stringExtra2 == null) {
            stringExtra2 = "trending";
        }
        this.t0 = stringExtra2;
        this.A0 = getIntent().getIntExtra("genre_id", 0);
        String stringExtra3 = getIntent().getStringExtra("side");
        if (stringExtra3 == null || (!stringExtra3.equals("movies") && !stringExtra3.equals("tv"))) {
            stringExtra3 = null;
        }
        this.N0 = stringExtra3;
        if (stringExtra3 != null) {
            this.L0 = new bx(stringExtra3.equals("movies"), stringExtra3.equals("tv"));
        }
        final int i3 = 1;
        if (this.N0 == null && C() != null) {
            me4 me4Var = me4.a;
            if (me4.l(this.A0, this.t0) == null) {
                this.L0 = me4.X(this.t0) ? new bx(false, true) : new bx(true, false);
            }
        }
        int intExtra = getIntent().getIntExtra("start_page", 1);
        if (intExtra < 1) {
            intExtra = 1;
        }
        this.B0 = intExtra;
        MaterialToolbar materialToolbar2 = (MaterialToolbar) findViewById(R.id.toolbar);
        materialToolbar2.setTitle(stringExtra);
        this.z0 = stringExtra;
        materialToolbar2.setNavigationOnClickListener(new v5(this, materialToolbar2, i2));
        View viewFindViewById = findViewById(R.id.searchContainer);
        me4 me4Var2 = me4.a;
        final int i4 = 2;
        if (me4.s(this.A0, this.t0) != null) {
            viewFindViewById.setVisibility(0);
            EditText editText = (EditText) findViewById(R.id.categorySearch);
            String string = getString(R.string.search_in_network, stringExtra);
            xv1.e(string, "getString(...)");
            editText.setHint(string);
            editText.setFocusable(true);
            editText.setFocusableInTouchMode(true);
            editText.setCursorVisible(true);
            viewFindViewById.setOnClickListener(new i(new z5(editText, this, i4), 4));
            M();
            editText.addTextChangedListener(new y60(this, i));
            editText.setOnEditorActionListener(new y2(this, i4));
            if (c96.c(this)) {
                viewFindViewById.setFocusable(true);
                viewFindViewById.setFocusableInTouchMode(true);
                xn4.b(viewFindViewById, 12.0f, false, 8);
            }
        } else {
            viewFindViewById.setVisibility(8);
            e60 e60Var = e60.a;
            String str = this.t0;
            xv1.f(str, "kind");
            if (str.equals("trending") || B()) {
                M();
            }
        }
        if (c96.c(this)) {
            RecyclerView recyclerView = (RecyclerView) findViewById(R.id.grid);
            materialToolbar = materialToolbar2;
            final z60 z60Var = new z60(this, viewFindViewById, materialToolbar, (int) (8 * getResources().getDisplayMetrics().density), recyclerView);
            materialToolbar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: l60
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                    int i13 = i;
                    z60 z60Var2 = z60Var;
                    switch (i13) {
                        case 0:
                            ArrayList arrayList2 = CategoryActivity.Z0;
                            z60Var2.invoke();
                            break;
                        case 1:
                            ArrayList arrayList3 = CategoryActivity.Z0;
                            z60Var2.invoke();
                            break;
                        default:
                            ArrayList arrayList4 = CategoryActivity.Z0;
                            z60Var2.invoke();
                            break;
                    }
                }
            });
            viewFindViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: l60
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                    int i13 = i3;
                    z60 z60Var2 = z60Var;
                    switch (i13) {
                        case 0:
                            ArrayList arrayList2 = CategoryActivity.Z0;
                            z60Var2.invoke();
                            break;
                        case 1:
                            ArrayList arrayList3 = CategoryActivity.Z0;
                            z60Var2.invoke();
                            break;
                        default:
                            ArrayList arrayList4 = CategoryActivity.Z0;
                            z60Var2.invoke();
                            break;
                    }
                }
            });
            View viewFindViewById2 = findViewById(R.id.shelfScroll);
            if (viewFindViewById2 != null) {
                viewFindViewById2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: l60
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                        int i13 = i4;
                        z60 z60Var2 = z60Var;
                        switch (i13) {
                            case 0:
                                ArrayList arrayList2 = CategoryActivity.Z0;
                                z60Var2.invoke();
                                break;
                            case 1:
                                ArrayList arrayList3 = CategoryActivity.Z0;
                                z60Var2.invoke();
                                break;
                            default:
                                ArrayList arrayList4 = CategoryActivity.Z0;
                                z60Var2.invoke();
                                break;
                        }
                    }
                });
            }
            recyclerView.getViewTreeObserver().addOnPreDrawListener(new t60(materialToolbar, recyclerView, z60Var));
        } else {
            materialToolbar = materialToolbar2;
        }
        i().a(this, new u60(this, materialToolbar));
        materialToolbar.m(R.menu.category_menu);
        boolean zA = xv1.a(this.t0, "continue");
        MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(R.id.action_select);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(zA);
        }
        materialToolbar.setOnMenuItemClickListener(new p00(this, materialToolbar, 3));
        View viewFindViewById3 = findViewById(R.id.grid);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.D0 = (RecyclerView) viewFindViewById3;
        ArrayList arrayList2 = Z0;
        if (arrayList2 != null) {
            arrayList = new ArrayList();
            int size = arrayList2.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((TmdbMovie) obj).getId() != -1) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = 0;
        }
        if (arrayList == 0) {
            arrayList = j21.R;
        }
        Z0 = null;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList3 = this.q0;
        if (zIsEmpty) {
            ArrayList arrayList4 = new ArrayList(18);
            for (int i6 = 0; i6 < 18; i6++) {
                arrayList4.add(new TmdbMovie(-1, "Loading...", null, null, "", "", 0.0d, "", null, 0, false, null, null, 7936, null));
            }
            arrayList3.addAll(arrayList4);
        } else {
            arrayList3.addAll(arrayList);
            this.F0.addAll(arrayList);
            arrayList.size();
        }
        this.C0 = new p60(arrayList3, new v60(this, 0), new w60(this, i), new v60(this, 1), new v60(this, 2), xv1.a(this.t0, "continue"), new v60(this, 3));
        RecyclerView recyclerView2 = this.D0;
        if (recyclerView2 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView2.setLayoutManager(new AutoFitGridLayoutManager(this));
        RecyclerView recyclerView3 = this.D0;
        if (recyclerView3 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView3.setFocusable(false);
        RecyclerView recyclerView4 = this.D0;
        if (recyclerView4 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView4.setFocusableInTouchMode(false);
        RecyclerView recyclerView5 = this.D0;
        if (recyclerView5 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView5.setDescendantFocusability(262144);
        if (c96.c(this)) {
            RecyclerView recyclerView6 = this.D0;
            if (recyclerView6 == null) {
                xv1.q("rv");
                throw null;
            }
            if (recyclerView6.getItemDecorationCount() == 0) {
                RecyclerView recyclerView7 = this.D0;
                if (recyclerView7 == null) {
                    xv1.q("rv");
                    throw null;
                }
                recyclerView7.i(new yi1((int) (8 * getResources().getDisplayMetrics().density)));
                RecyclerView recyclerView8 = this.D0;
                if (recyclerView8 == null) {
                    xv1.q("rv");
                    throw null;
                }
                recyclerView8.setClipToPadding(false);
            }
        }
        RecyclerView recyclerView9 = this.D0;
        if (recyclerView9 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView9.setItemAnimator(null);
        RecyclerView recyclerView10 = this.D0;
        if (recyclerView10 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView10.setChildDrawingOrderCallback(new l7(this, 4));
        RecyclerView recyclerView11 = this.D0;
        if (recyclerView11 == null) {
            xv1.q("rv");
            throw null;
        }
        p60 p60Var = this.C0;
        if (p60Var == null) {
            xv1.q("gridAdapter");
            throw null;
        }
        recyclerView11.setAdapter(p60Var);
        RecyclerView recyclerView12 = this.D0;
        if (recyclerView12 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView12.j(new x60(this, i));
        View viewFindViewById4 = findViewById(R.id.scrollIndicator);
        xv1.e(viewFindViewById4, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById4;
        this.E0 = imageView;
        imageView.setOnClickListener(new h60(this, i3));
        RecyclerView recyclerView13 = this.D0;
        if (recyclerView13 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView13.getViewTreeObserver().addOnGlobalLayoutListener(new h(this, i4));
        p60 p60Var2 = this.C0;
        if (p60Var2 == null) {
            xv1.q("gridAdapter");
            throw null;
        }
        F(p60Var2);
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        p60 p60Var;
        super.onResume();
        j93 j93Var = j93.a;
        if (j93.L(this, ((Number) this.R0.getValue()).intValue()) || (p60Var = this.C0) == null) {
            return;
        }
        p60Var.notifyItemRangeChanged(0, p60Var.a.size());
        K(0);
    }

    public final void w(String str) {
        if (str.equals(this.u0)) {
            return;
        }
        this.u0 = str;
        this.v0++;
        this.r0 = 1;
        this.V0 = 0;
        this.F0.clear();
        this.q0.clear();
        p60 p60Var = this.C0;
        if (p60Var == null) {
            xv1.q("gridAdapter");
            throw null;
        }
        p60Var.notifyDataSetChanged();
        RecyclerView recyclerView = this.D0;
        if (recyclerView == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView.i0(0);
        p60 p60Var2 = this.C0;
        if (p60Var2 != null) {
            F(p60Var2);
        } else {
            xv1.q("gridAdapter");
            throw null;
        }
    }

    public final void x() {
        this.X0 = 0;
        this.V0 = 0;
        if (A()) {
            J();
            return;
        }
        I(false);
        RecyclerView recyclerView = this.D0;
        if (recyclerView != null) {
            recyclerView.i0(0);
        } else {
            xv1.q("rv");
            throw null;
        }
    }

    public final void y(View view, ArrayList arrayList, int i, df1 df1Var) {
        t83 t83Var = new t83(this, view);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            zj2 zj2Var = t83Var.a;
            if (i3 >= size) {
                zj2Var.setGroupCheckable(0, true, true);
                if (i >= 0 && i < arrayList.size()) {
                    zj2Var.getItem(i).setChecked(true);
                }
                t83Var.d = new k60(i, df1Var);
                kk2 kk2Var = t83Var.c;
                if (!kk2Var.b()) {
                    if (kk2Var.e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    kk2Var.d(0, 0, false, false);
                }
                int i4 = gv0.a;
                gv0.c(t83Var);
                return;
            }
            Object obj = arrayList.get(i3);
            i3++;
            int i5 = i2 + 1;
            if (i2 < 0) {
                jc0.A();
                throw null;
            }
            zj2Var.a(0, i2, i2, (String) obj).setCheckable(true);
            i2 = i5;
        }
    }

    public final void z(MaterialToolbar materialToolbar) {
        this.x0 = false;
        this.y0.clear();
        MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(R.id.action_select);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(xv1.a(this.t0, "continue"));
        }
        MenuItem menuItemFindItem2 = materialToolbar.getMenu().findItem(R.id.action_filter);
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setVisible(true);
        }
        MenuItem menuItemFindItem3 = materialToolbar.getMenu().findItem(R.id.action_select_all);
        if (menuItemFindItem3 != null) {
            menuItemFindItem3.setVisible(false);
        }
        MenuItem menuItemFindItem4 = materialToolbar.getMenu().findItem(R.id.action_delete);
        if (menuItemFindItem4 != null) {
            menuItemFindItem4.setVisible(false);
        }
        materialToolbar.setTitle(this.z0);
        p60 p60Var = this.C0;
        if (p60Var != null) {
            p60Var.notifyDataSetChanged();
        } else {
            xv1.q("gridAdapter");
            throw null;
        }
    }
}
