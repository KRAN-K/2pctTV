package org.clipbox.player.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.a7;
import defpackage.b35;
import defpackage.be2;
import defpackage.bk;
import defpackage.c24;
import defpackage.c96;
import defpackage.d35;
import defpackage.e26;
import defpackage.fl1;
import defpackage.g62;
import defpackage.i;
import defpackage.ic0;
import defpackage.ix2;
import defpackage.j21;
import defpackage.j3;
import defpackage.jl1;
import defpackage.kc0;
import defpackage.kl1;
import defpackage.l46;
import defpackage.me4;
import defpackage.n;
import defpackage.p;
import defpackage.p00;
import defpackage.pa;
import defpackage.pi5;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.v5;
import defpackage.x60;
import defpackage.xv1;
import defpackage.y60;
import defpackage.zc;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class HistoryActivity extends zc {
    public static final /* synthetic */ int C0 = 0;
    public boolean B0;
    public RecyclerView q0;
    public TextView r0;
    public ImageView s0;
    public String v0;
    public int w0;
    public boolean x0;
    public String t0 = "";
    public Object u0 = j21.R;
    public final LinkedHashSet y0 = new LinkedHashSet();
    public final kl1 z0 = new kl1(this, 0);
    public final a7 A0 = new a7(this, 6);

    @Override // defpackage.zc, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xv1.f(context, "base");
        List list = g62.a;
        g62.a(context, new n(1, this, HistoryActivity.class, "applyOverrideConfiguration", "applyOverrideConfiguration(Landroid/content/res/Configuration;)V", 0, 9));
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
        throw new UnsupportedOperationException("Method not decompiled: org.clipbox.player.ui.HistoryActivity.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // defpackage.zc, defpackage.ye0, defpackage.xe0, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i = 0;
        if (c96.c(this)) {
            setRequestedOrientation(0);
        }
        boolean zC = c96.c(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_history);
        findViewById(android.R.id.content).post(new bk(5, this, zC));
        pa.a(this);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.toolbar);
        materialToolbar.setNavigationOnClickListener(new v5(this, materialToolbar, 9));
        materialToolbar.m(R.menu.history_menu);
        materialToolbar.setOnMenuItemClickListener(new p00(this, materialToolbar, 12));
        i().a(this, new p(this, 7));
        View viewFindViewById = findViewById(R.id.rowsRecycler);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.q0 = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.emptyText);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.r0 = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.scrollIndicator);
        xv1.e(viewFindViewById3, "findViewById(...)");
        this.s0 = (ImageView) viewFindViewById3;
        RecyclerView recyclerView = this.q0;
        if (recyclerView == null) {
            xv1.q("rv");
            throw null;
        }
        int i2 = 1;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        RecyclerView recyclerView2 = this.q0;
        if (recyclerView2 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView2.setItemAnimator(null);
        if (c96.c(this)) {
            getWindow().setSoftInputMode(3);
            EditText editText = (EditText) findViewById(R.id.historySearch);
            editText.setFocusableInTouchMode(false);
            editText.setFocusable(false);
            RecyclerView recyclerView3 = this.q0;
            if (recyclerView3 == null) {
                xv1.q("rv");
                throw null;
            }
            recyclerView3.post(new fl1(this, i));
        }
        ((EditText) findViewById(R.id.historySearch)).addTextChangedListener(new y60(this, i2));
        ImageView imageView = this.s0;
        if (imageView == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        imageView.setOnClickListener(new i(this, 9));
        RecyclerView recyclerView4 = this.q0;
        if (recyclerView4 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView4.j(new x60(this, 2));
        d35 d35Var = d35.a;
        a7 a7Var = this.A0;
        xv1.f(a7Var, "l");
        d35.b.add(a7Var);
        x();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onDestroy() {
        d35 d35Var = d35.a;
        a7 a7Var = this.A0;
        xv1.f(a7Var, "l");
        d35.b.remove(a7Var);
        super.onDestroy();
    }

    @Override // defpackage.zc, android.app.Activity
    public final void onResume() {
        super.onResume();
        x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public final void w() {
        ?? r0;
        ?? O0;
        if (c24.J(this.t0)) {
            r0 = this.u0;
        } else {
            ?? r1 = this.u0;
            ArrayList arrayList = new ArrayList();
            for (Object obj : r1) {
                String lowerCase = ((TmdbMovie) obj).getTitle().toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                if (c24.w(lowerCase, this.t0, false)) {
                    arrayList.add(obj);
                }
            }
            r0 = arrayList;
        }
        int i = this.w0;
        if (i == 1) {
            O0 = ic0.o0(new be2(24), r0);
        } else if (i == 2) {
            O0 = ic0.o0(new be2(25), r0);
        } else if (i != 3) {
            O0 = r0;
            if (i == 4) {
                O0 = ic0.o0(new be2(26), r0);
            }
        } else {
            O0 = ic0.o0(new be2(23), r0);
        }
        RecyclerView recyclerView = this.q0;
        if (recyclerView == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView.setAdapter(new jl1(this, O0));
        TextView textView = this.r0;
        if (textView == null) {
            xv1.q("empty");
            throw null;
        }
        textView.setVisibility(O0.isEmpty() ? 0 : 8);
        RecyclerView recyclerView2 = this.q0;
        if (recyclerView2 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView2.setVisibility(O0.isEmpty() ? 8 : 0);
        y(O0.size() > 9);
        RecyclerView recyclerView3 = this.q0;
        if (recyclerView3 == null) {
            xv1.q("rv");
            throw null;
        }
        recyclerView3.post(new fl1(this, 1));
    }

    public final void x() {
        List list = ix2.a;
        boolean zH = ix2.h(this);
        int i = 0;
        int i2 = 10;
        int i3 = 1;
        if (zH && !this.B0) {
            d35 d35Var = d35.a;
            List listB = d35.b(this);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                me4 me4Var = me4.a;
                if (!me4.w(((b35) obj).a)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                b35 b35Var = (b35) obj2;
                arrayList2.add(new qw2(Integer.valueOf(b35Var.a), b35Var.b));
            }
            if (!arrayList2.isEmpty()) {
                this.B0 = true;
                l46.c(pi5.a(this), null, new j3(this, arrayList2, (qj0) null, i2), 3);
            }
        }
        d35 d35Var2 = d35.a;
        List listB2 = d35.b(this);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listB2) {
            b35 b35Var2 = (b35) obj3;
            me4 me4Var2 = me4.a;
            int i5 = b35Var2.a;
            if (!me4.P(i5, b35Var2.b)) {
                if (zH) {
                    List list2 = ix2.a;
                    if (ix2.c(this, me4.m(i5), me4.w(i5))) {
                    }
                }
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj4 = arrayList3.get(i);
            i++;
            b35 b35Var3 = (b35) obj4;
            arrayList4.add(new TmdbMovie(b35Var3.a, b35Var3.c, b35Var3.d, b35Var3.e, "", b35Var3.f, 0.0d, b35Var3.b, null, 0, false, null, null, 7936, null));
        }
        String strA0 = ic0.a0(arrayList4, ",", null, null, new kl1(this, i3), 30);
        if (strA0.equals(this.v0)) {
            return;
        }
        this.v0 = strA0;
        this.u0 = arrayList4;
        w();
    }

    public final void y(boolean z) {
        ImageView imageView = this.s0;
        if (imageView == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        if (xv1.a(imageView.getTag(), Boolean.valueOf(z))) {
            return;
        }
        ImageView imageView2 = this.s0;
        if (imageView2 == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        imageView2.setTag(Boolean.valueOf(z));
        ImageView imageView3 = this.s0;
        if (imageView3 == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        imageView3.animate().cancel();
        if (!z) {
            ImageView imageView4 = this.s0;
            if (imageView4 == null) {
                xv1.q("scrollIndicator");
                throw null;
            }
            ViewPropertyAnimator viewPropertyAnimatorAlpha = imageView4.animate().alpha(0.0f);
            xv1.e(viewPropertyAnimatorAlpha, "alpha(...)");
            e26.a(viewPropertyAnimatorAlpha, 150L).withEndAction(new fl1(this, 2)).start();
            return;
        }
        ImageView imageView5 = this.s0;
        if (imageView5 == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        if (imageView5.getVisibility() != 0) {
            ImageView imageView6 = this.s0;
            if (imageView6 == null) {
                xv1.q("scrollIndicator");
                throw null;
            }
            imageView6.setAlpha(0.0f);
            ImageView imageView7 = this.s0;
            if (imageView7 == null) {
                xv1.q("scrollIndicator");
                throw null;
            }
            imageView7.setVisibility(0);
        }
        ImageView imageView8 = this.s0;
        if (imageView8 == null) {
            xv1.q("scrollIndicator");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAlpha2 = imageView8.animate().alpha(0.9f);
        xv1.e(viewPropertyAnimatorAlpha2, "alpha(...)");
        e26.a(viewPropertyAnimatorAlpha2, 150L).start();
    }

    public final void z() {
        RecyclerView recyclerView = this.q0;
        if (recyclerView == null) {
            xv1.q("rv");
            throw null;
        }
        e layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        RecyclerView recyclerView2 = this.q0;
        if (recyclerView2 == null) {
            xv1.q("rv");
            throw null;
        }
        c adapter = recyclerView2.getAdapter();
        boolean z = false;
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (linearLayoutManager != null && itemCount > 0) {
            View viewF1 = linearLayoutManager.f1(linearLayoutManager.x() - 1, -1, true, false);
            int iN = viewF1 == null ? -1 : e.N(viewF1);
            if (iN == -1 || iN < itemCount - 1) {
                z = true;
            }
        }
        y(z);
    }
}
