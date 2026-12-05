package defpackage;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.clipbox.player.R;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xw implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ xw(KeyEvent.Callback callback, int i) {
        this.R = i;
        this.S = callback;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() throws Throwable {
        RecyclerView recyclerViewM;
        int iE;
        switch (this.R) {
            case 0:
                BrowseActivity browseActivity = (BrowseActivity) this.S;
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                x4Var.h.getViewTreeObserver().removeOnPreDrawListener(this);
                if (browseActivity.M0 == 0) {
                    x4 x4Var2 = browseActivity.q0;
                    if (x4Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    View viewFindViewById = x4Var2.h.findViewById(R.id.heroPlay);
                    if (viewFindViewById == null || !viewFindViewById.requestFocus()) {
                        x4 x4Var3 = browseActivity.q0;
                        if (x4Var3 == null) {
                            xv1.q("binding");
                            throw null;
                        }
                        View viewFindViewById2 = x4Var3.h.findViewById(R.id.heroInfo);
                        if (viewFindViewById2 == null || viewFindViewById2.requestFocus()) {
                            browseActivity.K();
                        } else {
                            browseActivity.K();
                        }
                    } else {
                        browseActivity.K();
                    }
                } else {
                    x4 x4Var4 = browseActivity.q0;
                    if (x4Var4 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c adapter = x4Var4.h.getAdapter();
                    fw fwVar = adapter instanceof fw ? (fw) adapter : null;
                    if (fwVar != null) {
                        rn3 rn3Var = fwVar.a;
                        int i = browseActivity.M0;
                        pn3 pn3Var = (i <= 0 || i >= fwVar.getItemCount() || (iE = fwVar.e(browseActivity.M0)) < 0 || iE >= rn3Var.a.size()) ? null : (pn3) rn3Var.a.get(iE);
                        if (pn3Var != null) {
                            browseActivity.Y(0);
                        } else {
                            x4 x4Var5 = browseActivity.q0;
                            if (x4Var5 == null) {
                                xv1.q("binding");
                                throw null;
                            }
                            e layoutManager = x4Var5.h.getLayoutManager();
                            View viewS = layoutManager != null ? layoutManager.s(1) : null;
                            if (viewS == null || (recyclerViewM = BrowseActivity.M(viewS)) == null) {
                                browseActivity.K();
                            } else {
                                int childCount = recyclerViewM.getChildCount();
                                for (int i2 = 0; i2 < childCount; i2++) {
                                    if (recyclerViewM.getChildAt(i2).requestFocus()) {
                                        browseActivity.K();
                                    }
                                }
                                browseActivity.K();
                            }
                        }
                    }
                }
                return true;
            case 1:
                ((CoordinatorLayout) this.S).p(0);
                return true;
            default:
                Log.isLoggable("CustomViewTarget", 2);
                pl0 pl0Var = (pl0) ((WeakReference) this.S).get();
                if (pl0Var == null) {
                    return true;
                }
                ArrayList arrayList = pl0Var.b;
                View view = pl0Var.a;
                if (arrayList.isEmpty()) {
                    return true;
                }
                int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int i3 = 0;
                int iA = pl0Var.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                int iA2 = pl0Var.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                if (iA <= 0 && iA != Integer.MIN_VALUE) {
                    return true;
                }
                if (iA2 <= 0 && iA2 != Integer.MIN_VALUE) {
                    return true;
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    ((aw3) ((pw3) obj)).j(iA, iA2);
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(pl0Var.c);
                }
                pl0Var.c = null;
                arrayList.clear();
                return true;
        }
    }

    public xw(pl0 pl0Var) {
        this.R = 2;
        this.S = new WeakReference(pl0Var);
    }
}
