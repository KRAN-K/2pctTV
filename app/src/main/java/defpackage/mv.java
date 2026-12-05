package defpackage;

import android.view.View;
import android.widget.ImageButton;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mv implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ BrowseActivity S;

    public /* synthetic */ mv(BrowseActivity browseActivity, int i) {
        this.R = i;
        this.S = browseActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iIntValue;
        switch (this.R) {
            case 0:
                BrowseActivity browseActivity = this.S;
                int i = BrowseActivity.p1;
                xv1.f(browseActivity, "this$0");
                if (browseActivity.isFinishing() || browseActivity.isDestroyed()) {
                    return;
                }
                browseActivity.W();
                return;
            case 1:
                BrowseActivity browseActivity2 = this.S;
                int i2 = BrowseActivity.p1;
                x4 x4Var = browseActivity2.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                int childCount = x4Var.s.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    x4 x4Var2 = browseActivity2.q0;
                    if (x4Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    View childAt = x4Var2.s.getChildAt(i3);
                    if (childAt instanceof ImageButton) {
                        ((ImageButton) childAt).setTranslationY((-3) * browseActivity2.getResources().getDisplayMetrics().density);
                        return;
                    }
                }
                return;
            case 2:
                BrowseActivity browseActivity3 = this.S;
                int i4 = BrowseActivity.p1;
                if (browseActivity3.isFinishing()) {
                    return;
                }
                List list = tb3.a;
                tb3.h(browseActivity3);
                return;
            case 3:
                BrowseActivity browseActivity4 = this.S;
                int i5 = BrowseActivity.p1;
                if (browseActivity4.isFinishing() || browseActivity4.isDestroyed() || browseActivity4.m1) {
                    return;
                }
                x4 x4Var3 = browseActivity4.q0;
                if (x4Var3 == null) {
                    xv1.q("binding");
                    throw null;
                }
                View viewFindViewById = x4Var3.h.findViewById(R.id.heroPlay);
                if (viewFindViewById != null && viewFindViewById.isShown()) {
                    viewFindViewById.requestFocus();
                    return;
                }
                x4 x4Var4 = browseActivity4.q0;
                if (x4Var4 == null) {
                    xv1.q("binding");
                    throw null;
                }
                e layoutManager = x4Var4.h.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.s1(0, 0);
                }
                x4 x4Var5 = browseActivity4.q0;
                if (x4Var5 != null) {
                    x4Var5.h.post(new mv(browseActivity4, 5));
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 4:
                BrowseActivity browseActivity5 = this.S;
                int i6 = BrowseActivity.p1;
                if (browseActivity5.isFinishing() || browseActivity5.isDestroyed() || browseActivity5.getCurrentFocus() != null) {
                    return;
                }
                x4 x4Var6 = browseActivity5.q0;
                if (x4Var6 == null) {
                    xv1.q("binding");
                    throw null;
                }
                RecyclerView recyclerView = x4Var6.h;
                if (recyclerView.isShown()) {
                    e layoutManager2 = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                    if (linearLayoutManager2 == null) {
                        return;
                    }
                    int i7 = browseActivity5.k1;
                    Integer numValueOf = Integer.valueOf(i7);
                    if (i7 < 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        View viewF1 = linearLayoutManager2.f1(0, linearLayoutManager2.x(), true, false);
                        int iN = viewF1 == null ? -1 : e.N(viewF1);
                        Integer numValueOf2 = iN >= 0 ? Integer.valueOf(iN) : null;
                        if (numValueOf2 == null) {
                            return;
                        } else {
                            iIntValue = numValueOf2.intValue();
                        }
                    }
                    View viewS = linearLayoutManager2.s(iIntValue);
                    if (!(viewS == null && (viewS = linearLayoutManager2.s(linearLayoutManager2.c1())) == null) && browseActivity5.O(-1, viewS)) {
                        browseActivity5.k1 = -1;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                BrowseActivity browseActivity6 = this.S;
                int i8 = BrowseActivity.p1;
                if (browseActivity6.isFinishing() || browseActivity6.isDestroyed() || browseActivity6.m1) {
                    return;
                }
                x4 x4Var7 = browseActivity6.q0;
                if (x4Var7 == null) {
                    xv1.q("binding");
                    throw null;
                }
                View viewFindViewById2 = x4Var7.h.findViewById(R.id.heroPlay);
                if (viewFindViewById2 != null) {
                    View view = viewFindViewById2.isShown() ? viewFindViewById2 : null;
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                BrowseActivity browseActivity7 = this.S;
                int i9 = BrowseActivity.p1;
                boolean z = xn4.a;
                x4 x4Var8 = browseActivity7.q0;
                if (x4Var8 == null) {
                    xv1.q("binding");
                    throw null;
                }
                DrawerLayout drawerLayout = x4Var8.a;
                xv1.e(drawerLayout, "getRoot(...)");
                xn4.h(drawerLayout, 0.0f, 6);
                return;
            case 7:
                BrowseActivity browseActivity8 = this.S;
                mv mvVar = browseActivity8.S0;
                x4 x4Var9 = browseActivity8.q0;
                if (x4Var9 == null) {
                    xv1.q("binding");
                    throw null;
                }
                x4Var9.a.removeCallbacks(mvVar);
                x4 x4Var10 = browseActivity8.q0;
                if (x4Var10 != null) {
                    x4Var10.a.postDelayed(mvVar, 250L);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            case 8:
                BrowseActivity browseActivity9 = this.S;
                xv1.f(browseActivity9, "this$0");
                int i10 = BrowseActivity.p1;
                browseActivity9.W();
                return;
            case 9:
                BrowseActivity browseActivity10 = this.S;
                if (browseActivity10.isFinishing()) {
                    return;
                }
                v01.D(browseActivity10);
                return;
            case 10:
                this.S.J0 = true;
                return;
            default:
                this.S.J0 = true;
                return;
        }
    }
}
