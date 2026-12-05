package defpackage;

import android.R;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.ForceUpdateActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.LockActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.SearchActivity;
import org.clipbox.player.ui.ServerGateActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bk implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Object T;

    public /* synthetic */ bk(int i, Object obj, boolean z) {
        this.R = i;
        this.T = obj;
        this.S = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        View viewFindViewById5;
        int i = 1;
        switch (this.R) {
            case 0:
                t65 t65Var = (t65) this.T;
                boolean z = this.S;
                ck ckVar = (ck) t65Var.T;
                int i2 = lw4.a;
                g71 g71Var = ((d71) ckVar).R;
                if (g71Var.V0 == z) {
                    return;
                }
                g71Var.V0 = z;
                g71Var.d0.e(23, new z61(1, z));
                return;
            case 1:
                BrowseActivity browseActivity = (BrowseActivity) this.T;
                boolean z2 = this.S;
                if (browseActivity.isFinishing()) {
                    return;
                }
                if (!z2) {
                    browseActivity.startActivity(new Intent(browseActivity, (Class<?>) ServerGateActivity.class));
                    browseActivity.finish();
                    return;
                }
                v01.D(browseActivity);
                int i3 = ForceUpdateActivity.q0;
                int i4 = mj3.d(browseActivity).d;
                if (i4 > 0 && 1632 < i4) {
                    browseActivity.startActivity(new Intent(browseActivity, (Class<?>) ForceUpdateActivity.class));
                    browseActivity.finish();
                    return;
                }
                int i5 = LockActivity.s0;
                if (vi5.b(browseActivity)) {
                    browseActivity.startActivity(new Intent(browseActivity, (Class<?>) LockActivity.class));
                    browseActivity.finish();
                    return;
                }
                return;
            case 2:
                e00 e00Var = (e00) this.T;
                boolean z3 = this.S;
                if (e00Var.a == z3) {
                    return;
                }
                e00Var.a = z3;
                if (z3) {
                    if (e00Var.b) {
                        k00 k00Var = (k00) e00Var.c;
                        k00Var.getClass();
                        di5.f(f56.a(new l7(k00Var, i))).a(new d3(e00Var, 8), (ds3) e00Var.d);
                        e00Var.b = false;
                        return;
                    }
                    return;
                }
                gk gkVar = new gk("The camera control has became inactive.");
                wz wzVar = (wz) e00Var.g;
                if (wzVar != null) {
                    wzVar.b(gkVar);
                    e00Var.g = null;
                    return;
                }
                return;
            case 3:
                x00 x00Var = (x00) this.T;
                boolean z4 = this.S;
                x00Var.t0 = z4;
                if (z4 && x00Var.y0 == 4) {
                    x00Var.I(false);
                    return;
                }
                return;
            case 4:
                CategoryActivity categoryActivity = (CategoryActivity) this.T;
                boolean z5 = this.S;
                ArrayList arrayList = CategoryActivity.Z0;
                if (categoryActivity.isFinishing() || categoryActivity.isDestroyed() || (viewFindViewById = categoryActivity.findViewById(R.id.content)) == null) {
                    return;
                }
                xn4.h(viewFindViewById, 0.0f, 6);
                if (z5) {
                    MaterialToolbar materialToolbar = (MaterialToolbar) categoryActivity.findViewById(org.clipbox.player.R.id.toolbar);
                    xv1.c(materialToolbar);
                    xn4.h(materialToolbar, 0.0f, 6);
                    View viewFindViewById6 = categoryActivity.findViewById(org.clipbox.player.R.id.searchContainer);
                    if (viewFindViewById6 != null) {
                        xn4.h(viewFindViewById6, 0.0f, 6);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                HistoryActivity historyActivity = (HistoryActivity) this.T;
                boolean z6 = this.S;
                int i6 = HistoryActivity.C0;
                if (historyActivity.isFinishing() || historyActivity.isDestroyed() || (viewFindViewById2 = historyActivity.findViewById(R.id.content)) == null) {
                    return;
                }
                xn4.h(viewFindViewById2, 0.0f, 6);
                if (z6) {
                    View viewFindViewById7 = historyActivity.findViewById(org.clipbox.player.R.id.toolbar);
                    if (viewFindViewById7 != null) {
                        xn4.h(viewFindViewById7, 0.0f, 6);
                    }
                    View viewFindViewById8 = historyActivity.findViewById(org.clipbox.player.R.id.searchContainer);
                    if (viewFindViewById8 != null) {
                        xn4.h(viewFindViewById8, 0.0f, 6);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                MyListActivity myListActivity = (MyListActivity) this.T;
                boolean z7 = this.S;
                int i7 = MyListActivity.G0;
                if (myListActivity.isFinishing() || myListActivity.isDestroyed() || (viewFindViewById3 = myListActivity.findViewById(R.id.content)) == null) {
                    return;
                }
                xn4.h(viewFindViewById3, 0.0f, 6);
                if (!z7) {
                    return;
                }
                View viewFindViewById9 = myListActivity.findViewById(org.clipbox.player.R.id.toolbar);
                if (viewFindViewById9 != null) {
                    xn4.h(viewFindViewById9, 0.0f, 6);
                }
                View viewFindViewById10 = myListActivity.findViewById(org.clipbox.player.R.id.searchContainer);
                if (viewFindViewById10 != null) {
                    xn4.h(viewFindViewById10, 0.0f, 6);
                }
                View viewFindViewById11 = myListActivity.findViewById(org.clipbox.player.R.id.tabLayout);
                if (viewFindViewById11 != null) {
                    xn4.h(viewFindViewById11, 0.0f, 6);
                }
                TabLayout tabLayout = (TabLayout) myListActivity.findViewById(org.clipbox.player.R.id.tabLayout);
                if (tabLayout != null) {
                    View childAt = tabLayout.getChildAt(0);
                    ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                    if (viewGroup != null) {
                        mv1 mv1VarH = q46.h(0, viewGroup.getChildCount());
                        ArrayList arrayList2 = new ArrayList(kc0.B(mv1VarH, 10));
                        Iterator it = mv1VarH.iterator();
                        while (true) {
                            lv1 lv1Var = (lv1) it;
                            if (lv1Var.T) {
                                arrayList2.add(viewGroup.getChildAt(lv1Var.nextInt()));
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                int size = arrayList2.size();
                                int i8 = 0;
                                while (i8 < size) {
                                    Object obj = arrayList2.get(i8);
                                    i8++;
                                    if (((View) obj).isShown()) {
                                        arrayList3.add(obj);
                                    }
                                }
                                if (!arrayList3.isEmpty()) {
                                    int size2 = arrayList3.size();
                                    int i9 = 0;
                                    while (i9 < size2) {
                                        Object obj2 = arrayList3.get(i9);
                                        i9++;
                                        View view = (View) obj2;
                                        if (view.getId() == -1) {
                                            view.setId(View.generateViewId());
                                        }
                                    }
                                    int size3 = arrayList3.size();
                                    int i10 = 0;
                                    int i11 = 0;
                                    while (i11 < size3) {
                                        Object obj3 = arrayList3.get(i11);
                                        i11++;
                                        int i12 = i10 + 1;
                                        if (i10 < 0) {
                                            jc0.A();
                                            throw null;
                                        }
                                        View view2 = (View) obj3;
                                        View view3 = (View) ic0.W(i10 - 1, arrayList3);
                                        if (view3 == null) {
                                            view3 = view2;
                                        }
                                        view2.setNextFocusLeftId(view3.getId());
                                        View view4 = (View) ic0.W(i12, arrayList3);
                                        if (view4 == null) {
                                            view4 = view2;
                                        }
                                        view2.setNextFocusRightId(view4.getId());
                                        i10 = i12;
                                    }
                                }
                            }
                        }
                    }
                }
                ViewPager2 viewPager2 = myListActivity.q0;
                if (viewPager2 == null) {
                    xv1.q("viewPager");
                    throw null;
                }
                mv1 mv1VarH2 = q46.h(0, viewPager2.getChildCount());
                ArrayList arrayList4 = new ArrayList(kc0.B(mv1VarH2, 10));
                Iterator it2 = mv1VarH2.iterator();
                while (true) {
                    lv1 lv1Var2 = (lv1) it2;
                    if (!lv1Var2.T) {
                        ArrayList arrayList5 = new ArrayList();
                        int size4 = arrayList4.size();
                        int i13 = 0;
                        while (i13 < size4) {
                            Object obj4 = arrayList4.get(i13);
                            i13++;
                            if (obj4 instanceof RecyclerView) {
                                arrayList5.add(obj4);
                            }
                        }
                        RecyclerView recyclerView = (RecyclerView) ic0.V(arrayList5);
                        if (recyclerView == null) {
                            return;
                        }
                        recyclerView.setFocusable(false);
                        recyclerView.setFocusableInTouchMode(false);
                        recyclerView.setForeground(null);
                        recyclerView.setDescendantFocusability(262144);
                        ViewPager2 viewPager3 = myListActivity.q0;
                        if (viewPager3 == null) {
                            xv1.q("viewPager");
                            throw null;
                        }
                        viewPager3.setFocusable(false);
                        ViewPager2 viewPager4 = myListActivity.q0;
                        if (viewPager4 != null) {
                            viewPager4.setFocusableInTouchMode(false);
                            return;
                        } else {
                            xv1.q("viewPager");
                            throw null;
                        }
                    }
                    int iNextInt = lv1Var2.nextInt();
                    ViewPager2 viewPager5 = myListActivity.q0;
                    if (viewPager5 == null) {
                        xv1.q("viewPager");
                        throw null;
                    }
                    arrayList4.add(viewPager5.getChildAt(iNextInt));
                }
                break;
            default:
                SearchActivity searchActivity = (SearchActivity) this.T;
                boolean z8 = this.S;
                int i14 = SearchActivity.S0;
                if (searchActivity.isFinishing() || searchActivity.isDestroyed() || (viewFindViewById4 = searchActivity.findViewById(R.id.content)) == null) {
                    return;
                }
                xn4.h(viewFindViewById4, 0.0f, 6);
                if (!z8 || (viewFindViewById5 = searchActivity.findViewById(org.clipbox.player.R.id.searchHeader)) == null) {
                    return;
                }
                xn4.h(viewFindViewById5, 0.0f, 6);
                return;
        }
    }
}
