package defpackage;

import android.R;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import org.clipbox.player.push.PushSyncWorker;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pv implements sp2, b64, xt2 {
    public final /* synthetic */ BrowseActivity R;

    public /* synthetic */ pv(BrowseActivity browseActivity) {
        this.R = browseActivity;
    }

    @Override // defpackage.xt2
    public r55 E(View view, r55 r55Var) {
        int i = BrowseActivity.p1;
        xv1.f(view, "<anonymous parameter 0>");
        p55 p55Var = r55Var.a;
        int i2 = p55Var.f(1).b;
        int i3 = p55Var.f(2).d;
        BrowseActivity browseActivity = this.R;
        if (i2 != browseActivity.T0 || i3 != browseActivity.U0) {
            browseActivity.T0 = i2;
            browseActivity.U0 = i3;
            TypedValue typedValue = new TypedValue();
            int iComplexToDimensionPixelSize = browseActivity.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, browseActivity.getResources().getDisplayMetrics()) : (int) (56 * browseActivity.getResources().getDisplayMetrics().density);
            boolean zC = c96.c(browseActivity);
            int i4 = (int) (browseActivity.getResources().getDisplayMetrics().density * 32.0f);
            if (zC) {
                i2 = i4;
            }
            if (zC) {
                int i5 = (int) (browseActivity.getResources().getDisplayMetrics().density * 12.0f);
                int i6 = (int) (browseActivity.getResources().getDisplayMetrics().density * 44.0f);
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                x4Var.s.setPadding(i4, i5, i5, i5);
                x4 x4Var2 = browseActivity.q0;
                if (x4Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = x4Var2.s.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = i6 + i5 + i5;
                    x4 x4Var3 = browseActivity.q0;
                    if (x4Var3 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    x4Var3.s.setLayoutParams(layoutParams);
                }
            } else {
                x4 x4Var4 = browseActivity.q0;
                if (x4Var4 == null) {
                    xv1.q("binding");
                    throw null;
                }
                MaterialToolbar materialToolbar = x4Var4.s;
                int paddingLeft = materialToolbar.getPaddingLeft();
                x4 x4Var5 = browseActivity.q0;
                if (x4Var5 == null) {
                    xv1.q("binding");
                    throw null;
                }
                materialToolbar.setPadding(paddingLeft, i2, x4Var5.s.getPaddingRight(), 0);
                x4 x4Var6 = browseActivity.q0;
                if (x4Var6 == null) {
                    xv1.q("binding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams2 = x4Var6.s.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i2 + iComplexToDimensionPixelSize;
                    x4 x4Var7 = browseActivity.q0;
                    if (x4Var7 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    x4Var7.s.setLayoutParams(layoutParams2);
                }
            }
            if (!c96.c(browseActivity)) {
                x4 x4Var8 = browseActivity.q0;
                if (x4Var8 == null) {
                    xv1.q("binding");
                    throw null;
                }
                LinearLayout linearLayout = x4Var8.c;
                int paddingLeft2 = linearLayout.getPaddingLeft();
                x4 x4Var9 = browseActivity.q0;
                if (x4Var9 == null) {
                    xv1.q("binding");
                    throw null;
                }
                int paddingTop = x4Var9.c.getPaddingTop();
                x4 x4Var10 = browseActivity.q0;
                if (x4Var10 == null) {
                    xv1.q("binding");
                    throw null;
                }
                linearLayout.setPadding(paddingLeft2, paddingTop, x4Var10.c.getPaddingRight(), i3);
                x4 x4Var11 = browseActivity.q0;
                if (x4Var11 == null) {
                    xv1.q("binding");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams3 = x4Var11.c.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = ((int) (66 * browseActivity.getResources().getDisplayMetrics().density)) + i3;
                    x4 x4Var12 = browseActivity.q0;
                    if (x4Var12 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    x4Var12.c.setLayoutParams(layoutParams3);
                }
                x4 x4Var13 = browseActivity.q0;
                if (x4Var13 == null) {
                    xv1.q("binding");
                    throw null;
                }
                RecyclerView recyclerView = x4Var13.h;
                int paddingLeft3 = recyclerView.getPaddingLeft();
                x4 x4Var14 = browseActivity.q0;
                if (x4Var14 == null) {
                    xv1.q("binding");
                    throw null;
                }
                int paddingTop2 = x4Var14.h.getPaddingTop();
                x4 x4Var15 = browseActivity.q0;
                if (x4Var15 != null) {
                    recyclerView.setPadding(paddingLeft3, paddingTop2, x4Var15.h.getPaddingRight(), ((int) (74 * browseActivity.getResources().getDisplayMetrics().density)) + i3);
                    return r55Var;
                }
                xv1.q("binding");
                throw null;
            }
        }
        return r55Var;
    }

    @Override // defpackage.b64
    public void a() {
        int i = BrowseActivity.p1;
        BrowseActivity browseActivity = this.R;
        if (browseActivity.Y0) {
            x4 x4Var = browseActivity.q0;
            if (x4Var != null) {
                x4Var.m.setRefreshing(false);
                return;
            } else {
                xv1.q("binding");
                throw null;
            }
        }
        browseActivity.Y0 = true;
        String str = browseActivity.W0;
        kg kgVar = browseActivity.f1;
        if (kgVar.isEmpty()) {
            List listZ0 = ic0.z0(new mv1(1, 10, 1));
            Collections.shuffle(listZ0);
            kgVar.addAll(listZ0);
        }
        browseActivity.e1 = ((Number) kgVar.removeFirst()).intValue();
        mj3.b(browseActivity, new sw(browseActivity, 2));
        g65 g65VarE = g65.e(browseActivity);
        xu2 xu2Var = new xu2(0, PushSyncWorker.class);
        ((q65) xu2Var.c).j = new li0(2, false, false, false, false, -1L, -1L, ic0.B0(new LinkedHashSet()));
        g65VarE.b(xu2Var.a());
        l46.c(pi5.a(browseActivity), null, new h3(browseActivity, str, null), 3);
    }
}
