package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import defpackage.bk;
import defpackage.bw4;
import defpackage.c24;
import defpackage.c96;
import defpackage.cw;
import defpackage.cw4;
import defpackage.di5;
import defpackage.dy;
import defpackage.e26;
import defpackage.f74;
import defpackage.f91;
import defpackage.g62;
import defpackage.hj0;
import defpackage.i;
import defpackage.ic0;
import defpackage.ix2;
import defpackage.j21;
import defpackage.j93;
import defpackage.jn1;
import defpackage.kc0;
import defpackage.l46;
import defpackage.me4;
import defpackage.mf0;
import defpackage.mo2;
import defpackage.n;
import defpackage.n84;
import defpackage.o84;
import defpackage.oo2;
import defpackage.p;
import defpackage.p00;
import defpackage.pa;
import defpackage.pi5;
import defpackage.q;
import defpackage.qj0;
import defpackage.qo2;
import defpackage.ro2;
import defpackage.rq;
import defpackage.sc0;
import defpackage.xn4;
import defpackage.xo2;
import defpackage.xv1;
import defpackage.y60;
import defpackage.zc;
import defpackage.zo2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.MyListActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MyListActivity extends zc {
    public static final /* synthetic */ int G0 = 0;
    public final LinkedHashSet A0;
    public final qo2 B0;
    public final ro2 C0;
    public final ro2 D0;
    public final ro2 E0;
    public final f74 F0;
    public ViewPager2 q0;
    public String r0 = "";
    public Object s0;
    public Object t0;
    public Object u0;
    public Object v0;
    public final f74 w0;
    public String x0;
    public int y0;
    public boolean z0;

    public MyListActivity() {
        j21 j21Var = j21.R;
        this.s0 = j21Var;
        this.t0 = j21Var;
        this.u0 = j21Var;
        this.v0 = j21Var;
        this.w0 = di5.e(new ro2(this, 5));
        this.A0 = new LinkedHashSet();
        this.B0 = new qo2(this, 1);
        this.C0 = new ro2(this, 2);
        this.D0 = new ro2(this, 1);
        this.E0 = new ro2(this, 6);
        this.F0 = di5.e(new ro2(this, 4));
    }

    public static final boolean E(boolean z, MyListActivity myListActivity, int i, String str) {
        me4 me4Var = me4.a;
        if (c24.J(str)) {
            str = "movie";
        }
        if (me4.P(i, str)) {
            return false;
        }
        if (!z) {
            return true;
        }
        List list = ix2.a;
        return !ix2.b(myListActivity, me4.m(i));
    }

    public static void G(ImageView imageView, boolean z) {
        if (xv1.a(imageView.getTag(), Boolean.valueOf(z))) {
            return;
        }
        imageView.setTag(Boolean.valueOf(z));
        imageView.animate().cancel();
        if (!z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = imageView.animate().alpha(0.0f);
            xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
            e26.a(viewPropertyAnimatorAlpha, 150L).withEndAction(new q(imageView, 2)).start();
        } else {
            if (imageView.getVisibility() != 0) {
                imageView.setAlpha(0.0f);
                imageView.setVisibility(0);
            }
            ViewPropertyAnimator viewPropertyAnimatorAlpha2 = imageView.animate().alpha(0.9f);
            xv1.e(viewPropertyAnimatorAlpha2, "alpha(...)");
            e26.a(viewPropertyAnimatorAlpha2, 150L).start();
        }
    }

    public static final void w(MyListActivity myListActivity, RecyclerView recyclerView, ImageView imageView) {
        e layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        c adapter = recyclerView.getAdapter();
        boolean z = false;
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (linearLayoutManager != null && itemCount > 0) {
            View viewF1 = linearLayoutManager.f1(linearLayoutManager.x() - 1, -1, true, false);
            int iN = viewF1 == null ? -1 : e.N(viewF1);
            if (iN == -1 || iN < itemCount - 1) {
                z = true;
            }
        }
        G(imageView, z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable, java.lang.Object] */
    public final bw4 A() {
        Object obj = null;
        if (!y()) {
            return null;
        }
        for (Object obj2 : this.u0) {
            if (((bw4) obj2).a == ((Number) this.w0.getValue()).intValue()) {
                obj = obj2;
                break;
            }
        }
        return (bw4) obj;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, java.util.List] */
    public final List B(int i) {
        if (y()) {
            ?? r5 = this.v0;
            Iterator it = this.u0.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (((bw4) it.next()).a == ((Number) this.w0.getValue()).intValue()) {
                    break;
                }
                i2++;
            }
            List list = (List) ic0.W(i2, r5);
            if (list != null) {
                return list;
            }
        } else {
            if (i == 0) {
                return this.s0;
            }
            if (i == 1) {
                return this.t0;
            }
            if (i == 2) {
                ?? r6 = this.s0;
                ArrayList arrayList = new ArrayList();
                for (Object obj : r6) {
                    if (xv1.a(((TmdbMovie) obj).getMediaType(), "movie")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            if (i == 3) {
                ?? r7 = this.s0;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : r7) {
                    if (xv1.a(((TmdbMovie) obj2).getMediaType(), "tv")) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            }
        }
        return j21.R;
    }

    public final void C() {
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.toolbar);
        if (materialToolbar == null) {
            return;
        }
        bw4 bw4VarA = A();
        MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(R.id.action_list_settings);
        boolean z = false;
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible((bw4VarA == null || this.z0) ? false : true);
            if (bw4VarA != null) {
                menuItemFindItem.setTitle(getString(R.string.lists_settings_fmt, bw4VarA.b));
            }
        }
        MenuItem menuItemFindItem2 = materialToolbar.getMenu().findItem(R.id.action_new_list);
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setVisible((y() || this.z0) ? false : true);
        }
        if (!y()) {
            ViewPager2 viewPager2 = this.q0;
            if (viewPager2 == null) {
                xv1.q("viewPager");
                throw null;
            }
            if (viewPager2.getCurrentItem() == 4) {
                z = true;
            }
        }
        if (this.z0) {
            return;
        }
        MenuItem menuItemFindItem3 = materialToolbar.getMenu().findItem(R.id.action_select);
        if (menuItemFindItem3 != null) {
            menuItemFindItem3.setVisible(!z);
        }
        MenuItem menuItemFindItem4 = materialToolbar.getMenu().findItem(R.id.action_filter);
        if (menuItemFindItem4 == null) {
            return;
        }
        menuItemFindItem4.setVisible(!z);
    }

    public final void D() {
        MaterialToolbar materialToolbar;
        List list = ix2.a;
        boolean zH = ix2.h(this);
        oo2 oo2Var = oo2.a;
        List listA = oo2.a(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            mo2 mo2Var = (mo2) obj;
            if (E(zH, this, mo2Var.a, mo2Var.b)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mo2 mo2Var2 = (mo2) arrayList.get(i);
            arrayList2.add(new TmdbMovie(mo2Var2.a, mo2Var2.c, mo2Var2.d, mo2Var2.e, "", mo2Var2.f, mo2Var2.g, mo2Var2.b, null, 0, false, null, null, 7936, null));
        }
        f91 f91Var = f91.a;
        List listA2 = f91.a(this);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listA2) {
            mo2 mo2Var3 = (mo2) obj2;
            if (E(zH, this, mo2Var3.a, mo2Var3.b)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            mo2 mo2Var4 = (mo2) obj3;
            arrayList4.add(new TmdbMovie(mo2Var4.a, mo2Var4.c, mo2Var4.d, mo2Var4.e, "", mo2Var4.f, mo2Var4.g, mo2Var4.b, null, 0, false, null, null, 7936, null));
            arrayList3 = arrayList3;
        }
        List listA3 = cw4.a(this);
        ArrayList arrayList5 = new ArrayList(kc0.B(listA3, 10));
        Iterator it = listA3.iterator();
        while (it.hasNext()) {
            List list2 = ((bw4) it.next()).d;
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : list2) {
                mo2 mo2Var5 = (mo2) obj4;
                if (E(zH, this, mo2Var5.a, mo2Var5.b)) {
                    arrayList6.add(obj4);
                }
            }
            ArrayList arrayList7 = new ArrayList(kc0.B(arrayList6, 10));
            int size3 = arrayList6.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj5 = arrayList6.get(i3);
                i3++;
                mo2 mo2Var6 = (mo2) obj5;
                int i4 = mo2Var6.a;
                String str = mo2Var6.c;
                String str2 = mo2Var6.d;
                String str3 = mo2Var6.e;
                boolean z = zH;
                String str4 = mo2Var6.f;
                ArrayList arrayList8 = arrayList6;
                double d = mo2Var6.g;
                String str5 = mo2Var6.b;
                if (c24.J(str5)) {
                    str5 = "movie";
                }
                arrayList7.add(new TmdbMovie(i4, str, str2, str3, "", str4, d, str5, null, 0, false, null, null, 7936, null));
                zH = z;
                arrayList6 = arrayList8;
            }
            arrayList5.add(arrayList7);
        }
        String strF = sc0.f(ic0.a0(ic0.i0(kc0.C(arrayList5), ic0.i0(arrayList4, arrayList2)), ",", null, null, new qo2(this, 3), 30), "|", ic0.a0(listA3, ",", null, null, jn1.X, 30));
        if (xv1.a(strF, this.x0)) {
            return;
        }
        this.x0 = strF;
        this.s0 = arrayList2;
        this.t0 = arrayList4;
        this.u0 = listA3;
        this.v0 = arrayList5;
        if (y()) {
            if (A() == null) {
                pa.d(this);
                return;
            } else if (!this.z0 && (materialToolbar = (MaterialToolbar) findViewById(R.id.toolbar)) != null) {
                materialToolbar.setTitle(F());
            }
        }
        x();
        C();
    }

    public final String F() {
        String str;
        bw4 bw4VarA = A();
        if (bw4VarA != null && (str = bw4VarA.b) != null) {
            return str;
        }
        String string = getString(R.string.nav_mylist);
        xv1.e(string, "getString(...)");
        return string;
    }

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, MyListActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 12));
        super.attachBaseContext(g62.h(context));
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r4.requestFocus() != false) goto L27;
     */
    @Override // defpackage.zc, defpackage.xe0, android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            defpackage.xv1.f(r9, r0)
            int r0 = r9.getAction()
            if (r0 != 0) goto L7e
            boolean r0 = defpackage.c96.c(r8)
            if (r0 == 0) goto L7e
            r0 = 2131363056(0x7f0a04f0, float:1.834591E38)
            android.view.View r0 = r8.findViewById(r0)
            int r1 = r9.getKeyCode()
            r2 = 19
            r3 = 1
            if (r1 != r2) goto L2a
            boolean r1 = defpackage.xn4.a
            boolean r1 = defpackage.xn4.z(r8, r0)
            if (r1 == 0) goto L2a
            goto L7d
        L2a:
            int r1 = r9.getKeyCode()
            r2 = 20
            if (r1 != r2) goto L7e
            boolean r1 = defpackage.xn4.a
            android.view.View r1 = r8.getCurrentFocus()
            boolean r1 = defpackage.xn4.o(r1, r0)
            if (r1 == 0) goto L7e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.view.Window r2 = r8.getWindow()
            android.view.View r2 = r2.getDecorView()
            r4 = 130(0x82, float:1.82E-43)
            r5 = 0
            r2.addFocusables(r1, r4, r5)
            int r2 = r1.size()
        L55:
            if (r5 >= r2) goto L6f
            java.lang.Object r4 = r1.get(r5)
            int r5 = r5 + 1
            r6 = r4
            android.view.View r6 = (android.view.View) r6
            boolean r7 = r6.isShown()
            if (r7 == 0) goto L55
            boolean r7 = defpackage.xn4.a
            boolean r6 = defpackage.xn4.o(r6, r0)
            if (r6 != 0) goto L55
            goto L70
        L6f:
            r4 = 0
        L70:
            android.view.View r4 = (android.view.View) r4
            if (r4 == 0) goto L7e
            r4.setFocusableInTouchMode(r3)
            boolean r0 = r4.requestFocus()
            if (r0 == 0) goto L7e
        L7d:
            return r3
        L7e:
            boolean r9 = super.dispatchKeyEvent(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.MyListActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i = 0;
        if (c96.c(this)) {
            setRequestedOrientation(0);
        }
        boolean zC = c96.c(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_mylist);
        findViewById(android.R.id.content).post(new bk(6, this, zC));
        pa.a(this);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.toolbar);
        materialToolbar.setNavigationOnClickListener(new i(this, 13));
        materialToolbar.m(R.menu.mylist_menu);
        materialToolbar.setOnMenuItemClickListener(new p00(this, materialToolbar, 19));
        i().a(this, new p(this, 8));
        View viewFindViewById = findViewById(R.id.viewPager);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (ViewPager2) viewFindViewById;
        qj0 qj0Var = null;
        if (c96.c(this)) {
            final float f = getResources().getDisplayMetrics().density;
            ViewPager2 viewPager2 = this.q0;
            if (viewPager2 == null) {
                xv1.q("viewPager");
                throw null;
            }
            viewPager2.post(new Runnable() { // from class: po2
                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = MyListActivity.G0;
                    MyListActivity myListActivity = this.R;
                    ViewPager2 viewPager3 = myListActivity.q0;
                    if (viewPager3 == null) {
                        xv1.q("viewPager");
                        throw null;
                    }
                    View childAt = viewPager3.getChildAt(0);
                    RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                    if (recyclerView != null) {
                        View viewFindViewById2 = myListActivity.findViewById(R.id.tabLayout);
                        int bottom = viewFindViewById2 != null ? viewFindViewById2.getBottom() : 0;
                        float f2 = f;
                        int i3 = bottom + ((int) (8 * f2));
                        Integer numValueOf = i3 > 0 ? Integer.valueOf(i3) : null;
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : (int) (160 * f2);
                        recyclerView.setClipToPadding(false);
                        recyclerView.setPadding(recyclerView.getPaddingLeft(), iIntValue, recyclerView.getPaddingRight(), (int) (16 * f2));
                        recyclerView.setDescendantFocusability(262144);
                        xn4.h(recyclerView, 0.0f, 6);
                    }
                }
            });
        }
        ViewPager2 viewPager3 = this.q0;
        if (viewPager3 == null) {
            xv1.q("viewPager");
            throw null;
        }
        viewPager3.setAdapter(new xo2(this, i));
        if (c96.c(this)) {
            boolean z = xn4.a;
            View viewFindViewById2 = findViewById(R.id.myListSearch);
            xv1.e(viewFindViewById2, "findViewById(...)");
            xn4.f(viewFindViewById2, 24.0f);
        }
        int i2 = 2;
        ((EditText) findViewById(R.id.myListSearch)).addTextChangedListener(new y60(this, i2));
        TabLayout tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        ViewPager2 viewPager4 = this.q0;
        if (viewPager4 == null) {
            xv1.q("viewPager");
            throw null;
        }
        dy dyVar = new dy(tabLayout, viewPager4, new p00(this, tabLayout, 20));
        if (dyVar.a) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        c adapter = viewPager4.getAdapter();
        dyVar.e = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        dyVar.a = true;
        ((ArrayList) viewPager4.T.b).add(new n84(tabLayout));
        tabLayout.a(new o84(viewPager4));
        ((c) dyVar.e).registerAdapterDataObserver(new cw(dyVar, i2));
        dyVar.c();
        tabLayout.l(viewPager4.getCurrentItem(), 0.0f, true, true, true);
        if (y()) {
            tabLayout.setVisibility(8);
        }
        ((MaterialToolbar) findViewById(R.id.toolbar)).setTitle(F());
        ViewPager2 viewPager5 = this.q0;
        if (viewPager5 == null) {
            xv1.q("viewPager");
            throw null;
        }
        ((ArrayList) viewPager5.T.b).add(new mf0(this));
        tabLayout.a(new zo2(hj0.a(this, R.color.text_primary), hj0.a(this, R.color.text_secondary)));
        oo2 oo2Var = oo2.a;
        ro2 ro2Var = this.C0;
        xv1.f(ro2Var, "l");
        oo2.b.add(ro2Var);
        f91 f91Var = f91.a;
        ro2 ro2Var2 = this.D0;
        xv1.f(ro2Var2, "l");
        f91.b.add(ro2Var2);
        CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
        ro2 ro2Var3 = this.E0;
        xv1.f(ro2Var3, "l");
        cw4.a.add(ro2Var3);
        D();
        l46.c(pi5.a(this), null, new rq(this, qj0Var, 15), 3);
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        oo2 oo2Var = oo2.a;
        ro2 ro2Var = this.C0;
        xv1.f(ro2Var, "l");
        oo2.b.remove(ro2Var);
        f91 f91Var = f91.a;
        ro2 ro2Var2 = this.D0;
        xv1.f(ro2Var2, "l");
        f91.b.remove(ro2Var2);
        CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
        ro2 ro2Var3 = this.E0;
        xv1.f(ro2Var3, "l");
        cw4.a.remove(ro2Var3);
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        j93 j93Var = j93.a;
        if (j93.L(this, ((Number) this.F0.getValue()).intValue())) {
            return;
        }
        D();
    }

    public final void x() {
        ViewPager2 viewPager2 = this.q0;
        if (viewPager2 == null) {
            xv1.q("viewPager");
            throw null;
        }
        c adapter = viewPager2.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final boolean y() {
        return ((Number) this.w0.getValue()).intValue() > 0;
    }

    public final void z() {
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.toolbar);
        if (materialToolbar == null) {
            return;
        }
        this.z0 = false;
        this.A0.clear();
        MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(R.id.action_select);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(true);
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
        materialToolbar.setTitle(F());
        ViewPager2 viewPager2 = this.q0;
        if (viewPager2 == null) {
            xv1.q("viewPager");
            throw null;
        }
        c adapter = viewPager2.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        C();
    }
}
